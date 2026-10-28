#!/usr/bin/env python3
"""Automatische Nacharbeit am Vineflower-Java: wiederkehrende Decompiler-Muster, die javac ablehnt.

Jede Regel ist verhaltensneutral (oder ändert nur die Reihenfolge von Null-Prüfungen, siehe Regel 4).
Aufruf: nacharbeiten.py <quellordner>   (ändert die .java-Dateien an Ort und Stelle)
"""
import re
import sys
from pathlib import Path

ZAEHLER = {}


def zaehle(regel, n=1):
    ZAEHLER[regel] = ZAEHLER.get(regel, 0) + n


# Regel 1: "Unable to resugar constructor"
#   Foo var5 = new Foo;                  ->  Foo var5;
#   ...                                       ...
#   var5./* $VF: ... */<init>(a, b);     ->  var5 = new Foo(a, b);
# Kotlin wertet Argumente zwischen NEW und dem Konstruktoraufruf aus; das reine Anlegen des Objekts
# hat keine Seiteneffekte, daher darf "new" an die Stelle des Konstruktoraufrufs wandern.
NEW_OHNE_ARGS = re.compile(r'^(?P<ein>\s*)(?P<typ>[\w.$<>?, \[\]]+?\s+)?(?P<var>\w+) = new (?P<klasse>[\w.$]+(?:<[^;]*>)?);\s*$')
RESUGAR = re.compile(r'(?P<var>\w+)\./\* \$VF: Unable to resugar constructor \*/<init>\(')


def regel_konstruktor(zeilen):
    offen = {}  # var -> klasse
    for i, z in enumerate(zeilen):
        m = NEW_OHNE_ARGS.match(z)
        if m:
            offen[m.group('var')] = m.group('klasse')
            if m.group('typ'):
                zeilen[i] = f"{m.group('ein')}{m.group('typ')}{m.group('var')};"
            else:
                zeilen[i] = ''  # reine Zuweisung entfällt, die Variable ist schon deklariert
            zaehle('1 Konstruktor zusammengeführt')
            continue
        if '<init>(' in z:
            def ersetze(m):
                v = m.group('var')
                if v not in offen:
                    return m.group(0)
                return f'{v} = new {offen[v]}('
            zeilen[i] = RESUGAR.sub(ersetze, z)
    return zeilen


# Regel 2: Coroutine-Zustand "$continuation" ist als Continuation deklariert, benutzt aber Felder
# der konkreten Zustandsklasse (label, L$0 ...). Typ der Deklaration aus "new X(...)" übernehmen.
DEKL_CONT = re.compile(r'^(\s*)(?:Continuation|Object)(?:<[^>]*>)? \$continuation;\s*$')
NEU_CONT = re.compile(r'\$continuation = new ([\w.$]+)\(')


def regel_continuation(zeilen):
    for i, z in enumerate(zeilen):
        m = DEKL_CONT.match(z)
        if not m:
            continue
        for j in range(i + 1, min(i + 40, len(zeilen))):
            n = NEU_CONT.search(zeilen[j])
            if n:
                zeilen[i] = f'{m.group(1)}{n.group(1)} $continuation;'
                zaehle('2 $continuation typisiert')
                break
    return zeilen


# Regel 3: "this = (Foo)$continuation.L$0;" – Kotlin legt "this" im Zustand ab und lädt es wieder.
# Es ist dasselbe Objekt, die Zuweisung entfällt.
THIS_ZUWEISUNG = re.compile(r'^\s*this = \([\w.$<>?, ]+\)\$continuation\.L\$\d+;\s*$')


def regel_this(zeilen):
    for i, z in enumerate(zeilen):
        if THIS_ZUWEISUNG.match(z):
            zeilen[i] = ''
            zaehle('3 this-Zuweisung entfernt')
    return zeilen


# Regel 4: super(...)/this(...) muss in Java die erste Anweisung sein. Kotlin prüft vorher Parameter auf
# null und setzt Felder für eingefangene Werte. Stehen davor nur solche Anweisungen, wandern sie hinter
# den super-Aufruf (die NullPointerException käme dann nach statt vor dem Superkonstruktor).
VOR_SUPER_OK = re.compile(r'^\s*(Intrinsics\.checkNotNull(Parameter|ExpressionValue)?\(\w+, "[^"]*"\);|this\.[\w$]+ = [\w$]+;|)\s*$')
SUPER_START = re.compile(r'^\s*(super|this)\(')


