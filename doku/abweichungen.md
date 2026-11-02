# Abweichungen vom Original

Alle Stellen, an denen unser Bau (`bau/jars`) vom Original-Bytecode (Bosch-Jars) abweicht, und warum.
Ziel war immer: Verhalten gleich. Hier steht, wo das nur „fast“ gilt.

Bewertung des Laufzeit-Effekts:
- **keiner** – nur Namen/Typen im Quelltext, der erzeugte Bytecode verhält sich gleich.
- **nur Reflection** – wirkt nur, wenn Code Namen per Reflection sucht (Moshi, Guice, Serialisierung).
- **mögliches Risiko** – nicht ausgeschlossen, nicht getestet.

Stand: 2026-11-01. Alle Module übersetzen, Start bis zur Login-Ansicht getestet, **kein** Test mit echtem Rad.

## 1. Umbenennungen durch `BytecodeVorbereiten`
Das Werkzeug (`werkzeuge/BytecodeVorbereiten.java`) macht aus den Bosch-Jars Kopien mit Java-tauglichen Namen.
Es wird einheitlich in allen Jars umbenannt, damit Aufrufe zwischen Modulen passen. Die Liste steht in
`doku/umbenennungen.txt`. Die Original-Jars bleiben unverändert.

| Was | Vorher | Nachher | Effekt |
|---|---|---|---|
| Bindestrich in Namen (Kotlin-Inline-Klassen, synthetische Lambdas) | `getReadableDp-DZ5xr6s`, `foo$lambda-8` | `getReadableDp$DZ5xr6s`, `foo$lambda$8` | nur Reflection (nur wenn jemand diese Namen per Reflection sucht; wir kennen keinen Fall) |
| Java-Schlüsselwörter als Namen | z. B. Feld/Parameter `new` | `new_` (Muster `name_`) | nur Reflection, siehe Punkt 7 für `new_` |
| Anonyme Klassen (Kotlin-Lambdas, Coroutine-Zustandsmaschinen, Flow-Collector) | `Foo$1` oder `Foo$bar$1` als anonyme Klasse | benannte statische verschachtelte Klasse; rein numerische Namen `Foo$1` werden `Foo$$1` | nur Reflection / Klassenname in Logs oder Stacktraces; Funktion gleich |

Warum: Java-Quelltext kann diese Namen nicht schreiben, und anonyme Kotlin-Klassen erzeugen sich selbst
(`create()`, `INSTANCE`), was als anonyme Java-Klasse nicht geht.

## 2. KotlinBruecke
Modul `kotlin-bruecke`, Klasse `kotlinbruecke.KotlinBruecke` (generiert, nicht von Hand ändern).
Java kann einige Kotlin-Bibliotheksmethoden nicht direkt aufrufen, z. B. `StringsKt.startsWith$default`
(Standardargumente) oder `UByte.constructor-impl` (Inline-Klassen). Die Brücke ruft die Originalmethode
per `MethodHandle` auf.
- Effekt: **keiner** im Ergebnis; ein Aufruf geht über einen Umweg (etwas langsamer, `MethodHandle`-Lookup).
- Die Brücke ist **nicht** Teil des Originals. Sie wird als eigenes Jar `kotlin-bruecke.jar` gebaut.
- Fallstrick (behoben): Boolean→boolean-Überladungen der Brücke riefen sich selbst auf (Endlosschleife).
  Jetzt wird explizit `.booleanValue()`/`.intValue()` verwendet (siehe `doku/laufzeit/befunde.md`).

## 3. `sneakyThrow` bei geprüften Ausnahmen
Kotlin kennt keine geprüften Ausnahmen. Der Bytecode wirft sie trotzdem an Stellen, an denen Java sie sonst
deklarieren müsste. Wo der Decompiler das nicht darstellen konnte, steht eine Hilfsmethode
`private static <E extends Throwable> E sneakyThrow(Throwable e) throws E`, die die Ausnahme ohne
Deklaration weiterwirft (rund 100 Dateien; Beispiele: `IbdLicensePermissionSource`, `EmbeddedBrowserWebkit`,
`Bes2Bui330FlashAdapter` mit `sneakyThrow$`).
- Öffentliche Signaturen bleiben unverändert (keine neuen `throws`).
- Effekt: **keiner** – dieselbe Ausnahme wird geworfen wie im Original.

## 4. `@ImplementedBy` per `AnnotationNachtragen`
`UsbControlService` trägt bei Bosch `@ImplementedBy(UsbControlServiceImpl.class)`. Die Klasse
`UsbControlServiceImpl` liegt im **Default-Paket** (ohne `package`). Java-Quelltext darf Klassen aus dem
Default-Paket nicht importieren, die Annotation lässt sich also nicht schreiben.
- Lösung: `werkzeuge/AnnotationNachtragen.java` (nutzt byte-buddy) setzt die Annotation im Gesamtbau
  (`bauen.sh`, ohne `--einzeln`) in `UsbControlService.class` ein.
