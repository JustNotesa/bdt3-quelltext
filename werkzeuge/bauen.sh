#!/bin/bash
# Übersetzt die Quellen in module/.
#
#   bauen.sh                 Alles in einem javac-Lauf (nur Fremdbibliotheken auf dem Klassenpfad),
#                            danach je Modul ein Jar in bau/jars/ – Ersatz für die Bosch-Jars.
#   bauen.sh --einzeln [m…]  Jedes Modul für sich gegen die vorbereiteten Bosch-Jars (bau/vorbereitet).
#                            Fehler bleiben so im jeweiligen Modul; Berichte in bau/einzeln/<modul>.err
set -e
HIER="$(cd "$(dirname "$0")" && pwd)"
PROJEKT="$(cd "$HIER/.." && pwd)"
LIB="$(cd "$PROJEKT/../../entpackt/app/lib" && pwd)"
# JDK suchen: Java 17 bevorzugt, sonst ein neueres (übersetzt wird ohnehin mit --release 17 --enable-preview)
JDK=""
for k in /opt/homebrew/opt/openjdk@17/bin "$(/usr/libexec/java_home -v 17 2>/dev/null)/bin" \
         "$(/usr/libexec/java_home -v 21 2>/dev/null)/bin" /opt/homebrew/opt/openjdk/bin; do
  [ -x "$k/javac" ] && { JDK="$k"; break; }
done
[ -n "$JDK" ] || { echo "FEHLER: kein javac gefunden (Java 17 oder neuer nötig)" >&2; exit 2; }
NIEDRIG="$HOME/.claude/tools/niedrig.sh"; [ -x "$NIEDRIG" ] || NIEDRIG=""
JAVAC_OPT=(-J-Duser.language=en -J-Duser.country=US -nowarn -encoding UTF-8 -proc:none -parameters -g -Xmaxerrs 100000 --release 17 --enable-preview)

