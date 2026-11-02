package bdtmcp;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Pattern;

/** Die Werkzeuge (MCP "tools"), mit denen ein KI-Agent das Tool sieht und bedient. */
final class Werkzeuge {

    /** Ergebnis eines Werkzeugs: Text und/oder Bilder. */
    record Ergebnis(List<ObjectNode> inhalt) {
    }

    @FunctionalInterface
    interface Ausfuehrung {
        Object aus(JsonNode a) throws Exception;
    }

    private record Werkzeug(String name, String titel, String beschreibung, ObjectNode schema, boolean nurLesen, Ausfuehrung aus) {
    }

    private final ObjectMapper om;
    private final Map<String, Werkzeug> werkzeuge = new LinkedHashMap<>();
    private final long start = System.currentTimeMillis();

    Werkzeuge(ObjectMapper om) {
        this.om = om;
        anlegen();
    }

    // ---------- Schnittstelle zum Server ----------

    ObjectNode liste() {
        ObjectNode r = om.createObjectNode();
        ArrayNode l = r.putArray("tools");
        for (Werkzeug w : werkzeuge.values()) {
            ObjectNode t = l.addObject();
            t.put("name", w.name);
            t.put("title", w.titel);
            t.put("description", w.beschreibung);
            t.set("inputSchema", w.schema);
            ObjectNode an = t.putObject("annotations");
            an.put("title", w.titel);
            an.put("readOnlyHint", w.nurLesen);
            an.put("destructiveHint", false);
            an.put("openWorldHint", false);
        }
        return r;
    }

    boolean gibt(String name) {
        return werkzeuge.containsKey(name);
    }

    /** Führt ein Werkzeug aus. Fehler werden als isError-Ergebnis zurückgegeben (nicht als Protokollfehler). */
    ObjectNode aufruf(String name, JsonNode argumente) {
        Werkzeug w = werkzeuge.get(name);
        ObjectNode r = om.createObjectNode();
        ArrayNode inhalt = r.putArray("content");
        JsonNode a = argumente == null || argumente.isNull() ? om.createObjectNode() : argumente;
        try {
            Object e = w.aus.aus(a);
            if (e instanceof Ergebnis erg) {
                erg.inhalt.forEach(inhalt::add);
            } else {
                inhalt.add(text(String.valueOf(e)));
            }
            r.put("isError", false);
        } catch (Exception ex) {
            String msg = ex.getMessage() != null ? ex.getMessage() : ex.toString();
            inhalt.add(text("Fehler: " + msg));
            r.put("isError", true);
        }
        return r;
    }

    // ---------- Hilfen ----------

    private ObjectNode text(String t) {
        ObjectNode n = om.createObjectNode();
        n.put("type", "text");
        n.put("text", t);
        return n;
    }

    private ObjectNode png(byte[] daten) {
        ObjectNode n = om.createObjectNode();
        n.put("type", "image");
        n.put("data", Base64.getEncoder().encodeToString(daten));
        n.put("mimeType", "image/png");
        return n;
    }

    /** Kleiner Baukasten für JSON-Schemas der Eingaben. */
    private final class Schema {
        final ObjectNode s = om.createObjectNode();
        final ObjectNode props;
        final ArrayNode pflicht;

        Schema() {
            s.put("type", "object");
            props = s.putObject("properties");
            pflicht = om.createArrayNode();
        }

        Schema feld(String name, String typ, String beschreibung) {
            ObjectNode p = props.putObject(name);
            p.put("type", typ);
            p.put("description", beschreibung);
            return this;
        }

        Schema auswahl(String name, String beschreibung, String... werte) {
            ObjectNode p = props.putObject(name);
            p.put("type", "string");
            p.put("description", beschreibung);
            ArrayNode e = p.putArray("enum");
            for (String w : werte) {
                e.add(w);
            }
            return this;
        }

        Schema liste(String name, String beschreibung) {
            ObjectNode p = props.putObject(name);
            p.put("type", "array");
            p.putObject("items").put("type", "string");
            p.put("description", beschreibung);
            return this;
        }

        Schema pflicht(String... namen) {
            for (String n : namen) {
                pflicht.add(n);
            }
            return this;
        }

        ObjectNode fertig() {
            if (!pflicht.isEmpty()) {
                s.set("required", pflicht);
            }
            s.put("additionalProperties", false);
            return s;
        }
    }

    private void neu(String name, String titel, boolean nurLesen, String beschreibung, Schema schema, Ausfuehrung aus) {
        werkzeuge.put(name, new Werkzeug(name, titel, beschreibung, schema.fertig(), nurLesen, aus));
    }

    private static String str(JsonNode a, String f) {
        JsonNode n = a.get(f);
        return n == null || n.isNull() || n.asText().isEmpty() ? null : n.asText();
    }

