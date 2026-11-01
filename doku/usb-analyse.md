# USB-Verbindungsaufbau zur Bedieneinheit (BRC) – Analyse

Stand 2026-11-01 (Zeilen nach Bereinigung), aus Quelltext und Bytecode (Logik nicht verändert). Ohne echtes Gerät nicht belegt;
Bestätigung braucht ein Log vom Rad (`e-Bike_BDP.log`).

## Ablauf in Kürze
`UsbControlServiceImpl` (eds-communication) meldet USB-Geräte → `UsbCommunicatorImpl` (eds-communication-bike3)
filtert auf Bosch-BRC und baut die Verbindung auf → `McspServiceImpl` prüft die Protokollversion →
`UsbGateway` sendet/empfängt Messagebus-Nachrichten.

## Verdachtsstellen (eds-communication-bike3, sofern nicht anders genannt)
1. **Keine Wartezeit nach Reset** – `UsbCommunicatorImpl.java:157-158`: Nach `RESET_DEVICE` folgt sofort das
   MTU-Kommando; das Ergebnis von `checkRetcode` wird verworfen, nur `LOGGER.error` (:515-522). Gleiches bei
   SET_MTU und ENABLE_CHANNEL (:170-175). Das Gerät ist beim Folgekommando womöglich noch nicht bereit.
2. **Bootloader wird ignoriert** – `UsbCommunicatorImpl.java:88-116`: Nur Application-PIDs (448/452/454/462)
   landen in `connectedBrcs`; Bootloader-PIDs (447/451/453/461, `UsbIdentifier.java:10` in eds-communication) laufen in einen leeren
   Zweig (:115-116, Offsets 152–167). Die Verbindungs-Task startet nur bei `connectedBrcs.size()==1`.
3. **Phantom-Gerät (plausibelster Auslöser)** – `UsbControlServiceImpl.java` (eds-communication): `seenDevices`
   (:144) wird nur im Callback gefüllt (:396-401), nicht für beim Start gefundene Geräte (`getUsbDevices`,
   :239-284). Meldet sich so ein Gerät ab, kommt `UsbDevice(vid=0, pid=0, deviceType=null)` (:408/:418); der
   Filter in `UsbCommunicatorImpl.java:88` lässt es durchfallen, `connectedBrcs.remove` (:94) passiert nicht.
   Beim nächsten Einschalten ist `size()==2` → keine Verbindung.
4. **Neuere MCSP-Version wird still verworfen** – `McspServiceImpl.java:389-392`: `usbVersionCompatible =
   (version <= 6)`, Rückgabe immer `true`; bei Version > 6 werden Pakete ohne Log verworfen (:246, :271, :278).
   Nur einmaliger Hinweis in `UsbCommunicatorImpl.java:151-153`. Scheitert `GET_DEVICE_VERSION` (:143-144),
   bleibt die Version 0 und gilt als kompatibel.
5. **Nachrichten vor dem Handshake gehen verloren** – `UsbGateway.java:274`: `sendMessageToUsb` verwirft bei
   `!brcConnected` ohne Log und ohne Warteschlange. `brcConnected` kommt aus `mcspService.getConnected()`
   (`doInit$2`, :425-431) und ist schon während `connectDevice` wahr – vor `checkForInitialConnect` (`McspServiceImpl.java`:363ff).

## Offen
- Reihenfolge der Windows-USB-Callbacks und ob `BdWinUsb.dll` das Abmelden überhaupt liefert.
- Idee für den Mac-Port (libusb-Ersatz): 1–3 eventuell im Adapter abfangen, ohne Bosch-Code zu ändern (ungeprüft).