# Fremdbibliotheken (ohne Bosch-Jars, ohne leere JavaFX-Platzhalter)
FREMD=""
for j in "$LIB"/*.jar; do
  b=$(basename "$j" .jar)
  case "$b" in javafx-*-17.0.2) continue;; esac
  grep -qx "$b" "$HIER/module.txt" && continue
  FREMD="$FREMD:$j"
done
FREMD=${FREMD#:}

bruecke() {
  quelle="$PROJEKT/module/kotlin-bruecke/src/main/java/kotlinbruecke/KotlinBruecke.java"
  [ "$PROJEKT/bau/bruecke/kotlinbruecke/KotlinBruecke.class" -nt "$quelle" ] && [ -f "$PROJEKT/bau/bruecke/bdttest/TestModus.class" ] && return 0  # aktuell
  mkdir -p "$PROJEKT/bau/bruecke"
  $JDK/javac "${JAVAC_OPT[@]}" -cp "$FREMD" -d "$PROJEKT/bau/bruecke" \
    $(find "$PROJEKT/module/kotlin-bruecke/src/main/java" "$PROJEKT/module/bdt-test/src/main/java" -name '*.java')
}

if [ "$1" = "--einzeln" ]; then
  shift
  MODULE=${*:-$(cat "$HIER/module.txt")}
  bruecke
  mkdir -p "$PROJEKT/bau/einzeln"
  for m in $MODULE; do
    (
      CP="$FREMD:$PROJEKT/bau/bruecke"
      for j in "$PROJEKT"/bau/vorbereitet/*.jar; do [ "$(basename "$j" .jar)" = "$m" ] || CP="$CP:$j"; done
      out="$PROJEKT/bau/einzeln/$m"; rm -rf "$out"; mkdir -p "$out"
      find "$PROJEKT/module/$m/src/main/java" -name '*.java' > "$out.dateien" 2>/dev/null || true
      [ -s "$out.dateien" ] || { : > "$out.err"; exit 0; }
      if ! $NIEDRIG $JDK/javac "${JAVAC_OPT[@]}" -cp "$CP" -d "$out" @"$out.dateien" > "$out.err" 2>&1; then
        # javac gescheitert, aber ohne "error:"-Zeile (z.B. nicht startbar) -> als Fehler zählen
        grep -q ': error:' "$out.err" || echo "$m: error: javac lief nicht durch: $(head -c 300 "$out.err")" >> "$out.err"
      fi
    ) &
    while [ "$(jobs -r | wc -l)" -ge 6 ]; do sleep 0.3; done
  done
  wait
  summe=0
  for m in $MODULE; do
    n=$(grep -c ': error:' "$PROJEKT/bau/einzeln/$m.err" || true)
    if [ "$n" -eq 0 ] && [ -s "$PROJEKT/bau/einzeln/$m.dateien" ]; then
      # Fehlende Klassen gegenüber dem Original; reine javac-Hilfsklassen ($SwitchMap$) zählen nicht
      fehlend=$(comm -23 <(unzip -Z1 "$PROJEKT/bau/vorbereitet/$m.jar" | grep '\.class$' | sort) \
                         <(cd "$PROJEKT/bau/einzeln/$m" && find . -name '*.class' | sed 's|^\./||' | sort) |
        while read -r k; do unzip -p "$PROJEKT/bau/vorbereitet/$m.jar" "$k" | grep -q 'SwitchMap' || echo "$k"; done)
      [ -z "$fehlend" ] || { echo "$m: error: Klassen fehlen: $(echo $fehlend | head -c 400)" >> "$PROJEKT/bau/einzeln/$m.err"; n=1; }
    fi
    summe=$((summe + n)); printf '%6d  %s\n' "$n" "$m"
  done | sort -n
  echo "Fehler gesamt: $(cat "$PROJEKT"/bau/einzeln/*.err | grep -c ': error:' || true)"
  exit 0
fi

# Gesamtbau
rm -rf "$PROJEKT/bau/klassen" "$PROJEKT/bau/jars"; mkdir -p "$PROJEKT/bau/klassen" "$PROJEKT/bau/jars"
find "$PROJEKT/module" -path '*/src/main/java/*' -name '*.java' > "$PROJEKT/bau/alle-dateien.txt"
echo "Übersetze $(wc -l < "$PROJEKT/bau/alle-dateien.txt") Dateien …"
if ! $NIEDRIG $JDK/javac -J-Xmx6g "${JAVAC_OPT[@]}" -cp "$FREMD" -d "$PROJEKT/bau/klassen" \
     @"$PROJEKT/bau/alle-dateien.txt" > "$PROJEKT/bau/gesamt.err" 2>&1; then
  echo "Fehler: $(grep -c ': error:' "$PROJEKT/bau/gesamt.err") (siehe bau/gesamt.err)"; exit 1
fi

# Was Java-Quelltext nicht ausdrücken kann, im Bytecode nachtragen (Klasse im Default-Paket als Annotationswert)
$JDK/java -cp "$LIB/byte-buddy-1.12.18.jar" "$HIER/AnnotationNachtragen.java" \
  "$PROJEKT/bau/klassen/com/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService.class" \
  'Lcom/google/inject/ImplementedBy;' 'LUsbControlServiceImpl;'

# Je Modul ein Jar: Klassen laut Klassenliste des vorbereiteten Jars, dazu die Ressourcen
for m in $(cat "$HIER/module.txt") kotlin-bruecke bdt-mcp bdt-test; do
  liste="$PROJEKT/bau/jars/$m.klassen"
  if [ "$m" = kotlin-bruecke ]; then
    (cd "$PROJEKT/bau/klassen" && find kotlinbruecke -name '*.class') > "$liste"
  elif [ "$m" = bdt-mcp ]; then   # eigenes Modul (KI-Schnittstelle), kein Bosch-Original
    (cd "$PROJEKT/bau/klassen" && find bdtmcp -name '*.class') > "$liste"
  elif [ "$m" = bdt-test ]; then  # eigenes Modul (Test-Modus-Schalter), kein Bosch-Original
    (cd "$PROJEKT/bau/klassen" && find bdttest -name '*.class') > "$liste"
  else
    # Alle übersetzten Klassen, deren äußere Klasse im Original-Jar liegt (javac benennt Hilfsklassen
    # wie $WhenMappings/$SwitchMap anders als kotlinc)
    unzip -Z1 "$PROJEKT/bau/vorbereitet/$m.jar" | grep '\.class$' | sed 's/\$.*//; s/\.class$//' | sort -u > "$liste.aussen"
    (cd "$PROJEKT/bau/klassen" && find . -name '*.class' | sed 's|^\./||') |
      awk -v a="$liste.aussen" 'BEGIN{while((getline l<a)>0)k[l]=1} {o=$0; sub(/\$.*/,"",o); sub(/\.class$/,"",o); if(o in k)print}' > "$liste"
    rm "$liste.aussen"
  fi
  res="$PROJEKT/module/$m/src/main/resources"
  if [ -s "$liste" ]; then
    ( cd "$PROJEKT/bau/klassen" && $JDK/jar cf "$PROJEKT/bau/jars/$m.jar" @"$liste" )
  else  # reines Ressourcen-Modul
    ( cd "$res" && $JDK/jar cf "$PROJEKT/bau/jars/$m.jar" -C "$res" . ) ; rm "$liste"; continue
  fi
  [ -d "$res" ] && ( cd "$res" && $JDK/jar uf "$PROJEKT/bau/jars/$m.jar" $(find . -type f ! -path './META-INF/MANIFEST.MF' | sed 's|^\./||') )
  rm "$liste"
done
echo "Fertig: $(ls "$PROJEKT"/bau/jars/*.jar | wc -l) Jars in bau/jars/"
