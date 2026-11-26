# K.O. Racing 3D (KORa): versão offline, sem anúncios e sem acesso à internet

O JAR enviado **não é o Bounce**. É o **K.O. Racing 3D** (`MIDlet-Name: K.O. Racing 3D`, Jollybox, versão 1.70), um jogo de corrida 3D para **MIDP 2.0 / CLDC 1.1** que usa a **API M3G (JSR-184)**.

Esta pasta traz:

| Caminho | Conteúdo |
|---|---|
| `dist/KORa-offline.jar` + `.jad` | O jogo modificado: sem código de anúncios e sem nenhuma conexão HTTP ou SMS. |
| `tools/KoraOfflinePatcher.java` | A ferramenta que gera o JAR acima a partir do original. É código real, sem dependências, e confere os bytes originais antes de cada alteração. |
| `tools/KoraDataUnpacker.java` | Extrator dos 668 recursos do pacote `data`/`data.N` (PNG, JPG, modelos, pistas, sons…). |
| `decompiled/cfr/` | Código-fonte descompilado da versão offline (CFR 0.152), com as 120 classes. |
| `decompiled/vineflower/` | Mesmo código descompilado pelo Vineflower 1.10.1 (fork mantido do **Fernflower**). Serve para comparar onde um descompilador fica ambíguo. |
| `docs/alteracoes-no-codigo.diff` | Diff, no código descompilado, entre o original e a versão offline. |
| `docs/MAPA_DE_CLASSES.md` | O que cada classe principal faz, com a evidência no código. |

## 1. O que foi encontrado no JAR original

| Recurso de rede | Onde | Situação no JAR recebido |
|---|---|---|
| **HTTP** para `koragame.com` (`m.php`, `o.php5`, `c.php`) | **Só** em `Class_1977.sub_107`. Todas as funções online passam por ele. | Alcançável pelo menu **ONLINE TOUR** e por **Opções → TEST CONNECTION**. |
| Online Tour: torneios, times, ranking, upload de resultados | `Class_1204`, `Class_164c`, `Class_16a1` (via `Class_1977`) | Alcançável pelo menu principal. |
| Download de "configuração ideal para o seu aparelho" | `Class_1977.sub_47/sub_7c/sub_127` | O item já não era adicionado ao menu. |
| Backup da carreira no servidor | `Class_15e0` (`c.php?a=u/d`) | Os itens já não eram adicionados ao menu. |
| Ativação por chave / verificação de pagamento | `Class_2b1.sub_e95/sub_e8b` | Inalcançável: `Class_2b1.sub_f98()` ("é versão completa?") **já retornava `true`** no JAR recebido. |
| **SMS pago** para liberar a versão completa (CZ/SK/PL) | `Class_410.sub_96` (envio) e `Class_14e6.sub_285` | Inalcançável pelo mesmo motivo. |
| **SDK de anúncios** (`Class_29`, `zoneId 12791`, `showAds`) | `KORa.startApp()` | Já estava desligado com `if (true)`, e a classe `Class_29` nem estava no JAR. Os ganchos `KORa.sub_a1` e `Class_14e6.sub_a89` já tinham sido preenchidos com NOPs por alguém. |
| Biblioteca JSON do SDK de anúncios | `vParser/*` | Código morto: nenhuma classe a usa. |
| **Bluetooth** (multiplayer local para 2 jogadores) | `Class_1944`, `Class_a89` | Não acessa a internet; funciona aparelho a aparelho. **Foi mantido.** |

Ou seja, o JAR recebido já tinha passado por uma modificação anterior (anúncios desligados e versão completa liberada). **Esta versão não mexe em licença nem em pagamento.** Ela só remove o acesso à rede e os restos de anúncio.

### Defeito encontrado no JAR original

Em `Class_14e6.sub_a89()`, o gancho de anúncio que alguém já tinha neutralizado com NOPs, o atributo `Code` ficou **malformado**: `attribute_length` diz 197 bytes, mas o conteúdo ocupa 160, e sobram 37 bytes soltos.
Verificadores estritos rejeitam a classe inteira. A HotSpot acusa `ClassFormatError: Code segment has wrong length`, e o Vineflower/Fernflower falhava nessa classe.
Esta versão reescreve o método como um método vazio bem formado (`return;`).

## 2. O que foi alterado

Todas as alterações estão em `tools/KoraOfflinePatcher.java`. A ferramenta confere o tamanho e o CRC32 de cada método original, ou os bytes exatos de cada trecho, antes de alterar qualquer coisa. Se o JAR de entrada for outro, ela para.

| # | Local | Antes | Depois |
|---|---|---|---|
| 1 | `Class_1977.sub_107(String,boolean,byte[])` | Abria `HttpConnection`, fazia POST e lia a resposta. | `return null;`. Quem chama já trata `null` como "sem conexão" e mostra a mensagem do próprio jogo. **Não sobra nenhum `Connector.open` HTTP no jogo.** |
| 2 | `Class_410.sub_96(String,String)` | Enviava SMS (`sms://…`) pela JSR-120. | `return false;` |
| 3 | `KORa.startApp()` | `if (true) { sub_18(); return; }` seguido do código morto que configurava e chamava o SDK de anúncios. | `sub_18();` |
| 4 | `Class_6af.sub_8d()` (menu principal), bytes 270–301 | Criava e adicionava o item **ONLINE TOUR**. | NOP. O campo fica `null`, e todo uso dele já testa `!= null`. |
| 5 | `Class_6af.sub_4c9()` (opções), bytes 90–101 | Adicionava o item **TEST CONNECTION** ao menu. | NOP. O objeto continua sendo criado, porque é usado sem teste de `null`, mas como não está no menu nunca é acionado. |
| 6 | `Class_14e6.sub_a89()` | Atributo `Code` malformado (ver acima). | `return;` bem formado. |
| 7 | `vParser/*` | Biblioteca JSON sem uso. | Removida do JAR (o patcher confere que nada a referencia). |
| 8 | `META-INF/MANIFEST.MF` / `.jad` | Permissões http, socket, obex e SMS. | Sobram só `bluetooth.client` e `bluetooth.server`. |
| 9 | `ui/help.txt` | Seção "ONLINE TOUR" e "four game modes". | Seção removida; agora diz "three game modes". |
| 10 | `ui/full.txt` (tela de fim de carreira) | Parágrafo divulgando o Online Tour. | Parágrafo removido. |

