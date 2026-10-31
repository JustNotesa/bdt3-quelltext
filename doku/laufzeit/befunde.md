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
- Latente checkcast-vor-COROUTINE_SUSPENDED-Stellen (Wave 4 abgebrochen, MiniMax-Kontingent voll am 2026-10-31): AppGateway.java:970/2340,
  IbdBikeUpdateServiceBes2.java:267/310/348/390/423/456, IbdBikeUpdateService.java:417, eds-adapter-bes2 (AbstractBes2ComponentAdapter,
  AbstractBes2FlashAdapter, Bes2BasFlashAdapter, Bes2BuiFlashAdapter, Bes2Bui330FlashAdapter, Bes2UdsFlashAdapter), Bes2BikeUpdateServiceImpl.java:506-566,
  BikeFlashServiceImpl.java:1011/1073/1106. Teilweise angefangen (Bes2UdsFlashAdapter, Bes2BikeUpdateServiceImpl, BikeFlashServiceImpl wurden berührt,
  bauen aber mit 0 Fehlern) – vor Weiterarbeit per Diff prüfen. Greift nur, wenn der Suspend-Aufruf wirklich suspendiert (BES2-Flash/Update, nicht im Login-Pfad).