- Ohne das: Guice meldet „No implementation for UsbControlService“ beim Start.
- Effekt: **keiner** nach dem Nachtragen. Der Einzelbau (`--einzeln`) hat die Annotation **nicht**; nur der
  Gesamtbau ist lauffähig.

## 5. `CurrentBdpVersion`-Fallback „8.9.5“
Datei: `module/domain-framework-8.9.5/…/base/domain/service/version/CurrentBdpVersion.java`.
Original liest `Implementation-Version` aus dem Jar-Manifest. Unsere Jars haben **kein** Manifest-Attribut
(Gesamtbau packt mit `jar cf` und übernimmt das Manifest nicht). Ohne Fallback gab es NullPointerExceptions.
- Jetzt: Manifest-Wert, sonst Konstante `"8.9.5"`.
- Effekt: **keiner**, solange die Version 8.9.5 bleibt. Wer eine andere Version baut, muss die Konstante ändern
  (sauberer wäre: Manifest im Bau setzen, noch nicht gemacht).

## 6. Kotlin-`object`-Klassen: Konstruktor (geprüft, keine Abweichung)
Kotlin-`object` hat einen privaten Konstruktor und ein statisches `INSTANCE`. Geprüft am 2026-11-01: alle 118
Top-Level-Klassen mit `public static final X INSTANCE = new X();` haben im Quelltext einen expliziten
`private X()`-Konstruktor. Ein versehentlich öffentlicher Standardkonstruktor kommt dort nicht vor.
- Effekt: **keine**. (Verschachtelte `object`-Klassen wurden nicht einzeln gezählt.)

## 7. Felder `new` → `new_` (mögliche Moshi-Wirkung)
Beispiel: `ServiceBookSoftwareUpdateDetails` (`bdp-obc-digital-service-book-client`). Feld `new_`, die JSON-Zuordnung
steht über `@Json(name = "new")` am Konstruktorparameter und bleibt erhalten.
- Moshi-Codegen-Adapter und `@Json`-Namen sind **nicht** betroffen. Wenn irgendwo der reflektive
  `KotlinJsonAdapterFactory` benutzt wird, sucht er Felder anhand der Kotlin-Metadaten (`new`) per Namen;
  das Feld heißt aber `new_`. Dann gäbe es einen Fehler.
- Effekt: **mögliches Risiko** (nur bei reflektivem Moshi). Nicht getestet, kein Server-Zugriff möglich.

## 8. Generische Signatur `Set<? extends IbdAssistMode>`
Im Original-Bytecode steht z. B. in `ReportService$AssistModes` das Feld als `Set<IbdAssistMode>`; im
`Function4`-Typ (`ReportService.java:518`) und in `SystemDetailsService…flatMapLatest` steht
`Set<? extends IbdAssistMode>`. Der Decompiler hat an einzelnen Stellen Typargumente anders geschrieben, damit
Java sie akzeptiert (Kotlin-Varianz `out` passt nicht 1:1 zu Java).
- Erlaubt laut `doku/reparatur-regeln.md`: Typargumente anpassen oder roh machen, Erasure bleibt gleich.
- Effekt: **keiner** (Typen werden zur Laufzeit gelöscht). Nur die Generics-Signatur im Class-File kann abweichen
  (relevant nur für Reflection auf Generics, z. B. Moshi `Types`).

## 9. `$WhenMappings` / `$SwitchMap`
Kotlin erzeugt für `when` über Enums eine Klasse `Foo$WhenMappings`. javac erzeugt für `switch` über Enums
stattdessen `Foo$1` mit Feld `$SwitchMap$…`. Die Namen im Original und im Neubau sind daher verschieden.
- `bauen.sh` ordnet im Gesamtbau Klassen nach ihrer **äußeren Klasse** dem Modul zu und ignoriert fehlende
  `$SwitchMap`-Klassen bei der Vollständigkeitsprüfung.
- Effekt: **keiner** (rein interne Hilfsklassen). Reihenfolge der Enum-Konstanten ist fest (Ordinal) wie im Original.

## 10. Protobuf neu generiert (protoc 3.21.12)
Die dekompilierten Protobuf-Klassen sind nicht kompilierbar. `werkzeuge/protobuf.sh` erzeugt sie aus den
mitgelieferten `.proto`-Dateien neu (`protobuf@21`, protoc 3.21.12; Laufzeit im Tool: protobuf-java 3.21.9).
- Original wurde mit einer anderen protoc-Version erzeugt. Einzelne Klassen können sich im Code unterscheiden,
  das Drahtformat (Wire-Format) ist gleich.
