package bdtmcp;

import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.Event;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.*;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.PickResult;
import javafx.scene.text.Text;
import javafx.scene.transform.Transform;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.stage.Window;

import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.*;
import java.util.concurrent.*;

/**
 * Zugriff auf die JavaFX-Oberfläche für die KI-Schnittstelle: Knoten finden, beschreiben, anklicken, beschreiben.
 * Jeder Knoten bekommt eine kurze Kennung ("ref", z. B. n42), solange er lebt.
 * Alle öffentlichen Methoden hier laufen auf dem JavaFX-Thread (Aufruf über {@link #fx}).
 */
final class Oberflaeche {

    private static final Map<Node, String> refVon = new WeakHashMap<>();
    private static final Map<String, WeakReference<Node>> knotenVon = new HashMap<>();
    private static int zaehler;

    private Oberflaeche() {
    }

    // ---------- Thread ----------

    /** Führt c auf dem JavaFX-Thread aus und wartet höchstens 20 s. */
    static <T> T fx(Callable<T> c) throws Exception {
        if (Platform.isFxApplicationThread()) {
            return c.call();
        }
        FutureTask<T> f = new FutureTask<>(c);
        try {
            Platform.runLater(f);
        } catch (IllegalStateException e) {
            throw new IllegalStateException("Die Oberfläche ist noch nicht gestartet – kurz warten und erneut versuchen.");
        }
        try {
            return f.get(20, TimeUnit.SECONDS);
        } catch (ExecutionException e) {
            throw e.getCause() instanceof Exception x ? x : e;
        } catch (TimeoutException e) {
            throw new IllegalStateException("Die Oberfläche antwortet nicht (JavaFX-Thread blockiert?).");
        }
    }

    // ---------- Kennungen ----------

    static synchronized String ref(Node n) {
        String r = refVon.get(n);
        if (r == null) {
            r = "n" + (++zaehler);
            refVon.put(n, r);
            knotenVon.put(r, new WeakReference<>(n));
            if (knotenVon.size() > 100_000) {
                knotenVon.values().removeIf(w -> w.get() == null);
            }
        }
        return r;
    }

    static synchronized Node knoten(String ref) {
        WeakReference<Node> w = knotenVon.get(ref);
        Node n = w == null ? null : w.get();
        if (n == null || n.getScene() == null) {
            throw new IllegalArgumentException("Unbekannte oder nicht mehr angezeigte ref '" + ref
                    + "'. Mit ui_tree oder find neue refs holen.");
        }
        return n;
    }

    // ---------- Fenster ----------

    static List<Window> fenster() {
        List<Window> l = new ArrayList<>();
        for (Window w : Window.getWindows()) {
            if (w.isShowing() && w.getScene() != null) {
                l.add(w);
            }
        }
        return l;
    }

    /** Hauptfenster des Tools (Wurzel applicationRootStackPane), sonst das erste offene Fenster. */
    static Window hauptfenster() {
        List<Window> l = fenster();
        for (Window w : l) {
            if ("applicationRootStackPane".equals(w.getScene().getRoot().getId())) {
                return w;
            }
        }
        if (l.isEmpty()) {
            throw new IllegalStateException("Es ist kein Fenster offen.");
        }
        return l.get(0);
    }

    static Window fenster(Integer index) {
        if (index == null) {
            return hauptfenster();
        }
        List<Window> l = fenster();
        if (index < 0 || index >= l.size()) {
            throw new IllegalArgumentException("Fenster " + index + " gibt es nicht (0.." + (l.size() - 1) + "), siehe list_windows.");
        }
        return l.get(index);
    }

    static String fensterArt(Window w) {
        if (w instanceof Stage) {
            return "Stage";
        }
        if (w instanceof ContextMenu) {
            return "ContextMenu";
        }
        if (w instanceof Tooltip) {
            return "Tooltip";
        }
        if (w instanceof Popup) {
            return "Popup";
        }
        return w.getClass().getSimpleName();
    }

    // ---------- Beschreibung ----------

    static boolean sichtbar(Node n) {
        if (n.getScene() == null) {
            return false;
        }
        for (Node a = n; a != null; a = a.getParent()) {
            if (!a.isVisible() || a.getOpacity() == 0) {
                return false;
            }
        }
        return true;
    }

