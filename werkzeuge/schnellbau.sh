#!/bin/bash
# Schnellbau: übersetzt nur geänderte Quelltext-Dateien und trägt die Klassen in die vorhandenen Jars ein.
#
#   schnellbau.sh <datei.java> [weitere …]   einzelne Dateien
#   schnellbau.sh --geaendert                alle .java unter module/, die neuer sind als bau/jars/bdp-ui-8.9.5.jar
#                                            oder laut `git status --porcelain` geändert/neu sind
# Setzt einen vorhandenen Gesamtbau (bauen.sh → bau/jars) voraus. Die Module bdt-test und bdt-mcp werden immer
# mitübersetzt. Jars werden über Kopie + `jar uf` + mv ersetzt (ein laufendes Programm behält seine offene Datei).
# Umgebung: SCHNELLBAU_JARS=<ordner>  Ziel-Jars (Standard bau/jars)
#           SCHNELLBAU_AUS=<ordner>   Ausgabeordner für Klassen (Standard bau/schnell, wird geleert)
set -e
HIER="$(cd "$(dirname "$0")" && pwd)"
PROJEKT="$(cd "$HIER/.." && pwd)"
LIB="$(cd "$PROJEKT/../../entpackt/app/lib" && pwd)"
JDK=""
for k in /opt/homebrew/opt/openjdk@17/bin "$(/usr/libexec/java_home -v 17 2>/dev/null)/bin" \
         "$(/usr/libexec/java_home -v 21 2>/dev/null)/bin" /opt/homebrew/opt/openjdk/bin; do
  [ -x "$k/javac" ] && { JDK="$k"; break; }
done
[ -n "$JDK" ] || { echo "FEHLER: kein javac gefunden (Java 17 oder neuer nötig)" >&2; exit 2; }
NIEDRIG="$HOME/.claude/tools/niedrig.sh"; [ -x "$NIEDRIG" ] || NIEDRIG=""
JAVAC_OPT=(-J-Duser.language=en -J-Duser.country=US -nowarn -encoding UTF-8 -proc:none -parameters -g -Xmaxerrs 100000 --release 17 --enable-preview)

JARS="${SCHNELLBAU_JARS:-$PROJEKT/bau/jars}"; JARS="$(cd "$JARS" 2>/dev/null && pwd)" || JARS=""
AUS="${SCHNELLBAU_AUS:-$PROJEKT/bau/schnell}"
if [ -z "$JARS" ] || [ ! -f "$JARS/bdp-ui-8.9.5.jar" ]; then
  echo "FEHLER: ${SCHNELLBAU_JARS:-bau/jars} fehlt oder unvollständig – erst werkzeuge/bauen.sh (Gesamtbau) ausführen" >&2; exit 2