    private static Integer ganz(JsonNode a, String f) {
        JsonNode n = a.get(f);
        return n == null || n.isNull() ? null : n.asInt();
    }

    private static Double zahl(JsonNode a, String f) {
        JsonNode n = a.get(f);
        return n == null || n.isNull() ? null : n.asDouble();
    }

    private static boolean ja(JsonNode a, String f, boolean standard) {
        JsonNode n = a.get(f);
        return n == null || n.isNull() ? standard : n.asBoolean();
    }

    /** Knoten aus ref oder text (eines davon nötig). */
    private static Node ziel(JsonNode a) {
        String ref = str(a, "ref");
        if (ref != null) {
            return Oberflaeche.knoten(ref);
        }
        String text = str(a, "text");
        if (text != null) {
            return Oberflaeche.knotenMitText(text);
        }
        throw new IllegalArgumentException("Bitte 'ref' oder 'text' angeben.");
    }

    private static Node wurzel(JsonNode a) {
        String ref = str(a, "ref");
        return ref != null ? Oberflaeche.knoten(ref) : Oberflaeche.fenster(ganz(a, "window")).getScene().getRoot();
    }

    private static void warte(long ms) throws InterruptedException {
        Thread.sleep(ms);
    }

    /** Wartet bis zu 3 s, bis das Ziel nicht mehr wandert (Ansichten blenden animiert ein). */
    private static void stillstand(JsonNode a) throws Exception {
        String vorher = null;
        for (int i = 0; i < 20; i++) {
            String jetzt = Oberflaeche.fx(() -> {
                try {
                    Bounds b = Oberflaeche.rahmen(ziel(a));
                    return Math.round(b.getMinX()) + "," + Math.round(b.getMinY()) + "," + Math.round(b.getWidth());
                } catch (IllegalArgumentException e) {
                    return "fehlt";
                }
            });
            if (jetzt.equals(vorher)) {
                return;
            }
            vorher = jetzt;
            warte(150);
        }
    }

    // ---------- Die Werkzeuge ----------

