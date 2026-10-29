# Laufzeit-Befunde mit den selbst übersetzten Jars

Test: `BDT_JARS=…/bau/jars BDT_UNSICHTBAR=1 BDT_SNAPSHOTS=<ordner> mac-port/start.sh` (70 s, ohne sichtbares Fenster),
Vergleich mit denselben Einstellungen und den Original-Jars.

- Original: erreicht die Login-Ansicht, keine dieser Fehler.
- Neu (Stand 2026-10-30): Start bricht ab, keine Ansicht. Log: `lauf-neu-2026-10-30.log`.

## Behoben
- Guice: `No implementation for UsbControlService` – `@ImplementedBy(UsbControlServiceImpl.class)` zeigt auf eine Klasse
  im Default-Paket (so bei Bosch); in Java-Quelltext nicht ausdrückbar. Wird jetzt im Gesamtbau per
  `werkzeuge/AnnotationNachtragen.java` in den Bytecode eingesetzt.

## Offen (nur im neuen Build, also Fehler aus der Reparatur)
1. `StackOverflowError` in `UrlProviderServiceLegacy$doInit$1$1.invoke` (UrlProviderServiceLegacy.java:143) und
   `BctDataMiningService$doInit$1.invoke` (:332) – vermutlich ruft die Brücken-Methode `invoke(Object)` sich selbst
   statt der typisierten `invoke(...)` auf.
2. `ClassCastException: CoroutineSingletons cannot be cast to SubscriptionRetrier` und `CompletedContinuation cannot be cast
   to DispatchedContinuation` (SubscriptionRetrier.timeoutCheckLoop/subscriptionLoop) – Coroutine-Zustandsmaschine:
   Prüfung `== COROUTINE_SUSPENDED → return` fehlt oder liegt falsch.
3. `IllegalStateException: trying to access value before initialization` (6×) aus `LazyProperty.get` über
   `StartTileProperty.getBtnDisabledActionProperty` ← `AbstractStartTileStateManagerBase$updateDisabledButton$3`
   (AbstractStartTileStateManagerBase.java:824) – Initialisierungsreihenfolge geändert.
4. `NullPointerException`: `CurrentBdpVersion.getBdpVersion()` liefert null; außerdem `Boolean.booleanValue()` auf null.
5. Folgefehler: `Exception in Application start method`.

Vorgehen: je Fund Bytecode (`bau/vorbereitet`) gegen Quelle vergleichen; danach Gesamtbau + derselbe Test.
Allgemein lohnt eine Suche nach demselben Muster in allen Modulen (Brücken-`invoke`, `COROUTINE_SUSPENDED`).
