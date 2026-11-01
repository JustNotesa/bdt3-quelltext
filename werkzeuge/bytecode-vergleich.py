#!/usr/bin/env python3
"""Vergleicht bau/klassen mit bau/referenz-klassen über normalisiertes `javap -c -p`.
Normalisiert: Zeilennummern, LocalVariableTable, #NN, Offsets (-> Befehlsindex), tote Marker-Stores
(iconst_0 + istore, deren Slot nie gelesen wird) und Slot-Nummern (entfallen ganz: nur Lade-/Speicherart bleibt).
NEU=<ordner> vergleicht statt bau/klassen diesen Ordner (z. B. bau/einzeln/<modul>), nur mit dessen Klassen.
Aufruf: [ERLAUBT=<regex>] [NEU=<ordner>] bytecode-vergleich.py [--diff N] [klassenname-teil …]"""
import os, re, subprocess, sys, hashlib, difflib
from multiprocessing import Pool
ERLAUBT = os.environ.get('ERLAUBT', '')
P = os.path.abspath(os.path.join(os.path.dirname(__file__), '..'))
JAVAP = '/opt/homebrew/opt/openjdk@17/bin/javap'

def klassen(d):
    r = []
    for root, _, fs in os.walk(d):
        for f in fs:
            if f.endswith('.class'): r.append(os.path.relpath(os.path.join(root, f), d))
    return sorted(r)

INS = re.compile(r'^\s+(\d+): (\S+)\s*(.*)$')
SLOT = re.compile(r'^(i|l|f|d|a)(load|store)(?:_(\d)|\s+(\d+))?$')

LOADRE = re.compile(r'^([ilfda])load(?:_(\d))?$')
STORERE = re.compile(r'^([ilfda])store(?:_(\d))?$')

def slot_of(m, arg):
    return int(m.group(2)) if m.group(2) is not None else int(arg.split()[0])

def dead_pairs(ins, exc):
    """ins: Liste [off, op, arg, swtargets]. Liefert Indizes i, für die ins[i]=Konstante, ins[i+1]=istore tot ist (Liveness)."""
    n = len(ins); off2i = {x[0]: k for k, x in enumerate(ins)}
    succ = [[] for _ in range(n)]
    for k, (o, op, arg, sw) in enumerate(ins):
        if op in ('goto', 'goto_w'): succ[k].append(off2i.get(int(arg), None))
        elif op.startswith('if') : succ[k] += [k + 1, off2i.get(int(arg), None)]
        elif op in ('tableswitch', 'lookupswitch'): succ[k] += [off2i.get(t, None) for t in sw]
        elif op.endswith('return') or op == 'athrow': pass
        else: succ[k].append(k + 1)
    for (f, t, h) in exc:
        for k in range(n):
            if f <= ins[k][0] < t: succ[k].append(off2i.get(h, None))
    use = []; kill = []
    for o, op, arg, sw in ins:
        u = set(); kl = None
        m = LOADRE.match(op)
        if m: u.add(slot_of(m, arg))
        elif op == 'iinc': u.add(int(arg.split(',')[0]))
        elif op == 'ret': u.add(int(arg.split()[0]))
        m = STORERE.match(op)
        if m: kl = slot_of(m, arg)
        use.append(u); kill.append(kl)
    live = [set() for _ in range(n)]
    changed = True
    while changed:
        changed = False
        for k in range(n - 1, -1, -1):
            out = set()
            for sx in succ[k]:
                if sx is not None and sx < n: out |= live[sx]
            inn = use[k] | (out - {kill[k]} if kill[k] is not None else out)
            if inn != live[k]: live[k] = inn; changed = True
    res = set()
    for k in range(n - 1):
        op = ins[k][1]
        if re.match(r'^iconst_(m1|\d)$', op) or op in ('bipush', 'sipush'):
            m = STORERE.match(ins[k + 1][1]) if ins[k + 1][1] == 'istore' or ins[k + 1][1].startswith('istore_') else None
            if m:
                sl = slot_of(m, ins[k + 1][2])
                out = set()
                for sx in succ[k + 1]:
                    if sx is not None and sx < n: out |= live[sx]
                if sl not in out: res.add(k)
    return res

def norm_method(ins, exc):
    dead = dead_pairs(ins, exc)
    keep = []
    i = 0
    while i < len(ins):
        if i in dead:
            keep.append(('DEL', ins[i][0], ins[i + 1][0])); i += 2; continue
        keep.append(ins[i]); i += 1
    idx = {}; out = []; pending = []
    for k in keep:
        if k[0] == 'DEL': pending += [k[1], k[2]]; continue
        for p in pending: idx[p] = len(out)
        pending = []
        idx[k[0]] = len(out); out.append(k)
    for p in pending: idx[p] = len(out)
    def ziel(o):
        t = idx.get(o); seen = 0
        while t is not None and t < len(out) and out[t][1] == 'goto' and seen < 20:
            t = idx.get(int(out[t][2])); seen += 1
        return t if t is not None else '?'
    smap = {}; res = []
    for _, op, arg, sw in out:
        m = LOADRE.match(op) or STORERE.match(op)
        if m:
            c = smap.setdefault(slot_of(m, arg), len(smap)); op = op.split('_')[0]; arg = ''
        elif op == 'iinc':
            sl, v = arg.split(','); c = smap.setdefault(int(sl), len(smap)); arg = f'{v.strip()}'
        elif op.startswith(('if', 'goto', 'jsr')) and re.match(r'^\d+$', arg):
            arg = f'->{ziel(int(arg))}'
        elif op in ('tableswitch', 'lookupswitch'):
            arg = arg + ' ' + ' '.join(f'{t}' if False else f'->{ziel(t)}' for t in sw)
        res.append(f'{op} {arg}'.strip())
    return res, idx

