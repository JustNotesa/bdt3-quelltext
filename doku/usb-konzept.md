# Konzept: robuste USB-Verbindung zur Bedieneinheit (BRC)

Stand 2026-11-01. Entwurf, wie die Verbindung zum Smart System (BES3) heute „richtig“ gebaut würde – als Vorlage
für einen Neubau und für den USB-Teil des Mac-Ports. Werte mit „Startwert“ sind Annahmen und müssen am echten Rad
gemessen werden. Grundlage: [usb-analyse.md](usb-analyse.md).

## 1. Was heute passiert (kurz)

| Schritt | Wo | Was |
|---|---|---|
| 1 | `UsbControlServiceImpl` (eds-communication) | Windows meldet USB-Geräte über `BdWinUsb.dll`; Geräteinfo wird nur bei „angeschlossen“-Meldungen in `seenDevices` gemerkt |
| 2 | `UsbCommunicatorImpl.usbEventHandler` | nur Bosch-BRC mit **Betriebs**-PID (448/452/454/462) zählen; Bootloader-PIDs (447 BRC3600, 451 BRC3100, 453 BRC3800, 461 BRC3200) werden ignoriert; Verbindung nur wenn genau **ein** BRC in der Liste |
| 3 | `connectDevice` | öffnen → `GET_DEVICE_VERSION` → `RESET_DEVICE` → `SET_MTU` (MCSP 32768/1024, Kanal 1) → `ENABLE_CHANNEL` ×2 → BSS-Status. **Keine Wartezeit, Fehler nur geloggt** |
| 4 | `McspServiceImpl.onUsbConnected` | setzt „verbunden“ sofort, merkt sich ob Protokollversion ≤ 6 |
| 5 | `McspServiceImpl` (Initialbefehle) | Kanäle konfigurieren, erst danach fließen Daten; bei Version > 6 still verworfen |
| 6 | `UsbGateway` | Messagebus-Nachrichten; vor „verbunden“ ohne Log verworfen |

Feste Zeiten heute: Lese-/Schreib-Wiederholung 50 ms, Neuverbindung 2000 ms, zwischen MCSP-Zuständen 5 ms.

Der Zustand ist auf vier Klassen verteilt (Geräteliste, `connectedBrcs`, `stateMachineRunning`, `connected`,
`initialCommandsReceived`, `brcConnected`). Genau an diesen Nahtstellen liegen die Verdachtsstellen.

## 2. Leitlinien

1. **Ein Besitzer** für den Verbindungszustand: eine Zustandsmaschine, alle anderen lesen nur.
2. **Eine Geräteliste**, gefüllt aus der Startabfrage *und* aus Hotplug-Meldungen, Schlüssel = Gerätepfad.
3. **Jeder Schritt hat Zeitgrenze und Wiederholung**; nichts wird still verworfen.
4. **Jeder Übergang wird geloggt** (eine Zeile, mit Verbindungsnummer und Millisekunden seit Einstecken).
5. **Der Nutzer sieht den Zustand** in Worten, nicht nur „verbunden/nicht verbunden“.

## 3. Zustände

| Zustand | Bedeutung | Anzeige für den Nutzer |
|---|---|---|
| `KEIN_GERAET` | kein BRC in der Geräteliste | „Bedieneinheit anschließen und Rad einschalten“ |
| `BOOTLOADER` | BRC meldet sich mit Bootloader-PID | „Bedieneinheit startet …“ |
| `OEFFNEN` | Betriebs-PID da, Gerät wird geöffnet | „Verbinde …“ |
| `VERSION` | `GET_DEVICE_VERSION` | „Verbinde …“ |
| `RESET` | `RESET_DEVICE` gesendet, warten bis bereit | „Verbinde …“ |
| `KONFIG` | MTU setzen, Kanäle öffnen, BSS prüfen | „Verbinde …“ |
| `HANDSHAKE` | MCSP-Initialbefehle austauschen | „Verbinde …“ |
| `VERBUNDEN` | Daten fließen | „Verbunden mit BRC3600 (Version x)“ |
| `INKOMPATIBEL` | Protokollversion > 6 | „Bedieneinheit hat neuere Software – bitte DiagnosticTool aktualisieren“ |
| `MEHRERE` | mehr als ein BRC | „Bitte nur eine Bedieneinheit anschließen“ |
| `PAUSE` | Fehler, warte vor neuem Versuch | „Verbindung unterbrochen, neuer Versuch in 2 s (Versuch 2/5)“ |
| `AUFGEGEBEN` | zu viele Fehlversuche | „Keine Verbindung. Rad aus- und wieder einschalten“ + Knopf „Erneut versuchen“ |

