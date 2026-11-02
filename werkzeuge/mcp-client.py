#!/usr/bin/env python3
"""Kleiner MCP-Client für die KI-Schnittstelle des DiagnosticTools (nur Python-Standardbibliothek).

  mcp-client.py liste                         Werkzeuge auflisten
  mcp-client.py <werkzeug> ['<json-argumente>']  ein Werkzeug aufrufen, z. B.
      mcp-client.py find '{"text": "Login"}'
      mcp-client.py screenshot '{"save_to": "/tmp/bild.png"}'
  mcp-client.py demo [bilder-ordner]          kleine Vorführung: einloggen, Ansichten öffnen, Bilder speichern

Umgebung: BDT_MCP_URL (Standard http://127.0.0.1:8765/mcp), BDT_MCP_TOKEN (falls gesetzt).
"""
import base64
import json
import os
import sys
import time
import urllib.request

URL = os.environ.get("BDT_MCP_URL", "http://127.0.0.1:8765/mcp")
TOKEN = os.environ.get("BDT_MCP_TOKEN")
_id = 0


def rpc(methode, params=None):
    global _id
    _id += 1
    daten = json.dumps({"jsonrpc": "2.0", "id": _id, "method": methode, "params": params or {}}).encode()
    kopf = {"Content-Type": "application/json", "Accept": "application/json, text/event-stream",
            "MCP-Protocol-Version": "2025-06-18"}
    if TOKEN:
        kopf["Authorization"] = "Bearer " + TOKEN
    with urllib.request.urlopen(urllib.request.Request(URL, daten, kopf), timeout=150) as r:
        antwort = json.load(r)
    if "error" in antwort:
        raise RuntimeError(antwort["error"]["message"])
    return antwort["result"]


def verbinden():
    for _ in range(120):
        try:
            info = rpc("initialize", {"protocolVersion": "2025-06-18", "capabilities": {},
                                      "clientInfo": {"name": "mcp-client.py", "version": "1"}})
            urllib.request.urlopen(urllib.request.Request(
                URL, json.dumps({"jsonrpc": "2.0", "method": "notifications/initialized"}).encode(),
                {"Content-Type": "application/json"}), timeout=10)
            return info
        except OSError:
            time.sleep(1)
    sys.exit("Keine Verbindung zu " + URL + " – läuft das Tool mit BDT_MCP=1?")


def werkzeug(name, args=None, bild=None, still=False):
    r = rpc("tools/call", {"name": name, "arguments": args or {}})
    for teil in r["content"]:
        if teil["type"] == "text" and not still:
            print(teil["text"].rstrip())
        elif teil["type"] == "image" and bild:
            with open(bild, "wb") as f:
                f.write(base64.b64decode(teil["data"]))
            print(f"  → Bild gespeichert: {bild}")
    if r.get("isError"):
        raise RuntimeError(r["content"][0]["text"])
    return r


def finde_ref(args):
    """ref des ersten Treffers von find, sonst None."""
    zeilen = rpc("tools/call", {"name": "find", "arguments": args})["content"][0]["text"].splitlines()
    return zeilen[1].split("]")[0][1:] if len(zeilen) > 1 else None


def schritt(text):
    print(f"\n=== {text} ===", flush=True)


