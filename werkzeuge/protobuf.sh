#!/bin/bash
# Ersetzt decompilierten Protobuf-Code durch frisch generierten Code aus den mitgelieferten .proto-Dateien.
# Der Generator (protoc 3.21.x) passt zur mitgelieferten Laufzeit protobuf-java 3.21.9.
# Aufruf: protobuf.sh <modul-ordner>...   (je Modul: src/main/resources/*.proto -> src/main/java)
set -e
PROTOC=/opt/homebrew/opt/protobuf@21/bin/protoc
INCLUDE=/opt/homebrew/opt/protobuf@21/include
[ -x "$PROTOC" ] || { echo "protoc 3.21 fehlt: brew install protobuf@21"; exit 1; }

for modul in "$@"; do
  res="$modul/src/main/resources"; java="$modul/src/main/java"
  ls "$res"/*.proto >/dev/null 2>&1 || continue
  tmp=$(mktemp -d)
  "$PROTOC" -I "$res" -I "$INCLUDE" --java_out="$tmp" "$res"/*.proto
  ersetzt=0; neu=0
  while IFS= read -r f; do
    rel=${f#"$tmp"/}
    if [ -f "$java/$rel" ]; then ersetzt=$((ersetzt+1)); else neu=$((neu+1)); echo "  neu (nicht im Jar): $rel"; fi
    mkdir -p "$(dirname "$java/$rel")"; cp "$f" "$java/$rel"
  done < <(find "$tmp" -name '*.java')
  # Decompilierte Protobuf-Klassen, die der Generator nicht erzeugt hat (sollte es nicht geben)
  grep -rl 'extends GeneratedMessageV3' "$java" | while read -r f; do
    rel=${f#"$java"/}; [ -f "$tmp/$rel" ] || echo "  WARNUNG: nicht neu generiert: $rel"; done
  echo "$(basename "$modul"): $ersetzt Protobuf-Dateien neu generiert, $neu zusätzlich"
  rm -rf "$tmp"
done
