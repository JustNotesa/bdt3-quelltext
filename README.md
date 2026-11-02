# Bosch DiagnosticTool 3 – dekompiliert und neu übersetzbar

Das ist der Quelltext des **Bosch DiagnosticTool 3, Version 8.9.5** (eBike-Diagnose), aus den Original-Jars
zurückgewonnen. Er lässt sich wieder komplett übersetzen und startet auf dem Mac bis zur Login-Ansicht.
Der größte Teil des Originals ist **Kotlin**. Der Quelltext hier ist aber **Java** (Decompilat, von Hand
repariert). Deshalb sieht man viele Kotlin-Spuren (`Intrinsics`, `Companion`, Coroutinen mit `label`).

## Ordner
| Ordner | Inhalt |
|---|---|
| `module/` | Quelltext: ein Ordner je Bosch-Jar (59 Module) plus `kotlin-bruecke` und `bdt-mcp` (eigene KI-Schnittstelle). Java in `src/main/java`, Ressourcen in `src/main/resources`. |
| `werkzeuge/` | Skripte: Decompilieren, Bauen, Protobuf, Nacharbeit. `module.txt` = Liste der 59 Module. |
| `doku/` | Dokumentation (siehe unten). |
| `bau/` | **Erzeugt**, nicht in Git: vorbereitete Jars (`bau/vorbereitet`), Einzelbau-Berichte (`bau/einzeln`), fertige Jars (`bau/jars`). |
| `.dev/` | Hilfsskripte für die Arbeit mit MiniMax (nicht in Git). |

## Dokumentation (`doku/`)
- `architektur.md` – Aufbau: Modulgruppen, Abhängigkeitsstufen, Programmstart, Weg einer Rad-Verbindung, Tabelle aller 59 Module.
- `abweichungen.md` – Alles, was unser Bau anders macht als das Original, und welche Wirkung das hat.
- `reparatur-regeln.md` – Regeln für die Handreparatur des Decompilats.
- `modul-abhaengigkeiten.md` – Abhängigkeiten der Module in Stufen.
- `usb-analyse.md` – Verdachtsstellen beim USB-Verbindungsaufbau (Fehler beim Einschalten des Rads).
- `mcp.md` – KI-Schnittstelle (MCP): KI-Agenten sehen und bedienen das Tool (eigene Ergänzung).
- `usb-konzept.md` – Entwurf einer robusten USB-Verbindung (Zustandsmaschine, Zeiten, BRC-Simulator, was der Mac-Adapter abfedern kann).
- `laufzeit/befunde.md` – Fehler beim ersten Start und wie sie behoben wurden.
- `umbenennungen.txt` – Liste der umbenannten Bezeichner (Original → Java-Name).

## Voraussetzungen (Homebrew, Apple Silicon)
- `openjdk@17` (übersetzt wird mit `--release 17 --enable-preview`)
- `protobuf@21` (nur für `einrichten.sh`; protoc 3.21.x)
- `vineflower` (Decompiler, nur für `einrichten.sh`)
- Der entpackte Installer in `../../entpackt/app/lib` (Fremdbibliotheken, JavaFX-Platzhalter und
  `byte-buddy-1.12.18.jar`; byte-buddy wird für `BytecodeVorbereiten` und `AnnotationNachtragen` gebraucht)
- Zum Starten zusätzlich `../../mac-port/` (JavaFX für Mac, `mac-adapter.jar`).

## Alles neu aus dem Installer erzeugen
```
werkzeuge/einrichten.sh
```
**Achtung: Das überschreibt `module/` und `doku/umbenennungen.txt` komplett.** Alle Handreparaturen in
`module/` gehen dabei verloren (sie stecken nur in der Git-Historie). Nur nötig, wenn das Decompilat von
Grund auf neu aufgesetzt werden soll. Schritte: Bytecode vorbereiten → Vineflower → in Module aufteilen →
Protobuf neu erzeugen (`protobuf.sh`) → wiederkehrende Fehlermuster beheben (`nacharbeiten.py`).

## Übersetzen
Immer im Ordner `quelltext/projekt`.
```
werkzeuge/bauen.sh --einzeln [modul …]   # jedes Modul für sich gegen die vorbereiteten Bosch-Jars
werkzeuge/bauen.sh                       # alles in einem javac-Lauf, danach je Modul ein Jar in bau/jars
```
- `--einzeln`: schnell, Fehler bleiben im Modul. Bericht je Modul in `bau/einzeln/<modul>.err`, am Ende die Zahl
  der Fehler. Der Stand heute: **0 Fehler in allen 59 Modulen**. Ergibt **keine** lauffähigen Jars.
- Gesamtbau: erzeugt `bau/jars/*.jar` (Ersatz für die Bosch-Jars). Setzt außerdem per `AnnotationNachtragen`
  die `@ImplementedBy`-Annotation ein (ohne sie startet das Tool nicht, siehe `doku/abweichungen.md`).
- Den Bau schwer-rechnend mit `~/.claude/tools/niedrig.sh werkzeuge/bauen.sh` starten.

## Starten (mit unseren Jars auf dem Mac)
```
BDT_JARS="$PWD/bau/jars" ../../mac-port/start.sh
```
Optionen (Umgebungsvariablen):
- `BDT_JARS=<ordner>` – nimmt die selbst gebauten Jars statt der Bosch-Jars (Fremdbibliotheken bleiben aus `entpackt`).
- `BDT_UNSICHTBAR=1` – ohne Fenster und Dock-Symbol (für Tests).
- `BDT_SNAPSHOTS=<ordner>` – speichert jede Ansicht als PNG (`macport.MacLauncher`).
- `BDT_MCP=1` – KI-Schnittstelle (MCP) auf `http://127.0.0.1:8765/mcp`, siehe `doku/mcp.md`.
- Zum Test: `BDT_JARS=… BDT_UNSICHTBAR=1 BDT_SNAPSHOTS=<ordner> ../../mac-port/start.sh` (ca. 70 s).

## Stand und Grenzen
- Alle 59 Module übersetzen; der Start erreicht die Login-Ansicht. Vergleich mit dem Original: gleiche
  Meldungen, bekannt ist nur die H2-Meldung `CONFIGURATIONDATA$CONFIGURATIONDELETION` (auch im Original).
- **Nicht getestet:** Login (kein Bosch-Konto), Verbindung mit einem echten Rad, alle Abläufe nach dem Login.
- **USB geht auf dem Mac noch nicht:** `BdWinUsb.dll` (Windows) fehlt, ein libusb-Ersatz ist offen.
  Ebenso fehlt `libyubihsm` (YubiHSM-Dongle).
- **Keine Umgehung** von Lizenzprüfung und Anmeldung. Sie bleiben unverändert.
- Verhalten soll exakt dem Original entsprechen. Wo es Abweichungen gibt, steht das in `doku/abweichungen.md`.
- Der Bosch-Code ist proprietär. Dieser Quelltext ist zum Verstehen und Reparieren gedacht.

## Regeln für Änderungen
Siehe `doku/reparatur-regeln.md`: keine öffentlichen Signaturen ändern, Verhalten erhalten, nach jeder
Änderung `bauen.sh --einzeln <modul>` und am Ende den Gesamtbau mit Start-Test.
