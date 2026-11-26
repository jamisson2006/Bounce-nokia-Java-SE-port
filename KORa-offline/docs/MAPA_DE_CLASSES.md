# Mapa das classes do K.O. Racing 3D

Os nomes `Class_xxx`, `sub_xxx` e `var_xxx` vêm do JAR recebido: as classes já estavam ofuscadas e renomeadas assim antes desta análise.
Aqui eles **não foram renomeados**, para que o código descompilado, o diff e o bytecode continuem batendo um com o outro.

A tabela traz só as funções que confirmei lendo o código descompilado. A última coluna mostra a evidência de cada uma (APIs chamadas, recursos abertos, textos usados).
As classes que não aparecem aqui não foram documentadas uma a uma.

## Entrada, laço principal e estado

| Classe | Função | Evidência |
|---|---|---|
| `KORa` | MIDlet (ponto de entrada). `sub_18()` cria o `Display` e o canvas do jogo. | `extends MIDlet`; `MIDlet-1: …,KORa` no manifest |
| `Class_14e6` | `GameCanvas` principal: thread do laço do jogo (`run`), desenho, teclado e touch, troca de telas. Também guarda os fluxos antigos de compra por SMS e por e-mail (`sub_285`, `sub_2dc`), que não são alcançáveis. | `extends GameCanvas implements Runnable`, `Graphics3D.getProperties()` |
| `Class_33f` | Temporizador de quadro: `var_48` é o delta em ms. | usado em `Class_14e6.run()` como `var_48 / 1000f` |
| `Class_2b1` | Configurações, perfil e progresso, salvos em RMS (`KORa_1.1.1`): som, vibração, controles, dificuldade, nome, chave de ativação. `sub_f98()` é a verificação de "versão completa" e no JAR recebido **já retorna `true`**. | `RecordStore.openRecordStore("KORa_1.1.1")`; URLs `m.php`/`o.php5` |
| `Class_869` | Leitor do pacote de recursos `data` / `data.N` (formato descrito em `tools/KoraDataUnpacker.java`). | `getResourceAsStream("data")` |
| `Class_6fa` | Leitura binária de streams: u1, u2, u4 e string com prefixo de tamanho. | usado por `Class_869` e pelos carregadores |

## Interface (menus e textos)

| Classe | Função | Evidência |
|---|---|---|
| `Class_6af` | Controlador dos menus: menu principal, opções, carreira, ajuda, Online Tour, multiplayer, assistente "Bob" (nome, som, vibração, dificuldade). | `"/ui/help.txt"`, `"/ui/online.txt"`, ids de texto 54/106/132/157… |
| `Class_780` | Classe base das telas de menu (tratamento de teclas, `sub_299` = tecla voltar). | `extends Class_172d`; superclasse de `Class_6af` |
| `Class_1082`, `Class_c10` | Contêineres de itens de menu (`sub_108` adiciona um item). | `Class_6af.sub_8d` |
| `Class_594`, `Class_7a8`, `Class_14f3`, `Class_12a`, `Class_17f8`, `Class_393`, `Class_bcd`, `Class_814` | Widgets: rótulo, botão (`sub_6c()` = "foi acionado"), lista de escolha, campo de texto, barra de atributos do carro… | construtores recebem o id do texto em `ui.txt` |
| `Class_410` | Utilitários globais: tabela de textos (`/ui/ui.txt`), mapeamento de teclas, tamanho da tela, fonte padrão. Também tinha `sub_96`, o envio de SMS (removido). | `"/ui/ui.txt"`, `sub_18b`/`sub_1e4` (teclas) |
| `Class_13d4`, `Class_f22` | Fonte bitmap (desenha texto a partir de imagem). | `Class_410.var_d0`/`var_f7`/`var_84a` são `Class_13d4`; `sub_47f(g, texto, x, y)` |
| `Class_1164` | Sobreposição do guia "Bob": fila de mensagens (`sub_52d(n)` = mensagem *n* de `bob.txt`) e imagens das mensagens. | `"/images/bob_full.png"`, `"/images/add.png"`… |
| `Class_1103`, `Class_1545`, `Class_1288`, `Class_db8` | Carregamento e paginação de textos (`bob.txt`, `help.txt`, textos da carreira). | `"/ui/bob.txt"`, `"UTF-8"` |

## Corrida e 3D (M3G / JSR-184)