    private void anlegen() {
        neu("app_info", "Programmzustand", true,
                "Überblick: Fenster, Größe, sichtbare Ansichten (IDs auf 'View'), Fokus, Laufzeit. Guter erster Aufruf.",
                new Schema(), a -> Oberflaeche.fx(() -> {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Bosch eBike DiagnosticTool 3 – KI-Schnittstelle (MCP) ").append(McpServer.VERSION).append('\n');
                    sb.append("Java ").append(System.getProperty("java.version")).append(", ")
                            .append(System.getProperty("os.name")).append(' ').append(System.getProperty("os.arch"))
                            .append(", PID ").append(ProcessHandle.current().pid())
                            .append(", läuft seit ").append(ManagementFactory.getRuntimeMXBean().getUptime() / 1000).append(" s\n");
                    List<Window> f = Oberflaeche.fenster();
                    sb.append("Offene Fenster: ").append(f.size()).append('\n');
                    Window h = Oberflaeche.hauptfenster();
                    Scene s = h.getScene();
                    sb.append(String.format(Locale.ROOT, "Hauptfenster: \"%s\" %.0fx%.0f bei %.0f,%.0f, Inhalt %.0fx%.0f%s%n",
                            h instanceof Stage st ? st.getTitle() : "", h.getWidth(), h.getHeight(), h.getX(), h.getY(),
                            s.getWidth(), s.getHeight(), h instanceof Stage st && st.isMaximized() ? ", maximiert" : ""));
                    sb.append("Sichtbare Ansichten: ").append(Oberflaeche.ansichten(s.getRoot())).append('\n');
                    Node fokus = s.getFocusOwner();
                    sb.append("Fokus: ").append(fokus == null ? "-" : Oberflaeche.zeile(fokus)).append('\n');
                    return sb.toString();
                }));

        neu("list_windows", "Fenster auflisten", true,
                "Alle offenen Fenster (Hauptfenster, Dialoge, Menüs, Auswahllisten) mit Index für den Parameter 'window'.",
                new Schema(), a -> Oberflaeche.fx(() -> {
                    StringBuilder sb = new StringBuilder();
                    List<Window> l = Oberflaeche.fenster();
                    Window h = Oberflaeche.hauptfenster();
                    for (int i = 0; i < l.size(); i++) {
                        Window w = l.get(i);
                        sb.append(String.format(Locale.ROOT, "%d: %s%s \"%s\" %.0fx%.0f bei %.0f,%.0f%s%s%n", i,
                                Oberflaeche.fensterArt(w), w == h ? " (Hauptfenster)" : "",
                                w instanceof Stage st && st.getTitle() != null ? st.getTitle() : "",
                                w.getWidth(), w.getHeight(), w.getX(), w.getY(), w.isFocused() ? ", aktiv" : "",
                                w.getScene().getRoot().getId() != null ? ", Wurzel #" + w.getScene().getRoot().getId() : ""));
                    }
                    return sb.toString();
                }));

        neu("set_window", "Fenster einstellen", false,
                "Größe, Lage oder Zustand eines Fensters ändern (z. B. zum Prüfen kleiner Bildschirme).",
                new Schema().feld("window", "integer", "Fenster-Index aus list_windows (Standard: Hauptfenster)")
                        .feld("width", "number", "Breite in Punkten").feld("height", "number", "Höhe in Punkten")
                        .feld("x", "number", "linke Kante").feld("y", "number", "obere Kante")
                        .feld("maximized", "boolean", "maximieren / zurücksetzen")
                        .feld("to_front", "boolean", "nach vorne holen"),
                a -> {
                    String r = Oberflaeche.fx(() -> {
                        Window w = Oberflaeche.fenster(ganz(a, "window"));
                        if (w instanceof Stage st && a.has("maximized")) {
                            st.setMaximized(ja(a, "maximized", false));
                        }
                        if (w instanceof Stage st && (a.has("width") || a.has("height")) && st.isMaximized()) {
                            st.setMaximized(false);
                        }
                        if (zahl(a, "width") != null) {
                            w.setWidth(zahl(a, "width"));
                        }
                        if (zahl(a, "height") != null) {
                            w.setHeight(zahl(a, "height"));
                        }
                        if (zahl(a, "x") != null) {
                            w.setX(zahl(a, "x"));
                        }
                        if (zahl(a, "y") != null) {
                            w.setY(zahl(a, "y"));
                        }
                        if (ja(a, "to_front", false) && w instanceof Stage st) {
                            st.toFront();
                        }
                        return "ok";
                    });
                    warte(300);
                    return Oberflaeche.fx(() -> {
                        Window w = Oberflaeche.fenster(ganz(a, "window"));
                        String grenze = w instanceof Stage st && (zahl(a, "width") != null && zahl(a, "width") < st.getMinWidth()
                                || zahl(a, "height") != null && zahl(a, "height") < st.getMinHeight())
                                ? String.format(Locale.ROOT, " (Mindestgröße des Programms: %.0fx%.0f)", st.getMinWidth(), st.getMinHeight()) : "";
                        return String.format(Locale.ROOT, "%s: jetzt %.0fx%.0f bei %.0f,%.0f%s", r, w.getWidth(), w.getHeight(), w.getX(), w.getY(), grenze);
                    });
                });

        neu("screenshot", "Bildschirmfoto", true,
                "PNG des Fensters (so wie es der Benutzer sieht) oder nur eines Knotens (ref). Koordinaten im Bild "
                        + "entsprechen bei scale=1 den @x,y-Angaben aus ui_tree/find.",
                new Schema().feld("window", "integer", "Fenster-Index (Standard: Hauptfenster)")
                        .feld("ref", "string", "nur diesen Knoten aufnehmen")
                        .feld("scale", "number", "Verkleinerung 0.1–2 (Standard 1; 0.5 spart Platz)")
                        .feld("save_to", "string", "optional zusätzlich als Datei speichern (absoluter Pfad)"),
                a -> {
                    double skala = Math.max(0.1, Math.min(2.0, Optional.ofNullable(zahl(a, "scale")).orElse(1.0)));
                    byte[] png = Oberflaeche.fx(() -> Oberflaeche.bild(wurzel(a), skala));
                    List<ObjectNode> l = new ArrayList<>();
                    l.add(png(png));
                    String ziel = str(a, "save_to");
                    if (ziel != null) {
                        Files.write(Path.of(ziel), png);
                        l.add(text("gespeichert: " + ziel));
                    }
                    return new Ergebnis(l);
                });

        neu("ui_tree", "Oberflächen-Baum", true,
                "Sichtbare Bedienelemente als eingerückter Baum: [ref] Typ #id \"Text\" @x,y BreitexHöhe (Zustände). "
                        + "Mit den refs arbeiten click, type_text, select, inspect usw. Standard: nur Knoten mit Text, ID oder "
                        + "Klick-Funktion. Große Ansichten: mit ref einen Teilbaum wählen.",
                new Schema().feld("window", "integer", "Fenster-Index (Standard: Hauptfenster)")
                        .feld("ref", "string", "Teilbaum ab diesem Knoten")
                        .feld("interactive_only", "boolean", "nur klickbare/eingebbare Elemente")
                        .feld("all_nodes", "boolean", "wirklich alle Knoten (auch reine Layout-Container)")
                        .feld("max_depth", "integer", "maximale Tiefe (Standard 60)")
                        .feld("max_nodes", "integer", "maximale Zeilen (Standard 400)"),
                a -> Oberflaeche.fx(() -> Oberflaeche.baum(wurzel(a),
                        Optional.ofNullable(ganz(a, "max_depth")).orElse(60), ja(a, "interactive_only", false),
                        ja(a, "all_nodes", false), Optional.ofNullable(ganz(a, "max_nodes")).orElse(400))));

        neu("find", "Elemente suchen", true,
                "Sucht sichtbare Elemente in allen Fenstern nach Text (Teiltext, ohne Groß/klein), ID oder Typ.",
                new Schema().feld("text", "string", "gesuchter Text").feld("exact", "boolean", "ganzer Text muss passen")
                        .feld("id", "string", "fx:id / Knoten-ID").feld("type", "string", "Typname, z. B. Button, TextField, BdButton")
                        .feld("interactive_only", "boolean", "nur klickbare Elemente")
                        .feld("limit", "integer", "höchstens so viele Treffer (Standard 50)"),
                a -> Oberflaeche.fx(() -> {
                    List<Node> l = Oberflaeche.suche(str(a, "text"), ja(a, "exact", false), str(a, "id"), str(a, "type"),
                            ja(a, "interactive_only", false), null);
                    int max = Optional.ofNullable(ganz(a, "limit")).orElse(50);
                    StringBuilder sb = new StringBuilder(l.size() + " Treffer\n");
                    l.stream().limit(max).forEach(n -> sb.append(Oberflaeche.zeile(n)).append('\n'));
                    return sb.toString();
                }));

        neu("inspect", "Element untersuchen", true,
                "Alle Details eines Elements: Klassen, CSS-Klassen, Größen (min/pref/max), Lage, Eltern-Kette, Kinder.",
                new Schema().feld("ref", "string", "Knoten").feld("text", "string", "alternativ: Knoten mit diesem Text"),
                a -> Oberflaeche.fx(() -> {
                    Node n = ziel(a);
                    StringBuilder sb = new StringBuilder(Oberflaeche.zeile(n)).append('\n');
                    List<String> klassen = new ArrayList<>();
                    for (Class<?> k = n.getClass(); k != null && k != Object.class; k = k.getSuperclass()) {
                        klassen.add(k.getName());
                    }
                    sb.append("Klassen: ").append(String.join(" < ", klassen)).append('\n');
                    sb.append("CSS-Klassen: ").append(n.getStyleClass()).append(", Pseudo: ").append(n.getPseudoClassStates()).append('\n');
                    if (n.getStyle() != null && !n.getStyle().isBlank()) {
                        sb.append("Stil: ").append(n.getStyle()).append('\n');
                    }
                    Bounds b = Oberflaeche.rahmen(n);
                    sb.append(String.format(Locale.ROOT, "Szene: %.1f,%.1f – %.1f,%.1f (%.1fx%.1f)%n", b.getMinX(), b.getMinY(), b.getMaxX(), b.getMaxY(), b.getWidth(), b.getHeight()));
                    if (n instanceof Region r) {
                        sb.append(String.format(Locale.ROOT, "Breite min/pref/max: %.1f / %.1f / %.1f (gesetzt: %.1f / %.1f / %.1f)%n",
                                r.minWidth(-1), r.prefWidth(-1), r.maxWidth(-1), r.getMinWidth(), r.getPrefWidth(), r.getMaxWidth()));
                        sb.append(String.format(Locale.ROOT, "Höhe  min/pref/max: %.1f / %.1f / %.1f%n", r.minHeight(-1), r.prefHeight(-1), r.maxHeight(-1)));
                    }
                    sb.append("sichtbar=").append(Oberflaeche.sichtbar(n)).append(", deaktiviert=").append(n.isDisabled())
                            .append(", managed=").append(n.isManaged()).append(", fokussierbar=").append(n.isFocusTraversable()).append('\n');
                    if (n instanceof Control c && c.getTooltip() != null) {
                        sb.append("Tooltip: ").append(c.getTooltip().getText()).append('\n');
                    }
                    sb.append("Eltern:\n");
                    int i = 0;
                    for (Node p = n.getParent(); p != null && i < 12; p = p.getParent(), i++) {
                        sb.append("  ").append(Oberflaeche.zeile(p)).append('\n');
                    }
                    if (n instanceof Parent p) {
                        sb.append("Kinder: ").append(p.getChildrenUnmodifiable().size()).append('\n');
                        p.getChildrenUnmodifiable().stream().limit(30).forEach(k -> sb.append("  ").append(Oberflaeche.zeile(k)).append('\n'));
                    }
                    return sb.toString();
                }));

        neu("get_text", "Text lesen", true,
                "Alle sichtbaren Texte eines Fensters oder Teilbaums in Lesereihenfolge, je mit ref.",
                new Schema().feld("window", "integer", "Fenster-Index (Standard: Hauptfenster)")
                        .feld("ref", "string", "nur dieser Teilbaum").feld("with_refs", "boolean", "refs anhängen (Standard ja)"),
                a -> Oberflaeche.fx(() -> Oberflaeche.texte(wurzel(a), ja(a, "with_refs", true))));

        neu("click", "Klicken", false,
                "Klickt auf ein Element (ref oder sichtbarer Text) oder auf Koordinaten x,y im Fenster. Knöpfe werden "
                        + "ausgelöst, andere Elemente bekommen echte Maus-Ereignisse. Danach kurz warten (wait_ms).",
                new Schema().feld("ref", "string", "Knoten aus ui_tree/find").feld("text", "string", "alternativ: sichtbarer Text")
                        .feld("x", "number", "alternativ: x im Fenster").feld("y", "number", "alternativ: y im Fenster")
                        .feld("window", "integer", "Fenster für x,y (Standard: Hauptfenster)")
                        .auswahl("button", "Maustaste (Standard primary)", "primary", "secondary", "middle")
                        .feld("double", "boolean", "Doppelklick")
                        .feld("scroll_into_view", "boolean", "vorher in den sichtbaren Bereich scrollen (Standard ja)")
                        .feld("wait_ms", "integer", "danach warten (Standard 400)"),
                a -> {
                    MouseButton taste = switch (Optional.ofNullable(str(a, "button")).orElse("primary")) {
                        case "secondary" -> MouseButton.SECONDARY;
                        case "middle" -> MouseButton.MIDDLE;
                        default -> MouseButton.PRIMARY;
                    };
                    int anzahl = ja(a, "double", false) ? 2 : 1;
                    if (str(a, "ref") != null || str(a, "text") != null) {
                        stillstand(a);
                    }
                    String vorher = Oberflaeche.fx(Oberflaeche::zustand);
                    String r = Oberflaeche.fx(() -> {
                        if (zahl(a, "x") != null && zahl(a, "y") != null && str(a, "ref") == null && str(a, "text") == null) {
                            return Oberflaeche.klickBei(Oberflaeche.fenster(ganz(a, "window")), zahl(a, "x"), zahl(a, "y"), anzahl, taste);
                        }
                        Node n = ziel(a);
                        if (ja(a, "scroll_into_view", true) && !Oberflaeche.imFenster(n)) {
                            Oberflaeche.sichtbarMachen(n);
                        }
                        return Oberflaeche.klick(n, anzahl, taste);
                    });
                    warte(Optional.ofNullable(ganz(a, "wait_ms")).orElse(400));
                    String nachher = Oberflaeche.fx(Oberflaeche::zustand);
                    String ansichten = Oberflaeche.fx(() -> Oberflaeche.ansichten(Oberflaeche.hauptfenster().getScene().getRoot()).toString());
                    return r + (vorher.equals(nachher)
                            ? "\nKeine sichtbare Änderung. Evtl. lädt das Programm noch – kurz warten und erneut klicken."
                            : "\nOberfläche hat sich geändert. Ansichten jetzt: " + ansichten);
                });

        neu("type_text", "Text eingeben", false,
                "Schreibt Text in ein Eingabefeld (ref/text des Feldes oder das Feld mit Fokus). Ersetzt den Inhalt, "
                        + "außer append=true. Mit enter=true danach Enter drücken.",
                new Schema().feld("value", "string", "einzugebender Text").feld("ref", "string", "Eingabefeld")
                        .feld("text", "string", "alternativ: Feld über sichtbaren Text/Hinweis finden")
                        .feld("append", "boolean", "anhängen statt ersetzen").feld("enter", "boolean", "danach Enter")
                        .pflicht("value"),
                a -> {
                    String r = Oberflaeche.fx(() -> {
                        Node n;
                        if (str(a, "ref") != null || str(a, "text") != null) {
                            n = ziel(a);
                        } else {
                            n = Oberflaeche.hauptfenster().getScene().getFocusOwner();
                            if (n == null) {
                                throw new IllegalArgumentException("Kein Feld mit Fokus – bitte 'ref' angeben.");
                            }
                        }
                        TextInputControl feld = Oberflaeche.textfeld(n);
                        if (feld == null) {
                            throw new IllegalArgumentException("Kein Eingabefeld: " + Oberflaeche.zeile(n));
                        }
                        if (!feld.isEditable() || feld.isDisabled()) {
                            throw new IllegalStateException("Feld ist nicht bearbeitbar: " + Oberflaeche.zeile(feld));
                        }
                        feld.requestFocus();
                        String wert = str(a, "value") == null ? "" : a.get("value").asText();
                        if (ja(a, "append", false)) {
                            feld.end();
                            feld.insertText(feld.getCaretPosition(), wert);
                        } else {
                            feld.setText(wert);
                        }
                        feld.end();
                        if (ja(a, "enter", false)) {
                            Oberflaeche.taste(feld, KeyCode.ENTER, false, false, false, false);
                        }
                        return "eingegeben in " + Oberflaeche.zeile(feld);
                    });
                    warte(200);
                    return r;
                });

        neu("press_key", "Taste drücken", false,
                "Drückt eine Taste (JavaFX-KeyCode wie ENTER, TAB, ESCAPE, DOWN, A, DIGIT1, F5) am Element mit Fokus "
                        + "oder an ref. Modifier: shift, ctrl, alt, meta.",
                new Schema().feld("key", "string", "KeyCode-Name").feld("ref", "string", "Ziel (Standard: Fokus)")
                        .liste("modifiers", "z. B. [\"shift\"], [\"meta\"]").feld("repeat", "integer", "wie oft (Standard 1)")
                        .pflicht("key"),
                a -> {
                    KeyCode code;
                    try {
                        code = KeyCode.valueOf(str(a, "key").toUpperCase(Locale.ROOT));
                    } catch (IllegalArgumentException e) {
                        throw new IllegalArgumentException("Unbekannte Taste '" + str(a, "key") + "' (JavaFX-KeyCode-Namen, z. B. ENTER, TAB, ESCAPE, DOWN, A).");
                    }
                    Set<String> mod = new HashSet<>();
                    if (a.has("modifiers")) {
                        a.get("modifiers").forEach(m -> mod.add(m.asText().toLowerCase(Locale.ROOT)));
                    }
                    KeyCode c = code;
                    int wie = Math.max(1, Optional.ofNullable(ganz(a, "repeat")).orElse(1));
                    String r = Oberflaeche.fx(() -> {
                        Node n = str(a, "ref") != null ? Oberflaeche.knoten(str(a, "ref")) : Oberflaeche.hauptfenster().getScene().getFocusOwner();
                        if (n == null) {
                            n = Oberflaeche.hauptfenster().getScene().getRoot();
                        }
                        for (int i = 0; i < wie; i++) {
                            Oberflaeche.taste(n, c, mod.contains("shift"), mod.contains("ctrl") || mod.contains("control"),
                                    mod.contains("alt"), mod.contains("meta") || mod.contains("cmd"));
                        }
                        Node fokus = n.getScene() == null ? null : n.getScene().getFocusOwner();
                        return c + " gedrückt an " + Oberflaeche.zeile(n) + (fokus != null ? "\nFokus jetzt: " + Oberflaeche.zeile(fokus) : "");
                    });
                    warte(200);
                    return r;
                });

        neu("select", "Auswählen", false,
                "Wählt in einer Auswahlliste (ComboBox, ChoiceBox, ListView, TableView) einen Eintrag nach Text oder Index, "
                        + "oder einen Reiter (TabPane). Mit checked: CheckBox, ToggleButton oder Bosch-Schalter (BdSwitch) an/aus.",
                new Schema().feld("ref", "string", "das Auswahlelement (oder ein Knoten darin)")
                        .feld("option", "string", "Eintrag-Text (Teiltext genügt)").feld("index", "integer", "alternativ: Index ab 0")
                        .feld("checked", "boolean", "für CheckBox/Toggle/BdSwitch: gewünschter Zustand")
                        .pflicht("ref"),
                a -> {
                    String r = Oberflaeche.fx(() -> auswaehlen(Oberflaeche.knoten(str(a, "ref")), str(a, "option"), ganz(a, "index"), a));
                    warte(300);
                    return r;
                });

        neu("scroll", "Scrollen", false,
                "Scrollt das ScrollPane um ein Element: ohne v/h so, dass das Element sichtbar wird; mit v/h (0–1) auf "
                        + "eine Position im nächsten umgebenden ScrollPane.",
                new Schema().feld("ref", "string", "Element (oder das ScrollPane selbst)").feld("text", "string", "alternativ: Text")
                        .feld("v", "number", "senkrecht 0 (oben) – 1 (unten)").feld("h", "number", "waagerecht 0 (links) – 1 (rechts)"),
                a -> Oberflaeche.fx(() -> {
                    Node n = ziel(a);
                    if (zahl(a, "v") == null && zahl(a, "h") == null) {
                        Oberflaeche.sichtbarMachen(n);
                        return "sichtbar gemacht: " + Oberflaeche.zeile(n);
                    }
                    ScrollPane sp = Oberflaeche.scrollbereich(n);
                    if (sp == null) {
                        throw new IllegalArgumentException("Kein ScrollPane um " + Oberflaeche.zeile(n));
                    }
                    if (zahl(a, "v") != null) {
                        sp.setVvalue(sp.getVmin() + (sp.getVmax() - sp.getVmin()) * zahl(a, "v"));
                    }
                    if (zahl(a, "h") != null) {
                        sp.setHvalue(sp.getHmin() + (sp.getHmax() - sp.getHmin()) * zahl(a, "h"));
                    }
                    return String.format(Locale.ROOT, "gescrollt: %s v=%.2f h=%.2f", Oberflaeche.zeile(sp), sp.getVvalue(), sp.getHvalue());
                }));

        neu("wait_for", "Warten auf", true,
                "Wartet, bis ein Text (oder ref) sichtbar ist – oder mit gone=true verschwunden ist. Für Ladezeiten nach Klicks.",
                new Schema().feld("text", "string", "sichtbarer Text (Teiltext)").feld("ref", "string", "alternativ: Knoten")
                        .feld("gone", "boolean", "warten bis es weg ist").feld("timeout_ms", "integer", "höchstens (Standard 10000, max 120000)"),
                a -> {
                    long bis = System.currentTimeMillis() + Math.min(120_000, Optional.ofNullable(ganz(a, "timeout_ms")).orElse(10_000));
                    boolean weg = ja(a, "gone", false);
                    while (true) {
                        String gefunden = Oberflaeche.fx(() -> {
                            if (str(a, "ref") != null) {
                                try {
                                    Node n = Oberflaeche.knoten(str(a, "ref"));
                                    return Oberflaeche.sichtbar(n) ? Oberflaeche.zeile(n) : null;
                                } catch (IllegalArgumentException e) {
                                    return null;
                                }
                            }
                            List<Node> l = Oberflaeche.suche(str(a, "text"), false, null, null, false, null);
                            return l.isEmpty() ? null : Oberflaeche.zeile(l.get(0));
                        });
                        if (weg ? gefunden == null : gefunden != null) {
                            return weg ? "verschwunden" : "gefunden: " + gefunden;
                        }
                        if (System.currentTimeMillis() > bis) {
                            throw new IllegalStateException("Zeit abgelaufen" + (weg ? ", noch da: " + gefunden : ", nicht erschienen."));
                        }
                        warte(250);
                    }
                });

        neu("read_log", "Protokoll lesen", true,
                "Letzte Zeilen aus dem Programm-Log (e-Bike_BDP.log) mit Filter, z. B. nach Fehlern nach einem Klick.",
                new Schema().feld("lines", "integer", "Anzahl Zeilen (Standard 60, max 2000)")
                        .auswahl("level", "Mindest-Stufe (nur Kopfzeilen)", "ERROR", "WARN", "INFO", "DEBUG")
                        .feld("filter", "string", "regulärer Ausdruck, nur passende Zeilen")
                        .auswahl("file", "welches Log (Standard bdp)", "bdp", "bes2"),
                a -> logLesen(Math.min(2000, Optional.ofNullable(ganz(a, "lines")).orElse(60)), str(a, "level"), str(a, "filter"),
                        "bes2".equals(str(a, "file")) ? "bes2communication.log" : "e-Bike_BDP.log"));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static String auswaehlen(Node n, String option, Integer index, JsonNode a) {
        if (a.has("checked")) {
            boolean soll = ja(a, "checked", true);
            for (Node k = n; k != null; k = k.getParent()) {
                if (k instanceof CheckBox cb) {
                    if (cb.isSelected() != soll) {
                        cb.fire();
                    }
                    return "CheckBox jetzt " + (cb.isSelected() ? "angehakt" : "nicht angehakt") + ": " + Oberflaeche.zeile(cb);
                }
                if (k instanceof ToggleButton tb) {
                    if (tb.isSelected() != soll) {
                        tb.fire();
                    }
                    return "Schalter jetzt " + (tb.isSelected() ? "an" : "aus") + ": " + Oberflaeche.zeile(tb);
                }
                // Bosch-Schalter (BdSwitch, BdRadioButton …) sind Panes mit isSelected()/setSelected(boolean)
                try {
                    var lesen = k.getClass().getMethod("isSelected");
                    var setzen = k.getClass().getMethod("setSelected", boolean.class);
                    if (lesen.getReturnType() == boolean.class) {
                        setzen.invoke(k, soll);
                        return "Schalter jetzt " + ((boolean) lesen.invoke(k) ? "an" : "aus") + ": " + Oberflaeche.zeile(k);
                    }
                } catch (ReflectiveOperationException ignored) {
                    // kein Schalter, weiter nach oben suchen
                }
            }
            throw new IllegalArgumentException("Keine CheckBox / kein Schalter: " + Oberflaeche.zeile(n));
        }
        for (Node k = n; k != null; k = k.getParent()) {
            if (k instanceof TabPane tp) {
                List<Tab> tabs = tp.getTabs();
                int i = index != null ? index : treffer(tabs.stream().map(Tab::getText).toList(), option);
                tp.getSelectionModel().select(i);
                return "Reiter gewählt: " + tabs.get(i).getText();
            }
            List items;
            SelectionModel sm;
            if (k instanceof ComboBox cb) {
                items = cb.getItems();
                sm = cb.getSelectionModel();
            } else if (k instanceof ChoiceBox cb) {
                items = cb.getItems();
                sm = cb.getSelectionModel();
            } else if (k instanceof ListView lv) {
                items = lv.getItems();
                sm = lv.getSelectionModel();
            } else if (k instanceof TableView tv) {
                items = tv.getItems();
                sm = tv.getSelectionModel();
            } else {
                continue;
            }
            Node control = k;
            List<String> texte = new ArrayList<>();
            for (Object o : items) {
                texte.add(Oberflaeche.textVonWert(control, o));
            }
            int i = index != null ? index : treffer(texte, option);
            if (i < 0 || i >= items.size()) {
                throw new IllegalArgumentException("Index " + i + " außerhalb 0.." + (items.size() - 1));
            }
            sm.select(i);
            if (k instanceof ListView lv) {
                lv.scrollTo(i);
            } else if (k instanceof TableView tv) {
                tv.scrollTo(i);
            }
            return Oberflaeche.typ(k) + ": gewählt [" + i + "] " + texte.get(i);
        }
        throw new IllegalArgumentException("Kein Auswahlelement (ComboBox, ChoiceBox, ListView, TableView, TabPane) bei " + Oberflaeche.zeile(n));
    }

    private static int treffer(List<String> texte, String option) {
        if (option == null) {
            throw new IllegalArgumentException("Bitte 'option' oder 'index' angeben. Einträge: " + texte);
        }
        String o = option.toLowerCase(Locale.ROOT);
        for (int i = 0; i < texte.size(); i++) {
            if (texte.get(i) != null && texte.get(i).equalsIgnoreCase(option)) {
                return i;
            }
        }
        for (int i = 0; i < texte.size(); i++) {
            if (texte.get(i) != null && texte.get(i).toLowerCase(Locale.ROOT).contains(o)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Eintrag '" + option + "' nicht gefunden. Einträge: " + texte);
    }

    private static final Pattern KOPF = Pattern.compile("^\\d{4}-\\d\\d-\\d\\d \\d\\d:\\d\\d:\\d\\d,\\d+ +(\\w+) ");

    private static String logLesen(int zeilen, String level, String filter, String datei) throws IOException {
        String pd = System.getenv("PROGRAMDATA");
        if (pd == null) {
            pd = System.getenv("ProgramData");
        }
        if (pd == null) {
            pd = "C:\\ProgramData";
        }
        Path p = Path.of(pd, "BoschDiagnosticTool3", "logs", datei);
        if (!Files.exists(p)) {
            throw new IOException("Log nicht gefunden: " + p);
        }
        String inhalt;
        try (RandomAccessFile f = new RandomAccessFile(p.toFile(), "r")) {
            long laenge = f.length();
            long ab = Math.max(0, laenge - 3_000_000);
            byte[] b = new byte[(int) (laenge - ab)];
            f.seek(ab);
            f.readFully(b);
            inhalt = new String(b, StandardCharsets.UTF_8);
        }
        List<String> stufen = List.of("ERROR", "WARN", "INFO", "DEBUG", "TRACE");
        int grenze = level == null ? -1 : stufen.indexOf(level);
        Pattern muster = filter == null ? null : Pattern.compile(filter);
        Deque<String> l = new ArrayDeque<>();
        for (String z : inhalt.split("\n")) {
            if (grenze >= 0) {
                var m = KOPF.matcher(z);
                if (!m.find() || stufen.indexOf(m.group(1)) < 0 || stufen.indexOf(m.group(1)) > grenze) {
                    continue;
                }
            }
            if (muster != null && !muster.matcher(z).find()) {
                continue;
            }
            l.addLast(z.length() > 600 ? z.substring(0, 600) + "…" : z);
            if (l.size() > zeilen) {
                l.removeFirst();
            }
        }
        return p + " (" + l.size() + " Zeilen)\n" + String.join("\n", l);
    }
}
