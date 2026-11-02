#!/bin/bash
# Baut nur die KI-Schnittstelle (Modul bdt-mcp) und erneuert MainLauncher in bdp-ui-8.9.5.jar –
# dünner Aufruf des Schnellbaus (bdt-mcp wird dort ohnehin immer mitübersetzt).
exec "$(dirname "$0")/schnellbau.sh" \
  "$(cd "$(dirname "$0")/.." && pwd)/module/bdp-ui-8.9.5/src/main/java/com/bosch/ebike/diagnostic/bdp/ui/MainLauncher.java"
