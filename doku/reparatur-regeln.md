# Regeln für die Handreparatur des Decompilats

Gilt für jede Änderung an `module/<modul>/src/main/java`. Ziel: Der Java-Quelltext übersetzt fehlerfrei
und verhält sich **genau wie der Original-Bytecode**.

## Was man wissen muss
- Die Quellen stammen aus `werkzeuge/einrichten.sh`: Bosch-Jars → `BytecodeVorbereiten` → Vineflower (Java, Kotlin-Plugin aus)
  → Protobuf neu generiert → `nacharbeiten.py`. Der größte Teil war ursprünglich **Kotlin**; deshalb sieht man
  `Intrinsics.checkNotNull…`, `Companion`, `$i$a$…`-Hilfsvariablen, Coroutine-Zustandsmaschinen (`label`, `L$0`).
- Vorbereitete Bytecode-Jars (Quelle der Wahrheit): `bau/vorbereitet/<modul>.jar`. Bytecode ansehen:
  `/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home/bin/javap -c -p -l -s -cp bau/vorbereitet/<modul>.jar 'paket.Klasse$Inner'`
- Lesehilfe: das alte Kotlin-artige Decompilat unter `../java/<modul>/` (gleicher Paketpfad, `.kt`/`.java`) zeigt
  oft die Absicht (Kotlin-Syntax, Default-Argumente, `when`, `?.`). Nicht kompilierbar, aber gut lesbar.
- In `bdp-ui`, `eds-bdp-ui`, `eds-bdp-ui-bct`, `eds-bdp-ui-browser` liegen unter `src/main/resources/**/*.kt`
  **originale Kotlin-Quellen** von Bosch (mitgeliefert im Jar) – beste Referenz für Namen und Absicht.
- Umbenennungen durch das Werkzeug: `doku/umbenennungen.txt` (`-` → `$`, Schlüsselwörter → `name_`,
  anonyme Kotlin-Klassen → benannte statische Klassen, z. B. `Foo$1` → `Foo.$1`).
- `kotlinbruecke.KotlinBruecke` (Modul `kotlin-bruecke`, generiert – **nicht ändern**) ruft Bibliotheksmethoden auf, die
  Java nicht direkt erreicht (z. B. `StringsKt.startsWith$default`, `UByte.constructor-impl`).

## Übersetzen
- Ein Modul: `./werkzeuge/bauen.sh --einzeln <modul>` (im Ordner `quelltext/projekt`), Fehler in `bau/einzeln/<modul>.err`.
  Das Modul wird gegen die **Original-API** der anderen Module übersetzt (vorbereitete Jars).
- javac meldet Fehler in Stufen: erst Syntax, dann Typen, dann Flussanalyse (z. B. „missing return“). Nach dem Beheben
  einer Stufe können neue Fehler auftauchen – bis 0 weitermachen.
- Fertig ist ein Modul erst bei **0 Fehlern**.

## Harte Regeln
1. Nur Dateien der eigenen Module ändern. Nicht ändern: andere Module, `werkzeuge/`, `bau/`, `kotlin-bruecke`, `../java`, `../../entpackt`.
2. **Keine Signaturen ändern**, die außerhalb der Klasse sichtbar sind (public/protected/paketweit): Namen,
   Parametertypen, Rückgabetypen, Klassen-/Interface-Hierarchie, Feldnamen. Andere Module sind gegen genau diese API
   übersetzt. Generische Typargumente dürfen angepasst oder roh gemacht werden, wenn nötig (Erasure bleibt gleich).
   Private Hilfsmethoden/-variablen frei ändern. Neue private Hilfen sind erlaubt.
3. **Verhalten exakt erhalten**: gleiche Aufrufe, gleiche Reihenfolge von Seiteneffekten, gleiche Ausnahmen, gleiche
   Log-Texte, gleiche Konstanten. Im Zweifel den Bytecode lesen. Keine „Verbesserungen“ der Logik, keine Fehlerbehebungen
   an Bosch-Logik (auch wenn etwas falsch aussieht – dann im Bericht erwähnen).
4. Kein `git commit/checkout/stash/reset` – mehrere Agenten arbeiten im selben Ordner. Der Koordinator committet.
5. Methoden mit `// $VF: Couldn't be decompiled` (Body nur aus Kommentaren/Bytecode) **vollständig aus dem Bytecode
   rekonstruieren** – nicht mit `throw`/`return null` zustopfen. Tipp: Vineflower erneut mit anderen Optionen für nur
   diese Klasse laufen lassen, z. B.
   `vineflower --kt-enable=false --old-try-dedup=true --only=paket/Klasse -e=<alle jars aus bau/vorbereitet und ../../entpackt/app/lib> bau/vorbereitet/<modul>.jar /tmp/ziel`.
   Wenn eine Rekonstruktion unsicher ist: Kommentar `// REKONSTRUIERT aus Bytecode: …` an die Methode.

## Häufige Muster und saubere Lösungen
- **Methodenreferenz auf Lambda mit eingefangenen Werten** (`Foo::bar$lambda$1` → „invalid method reference“):
  Kotlin übergibt eingefangene Werte als erste Parameter. Im Bytecode (`invokedynamic`) nachsehen, welche Werte
  eingefangen werden, und als Lambda schreiben: `x -> bar$lambda$1(this, captured, x)`.
- **Generik-Fehler mit `CAP#1`, `Continuation<…>`**: Kotlin-Varianz passt nicht zu Java. Lösung: Cast über `Object`
  (`(Foo<Bar>)(Object)x`) oder rohe Typen an der Stelle. Verhaltensneutral, weil Erasure gleich bleibt.
- **Coroutine-Zustandsmaschinen** (`invokeSuspend`, `label`, `L$0`, `$continuation`): Struktur so lassen (keine
  Umschreibung in andere Form), nur kompilierbar machen.
- **`$i$f$…`/`$i$a$…` doppelt definiert**: Kotlin-Inline-Marker, nie benutzt → umbenennen oder entfernen.
- **Uninitialisierte Variable / verlorene Zuweisung** (z. B. `Object var174;` dann benutzt): Ausdruck aus dem Bytecode
  wiederherstellen.
- **`switch` mit Pattern (Preview)**: in `if/else`-Kette mit `instanceof` umschreiben.
- **Kotlin-Standardargumente `foo$default(…, mask, null)`** in Bosch-Klassen: Methode ist jetzt sichtbar, Aufruf so lassen.

## Bericht am Ende
Kurz: je Modul Fehlerzahl vorher/nachher, welche Methoden rekonstruiert wurden (Datei:Zeile), alles Unsichere,
auffällige Bosch-Logik (insbesondere USB/MCSP/Verbindungsaufbau), und Muster, die sich automatisieren ließen.
