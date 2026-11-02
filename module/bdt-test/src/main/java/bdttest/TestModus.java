package bdttest;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * Test-Modus des Mac-Ports (eigene Ergänzung, nicht im Bosch-Original).
 * <ul>
 *   <li>{@link #aktiv()}: Test-Modus an (BDT_AUTH_STUB gesetzt, Keycloak-Attrappe). Ohne ihn ändert sich nichts.</li>
 *   <li>{@link #erweitert()}: Schalter „Test-Modus erweitert“ – das Programm verhält sich, als wäre ein BES3-Rad
 *       verbunden (Rad-Erkennung meldet BES3, alle Start-Kacheln frei). Aus: Sperren wie im Original.
 *       Startwert mit BDT_TEST_ERWEITERT=1, umschaltbar über den Schalter oben in der Menüleiste.</li>
 * </ul>
 * Es werden keine Rad-Daten erfunden: Ansichten zeigen leere Werte, Befehle an das Rad laufen ins Leere.
 */
public final class TestModus {

    private static final boolean AKTIV = System.getenv("BDT_AUTH_STUB") != null;
    private static volatile boolean erweitert = AKTIV && "1".equals(System.getenv("BDT_TEST_ERWEITERT"));
    private static final List<Consumer<Boolean>> beobachter = new CopyOnWriteArrayList<>();

    private TestModus() {
    }

    public static boolean aktiv() {
        return AKTIV;
    }

    public static boolean erweitert() {
        return AKTIV && erweitert;
    }

    public static void setErweitert(boolean wert) {
        if (!AKTIV || erweitert == wert) {
            return;
        }
        erweitert = wert;
        System.out.println("[testmodus] erweitert = " + wert + (wert ? " (verhält sich wie mit verbundenem BES3-Rad)" : ""));
        for (Consumer<Boolean> b : beobachter) {
            try {
                b.accept(wert);
            } catch (RuntimeException e) {
                System.err.println("[testmodus] Beobachter-Fehler: " + e);
            }
        }
    }

    /** Ruft b bei jeder Änderung auf (beliebiger Thread). */
    public static void beobachten(Consumer<Boolean> b) {
        beobachter.add(b);
    }
}
