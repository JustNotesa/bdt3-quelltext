#!/usr/bin/env python3
"""Mechanische Bereinigung (Punkte 1+2): Kotlin-Inline-Marker `int $i$f$… = 0;` / `int $i$a$… = 0;`
entfernen, veraltete Vineflower-Hinweise `// $VF: Could not properly define all variable types!`
(+ Folgezeile „Please report …“) entfernen. Aufruf: bereinigen.py [modul …]"""
import os, re, sys
P = os.path.abspath(os.path.join(os.path.dirname(__file__), '..'))
MARK = re.compile(r'^\s*(int )?\$i\$[fa]\$[^\s=;]*( = -?\d+)?;\s*$')
VF = re.compile(r'^\s*// \$VF: Could not properly define all variable types!\s*$')
REP = re.compile(r'^\s*// Please report this to the Vineflower issue tracker')
TOK = re.compile(r'\$i\$[fa]\$[\w$]*')
DECL = re.compile(r'^\s*(int )?(\$i\$[fa]\$[\w$]*)( = -?\d+)?;\s*$')
mods = sys.argv[1:] or sorted(os.listdir(os.path.join(P, 'module')))
n1 = n2 = 0; per = {}
for m in mods:
    for root, _, fs in os.walk(os.path.join(P, 'module', m, 'src/main/java')):
        for f in fs:
            if not f.endswith('.java'): continue
            p = os.path.join(root, f)
            src = open(p, encoding='utf-8').read().split('\n')
            # Namen, die irgendwo anders als in einfachen Marker-Anweisungen vorkommen, bleiben unangetastet
            bad = set()
            for l in src:
                d = DECL.match(l)
                for t in TOK.findall(l):
                    if not d: bad.add(t)
            out = []; i = 0; c1 = c2 = 0
            while i < len(src):
                l = src[i]
                d = DECL.match(l)
                if d and d.group(2) not in bad: c1 += 1; i += 1; continue
                if VF.match(l):
                    c2 += 1; i += 1
                    if i < len(src) and REP.match(src[i]): i += 1
                    continue
                out.append(l); i += 1
            if c1 or c2:
                open(p, 'w', encoding='utf-8').write('\n'.join(out))
                n1 += c1; n2 += c2; a = per.setdefault(m, [0, 0]); a[0] += c1; a[1] += c2
print(f'Punkt 1: {n1} Marker entfernt, Punkt 2: {n2} Hinweise entfernt')
for m, a in per.items(): print(f'  {m}: {a[0]} / {a[1]}')