- Teilweise entstehen Klassen, die im Original-Jar fehlten (`protobuf.sh` meldet „neu (nicht im Jar)“).
- Effekt: **keiner** am Format; **mögliches Risiko** nur bei Reflection auf generierte Klassen. Nicht mit Rad getestet.

## 11. Rekonstruktion nicht dekompilierbarer Methoden
Vineflower konnte einige Methoden nicht dekompilieren („$VF: Couldn't be decompiled“). Sie wurden aus dem Bytecode
von Hand (mit MiniMax) rekonstruiert und gegen `javap` geprüft; unsichere Stellen tragen den Kommentar
`// REKONSTRUIERT aus Bytecode: …`.
- Effekt: **mögliches Risiko** (nicht automatisch beweisbar gleich). Suchen mit
  `grep -rn "REKONSTRUIERT" module`.

## 12. Coroutinen-Casts
Der Decompiler setzte vor dem Vergleich mit `COROUTINE_SUSPENDED` einen `checkcast`. Das führte zu
`ClassCastException` bei suspendierenden Aufrufen. Der Cast steht jetzt – wie im Original – erst nach dem
Vergleich (~80 Stellen). Ähnliche Fälle: `UsbGateway.doInit$3/$4`, Brücken-Rekursion.
Siehe `doku/laufzeit/befunde.md`.
- Effekt: **keiner** nach Reparatur; latente Stellen sind durchsucht, aber nur der Anlauf bis zur Login-Ansicht
  ist getestet (kein Gerät).

## 13. Ressourcen und Manifest
- Die Jars enthalten die Ressourcen aus `module/<m>/src/main/resources`, aber **nicht** `META-INF/MANIFEST.MF`
  des Originals (siehe Punkt 5). Signaturen/`Class-Path`-Einträge des Originals fehlen.
- Reine Ressourcen-Module (`*-resources`) werden direkt aus `src/main/resources` gepackt.
- Effekt: **nur Reflection / Paketinfos** (`Package.getImplementationVersion()` liefert `null`, abgefangen in Punkt 5).

## 14. KI-Schnittstelle (MCP) – eigene Ergänzung
`MainLauncher.main` (bdp-ui) ruft vor dem Start per Reflection `bdtmcp.McpStart.startWennAktiv()` auf (Modul
`bdt-mcp`, kein Bosch-Original). Ohne die Umgebungsvariable `BDT_MCP` passiert nichts; fehlt das Modul im
Klassenpfad, wird der Aufruf übersprungen. Effekt: **keiner** ohne `BDT_MCP`. Mit `BDT_MCP` lauscht ein HTTP-Server
auf 127.0.0.1, über den KI-Agenten die Oberfläche bedienen können. Details: `doku/mcp.md`.

## 15. Menüleiste bei 1280 px (Unterleiste über zwei Spalten)
In `ApplicationMenuView.fxml` (bdp-ui) reicht `subNavigationMenu` jetzt über die mittlere und die rechte Spalte
(`GridPane.columnSpan="2"`); die rechte Spalte ist in dieser Zeile leer. Im Original lag die Unterleiste nur in der
mittleren Spalte: Bei fünf Unterpunkten („Service and reports“) braucht sie 902 px, zusammen mit Logo (260) und
Symbolen rechts (216) also 1378 px. Ein Fenster mit 1280 px (Startgröße) schnitt dann rechts ab und zeigte einen
waagerechten Rollbalken. Jetzt braucht die Leiste nur noch ≈1162 px.
- Effekt: **nur Darstellung**; Aufnahmen vorher/nachher in `mac-port/screenshots/menue-ueberlauf/`.

## 15. Test-Modus-Schalter „erweitert“ – eigene Ergänzung
Modul `bdt-test` (`bdttest.TestModus`, kein Bosch-Original). Nur aktiv mit `BDT_AUTH_STUB` (Keycloak-Attrappe).
- Oben im Fenster erscheint ein gelber Streifen „TESTMODUS“ mit Schalter (`ApplicationMenuView`, ids
  `testModusStreifen`, `testModusSchalter`). Startwert mit `BDT_TEST_ERWEITERT=1`.
- **Aus:** Start-Kacheln, Reiter und Ansichten sind gesperrt wie im Original (z. B. „No eBike connected“).
- **An:** `GenerationServiceImpl.getGeneration()` meldet BES3, solange kein echtes Rad verbunden ist; die echte
  Erkennung läuft weiter. Alle Start-Kacheln werden freigeschaltet (`AbstractStartTileStateManagerBase.updateTileState`).
  Es werden keine Rad-Daten erfunden: Ansichten zeigen leere Werte, Befehle an das Rad laufen ins Leere.
Effekt ohne `BDT_AUTH_STUB`: **keiner**.