## 4. Übergänge und Zeiten

| Von | Ereignis | Nach | Zeitgrenze (Startwert) |
|---|---|---|---|
| `KEIN_GERAET` | Bootloader-PID erscheint | `BOOTLOADER` | – |
| `KEIN_GERAET`/`BOOTLOADER` | Betriebs-PID erscheint | `OEFFNEN` | – |
| `BOOTLOADER` | nichts weiter | `PAUSE` → Meldung | 15 s (Bootloader dauert sonst unnormal lange) |
| `OEFFNEN` | geöffnet | `VERSION` | 1 s, 3 Versuche à 200 ms |
| `VERSION` | Antwort ≤ 6 | `RESET` | 500 ms, 3 Versuche |
| `VERSION` | Antwort > 6 | `INKOMPATIBEL` | – |
| `VERSION` | keine Antwort | `PAUSE` | – (heute: Version bleibt 0 und gilt als passend) |
| `RESET` | Gerät wieder bereit* | `KONFIG` | 3 s |
| `KONFIG` | alle Befehle ok | `HANDSHAKE` | je Befehl 500 ms, 3 Versuche |
| `HANDSHAKE` | Initialbefehle beidseitig | `VERBUNDEN` | 3 s |
| jeder | Gerät abgemeldet | `KEIN_GERAET` (bzw. `BOOTLOADER`) | – |
| `PAUSE` | Wartezeit um | `OEFFNEN` | 0,5 s → 1 s → 2 s → 4 s, max. 5 Versuche → `AUFGEGEBEN` |

\* „Bereit“ nach Reset: offen ist, ob `RESET_DEVICE` das Gerät neu am USB anmeldet. Die Maschine akzeptiert beides:
(a) ab- und wieder anmelden → neu öffnen, oder (b) kein Abmelden → alle 100 ms `GET_DEVICE_VERSION` probieren,
bis eine Antwort kommt. Was das echte Gerät macht, zeigt das erste Log.

**Wichtig:** „verbunden“ wird erst in `VERBUNDEN` gemeldet, nicht schon in `OEFFNEN` (heute: schon während
`connectDevice`).

## 5. Geräteliste

- Beim Start: alle vorhandenen Geräte abfragen **und** wie ein „angeschlossen“-Ereignis eintragen.
- Hotplug: an- und abmelden über den Gerätepfad; die Abmeldung holt VID/PID/Typ **aus der Liste**, nicht aus der
  Meldung. Damit gibt es kein „Phantom-Gerät“ (heute `UsbDevice(vid=0, pid=0, deviceType=null)`, das in
  `connectedBrcs` stecken bleibt).
- Ein Gerät, dessen Pfad beim nächsten Abfragen fehlt, gilt als abgemeldet (Schutz gegen verlorene Meldungen;
  Abgleich alle 2 s, solange nicht `VERBUNDEN`).
- `MEHRERE` nur, wenn wirklich zwei Betriebs-BRCs gleichzeitig in der Liste stehen.

## 6. Nachrichten vor dem Verbinden

Statt still zu verwerfen: kleine Warteschlange (z. B. 100 Nachrichten / 5 s). Wird `VERBUNDEN` erreicht, gehen sie
raus; sonst bekommt der Aufrufer einen klaren Fehler „nicht verbunden“ und es gibt einen Log-Eintrag.

## 7. Log

Eine Zeile pro Übergang, z. B.:

```
USB#7 +0ms     KEIN_GERAET -> BOOTLOADER  pid=447 (BRC3600) pfad=…
USB#7 +2310ms  BOOTLOADER  -> OEFFNEN     pid=448
USB#7 +2318ms  VERSION     ok=6
USB#7 +2321ms  RESET       gesendet
USB#7 +2490ms  RESET       bereit (Variante b, 2 Versuche)
USB#7 +2950ms  HANDSHAKE   -> VERBUNDEN
```

