package com.bosch.ebike.diagnostic.bdp.ui;

public class MainLauncher {
   public static void main(String[] args) {
      // Eigene Ergänzung (nicht im Original): KI-Schnittstelle (MCP), nur mit BDT_MCP aktiv, siehe doku/mcp.md.
      // Per Reflection, damit bdp-ui ohne das Modul bdt-mcp übersetzt und läuft.
      try {
         Class.forName("bdtmcp.McpStart").getMethod("startWennAktiv").invoke(null);
      } catch (ReflectiveOperationException | LinkageError ignored) {
         // Modul nicht im Klassenpfad
      }
      DiagnosticApp.main(args);
   }
}