def demo(ordner):
    os.makedirs(ordner, exist_ok=True)
    pause = float(os.environ.get("DEMO_PAUSE", "2"))
    info = verbinden()
    schritt(f"Verbunden mit {info['serverInfo']['title']} {info['serverInfo']['version']} (MCP {info['protocolVersion']})")
    namen = [t["name"] for t in rpc("tools/list")["tools"]]
    print(f"{len(namen)} Werkzeuge: {', '.join(namen)}")

    schritt("Warten, bis die Oberfläche da ist")
    werkzeug("wait_for", {"text": "Login", "timeout_ms": 90000})
    werkzeug("app_info")
    werkzeug("screenshot", {}, bild=f"{ordner}/1-start.png")

    schritt("Bedienelemente der Startseite (nur klickbare)")
    werkzeug("ui_tree", {"interactive_only": True, "max_nodes": 25})

    schritt("Auf 'Login' klicken (Test-Anmeldung über die Keycloak-Attrappe)")
    werkzeug("find", {"text": "Login", "exact": True})
    werkzeug("click", {"text": "Login"})
    werkzeug("wait_for", {"text": "Service and reports", "timeout_ms": 90000})
    werkzeug("wait_for", {"text": "Log in with your login details", "gone": True, "timeout_ms": 30000})
    time.sleep(pause)
    werkzeug("screenshot", {}, bild=f"{ordner}/2-nach-login.png")

    schritt("Kachel 'Service and reports' öffnen")
    werkzeug("click", {"text": "Service and reports", "wait_ms": 2500})
    werkzeug("wait_for", {"text": "Inspection point", "timeout_ms": 20000})
    time.sleep(pause)

    schritt("Sichtbare Texte dieser Ansicht (Auszug)")
    texte = rpc("tools/call", {"name": "get_text", "arguments": {"with_refs": False}})["content"][0]["text"]
    print("\n".join(texte.splitlines()[:14]))

    schritt("Prüfpunkte abhaken: 'Software up to date' und 'Test ride' auf OK")
    for pruefung in ("rbtnOkMISC_UPDATE_SOFTWARE", "rbtnOkMISC_PERFORM_TEST_DRIVE"):
        ref = finde_ref({"id": pruefung})
        if ref:
            werkzeug("click", {"ref": ref})
            time.sleep(pause / 2)
    schritt("Notiz eintippen")
    ref = finde_ref({"id": "taNote"})
    if ref:
        werkzeug("scroll", {"ref": ref})
        werkzeug("type_text", {"ref": ref, "value": "Geprüft per KI-Agent über die MCP-Schnittstelle."})
    time.sleep(pause)
    werkzeug("screenshot", {}, bild=f"{ordner}/3-service-inspection.png")

    schritt("Zurück zur Startseite (Haus-Knopf)")
    werkzeug("click", {"ref": finde_ref({"id": "btnHome"}), "wait_ms": 2000})
    time.sleep(pause)

    schritt("Einstellungen öffnen, Temperatur-Einheit umstellen und wieder zurück (ohne Speichern)")
    werkzeug("click", {"ref": finde_ref({"id": "btnSettings"}), "wait_ms": 2500})
    einheit = finde_ref({"text": "CELSIUS", "type": "ComboBox"}) or finde_ref({"text": "FAHRENHEIT", "type": "ComboBox"})
    if einheit:
        werkzeug("select", {"ref": einheit, "option": "FAHRENHEIT"})
        time.sleep(pause)
        werkzeug("screenshot", {}, bild=f"{ordner}/4-einstellungen.png")
        werkzeug("select", {"ref": einheit, "option": "CELSIUS"})
    werkzeug("click", {"text": "Cancel", "wait_ms": 1500})
    time.sleep(pause)
    werkzeug("screenshot", {}, bild=f"{ordner}/5-start.png")

    schritt("Letzte Fehler im Programm-Log")
    werkzeug("read_log", {"level": "ERROR", "lines": 5})
    print(f"\nFertig. Bilder in {ordner}")


def main():
    if len(sys.argv) < 2:
        print(__doc__)
        return
    befehl = sys.argv[1]
    if befehl == "demo":
        demo(sys.argv[2] if len(sys.argv) > 2 else "mcp-demo")
        return
    verbinden()
    if befehl == "liste":
        for t in rpc("tools/list")["tools"]:
            print(f"{t['name']:14} {t['description']}")
        return
    args = json.loads(sys.argv[2]) if len(sys.argv) > 2 else {}
    werkzeug(befehl, args)


if __name__ == "__main__":
    main()
