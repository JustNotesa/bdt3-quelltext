# KI-Schnittstelle (MCP)

Eigene Ergänzung, **nicht** im Bosch-Original: Ein MCP-Server (Model Context Protocol) im laufenden Tool. Über ihn können
KI-Agenten (Claude Code, Claude Desktop, andere MCP-Clients) die Oberfläche **sehen** (Bilder, Bedienelemente, Texte,
Log) und **bedienen** (klicken, tippen, Tasten, auswählen, scrollen, Fenstergröße).

Quelltext: `module/bdt-mcp/src/main/java/bdtmcp/`. Eingehängt mit einer Zeile in
`bdp-ui-8.9.5/.../bdp/ui/MainLauncher.java` (per Reflection, bdp-ui hängt nicht vom Modul ab).

## Einschalten
Nur aktiv, wenn die Umgebungsvariable `BDT_MCP` gesetzt ist. Sonst verhält sich das Tool unverändert.

| Variable | Wirkung |
|---|---|
| `BDT_MCP=1` | Server auf `http://127.0.0.1:8765/mcp` |
| `BDT_MCP=<port>` | eigener Port |
| `BDT_MCP_TOKEN=<geheim>` | zusätzlich `Authorization: Bearer <geheim>` nötig |

Beispiel (Test-Modus mit Keycloak-Attrappe, unsere Jars):
```
BDT_MCP=1 ../../mac-port/start-test.sh
```
Im Log steht dann `[mcp] KI-Schnittstelle bereit: http://127.0.0.1:8765/mcp`.

Bauen: Der Gesamtbau (`werkzeuge/bauen.sh`) erzeugt `bau/jars/bdt-mcp.jar` mit. Schnell nur dieses Modul:
`werkzeuge/mcp-bauen.sh` (erneuert auch `MainLauncher` in `bdp-ui-8.9.5.jar`). Mit den Original-Bosch-Jars (ohne
`BDT_JARS`) gibt es die Schnittstelle nicht.

## In Claude Code einbinden
```
claude mcp add --transport http bosch-dt http://127.0.0.1:8765/mcp
```
(mit Token: `--header "Authorization: Bearer <geheim>"`). Danach stehen die Werkzeuge als `mcp__bosch-dt__…` bereit.

Ohne MCP-Client geht es mit `werkzeuge/mcp-client.py` (nur Python-Standardbibliothek):
```
werkzeuge/mcp-client.py liste
werkzeuge/mcp-client.py find '{"text": "Login"}'
werkzeuge/mcp-client.py click '{"text": "Login"}'
werkzeuge/mcp-client.py demo /tmp/bilder      # Vorführung: Login, Ansicht öffnen, Bilder
```

## Werkzeuge
| Name | Zweck |
|---|---|
| `app_info` | Überblick: Fenster, Größe, sichtbare Ansichten (Knoten-IDs auf `View`), Fokus |
| `list_windows` | offene Fenster (Hauptfenster, Dialoge, Menüs) mit Index |
| `set_window` | Größe/Lage/maximiert; meldet die Mindestgröße des Programms (1280x720) |
| `screenshot` | PNG des Fensters oder eines Knotens (`ref`), optional verkleinert / als Datei |
| `ui_tree` | Bedienelemente als Baum: `[ref] Typ #id "Text" @x,y BxH (Zustände)` |
| `find` | Suche nach Text, ID, Typ |
| `inspect` | Details eines Knotens: Klassen, CSS, min/pref/max-Größen, Eltern, Kinder (gut für Layout-Fehler) |
| `get_text` | sichtbare Texte in Lesereihenfolge |
| `click` | Klick auf ref, Text oder x,y; meldet verdeckte Ziele und ob sich die Oberfläche geändert hat |
| `type_text` | Text in ein Feld, optional Enter |
| `press_key` | Taste mit Modifiern (JavaFX-`KeyCode`) |
| `select` | Eintrag in ComboBox/ChoiceBox/ListView/TableView, Reiter in TabPane, Häkchen setzen |
| `scroll` | Element sichtbar scrollen oder ScrollPane auf Position |
| `wait_for` | warten, bis Text/Element erscheint oder verschwindet |
| `read_log` | Ende von `e-Bike_BDP.log` mit Stufen- und Textfilter |

## Wie es arbeitet
- **refs:** Jeder angezeigte Knoten bekommt eine Kennung (`n42`), solange er lebt (schwache Referenzen). Nach einem
  Ansichtswechsel neue refs mit `ui_tree`/`find` holen.
- **Klicken:** Echte `ButtonBase`-Knöpfe werden mit `fire()` ausgelöst. Alles andere bekommt Maus-Ereignisse
  (bewegen, drücken, loslassen, klicken) auf das **oberste** Element an der Stelle, wie bei einer echten Maus. Liegt
  etwas darüber (z. B. ein Dialog, der noch ausblendet), meldet `click` das. Vorher wartet `click`, bis das Ziel
  nicht mehr wandert (Ansichten blenden animiert ein). Die echte Maus des Benutzers wird nie bewegt.
- **Bilder:** `Scene.snapshot` – funktioniert auch mit `BDT_UNSICHTBAR=1` (Fenster außerhalb des Bildschirms) und
  braucht keine macOS-Bildschirmfreigabe. Koordinaten im Bild (scale 1) = `@x,y` aus `ui_tree`.
- **Thread:** Alle Zugriffe laufen auf dem JavaFX-Thread (höchstens 20 s, dann Fehlermeldung).
- **Protokoll:** MCP „Streamable HTTP“, JSON-Antworten (kein SSE-Kanal, keine Sitzungen), Versionen 2025-06-18,
  2025-03-26, 2024-11-05. Methoden: `initialize`, `ping`, `tools/list`, `tools/call`, leere `resources/list` und
  `prompts/list`. GET/DELETE → 405.

## Sicherheit
- Lauscht nur auf `127.0.0.1` (nicht im Netz erreichbar).
- `Origin`-Kopf fremder Webseiten → 403 (Schutz gegen DNS-Rebinding aus dem Browser).
- Optional Token (`BDT_MCP_TOKEN`).
- Wer die Schnittstelle erreicht, kann alles bedienen, was ein Benutzer am Bildschirm kann – auch Rad-Daten
  schreiben. Nur für Tests und Analyse einschalten.

## Erfahrungen
- Nach dem Login blendet der Login-Dialog noch kurz aus und liegt über den Start-Kacheln. Erst
  `wait_for {"text": "Log in with your login details", "gone": true}`, dann klicken.
- Bosch-Bedienelemente sind oft keine JavaFX-Controls (`BdButton`, `StartTile`, `BdRadioButton` sind Panes). Sie
  gelten als klickbar, wenn sie Maus-Handler oder eine öffentliche `fire()`-Methode haben; ihre Beschriftung zeigt
  `ui_tree` als `"…"(innen)`.