def klammer_ende(zeilen, i):
    tiefe = 0
    for j in range(i, len(zeilen)):
        for c in zeilen[j]:
            if c == '(':
                tiefe += 1
            elif c == ')':
                tiefe -= 1
        if tiefe <= 0 and zeilen[j].rstrip().endswith(';'):
            return j
    return None


def regel_super(zeilen):
    i = 0
    while i < len(zeilen):
        if SUPER_START.match(zeilen[i]):
            # Rückwärts bis zur Konstruktor-Klammer "{"
            j = i - 1
            while j >= 0 and VOR_SUPER_OK.match(zeilen[j]):
                j -= 1
            if j >= 0 and zeilen[j].rstrip().endswith('{') and j < i - 1 and any(zeilen[k].strip() for k in range(j + 1, i)):
                ende = klammer_ende(zeilen, i)
                if ende is not None:
                    vorher = zeilen[j + 1:i]
                    aufruf = zeilen[i:ende + 1]
                    zeilen[j + 1:ende + 1] = aufruf + vorher
                    zaehle('4 super() an den Anfang')
                    i = ende
        i += 1
    return zeilen


# Regel 5: Protobuf-Importe geschützter verschachtelter Klassen (nur relevant, falls Protobuf-Code
# nicht neu generiert wird).
def regel_protobuf_import(zeilen):
    vorher = len(zeilen)
    zeilen = [z for z in zeilen if z.strip() != 'import com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter;']
    if len(zeilen) != vorher:
        zaehle('5 Protobuf-Import entfernt')
    return zeilen


# Regel 6: OkHttp-Builder über den synthetischen Standardwert-Konstruktor (Maske 1 = alle Parameter
# Standard) ist gleichbedeutend mit dem parameterlosen Konstruktor.
OKHTTP_BUILDER = re.compile(r'new (okhttp3\.(?:MultipartBody|FormBody)\.Builder)\(null, 1, null\)')


def regel_okhttp(zeilen):
    for i, z in enumerate(zeilen):
        if 'Builder(null, 1, null)' in z:
            neu = OKHTTP_BUILDER.sub(r'new \1()', z)
            if neu != z:
                zeilen[i] = neu
                zaehle('6 OkHttp-Builder')
    return zeilen


# Regel 7: Coroutine-Lambdas: create() liefert Continuation<Unit>, die Lambda-Klasse selbst ist aber
# Continuation<Object>. Java lehnt den direkten Cast ab; über Object ist er erlaubt (gleiches Verhalten).
CAST_CREATE = re.compile(r'\(\(([\w.$<>]+)\)this\.create\(')
CAST_CONT = re.compile(r'return \(Continuation<Unit>\)(var\d+|\w+\$\w*);')


def regel_coroutine_casts(zeilen):
    for i, z in enumerate(zeilen):
        if 'this.create(' in z:
            neu = CAST_CREATE.sub(r'((\1)(Object)this.create(', z)
            if neu != z:
                zeilen[i] = neu
                zaehle('7 Cast über Object (create)')
        if 'return (Continuation<Unit>)' in z:
            neu = CAST_CONT.sub(r'return (Continuation<Unit>)(Object)\1;', z)
            if neu != z:
                zeilen[i] = neu
                zaehle('7 Cast über Object (Continuation)')
    return zeilen


REGELN = [regel_okhttp, regel_coroutine_casts, regel_konstruktor, regel_continuation, regel_this, regel_super, regel_protobuf_import]


def bearbeite(datei: Path):
    text = datei.read_text(encoding='utf-8')
    zeilen = text.split('\n')
    for regel in REGELN:
        zeilen = regel(zeilen)
    neu = '\n'.join(zeilen)
    if neu != text:
        datei.write_text(neu, encoding='utf-8')


def main():
    for datei in sorted(Path(sys.argv[1]).rglob('*.java')):
        bearbeite(datei)
    for regel, n in sorted(ZAEHLER.items()):
        print(f'{regel}: {n}')


if __name__ == '__main__':
    main()