Nada mais muda. O motor 3D M3G, a física, a IA, as pistas, os carros, os sons, os saves (RMS `KORa_1.1.1`) e o multiplayer Bluetooth são os **mesmos bytes** do jogo original.
O nome e o fornecedor do MIDlet não mudaram, então num aparelho os saves continuam valendo.

Sobram algumas strings sem efeito (por exemplo, as URLs em `Class_2b1`) no constant pool das classes. Elas só seriam usadas como argumento de `sub_107`, que não acessa mais a rede.

## 3. Por que patch de bytecode, e não recompilar o código descompilado

- O código descompilado em `decompiled/` está completo e legível, mas descompiladores podem errar de forma silenciosa (casts, precedência, conversões byte/char). Recompilar as 120 classes trocaria o jogo inteiro por uma reconstrução que eu **não consigo testar em execução aqui** (ver seção 5).
- Para compilar código J2ME com M3G é preciso a API JSR-184. A API do MIDP 2.0, CLDC 1.1, JSR-82 e JSR-120 existe no Maven Central (MicroEmulator), mas **não encontrei nenhum JAR público da API M3G**.
- Com o patch, só os métodos listados mudam, e todo o resto fica idêntico ao original.

## 4. Como cada alteração preserva a pré-verificação CLDC

As classes são pré-verificadas (versão 47 + atributo `StackMap`), como exige o CLDC 1.1. Cada alteração se encaixa em um de dois casos:

- **Substituição do método inteiro por código linear**, sem desvios nem handlers de exceção. Esse código não precisa de nenhum quadro `StackMap`.
- **NOP de instruções completas, com pilha neutra e mesmo tamanho.** Os offsets continuam iguais, e o patcher confere que nenhum quadro `StackMap` e nenhum limite de handler cai dentro do trecho.

## 5. Verificação feita (e o que não foi feito)

Feito:

1. **Verificador de bytecode da HotSpot (JDK 21)**: as 120 classes do JAR offline carregam e linkam sem erro. No JAR original, 3 falham (`Class_14e6` e duas que dependem dela) por causa do defeito descrito acima.
   - Para linkar, usei a API real do MIDP/CLDC/JSR-82/JSR-120/JSR-135 do MicroEmulator (Maven Central).
   - Para o M3G, usei **apenas no teste** classes vazias que reproduzem a hierarquia da JSR-184 (`Mesh extends Node extends Transformable extends Object3D`…). Elas não fazem parte do jogo nem do JAR.
2. **StackMap conferido de forma independente**: preverifiquei as classes alteradas com o **ProGuard 7.6.1** (`-microedition`) e comparei, quadro a quadro, os `StackMap` gerados com os do JAR offline. **São idênticos** para todos os métodos alterados (`Class_6af`, `Class_1977`, `Class_410`, `Class_14e6`, `KORa.startApp`).
3. Varredura do bytecode: o único `Connector.open` que restou é o Bluetooth (`Class_1944`).
4. Build reprodutível: rodar `build.sh` duas vezes gera um JAR idêntico byte a byte.

**Não feito:** não executei o jogo num emulador nem num celular. Não há aqui um emulador J2ME com suporte a M3G (FreeJ2ME, J2ME Loader, KEmulator e similares não estão acessíveis neste ambiente).
O teste final de jogabilidade fica com você, num aparelho Nokia/Sony Ericsson com M3G, no J2ME Loader (Android) ou no KEmulator nnmod.

## 6. Como gerar de novo e extrair os recursos

```bash
# Requer JDK 11+. Não precisa compilar: o Java roda o .java direto.
./build.sh caminho/para/res.jar            # -> dist/KORa-offline.jar + dist/KORa-offline.jad

# Extrair os 668 recursos internos (imagens, modelos, pistas...)
java tools/KoraDataUnpacker.java dist/KORa-offline.jar recursos/
```

SHA-256 do JAR de entrada usado: `b5e712c78a5925a186029cacdf3d77e254f28f0be32b815032736a94ae8159e9`.

## 7. Sobre o código descompilado

- `decompiled/cfr/` e `decompiled/vineflower/` são a descompilação da **versão offline**. O diff contra a original está em `docs/alteracoes-no-codigo.diff`.
- Os nomes `Class_xxx`/`sub_xxx`/`var_xxx` já vinham do JAR recebido (ofuscado). O mapa em `docs/MAPA_DE_CLASSES.md` explica o papel das classes principais.
- Esse código serve de referência para estudo e **não é usado para gerar o JAR** (ver seção 3).

> O jogo e seus recursos são propriedade da Jollybox. Esta pasta contém o jogo modificado e o código descompilado dele: avalie isso antes de deixar o repositório público.