Dazu ein Knopf „Diagnosepaket speichern“: letzte 500 Übergänge + Geräteliste + Programmversion als ZIP.

## 8. BRC-Simulator

Ziel: Ein- und Ausschalten, Bootloader und Abbrüche automatisch testen, ohne Rad.

**Wo er sitzt:** unter der Zustandsmaschine, an derselben Schnittstelle wie der echte USB-Treiber (heute die
JNA-Hülle um `BdWinUsb.dll`: Geräte auflisten, Hotplug-Rückruf, öffnen, `commandRead`/`commandWrite`, Pipes
lesen/schreiben). Der Rest des Programms merkt keinen Unterschied.

**Was er kann:** ein Gerät mit Zeitplan („nach 0 ms Bootloader-PID 447, nach 2300 ms Betriebs-PID 448“), Antworten
auf die Steuerbefehle, MCSP-Initialbefehle, und gezielte Störungen.

**Szenarien (jeweils mit erwartetem Endzustand):**

| # | Szenario | Erwartung |
|---|---|---|
| S1 | Normaler Start: Bootloader 2 s, dann Betrieb | `VERBUNDEN` < 4 s |
| S2 | BRC schon beim Programmstart angesteckt, dann Rad aus/an | erneut `VERBUNDEN` (heute: Phantom → hängt) |
| S3 | Nach Reset 300 ms keine Antwort | Wiederholung, dann `VERBUNDEN` |
| S4 | Reset meldet Gerät ab und wieder an | neu öffnen, `VERBUNDEN` |
| S5 | Rad sehr schnell aus/an (< 500 ms) | kein doppelter Eintrag, `VERBUNDEN` |
| S6 | Abmelde-Meldung geht verloren | Abgleich erkennt es, danach `VERBUNDEN` |
| S7 | Protokollversion 7 | `INKOMPATIBEL` mit Meldung |
| S8 | `GET_DEVICE_VERSION` scheitert | `PAUSE` + Wiederholung, nicht „Version 0 = ok“ |
| S9 | Abziehen mitten im Handshake | `KEIN_GERAET`, keine Ausnahme |
| S10 | Zwei BRCs | `MEHRERE` |
| S11 | Bootloader hängt (kein Wechsel) | nach 15 s Meldung |

Ergänzend: **Mitschnitt und Wiedergabe** – am echten Rad den USB-Verkehr mit Zeitstempeln aufzeichnen und als
Simulator-Szenario abspielen. So wird aus jedem Fehler beim Kunden ein Testfall.

## 9. Was davon im Mac-Port geht (ohne Bosch-Code zu ändern)

Der Mac-Port ersetzt `BdWinUsb.dll` durch einen eigenen libusb-Adapter in `mac-port/src`. Bosch-Logik bleibt
unverändert; der Adapter kann aber einiges abfedern (alles **ungeprüft**, bis ein echtes Gerät dran war):

| Verdacht | Abfedern im Adapter |
|---|---|
| Phantom-Gerät (3) | beim Start für jedes vorhandene Gerät zusätzlich einen „angeschlossen“-Rückruf schicken, damit `seenDevices` es kennt |
| Keine Wartezeit nach Reset (1) | `commandWrite(RESET_DEVICE)` kehrt erst zurück, wenn das Gerät wieder antwortet (Variante a oder b, max. 3 s) |
| Befehl scheitert sporadisch | Steuerbefehle im Adapter bis zu 3× wiederholen |
| Bootloader (2), Version > 6 (4), verworfene Nachrichten (5) | nicht im Adapter lösbar – nur über klares Logging sichtbar machen |

Der Simulator aus Abschnitt 8 passt an dieselbe Stelle und kann zuerst gebaut werden: Er testet Bosch-Code und
Adapter zusammen, bevor ein Rad angeschlossen wird.

## 10. Offene Fragen (brauchen ein Log vom Rad)

1. Meldet sich die BRC nach `RESET_DEVICE` am USB ab und wieder an?
2. Wie lange ist sie im Bootloader, und kommt dazwischen eine Abmeldung?
3. Liefert die Windows-DLL beim Abmelden die Geräteinfo mit, oder nur den Pfad?
4. Welche Protokollversion melden aktuelle BRC-Softwarestände?
