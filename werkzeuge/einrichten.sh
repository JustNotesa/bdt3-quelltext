#!/bin/bash
# Erzeugt den Quellbaum module/ komplett neu aus den Bosch-Jars (überschreibt module/ und doku/umbenennungen.txt!).
# Nur nötig, wenn das Decompilat neu aufgesetzt werden soll; Handarbeit in module/ steckt in der Git-Historie.
#   1. decompilieren.sh   – Bytecode vorbereiten + Vineflower (Java)
#   2. Aufteilen          – module/<modul>/src/main/java und src/main/resources
#   3. protobuf.sh        – Protobuf-Klassen aus den .proto-Dateien neu erzeugen
#   4. nacharbeiten.py    – wiederkehrende Decompiler-Muster beheben
set -e
HIER="$(cd "$(dirname "$0")" && pwd)"
PROJEKT="$(cd "$HIER/.." && pwd)"
ARBEIT="$PROJEKT/bau/arbeit"
rm -rf "$ARBEIT"; mkdir -p "$ARBEIT"
"$HIER/decompilieren.sh" "$ARBEIT" | grep -v '^INFO'

rm -rf "$PROJEKT/module"; mkdir -p "$PROJEKT/module"
for m in $(cat "$HIER/module.txt"); do
  ziel="$PROJEKT/module/$m/src/main"
  mkdir -p "$ziel/java" "$ziel/resources"
  (cd "$ARBEIT/roh/$m" && find . -type f -name '*.java' | cpio -pdm --quiet "$ziel/java")
  (cd "$ARBEIT/roh/$m" && find . -type f ! -name '*.java' ! -name '.DS_Store' | cpio -pdm --quiet "$ziel/resources")
  find "$ziel" -type d -empty -delete
done
mkdir -p "$PROJEKT/module/kotlin-bruecke/src/main/java/kotlinbruecke"
cp "$ARBEIT/jars/KotlinBruecke.java" "$PROJEKT/module/kotlin-bruecke/src/main/java/kotlinbruecke/"
mkdir -p "$PROJEKT/doku"; cp "$ARBEIT/jars/umbenennungen.txt" "$PROJEKT/doku/umbenennungen.txt"
rm -rf "$PROJEKT/bau/vorbereitet"; mkdir -p "$PROJEKT/bau/vorbereitet"; cp "$ARBEIT"/jars/*.jar "$PROJEKT/bau/vorbereitet/"

"$HIER/protobuf.sh" "$PROJEKT"/module/*
python3 "$HIER/nacharbeiten.py" "$PROJEKT/module"
echo "Quellbaum fertig: $(find "$PROJEKT/module" -name '*.java' | wc -l) Java-Dateien"
