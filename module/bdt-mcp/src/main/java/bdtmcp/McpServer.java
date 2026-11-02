package bdtmcp;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/**
 * MCP-Server (Model Context Protocol) über "Streamable HTTP": JSON-RPC 2.0 per POST auf /mcp, Antworten als JSON.
 * Lauscht nur auf 127.0.0.1. Browser-Anfragen fremder Seiten werden über den Origin-Kopf abgewiesen;
 * mit BDT_MCP_TOKEN ist zusätzlich "Authorization: Bearer <token>" nötig.
 */
final class McpServer {

    static final String VERSION = "1.0.0";
    private static final List<String> PROTOKOLLE = List.of("2025-06-18", "2025-03-26", "2024-11-05");
    private static final Pattern ERLAUBTER_ORIGIN = Pattern.compile("^https?://(localhost|127\\.0\\.0\\.1|\\[::1])(:\\d+)?$");
    private static final String HINWEISE = """
            Steuerung des Bosch eBike DiagnosticTool 3 (JavaFX). Ablauf: app_info für den Überblick, screenshot zum \
            Sehen, ui_tree oder find für refs ([n12]), dann click / type_text / select / press_key mit ref. \
            Nach Aktionen mit wait_for auf das Ergebnis warten. Koordinaten (@x,y) sind Punkte im Fenster und passen \
            zu screenshot mit scale=1. Fehler des Programms zeigt read_log (level=ERROR). refs gelten, solange das \
            Element angezeigt wird; nach Ansichtswechsel neu holen.""";

    private final ObjectMapper om = new ObjectMapper();
    private final Werkzeuge werkzeuge = new Werkzeuge(om);
    private final String token;
    private HttpServer server;

    McpServer(String token) {
        this.token = token == null || token.isBlank() ? null : token;
    }

    void start(int port) throws IOException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), port), 0);
        server.createContext("/mcp", this::behandle);
        server.setExecutor(Executors.newFixedThreadPool(4, r -> {
            Thread t = new Thread(r, "mcp-http");
            t.setDaemon(true);
            return t;
        }));
        server.start();
    }

    private void behandle(HttpExchange ex) throws IOException {
        try (ex) {
            String origin = ex.getRequestHeaders().getFirst("Origin");
            if (origin != null && !ERLAUBTER_ORIGIN.matcher(origin).matches()) {
                senden(ex, 403, fehler(null, -32600, "Origin nicht erlaubt"));
                return;
            }
            if (token != null && !("Bearer " + token).equals(ex.getRequestHeaders().getFirst("Authorization"))) {
                senden(ex, 401, fehler(null, -32600, "Token fehlt oder falsch (BDT_MCP_TOKEN)"));
                return;
            }
            if (!"POST".equals(ex.getRequestMethod())) {
                // Kein Server-Sent-Events-Kanal und keine Sitzungen: GET/DELETE sind laut Protokoll dann 405
                ex.getResponseHeaders().add("Allow", "POST");
                ex.sendResponseHeaders(405, -1);
                return;
            }
            JsonNode anfrage;
            try {
                anfrage = om.readTree(ex.getRequestBody());
            } catch (IOException e) {
                senden(ex, 400, fehler(null, -32700, "Ungültiges JSON: " + e.getMessage()));
                return;
            }
            if (anfrage != null && anfrage.isArray()) {
                ArrayNode antworten = om.createArrayNode();
                for (JsonNode a : anfrage) {
                    ObjectNode r = verarbeite(a);
                    if (r != null) {
                        antworten.add(r);
                    }
                }
                if (antworten.isEmpty()) {
                    ex.sendResponseHeaders(202, -1);
                } else {
                    senden(ex, 200, antworten);
                }
                return;
            }
            ObjectNode r = anfrage == null ? fehler(null, -32600, "Leere Anfrage") : verarbeite(anfrage);
            if (r == null) {
                ex.sendResponseHeaders(202, -1);   // Benachrichtigung oder Antwort des Clients
            } else {
                senden(ex, 200, r);
            }
        } catch (RuntimeException e) {
            System.err.println("[mcp] Fehler: " + e);
        }
    }

    /** Bearbeitet eine JSON-RPC-Nachricht; null bei Benachrichtigungen. */
    private ObjectNode verarbeite(JsonNode a) {
        JsonNode id = a.get("id");
        String methode = a.path("method").asText(null);
        if (methode == null) {
            return id == null ? null : fehler(id, -32600, "Feld 'method' fehlt");
        }
        if (id == null || id.isNull()) {
            return null;
        }
        JsonNode params = a.path("params");
        try {
            ObjectNode ergebnis = switch (methode) {
                case "initialize" -> initialisieren(params);
                case "ping" -> om.createObjectNode();
                case "tools/list" -> werkzeuge.liste();
                case "tools/call" -> {
                    String name = params.path("name").asText("");
                    if (!werkzeuge.gibt(name)) {
                        yield null;
                    }
                    yield werkzeuge.aufruf(name, params.get("arguments"));
                }
                case "resources/list" -> {
                    ObjectNode r = om.createObjectNode();
                    r.putArray("resources");
                    yield r;
                }
                case "prompts/list" -> {
                    ObjectNode r = om.createObjectNode();
                    r.putArray("prompts");
                    yield r;
                }
                default -> null;
            };
            if (ergebnis == null) {
                return "tools/call".equals(methode)
                        ? fehler(id, -32602, "Unbekanntes Werkzeug: " + params.path("name").asText(""))
                        : fehler(id, -32601, "Methode nicht unterstützt: " + methode);
            }
            ObjectNode r = om.createObjectNode();
            r.put("jsonrpc", "2.0");
            r.set("id", id);
            r.set("result", ergebnis);
            return r;
        } catch (RuntimeException e) {
            return fehler(id, -32603, "Interner Fehler: " + e);
        }
    }

    private ObjectNode initialisieren(JsonNode params) {
        String gewuenscht = params.path("protocolVersion").asText("");
        ObjectNode r = om.createObjectNode();
        r.put("protocolVersion", PROTOKOLLE.contains(gewuenscht) ? gewuenscht : PROTOKOLLE.get(0));
        r.putObject("capabilities").putObject("tools").put("listChanged", false);
        ObjectNode info = r.putObject("serverInfo");
        info.put("name", "bosch-diagnostictool");
        info.put("title", "Bosch eBike DiagnosticTool 3");
        info.put("version", VERSION);
        r.put("instructions", HINWEISE);
        return r;
    }

    private ObjectNode fehler(JsonNode id, int code, String text) {
        ObjectNode r = om.createObjectNode();
        r.put("jsonrpc", "2.0");
        if (id == null) {
            r.putNull("id");
        } else {
            r.set("id", id);
        }
        ObjectNode e = r.putObject("error");
        e.put("code", code);
        e.put("message", text);
        return r;
    }

    private void senden(HttpExchange ex, int status, JsonNode inhalt) throws IOException {
        byte[] b = om.writeValueAsString(inhalt).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(status, b.length);
        try (OutputStream o = ex.getResponseBody()) {
            o.write(b);
        }
    }
}
