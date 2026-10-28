#!/bin/bash
# Erzeugt aus den Bosch-Jars kompilierbare Java-Rohquellen.
#   1. BytecodeVorbereiten: Kopien der Jars mit Java-tauglichen Namen (Originale bleiben unverändert)
#   2. Vineflower mit abgeschaltetem Kotlin-Plugin: alles wird als Java ausgegeben
# Aufruf: decompilieren.sh <arbeitsordner>
#   <arbeitsordner>/jars/   vorbereitete Jars (+ umbenennungen.txt)
#   <arbeitsordner>/roh/    ein Ordner je Modul mit .java und Ressourcen
set -e
HIER="$(cd "$(dirname "$0")" && pwd)"
WURZEL="$(cd "$HIER/../../.." && pwd)"
LIB="$WURZEL/entpackt/app/lib"
JAVA=/opt/homebrew/opt/openjdk@17/bin/java
ARBEIT="${1:?Arbeitsordner fehlt}"
NIEDRIG="$HOME/.claude/tools/niedrig.sh"; [ -x "$NIEDRIG" ] || NIEDRIG=""

MODULE=$(cat "$HIER/module.txt")
mkdir -p "$ARBEIT/jars" "$ARBEIT/roh"

JARS=""; for m in $MODULE; do JARS="$JARS $LIB/$m.jar"; done
BIBS=""; for j in "$LIB"/*.jar; do b=$(basename "$j" .jar); case "$b" in javafx-*-17.0.2) continue;; esac
  grep -qx "$b" "$HIER/module.txt" || BIBS="$BIBS $j"; done
$NIEDRIG "$JAVA" -cp "$LIB/byte-buddy-1.12.18.jar" "$HIER/BytecodeVorbereiten.java" "$ARBEIT/jars" $JARS -- $BIBS

# Fremdbibliotheken + vorbereitete Bosch-Jars als Typinformation für Vineflower
EXT=""
for j in "$LIB"/*.jar; do
  b=$(basename "$j" .jar)
  case "$b" in javafx-*-17.0.2) continue;; esac   # leere Platzhalter; die -win-Jars enthalten die Klassen
  grep -qx "$b" "$HIER/module.txt" && continue
  EXT="$EXT -e=$j"
done
for j in "$ARBEIT"/jars/*.jar; do EXT="$EXT -e=$j"; done

for m in $MODULE; do
  rm -rf "$ARBEIT/roh/$m"
  $NIEDRIG vineflower --kt-enable=false --ascii-strings=true $EXT "$ARBEIT/jars/$m.jar" "$ARBEIT/roh/$m" > "$ARBEIT/roh/$m.log" 2>&1 \
    || echo "FEHLER beim Decompilieren: $m"
done
echo "Fertig: $(find "$ARBEIT/roh" -name '*.java' | wc -l) Java-Dateien"
