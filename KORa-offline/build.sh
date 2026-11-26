#!/usr/bin/env bash
# Gera dist/KORa-offline.jar + .jad a partir do JAR original do K.O. Racing 3D.
# Requer apenas um JDK 11+ (usa o modo "java Arquivo.java", sem compilar nada à parte).
#
#   ./build.sh caminho/para/res.jar
set -euo pipefail
if [ $# -ne 1 ]; then
  echo "uso: $0 <jar-original-do-KORa>" >&2
  exit 2
fi
here="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$here/dist"
java "$here/tools/KoraOfflinePatcher.java" "$1" "$here/dist/KORa-offline.jar" "$here/dist/KORa-offline.jad"