| Classe | Função | Evidência |
|---|---|---|
| `Class_994` | Renderizador 3D: dono do `Graphics3D`, da `Camera` e das transformações. | `Graphics3D`, `Camera`, `World`, `Transform` |
| `Class_14d3` | Sessão de corrida: carrega pista e carros e controla o estado da corrida. | `extends Class_172d`; `"/levels/"`, `"/cars/"`, `".car"` |
| `Class_a40` | Carros da corrida, montados a partir do arquivo `/cars/N.car` (criado por `Class_14d3`). | `new Class_a40(..., Class_869.sub_2a("/cars/" + n + ".car"))` |
| `Class_1022` | Carro individual: modelo 3D, sombra e física (trigonometria, aleatoriedade). | `"/models/"`, `"/tex/shadow.png"`, `Math.sin/cos/sqrt` |
| `Class_a04`, `Class_8a1` | Pista: `Class_a04` lê o arquivo `/levels/<pista>` e o divide em uma grade de células `Class_8a1[][]`. | `new Class_a04(..., Class_869.sub_2a("/levels/" + …))` em `Class_14d3` |
| `Class_4c3` | Construção de malhas M3G (`Mesh`, `VertexBuffer`, `TriangleStripArray`). | APIs M3G; nomes "rally", "suv", "cool", "fashion" |
| `Class_d5e` | Carregador de texturas (`Image2D` → `Texture2D`). | `Image2D`, `Texture2D`, `"/tex/r.png"` |
| `Class_1253` | Quad texturizado em M3G (imagens 2D desenhadas pelo `Graphics3D`). | `Mesh`, `Image2D`, `Appearance` |
| `Class_2e4` | Configuração de `Appearance`, `CompositingMode` e `PolygonMode`. | APIs M3G |
| `Class_46d` | Carregador de modelos e pacotes de textura. | `"/models/"`, `"texpack.png"` |
| `Class_e06` | HUD e controles de toque, além de `sub_606`/`sub_621`: compactação e descompactação dos dados trocados com o servidor (modelo adaptativo de 257 símbolos). | `"/images/left.png"`, `"/images/pause.png"`… |

## Modos de jogo

| Classe | Função | Evidência |
|---|---|---|
| `Class_15e0` | Modo carreira: mapa da campanha, recompensas (`sub_568`), salvamento em RMS e backup no servidor (`c.php`, não alcançável). | `"/campaign/campaign"`, `"/ui/" + …` |
| `Class_9a6` | Campanha "Road to Hell" / deluxe (`/campaign/deluxe`). | `extends Class_15e0`; `"KORa_deluxe"` |
| `Class_1204` | Cliente do **Online Tour**: torneios, times, upload de resultados, ranking. Toda a comunicação passa por `Class_1977.sub_107`. | URLs `m.php?a=i/t/u/l/j/c/n`; RMS `KORa_tour*` |
| `Class_164c`, `Class_16a1` | Corrida de evento do Online Tour. | `extends Class_a94` / `Class_148b`; `Class_16a1.var_219` (`Class_1204`) |
| `Class_1977` | **Único cliente HTTP do jogo** (`sub_107`) e download de configuração por aparelho (`sub_47`, `sub_7c`, `sub_127`). | `HttpConnection`, `Connector.open` |
| `Class_a89` | Sessão de multiplayer **Bluetooth** (2 jogadores, local). | `extends Class_148b`; usa `Class_1944` |
| `Class_1944` | Transporte Bluetooth (JSR-82): busca de dispositivos e serviço SPP, `btspp://`. | `javax.bluetooth.*`, `StreamConnectionNotifier` |

## Som

| Classe | Função | Evidência |
|---|---|---|
| `Class_15ea`, `Class_aff` | Tocadores MMAPI (`Player`, `VolumeControl`) para MIDI, AMR e WAV. | `Manager.createPlayer`, `"audio/midi"`, `"audio/amr"` |
| `Class_48a`, `Class_1900` | Sons do motor e efeitos (`/sounds/*_8k.amr`). | `"/sounds/acc_8k.amr"`… |

## Removidas na versão offline

| Classe | O que era |
|---|---|
| `vParser/*` (`JSONObject`, `JSONArray`, `JSONTokener`, `JSONException`, `a`) | Biblioteca JSON do SDK de anúncios. Nenhuma classe do jogo a referencia (o patcher confere isso antes de removê-la). |
| `Class_29` | SDK de anúncios. **Já não existia no JAR recebido**: sobrava só a chamada morta em `KORa.startApp()`, agora removida. |
