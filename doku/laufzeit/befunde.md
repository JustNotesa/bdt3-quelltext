# Laufzeit-Befunde mit den selbst übersetzten Jars

Test: `BDT_JARS=…/bau/jars BDT_UNSICHTBAR=1 BDT_SNAPSHOTS=<ordner> mac-port/start.sh` (70 s, ohne sichtbares Fenster),
Vergleich mit denselben Einstellungen und den Original-Jars.

- Original: erreicht die Login-Ansicht, keine dieser Fehler.
- Neu (Stand 2026-10-30): Start bricht ab, keine Ansicht. Log: `lauf-neu-2026-10-30.log`.

## Behoben
- Guice: `No implementation for UsbControlService` – `@ImplementedBy(UsbControlServiceImpl.class)` zeigt auf eine Klasse
  im Default-Paket (so bei Bosch); in Java-Quelltext nicht ausdrückbar. Wird jetzt im Gesamtbau per
  `werkzeuge/AnnotationNachtragen.java` in den Bytecode eingesetzt.

## Behoben (2026-10-31, Lauftest: Login-Ansicht erreicht, keine neuen Exceptions)
1. StackOverflowError: Brücken-`invoke(Object,…)` rief sich selbst auf (javac Phase 1 bei Boolean→boolean-Überladung); jetzt
   `.booleanValue()`/`.intValue()` explizit. Dateien: UrlProviderServiceLegacy.java (~:144), BctDataMiningService.java (~:333),
   SecurityModuleServiceImpl.java (~:458), SecurityModuleParticipant.java (~:188), ProductParticipant.java (:2296, :2338).
2. ClassCastException CoroutineSingletons→SubscriptionRetrier / CompletedContinuation→DispatchedContinuation: Ursache nicht in
   SubscriptionRetrier, sondern `UsbGateway.java` doInit$3 (~:501) / doInit$4 (~:591): erfundener checkcast + verschmolzene
   Locals vor dem COROUTINE_SUSPENDED-Vergleich. Zweiter Fehler ist Folge.
3. IllegalStateException LazyProperty: Folgefehler von 4 (start() brach ab), nichts an LazyProperty/StartTileProperty geändert.
4. NPE getBdpVersion(): `CurrentBdpVersion.java` – Fallback "8.9.5", weil selbst gebaute Jars kein Manifest
   (Implementation-Version) haben. Sauberer wäre: Manifest im Bau (werkzeuge/bauen.sh) setzen. `Boolean.booleanValue()`-NPE:
   `BctBbpGuaranteeServiceImpl.java:~226` (Ternary mit (Boolean)null wurde unboxed).

## Muster-Sweep (nur Fundstellen aus Sweep, siehe Berichte)
- Brücken-Rekursion: alle Module durchsucht, keine weiteren Fälle.
- checkcast vor COROUTINE_SUSPENDED-Vergleich (latent, nur wenn der Aufruf wirklich suspendiert): AppGateway.java:970/2340,
  IbdBikeUpdateServiceBes2/IbdBikeUpdateService, eds-adapter-bes2 (Flash-Adapter), Bes2BikeUpdateServiceImpl, BikeFlashServiceImpl
  – siehe Stand unten.

## Offen
- Erwartet/umgebungsbedingt (auch im Original): H2 CONFIGURATIONDATA$CONFIGURATIONDELETION, fehlende Libs BdWinUsb/yubihsm.
- (Latente checkcast-vor-COROUTINE_SUSPENDED-Stellen: erledigt, siehe „Behoben (2026-11-01)“.)

## Behoben (2026-11-01, latentes Muster: Cast auf Suspend-Ergebnis vor COROUTINE_SUSPENDED-Vergleich)
Gegen Bytecode (javap) geprüft, Gesamtbau 0 Fehler, Start-Test 70 s: loginView erreicht, nur bekannte H2-CONFIGURATIONDELETION-Meldung.
- AppGateway.java: ~716, ~958, ~980 (handleReadMessage/handleSubscribeMessage), ~2348 (sendSubscribeRequest$1.callback$1).
- IbdBikeUpdateServiceBes2.java: ~272/315/353 (waitForBikeData-Aufrufe), Resume-Zweige ~395/428/461, ~838 (waitForBikeData$result$1).
- IbdBikeUpdateService.java: ~422/452/476 (reportInstallationResult).
- eds-adapter-bes2: AbstractBes2ComponentAdapter (authenticate, 2), AbstractBes2FlashAdapter (9), Bes2BasFlashAdapter (5),
  Bes2BuiFlashAdapter (5), Bes2Bui330FlashAdapter (23), Bes2UdsFlashAdapter (9 neu + 5 aus altem Auftrag bestätigt).
- Bes2BikeUpdateServiceImpl.java:512-577 (alte Teiländerung bestätigt), BikeFlashServiceImpl.java:~1019/1083/1118 (bestätigt)
  und neu ~2930 (optionallyDeleteIssuesAction$2$1, awaitAll).
- Sweep über alle Module (Quelltext + Bytecode-Scan der gebauten Jars: checkcast→dup→if_acmpne): keine weiteren Stellen.
  Nicht zur Laufzeit getestet (kein Gerät).

## Endlosschleife in der Diagnose-Übersicht mit verbundenem (Sim-)Rad – offen (2026-11-03)
- **Symptom:** Sobald „Diagnostics and configuration → Overview“ mit verbundenem BES3-Rad offen ist, ~200 % CPU,
  ~120 `Platform.runLater`/s. Schließen über das Fenster hängt dann in `UsbGateway.doShutdown` (wartet auf
  `timeoutCheckLoop`/`retryLoop`); ein Beenden-Signal (SIGTERM) beendet in 3 s.
- **Thread-Abzug:** zwei `DefaultDispatcher`-Worker dauerhaft in `StateFlowImpl.collect → AbstractSharedFlow.allocateSlot`,
  gestartet aus `FlowKt.launchIn` – es werden fortlaufend NEUE Sammler gestartet.
- **Flight Recorder (1. Lauf):** heiße Ketten `BusFlowKt.busFlow → DiagnosticDetailsSourceBes3.getDetailsFlow → getDetails`
  und `DiagnosticOverviewSourceBes3.configuredComponents (combine) → createComponent`, viele `Bus.read`/`getHandler`.
- **Ausgeschlossen:** (1) Rückübersetzungsfehler in `BusFlowKt.busFlow`, `getDetailsFlow$1`, `configuredComponents$1$2` –
  byte-gleich mit dem Original (MiniMax, javap). (2) Fehlende Sim-Daten: auch wenn der Simulator alle Lese-Anfragen mit
  leerem Wert beantwortet (Standard seit 2026-11-03, `BDT_SIM_UNBEKANNT=unsupported` = alt), bleibt die Schleife.
  (3) Rückkopplung über `Bus.publish`: im Mitschnitt keine `publish`-Aufrufe während der Schleife. Kein Rad-Verkehr.
- **Nächste Schritte:** Wer ruft `launchIn` fortlaufend auf? Kandidaten in `bdp-ui` (diagnosticoverview, componenttile,
  statusarea: Sammler, die bei jedem Wert neu gestartet werden) – mit Zähl-Log in `launchIn`-Aufrufern oder
  kotlinx-DebugProbes. Prüfen, ob das Original (Bosch-Jars) dasselbe tut. Nachstellen: `BDT_USB=sim:S1 BDT_MCP=1
  ./start-test.sh`, Login, Diagnose öffnen, `ps -o pcpu`.