fi
[ $# -gt 0 ] || { sed -n '2,8p' "$0" | sed 's/^# \{0,1\}//' >&2; exit 2; }

# Fremdbibliotheken wie in bauen.sh
FREMD=""
for j in "$LIB"/*.jar; do
  b=$(basename "$j" .jar)
  case "$b" in javafx-*-17.0.2) continue;; esac
  grep -qx "$b" "$HIER/module.txt" && continue
  FREMD="$FREMD:$j"
done
FREMD=${FREMD#:}

# Quelldateien sammeln (absolute Pfade)
DATEIEN="$(mktemp)"; trap 'rm -f "$DATEIEN" "$DATEIEN.neu"' EXIT
if [ "$1" = "--geaendert" ]; then
  {
    find "$PROJEKT/module" -path '*/src/main/java/*' -name '*.java' -newer "$JARS/bdp-ui-8.9.5.jar"
    WURZEL="$(git -C "$PROJEKT" rev-parse --show-toplevel 2>/dev/null || true)"
    if [ -n "$WURZEL" ]; then
      git -C "$PROJEKT" status --porcelain -uall -- module 2>/dev/null | sed 's/^...//; s/.* -> //; s/^"//; s/"$//' |
        grep '\.java$' | while read -r p; do [ -f "$WURZEL/$p" ] && echo "$WURZEL/$p"; done
    fi
  } | grep '/src/main/java/' | sort -u > "$DATEIEN" || true
else
  for f in "$@"; do
    [ -f "$f" ] || { echo "FEHLER: $f nicht gefunden" >&2; exit 2; }
    echo "$(cd "$(dirname "$f")" && pwd)/$(basename "$f")"
  done > "$DATEIEN"
fi
# Eigene Module immer dazu
find "$PROJEKT/module/bdt-test/src/main/java" "$PROJEKT/module/bdt-mcp/src/main/java" -name '*.java' >> "$DATEIEN"
sort -u "$DATEIEN" > "$DATEIEN.neu"; mv "$DATEIEN.neu" "$DATEIEN"
echo "Übersetze $(wc -l < "$DATEIEN" | tr -d ' ') Dateien (davon geändert: $(grep -vc '/module/bdt-\(test\|mcp\)/' "$DATEIEN" || true)) …"

CP="$FREMD"
for j in "$JARS"/*.jar; do CP="$CP:$j"; done
rm -rf "$AUS"; mkdir -p "$AUS"
$NIEDRIG $JDK/javac "${JAVAC_OPT[@]}" -cp "$CP" -d "$AUS" @"$DATEIEN"

# Zuordnung Klasse → Jar
INDEX="$(mktemp)"; ZUORD="$(mktemp)"; trap 'rm -f "$DATEIEN" "$INDEX" "$ZUORD"' EXIT
for j in "$JARS"/*.jar; do
  unzip -Z1 "$j" | grep '\.class$' | sed 's/\$.*//; s/\.class$//' | sort -u | sed "s|\$|	$(basename "$j")|"
done > "$INDEX"
# Quelldatei-Verzeichnis (Paketpfad) → Modul, für neue Klassen
QUELLEN="$(mktemp)"
sed -n 's|.*/module/\([^/]*\)/src/main/java/\(.*\)/[^/]*\.java$|\2	\1|p' "$DATEIEN" | sort -u > "$QUELLEN"
(cd "$AUS" && find . -name '*.class' | sed 's|^\./||') | awk -F'\t' -v idx="$INDEX" -v quellen="$QUELLEN" '
  BEGIN { while ((getline l < idx) > 0) { split(l, a, "\t"); if (!(a[1] in jar)) jar[a[1]] = a[2] }
          while ((getline l < quellen) > 0) { split(l, a, "\t"); if (!(a[1] in mod)) mod[a[1]] = a[2] } }
  { k = $0; o = k; sub(/\$.*/, "", o); sub(/\.class$/, "", o)
    d = o; sub(/\/[^\/]*$/, "", d)
    if (d == "bdtmcp") j = "bdt-mcp.jar"
    else if (d == "bdttest") j = "bdt-test.jar"
    else if (d == "kotlinbruecke") j = "kotlin-bruecke.jar"
    else if (o in jar) j = jar[o]
    else if (d in mod) j = mod[d] ".jar"
    else j = ""
    print (j == "" ? "?" : j) "\t" k }' | sort > "$ZUORD"
rm -f "$INDEX" "$QUELLEN"
if grep -q '^?' "$ZUORD"; then
  echo "FEHLER: Klassen ohne Ziel-Jar:" >&2; grep '^?' "$ZUORD" | cut -f2 >&2; exit 1
fi

# Jars ersetzen: Kopie bearbeiten, dann mv
for jar in $(cut -f1 "$ZUORD" | sort -u); do
  ziel="$JARS/$jar"; neu="$JARS/.$jar.neu"; liste="$AUS/.$jar.liste"
  grep "^$jar	" "$ZUORD" | cut -f2 > "$liste"
  if [ -f "$ziel" ]; then
    cp "$ziel" "$neu"
    ( cd "$AUS" && $JDK/jar uf "$neu" @"$liste" )
  else
    ( cd "$AUS" && $JDK/jar cf "$neu" @"$liste" )
  fi
  mv -f "$neu" "$ziel"
done
echo "Fertig:"
cut -f1 "$ZUORD" | uniq -c | awk '{printf "  %5d Klassen -> %s\n", $1, $2}'