def methoden(text):
    res = []
    for b in re.split(r'\n(?=  \S)', text):
        ls = b.split('\n'); head = ls[0]
        ins = []; exc = []; mode = None
        for l in ls[1:]:
            m = INS.match(l)
            if m and re.match(r'^\d+$', m.group(2)) and not m.group(3) and ins and ins[-1][1] in ('tableswitch', 'lookupswitch'):
                ins[-1][3].append(int(m.group(2))); continue
            if m:
                ins.append([int(m.group(1)), m.group(2), re.sub(r'\s+', ' ', re.sub(r'#\d+', '#', m.group(3))).strip(), []])
            elif re.match(r'^\s+Exception table:', l): mode = 'exc'
            elif mode == 'exc' and re.match(r'^\s+\d+\s+\d+\s+\d+\s+', l):
                x = l.split(); exc.append((int(x[0]), int(x[1]), int(x[2]), ' '.join(x[3:])))
            elif re.match(r'^\s+(-?\d+|default): \d+$', l) and ins:
                ins[-1][3].append(int(l.split(':')[1]))
            elif re.match(r'^\s+(Code|stack=)', l): mode = None
        r, idx = norm_method(ins, [(f, t, h) for f, t, h, _ in exc])
        ex = [' '.join([str(idx.get(f, '?')), str(idx.get(t, '?')), str(idx.get(h, '?')), ty]) for f, t, h, ty in exc]
        res.append((head.strip(), r, [], ex))
    return res

def javap_batch(args):
    d, files = args
    p = subprocess.run([JAVAP, '-c', '-p', '-cp', d] + [f[:-6].replace('/', '.') for f in files], capture_output=True, text=True)
    return p.stdout

def alle(d, files):
    ch = [(d, files[i:i + 200]) for i in range(0, len(files), 200)]
    res = {}
    pool = Pool(4) if len(ch) > 1 else None
    if True:
        for txt in (pool.imap(javap_batch, ch) if pool else map(javap_batch, ch)):
            for part in re.split(r'\n(?=(?:Compiled from|\S[^\n]*(?:class|interface|enum) [^\n]*\{\n))', txt):
                m = re.search(r'^(?:\S[^\n]*? )?(?:class|interface|enum) (\S+)', part, re.M)
                if not m: continue
                res[m.group(1)] = part
    return res

def kanon(part):
    ms = methoden(part)
    return '\n'.join(h + '\n ' + '\n '.join(r) + '\n SW ' + ' | '.join(sw) + '\n EX ' + ' | '.join(ex) for h, r, sw, ex in ms)

if __name__ == '__main__':
    args = sys.argv[1:]; nd = 3
    if args and args[0] == '--diff': nd = int(args[1]); args = args[2:]
    neu = os.path.join(P, os.environ.get('NEU', 'bau/klassen'))
    a = klassen(os.path.join(P, 'bau/referenz-klassen')); b = klassen(neu)
    if 'NEU' in os.environ: a = [x for x in a if x in set(b)]
    if args:
        a = [x for x in a if any(t in x for t in args)]; b = [x for x in b if any(t in x for t in args)]
    print(f'Klassen: Referenz {len(a)}, neu {len(b)}; nur ref: {len(set(a)-set(b))}, nur neu: {len(set(b)-set(a))}')
    ra = alle(os.path.join(P, 'bau/referenz-klassen'), a); rb = alle(neu, b)
    bad = []
    for k in sorted(set(ra) | set(rb)):
        if k not in ra or k not in rb: bad.append((k, None)); continue
        ka, kb = kanon(ra[k]), kanon(rb[k])
        if ka != kb:
            if ERLAUBT and re.search(ERLAUBT, k):
                # erlaubt (Punkt 3, nie aufgerufene Schablonen): nur Signaturen der nicht-privaten Member vergleichen
                sig = lambda t: sorted(h for h, *_ in methoden(t) if ' private ' not in ' ' + h and not h.startswith('private'))
                if sig(ra[k]) == sig(rb[k]): continue
            bad.append((k, (ka, kb)))
    print(f'verglichen: {len(ra)}, abweichend: {len(bad)}')
    for k, v in bad[:nd]:
        print('==', k)
        if v:
            for l in list(difflib.unified_diff(v[0].split('\n'), v[1].split('\n'), lineterm='', n=int(os.environ.get('CTX','1'))))[:int(os.environ.get('DL','14'))]: print(l)
    if len(bad) > nd: print('weitere:', ', '.join(k for k, _ in bad[nd:nd + 40]))
    sys.exit(1 if bad else 0)