    static String typ(Node n) {
        Class<?> k = n.getClass();
        while (k.isAnonymousClass() || k.getSimpleName().isEmpty()) {
            k = k.getSuperclass();
        }
        return k.getSimpleName();
    }

    /** Sichtbarer Text eines Knotens (ohne Kinder), oder null. */
    static String text(Node n) {
        String t = null;
        if (n instanceof Labeled l) {
            t = l.getText();
        } else if (n instanceof TextInputControl ti) {
            t = ti.getText();
        } else if (n instanceof Text tx) {
            t = tx.getText();
        } else if (n instanceof ComboBoxBase<?> cb && cb.getValue() != null) {
            t = textVonWert(cb, cb.getValue());
        } else if (n instanceof ChoiceBox<?> ch && ch.getValue() != null) {
            t = String.valueOf(ch.getValue());
        }
        if (t != null) {
            t = t.replaceAll("[\\uE000-\\uF8FF]", "");
        }
        return t == null || t.isBlank() ? null : t.strip();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static String textVonWert(Object control, Object wert) {
        if (control instanceof ComboBox cb && cb.getConverter() != null) {
            try {
                return cb.getConverter().toString(wert);
            } catch (RuntimeException ignored) {
                // Bosch-Konverter erwarten manchmal eigene Typen
            }
        }
        if (control instanceof ChoiceBox cb && cb.getConverter() != null) {
            return cb.getConverter().toString(wert);
        }
        return String.valueOf(wert);
    }

    static boolean interaktiv(Node n) {
        return n instanceof ButtonBase || n instanceof TextInputControl || n instanceof ComboBoxBase
                || n instanceof ChoiceBox || n instanceof ListView || n instanceof TableView || n instanceof TreeView
                || n instanceof Slider || n instanceof Spinner
                || n.getOnMouseClicked() != null || n.getOnMousePressed() != null || n.getOnMouseReleased() != null
                || n.getCursor() == Cursor.HAND || typ(n).endsWith("Button") || hatFire(n.getClass());
    }

    private static final Map<Class<?>, Boolean> mitFire = new ConcurrentHashMap<>();

    /** Bosch-Bedienelemente ohne ButtonBase (z. B. StartTile) haben eine öffentliche fire()-Methode. */
    static boolean hatFire(Class<?> k) {
        return mitFire.computeIfAbsent(k, c -> {
            try {
                return c.getMethod("fire").getParameterCount() == 0;
            } catch (NoSuchMethodException e) {
                return false;
            }
        });
    }

    static Bounds rahmen(Node n) {
        return n.localToScene(n.getBoundsInLocal());
    }

    /** Eine Zeile: [ref] Typ #id "Text" @x,y BxH und Zustände. */
    static String zeile(Node n) {
        StringBuilder sb = new StringBuilder();
        sb.append('[').append(ref(n)).append("] ").append(typ(n));
        if (n.getId() != null && !n.getId().isBlank()) {
            sb.append(" #").append(n.getId());
        }
        String t = text(n);
        if (t != null) {
            sb.append(" \"").append(kurz(t, 120)).append('"');
        } else if (interaktiv(n) && rahmen(n).getWidth() < 600) {
            String innen = beschriftung(n);
            if (innen != null) {
                sb.append(" \"").append(kurz(innen, 80)).append("\"(innen)");
            }
        }
        if (n instanceof TextInputControl ti && ti.getPromptText() != null && !ti.getPromptText().isBlank()) {
            sb.append(" Hinweis=\"").append(kurz(ti.getPromptText(), 60)).append('"');
        }
        Bounds b = rahmen(n);
        sb.append(String.format(Locale.ROOT, " @%.0f,%.0f %.0fx%.0f", b.getMinX(), b.getMinY(), b.getWidth(), b.getHeight()));
        List<String> z = new ArrayList<>();
        if (interaktiv(n)) {
            z.add("klickbar");
        }
        if (n.isDisabled()) {
            z.add("deaktiviert");
        }
        if (n.isFocused()) {
            z.add("fokus");
        }
        if (n instanceof CheckBox cb) {
            z.add(cb.isSelected() ? "angehakt" : "nicht angehakt");
        } else if (n instanceof Toggle tg) {
            z.add(tg.isSelected() ? "gewählt" : "nicht gewählt");
        }
        Scene s = n.getScene();
        if (s != null && (b.getMaxX() <= 0 || b.getMaxY() <= 0 || b.getMinX() >= s.getWidth() || b.getMinY() >= s.getHeight())) {
            z.add("außerhalb");
        } else if (s != null && b.getMinX() >= 0 && b.getMaxX() > s.getWidth() + 10) {
            z.add("rechts abgeschnitten");
        }
        if (!z.isEmpty()) {
            sb.append(" (").append(String.join(", ", z)).append(')');
        }
        return sb.toString();
    }

    /** Texte der Kinder eines klickbaren Elements ohne eigenen Text (z. B. Bosch-Knöpfe mit innerem BdText). */
    static String beschriftung(Node n) {
        if (!(n instanceof Parent p)) {
            return null;
        }
        List<String> l = new ArrayList<>();
        for (Node k : alle(p)) {
            String t = k == n ? null : text(k);
            if (t != null && sichtbar(k)) {
                l.add(t);
                if (l.size() == 3) {
                    break;
                }
            }
        }
        return l.isEmpty() ? null : String.join(" | ", l);
    }

    static String kurz(String s, int max) {
        s = s.replace('\n', ' ').replace('"', '\'');
        return s.length() <= max ? s : s.substring(0, max - 1) + "…";
    }

    /** Kinder, in die wir hineinsehen (Interna von Labeled/Textfeldern sind nur Skin-Teile). */
    static List<Node> kinder(Node n) {
        if (n instanceof Labeled || n instanceof TextInputControl || n instanceof ComboBoxBase || !(n instanceof Parent p)) {
            return List.of();
        }
        return p.getChildrenUnmodifiable();
    }

    // ---------- Baum und Suche ----------

    static String baum(Node wurzel, int maxTiefe, boolean nurInteraktiv, boolean alle, int maxKnoten) {
        StringBuilder sb = new StringBuilder();
        int[] anzahl = {0};
        baum(wurzel, 0, 0, maxTiefe, nurInteraktiv, alle, maxKnoten, sb, anzahl);
        if (anzahl[0] >= maxKnoten) {
            sb.append("… gekürzt nach ").append(maxKnoten).append(" Knoten (max_nodes erhöhen oder mit ref einen Teilbaum wählen)\n");
        }
        return sb.toString();
    }

    private static void baum(Node n, int ebene, int tiefe, int maxTiefe, boolean nurInteraktiv, boolean alle, int max,
                             StringBuilder sb, int[] anzahl) {
        if (anzahl[0] >= max || !n.isVisible()) {
            return;
        }
        boolean zeigen;
        if (alle || ebene == 0) {
            zeigen = true;
        } else if (nurInteraktiv) {
            zeigen = interaktiv(n);
        } else {
            zeigen = interaktiv(n) || text(n) != null || (n.getId() != null && !n.getId().isBlank());
        }
        int naechste = ebene;
        if (zeigen) {
            sb.append("  ".repeat(ebene)).append(zeile(n)).append('\n');
            anzahl[0]++;
            naechste = ebene + 1;
        }
        if (tiefe >= maxTiefe) {
            return;
        }
        for (Node k : kinder(n)) {
            baum(k, naechste, tiefe + 1, maxTiefe, nurInteraktiv, alle, max, sb, anzahl);
        }
    }

    static List<Node> alle(Node wurzel) {
        List<Node> l = new ArrayList<>();
        Deque<Node> stapel = new ArrayDeque<>();
        stapel.push(wurzel);
        while (!stapel.isEmpty()) {
            Node n = stapel.pop();
            if (!n.isVisible()) {
                continue;
            }
            l.add(n);
            List<Node> k = kinder(n);
            for (int i = k.size() - 1; i >= 0; i--) {
                stapel.push(k.get(i));
            }
        }
        return l;
    }

    /** Wurzeln aller offenen Fenster, Hauptfenster zuerst; Popups (Menüs, Listen) zuletzt. */
    static List<Node> wurzeln() {
        List<Node> l = new ArrayList<>();
        Window haupt = hauptfenster();
        l.add(haupt.getScene().getRoot());
        for (Window w : fenster()) {
            if (w != haupt) {
                l.add(w.getScene().getRoot());
            }
        }
        return l;
    }

    /** Sucht sichtbare Knoten. text: Teiltext (ohne Groß/klein), exakt: ganzer Text. */
    static List<Node> suche(String text, boolean exakt, String id, String typ, boolean nurInteraktiv, Node wurzel) {
        List<Node> treffer = new ArrayList<>();
        List<Node> quellen = wurzel != null ? List.of(wurzel) : wurzeln();
        String t = text == null ? null : text.strip().toLowerCase(Locale.ROOT);
        for (Node w : quellen) {
            for (Node n : alle(w)) {
                if (!sichtbar(n)) {
                    continue;
                }
                if (nurInteraktiv && !interaktiv(n)) {
                    continue;
                }
                if (id != null && !id.equals(n.getId())) {
                    continue;
                }
                if (typ != null && !typ(n).toLowerCase(Locale.ROOT).contains(typ.toLowerCase(Locale.ROOT))) {
                    continue;
                }
                if (t != null) {
                    String nt = text(n);
                    if (nt == null) {
                        continue;
                    }
                    nt = nt.toLowerCase(Locale.ROOT);
                    if (exakt ? !nt.equals(t) : !nt.contains(t)) {
                        continue;
                    }
                }
                treffer.add(n);
            }
        }
        return treffer;
    }

    /** Bester Knoten zu einem Text: exakter Text vor Teiltext, klickbar vor nicht klickbar, innerhalb des Fensters. */
    static Node knotenMitText(String text) {
        List<Node> exakt = suche(text, true, null, null, false, null);
        List<Node> l = exakt.isEmpty() ? suche(text, false, null, null, false, null) : exakt;
        if (l.isEmpty()) {
            throw new IllegalArgumentException("Kein sichtbarer Knoten mit Text '" + text + "'. Mit get_text oder find nachsehen.");
        }
        l.sort(Comparator.comparingInt((Node n) -> klickbarAuf(n) != null ? 0 : 1)
                .thenComparingInt(n -> imFenster(n) ? 0 : 1)
                .thenComparingInt(n -> n.isDisabled() ? 1 : 0));
        return l.get(0);
    }

    static boolean imFenster(Node n) {
        Bounds b = rahmen(n);
        Scene s = n.getScene();
        return b.getMaxX() > 0 && b.getMaxY() > 0 && b.getMinX() < s.getWidth() && b.getMinY() < s.getHeight();
    }

    /** Der Knoten selbst oder der nächste klickbare Vorfahre (höchstens 6 Ebenen). */
    static Node klickbarAuf(Node n) {
        Node a = n;
        for (int i = 0; a != null && i < 6; i++, a = a.getParent()) {
            if (interaktiv(a)) {
                return a;
            }
        }
        return null;
    }

    /** Tiefster sichtbarer, nicht mausdurchlässiger Knoten an Szenen-Koordinaten. */
    static Node knotenBei(Node n, double x, double y) {
        if (!n.isVisible() || n.isMouseTransparent()) {
            return null;
        }
        List<Node> k = n instanceof Parent p ? p.getChildrenUnmodifiable() : List.of();
        for (int i = k.size() - 1; i >= 0; i--) {
            Node r = knotenBei(k.get(i), x, y);
            if (r != null) {
                return r;
            }
        }
        Point2D lokal = n.sceneToLocal(x, y);
        return lokal != null && n.contains(lokal) ? n : null;
    }

    // ---------- Aktionen ----------

    /** Klickt auf n: Knöpfe über fire(), alles andere mit echten Maus-Ereignissen in der Mitte. */
    static String klick(Node n, int anzahl, MouseButton taste) {
        if (!sichtbar(n)) {
            throw new IllegalStateException("Knoten ist nicht sichtbar: " + zeile(n));
        }
        if (n.isDisabled()) {
            throw new IllegalStateException("Knoten ist deaktiviert: " + zeile(n));
        }
        Node knopf = klickbarAuf(n);
        if (knopf instanceof ButtonBase bb && anzahl == 1 && taste == MouseButton.PRIMARY) {
            bb.fire();
            return "fire() auf " + zeile(bb);
        }
        Bounds b = rahmen(n);
        double x = b.getCenterX();
        double y = b.getCenterY();
        // wie eine echte Maus: das oberste Element an der Stelle bekommt den Klick
        Node oben = knotenBei(n.getScene().getRoot(), x, y);
        Node ziel;
        String hinweis = "";
        if (oben != null && istIn(oben, n)) {
            ziel = oben;
        } else if (oben == null || istIn(n, oben)) {
            ziel = Objects.requireNonNullElse(knotenBei(n, x, y), n);
        } else {
            ziel = oben;
            hinweis = "\nACHTUNG: Das Ziel war verdeckt, geklickt wurde das darüberliegende Element.";
        }
        maus(ziel, x, y, anzahl, taste);
        return "Mausklick auf " + zeile(ziel) + (ziel != n ? " (Ziel: " + ref(n) + ")" : "") + hinweis;
    }

    /** true, wenn k gleich a ist oder in a liegt. */
    static boolean istIn(Node k, Node a) {
        for (Node p = k; p != null; p = p.getParent()) {
            if (p == a) {
                return true;
            }
        }
        return false;
    }

    /** Kurzer Fingerabdruck der sichtbaren Oberfläche, um Änderungen nach einer Aktion zu erkennen. */
    static String zustand() {
        StringBuilder sb = new StringBuilder();
        for (Window w : fenster()) {
            sb.append(fensterArt(w)).append(ansichten(w.getScene().getRoot()));
            for (Node n : alle(w.getScene().getRoot())) {
                String t = text(n);
                if (t != null && sichtbar(n)) {
                    sb.append(t.hashCode()).append(',');
                }
                if (n instanceof Toggle tg && tg.isSelected() || n instanceof CheckBox cb && cb.isSelected()) {
                    sb.append('s').append(ref(n));
                }
                if (n.isDisabled()) {
                    sb.append('d');
                }
            }
        }
        return sb.toString();
    }

    static String klickBei(Window w, double x, double y, int anzahl, MouseButton taste) {
        Node ziel = knotenBei(w.getScene().getRoot(), x, y);
        if (ziel == null) {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Bei %.0f,%.0f liegt kein klickbarer Knoten.", x, y));
        }
        maus(ziel, x, y, anzahl, taste);
        return "Mausklick bei " + Math.round(x) + "," + Math.round(y) + " auf " + zeile(ziel);
    }

    private static void maus(Node ziel, double x, double y, int anzahl, MouseButton taste) {
        Point2D bildschirm = ziel.localToScreen(ziel.sceneToLocal(x, y));
        double sx = bildschirm == null ? x : bildschirm.getX();
        double sy = bildschirm == null ? y : bildschirm.getY();
        PickResult pick = new PickResult(ziel, x, y);
        boolean p = taste == MouseButton.PRIMARY;
        boolean s = taste == MouseButton.SECONDARY;
        boolean m = taste == MouseButton.MIDDLE;
        Event.fireEvent(ziel, new MouseEvent(MouseEvent.MOUSE_MOVED, x, y, sx, sy, MouseButton.NONE, 0,
                false, false, false, false, false, false, false, true, false, true, pick));
        for (int i = 1; i <= anzahl; i++) {
            Event.fireEvent(ziel, new MouseEvent(MouseEvent.MOUSE_PRESSED, x, y, sx, sy, taste, i,
                    false, false, false, false, p, m, s, true, s, true, pick));
            Event.fireEvent(ziel, new MouseEvent(MouseEvent.MOUSE_RELEASED, x, y, sx, sy, taste, i,
                    false, false, false, false, false, false, false, true, false, true, pick));
            Event.fireEvent(ziel, new MouseEvent(MouseEvent.MOUSE_CLICKED, x, y, sx, sy, taste, i,
                    false, false, false, false, false, false, false, true, false, true, pick));
        }
    }

    static TextInputControl textfeld(Node n) {
        if (n instanceof TextInputControl t) {
            return t;
        }
        if (n instanceof ComboBoxBase<?> cb && cb.isEditable()) {
            if (cb instanceof ComboBox<?> c) {
                return c.getEditor();
            }
            if (cb instanceof DatePicker d) {
                return d.getEditor();
            }
        }
        if (n instanceof Spinner<?> sp && sp.isEditable()) {
            return sp.getEditor();
        }
        for (Node k : alle(n)) {
            if (k instanceof TextInputControl t && sichtbar(k)) {
                return t;
            }
        }
        return null;
    }

    static void taste(Node ziel, KeyCode code, boolean shift, boolean ctrl, boolean alt, boolean meta) {
        Event.fireEvent(ziel, new KeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.CHAR_UNDEFINED, "", code, shift, ctrl, alt, meta));
        String zeichen = switch (code) {
            case ENTER -> "\r";
            case TAB -> "\t";
            case SPACE -> " ";
            default -> code.isLetterKey() || code.isDigitKey() ? (shift ? code.getChar() : code.getChar().toLowerCase(Locale.ROOT)) : null;
        };
        if (zeichen != null && !ctrl && !meta) {
            Event.fireEvent(ziel, new KeyEvent(KeyEvent.KEY_TYPED, zeichen, zeichen, KeyCode.UNDEFINED, shift, ctrl, alt, meta));
        }
        Event.fireEvent(ziel, new KeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.CHAR_UNDEFINED, "", code, shift, ctrl, alt, meta));
    }

    static ScrollPane scrollbereich(Node n) {
        for (Node a = n; a != null; a = a.getParent()) {
            if (a instanceof ScrollPane sp) {
                return sp;
            }
        }
        return null;
    }

    /** Scrollt alle umgebenden ScrollPanes so, dass n sichtbar wird. */
    static void sichtbarMachen(Node n) {
        for (ScrollPane sp = scrollbereich(n.getParent()); sp != null; sp = scrollbereich(sp.getParent())) {
            Node inhalt = sp.getContent();
            if (inhalt == null) {
                continue;
            }
            Bounds b = inhalt.sceneToLocal(rahmen(n));
            Bounds ganz = inhalt.getLayoutBounds();
            Bounds sicht = sp.getViewportBounds();
            double frei = ganz.getHeight() - sicht.getHeight();
            if (frei > 0) {
                double ziel = Math.max(0, Math.min(frei, b.getMinY() - (sicht.getHeight() - b.getHeight()) / 2));
                sp.setVvalue(sp.getVmin() + (sp.getVmax() - sp.getVmin()) * ziel / frei);
            }
            double freiH = ganz.getWidth() - sicht.getWidth();
            if (freiH > 0) {
                double ziel = Math.max(0, Math.min(freiH, b.getMinX() - (sicht.getWidth() - b.getWidth()) / 2));
                sp.setHvalue(sp.getHmin() + (sp.getHmax() - sp.getHmin()) * ziel / freiH);
            }
            sp.layout();
        }
    }

    // ---------- Bild ----------

    static byte[] bild(Node n, double skala) throws Exception {
        SnapshotParameters sp = new SnapshotParameters();
        if (skala != 1.0) {
            sp.setTransform(Transform.scale(skala, skala));
        }
        WritableImage img;
        if (n.getParent() == null && n.getScene() != null) {
            // ganze Szene: so wie der Benutzer sie sieht (inkl. Hintergrund)
            img = skala == 1.0 ? n.getScene().snapshot(null) : n.snapshot(sp, null);
        } else {
            img = n.snapshot(sp, null);
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(SwingFXUtils.fromFXImage(img, null), "png", out);
        return out.toByteArray();
    }

    /** Sichtbare Texte in Lesereihenfolge (oben→unten, links→rechts). */
    static String texte(Node wurzel, boolean mitRef) {
        List<Node> l = new ArrayList<>();
        for (Node n : alle(wurzel)) {
            if (text(n) != null && sichtbar(n) && imFenster(n)) {
                l.add(n);
            }
        }
        l.sort(Comparator.comparingDouble((Node n) -> Math.round(rahmen(n).getMinY() / 8.0)).thenComparingDouble(n -> rahmen(n).getMinX()));
        StringBuilder sb = new StringBuilder();
        for (Node n : l) {
            sb.append(text(n));
            if (mitRef) {
                sb.append("   [").append(ref(n)).append(']');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /** IDs der sichtbaren Ansichten (Knoten-ID endet auf "View"), benennt, wo man gerade ist. */
    static Set<String> ansichten(Node wurzel) {
        Set<String> s = new TreeSet<>();
        for (Node n : alle(wurzel)) {
            if (n.getId() != null && n.getId().endsWith("View") && sichtbar(n)) {
                s.add(n.getId());
            }
        }
        return s;
    }
}
