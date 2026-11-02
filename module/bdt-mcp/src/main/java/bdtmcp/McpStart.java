package bdtmcp;

/**
 * Startet die KI-Schnittstelle (MCP), wenn die Umgebungsvariable BDT_MCP gesetzt ist.
 * <ul>
 *   <li>BDT_MCP=1 – Port 8765, BDT_MCP=&lt;port&gt; – eigener Port, leer/0/aus – nicht starten</li>
 *   <li>BDT_MCP_TOKEN=&lt;geheim&gt; – optional, dann ist "Authorization: Bearer &lt;geheim&gt;" nötig</li>
 * </ul>
 * Aufgerufen per Reflection aus {@code MainLauncher}, damit bdp-ui nicht von diesem Modul abhängt.
 */
public final class McpStart {

    private McpStart() {
    }

    public static void startWennAktiv() {
        String wert = System.getenv("BDT_MCP");
        if (wert == null || wert.isBlank() || wert.equals("0") || wert.equalsIgnoreCase("aus")) {
            return;
        }
        int port = 8765;
        try {
            int p = Integer.parseInt(wert.trim());
            if (p > 1) {
                port = p;
            }
        } catch (NumberFormatException ignored) {
            // z. B. BDT_MCP=an → Standard-Port
        }
        try {
            new McpServer(System.getenv("BDT_MCP_TOKEN")).start(port);
            System.out.println("[mcp] KI-Schnittstelle bereit: http://127.0.0.1:" + port + "/mcp");
        } catch (Exception e) {
            System.err.println("[mcp] KI-Schnittstelle konnte nicht starten (Port " + port + "): " + e);
        }
    }
}
