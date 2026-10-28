import net.bytebuddy.jar.asm.*;
import net.bytebuddy.jar.asm.commons.ClassRemapper;
import net.bytebuddy.jar.asm.commons.Remapper;
import net.bytebuddy.jar.asm.signature.SignatureReader;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import java.util.zip.*;

/**
 * Bereitet die Bosch-Jars so vor, dass Vineflower daraus kompilierbares Java erzeugt.
 *
 * Die Original-Jars bleiben unverändert; geschrieben werden Kopien in den Zielordner.
 * Zwei Umbauten, beide verhaltensneutral:
 *
 * 1. Namen, die in Java ungültig sind, werden in ALLEN Jars einheitlich umbenannt:
 *    Kotlin erzeugt Namen mit Bindestrich, z.B. "getReadableDp-DZ5xr6s" (Inline-Klassen-Mangling)
 *    oder "foo$lambda-8" (synthetische Lambdas). Aus "-" wird "$". Da alle Bosch-Jars
 *    gemeinsam umbenannt werden, bleiben Aufrufe zwischen den Modulen stimmig.
 *
 * 2. Anonyme Kotlin-Klassen (Lambdas, Coroutine-Zustandsmaschinen, Flow-Collector ...) werden zu
 *    statischen verschachtelten Klassen mit Namen. In Java lassen sie sich meist nicht als anonyme
 *    Klasse schreiben: sie erzeugen sich in create() selbst, haben ein statisches INSTANCE-Feld oder
 *    bekommen eingefangene Werte als Konstruktor-Parameter. Der Binärname (Foo$bar$1) bleibt gleich,
 *    nur rein numerische Namen (Foo$1) werden zu Foo$$1, weil "1" kein Java-Bezeichner ist.
 *
 * 3. Aufrufe in Fremdbibliotheken, die javac nicht sehen kann (synthetische Methoden wie
 *    StringsKt.startsWith$default oder Namen wie UByte.constructor-impl), gehen über die generierte
 *    Klasse kotlinbruecke.KotlinBruecke, die das Original per MethodHandle aufruft.
 *
 * Aufruf: java -cp byte-buddy.jar BytecodeVorbereiten.java <zielordner> <bosch-jar>... -- <bibliotheks-jar>...
 */
public class BytecodeVorbereiten {

    static final Set<String> JAVA_SCHLUESSELWOERTER = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
            "volatile", "while", "true", "false", "null", "var", "record", "yield", "_");

    /** Infos aus Durchgang 1 je Klasse. */
    static final class KlassenInfo {
        String name, superName;
        boolean kotlin;
        boolean anonym;              // InnerClasses-Eintrag mit innerName == null
        boolean innereKlasse;        // hat überhaupt einen InnerClasses-Eintrag für sich selbst
        String umschliessend;        // EnclosingMethod-Klasse
        String signatur, superName0; String[] interfaces;
        final Set<String> fehlendeTypVariablen = new LinkedHashSet<>(); // benutzt, aber nicht von der Klasse deklariert
        String umschliessendeMethode;                                     // name + desc aus EnclosingMethod
        final Map<String, String> typParameter = new LinkedHashMap<>();  // eigene Typparameter: Name -> Signatur-Text mit Grenzen
        final Map<String, Map<String, String>> methodenTypParameter = new HashMap<>(); // name+desc -> Typparameter
    }

    static final Map<String, KlassenInfo> INFOS = new HashMap<>();

    /** Fremdbibliotheken: Klasse -> {Oberklasse, Interfaces...} und synthetische Methoden. */
    static final Map<String, List<String>> BIB_HIERARCHIE = new HashMap<>();
    static final Set<String> BIB_SYNTHETISCH = new HashSet<>(); // klasse.name+desc

    static void indexiereBibliothek(byte[] daten) {
        new ClassReader(daten).accept(new ClassVisitor(Opcodes.ASM9) {
            String n;
            @Override public void visit(int v, int acc, String name, String sig, String sup, String[] itf) {
                n = name;
                List<String> h = new ArrayList<>();
                if (sup != null) h.add(sup);
                if (itf != null) h.addAll(Arrays.asList(itf));
                BIB_HIERARCHIE.put(name, h);
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                if ((acc & Opcodes.ACC_SYNTHETIC) != 0 && (acc & Opcodes.ACC_BRIDGE) == 0) BIB_SYNTHETISCH.add(n + "." + name + desc);
                return null;
            }
        }, ClassReader.SKIP_CODE);
    }

    /** Ist owner.name+desc (auch geerbt) eine synthetische Methode einer Fremdbibliothek? */
    static boolean bibliothekSynthetisch(String owner, String name, String desc) {
        Deque<String> offen = new ArrayDeque<>(List.of(owner));
        Set<String> gesehen = new HashSet<>();
        while (!offen.isEmpty()) {
            String c = offen.pop();
            if (!gesehen.add(c)) continue;
            if (BIB_SYNTHETISCH.contains(c + "." + name + desc)) return true;
            offen.addAll(BIB_HIERARCHIE.getOrDefault(c, List.of()));
        }
        return false;
    }

    public static void main(String[] args) throws IOException {
        Path ziel = Paths.get(args[0]);
        Files.createDirectories(ziel);
        List<Path> jars = new ArrayList<>(), bibliotheken = new ArrayList<>();
        boolean bib = false;
        for (int i = 1; i < args.length; i++) {
            if (args[i].equals("--")) { bib = true; continue; }
            (bib ? bibliotheken : jars).add(Paths.get(args[i]));
        }
        for (Path jar : bibliotheken) {
            try (ZipFile zf = new ZipFile(jar.toFile())) {
                for (ZipEntry e : Collections.list(zf.entries())) {
                    if (!e.getName().endsWith(".class") || e.getName().startsWith("META-INF/")) continue;
                    try (InputStream in = zf.getInputStream(e)) { indexiereBibliothek(in.readAllBytes()); }
                }
            }
        }

        // Durchgang 1: alles einlesen
        for (Path jar : jars) {
            try (ZipFile zf = new ZipFile(jar.toFile())) {
                for (ZipEntry e : Collections.list(zf.entries())) {
                    if (!e.getName().endsWith(".class")) continue;
                    try (InputStream in = zf.getInputStream(e)) { analysiere(in.readAllBytes()); }
                }
            }
        }

        // Welche anonymen Klassen werden zu benannten verschachtelten Klassen?
        Map<String, String[]> umbau = new TreeMap<>(); // klasse -> {aeussere, einfacherName}
        for (KlassenInfo k : INFOS.values()) {
            if (!k.anonym || !k.kotlin || k.umschliessend == null) continue;
            if (!k.name.startsWith(k.umschliessend + "$")) continue;
            // Alle anonymen Kotlin-Klassen: Vineflower kann deren explizite Konstruktor-Parameter
            // (eingefangene Variablen, this$0) oft nicht als Java-Anonymklasse darstellen.
            {
                umbau.put(k.name, new String[]{k.umschliessend, k.name.substring(k.umschliessend.length() + 1)});
            }
        }
        System.out.println("Anonyme Kotlin-Klassen -> benannte verschachtelte Klassen: " + umbau.size());

        // Einfache Namen wie "1" sind in Java ungültig: Klasse Foo$1 wird zu Foo$$1 (einfacher Name "$1").
        // Neue Binärnamen werden rekursiv aus dem (ggf. ebenfalls neuen) Namen der äußeren Klasse gebildet.
        Map<String, String> klassenNamen = new TreeMap<>();
        for (String k : umbau.keySet()) neuerKlassenName(k, umbau, klassenNamen);
        klassenNamen.entrySet().removeIf(e -> e.getKey().equals(e.getValue()));
        for (Map.Entry<String, String[]> e : umbau.entrySet()) {
            String[] u = e.getValue();
            String aeussere = javaKlassenName(klassenNamen.getOrDefault(u[0], u[0]));
            String neu = javaKlassenName(klassenNamen.getOrDefault(e.getKey(), e.getKey()));
            u[0] = aeussere;
            u[1] = neu.substring(aeussere.length() + 1);
        }
        // umbau nach neuen Namen indizieren (ClassRemapper liefert in visitInnerClass schon neue Namen)
        Map<String, String[]> umbauNeu = new TreeMap<>();
        umbau.forEach((k, v) -> umbauNeu.put(javaKlassenName(klassenNamen.getOrDefault(k, k)), v));
        System.out.println("Davon mit neuem Binärnamen: " + klassenNamen.size());

        // Durchgang 2: umschreiben
        Remapper namen = new Remapper() {
            @Override public String map(String internalName) { return javaKlassenName(klassenNamen.getOrDefault(internalName, internalName)); }
            @Override public String mapMethodName(String owner, String name, String desc) { return javaName(name, true); }
            @Override public String mapFieldName(String owner, String name, String desc) { return javaName(name, false); }
        };
        Map<String, String> umbenannt = new TreeMap<>();
        for (Path jar : jars) {
            Path aus = ziel.resolve(jar.getFileName());
            try (ZipFile zf = new ZipFile(jar.toFile());
                 JarOutputStream out = new JarOutputStream(Files.newOutputStream(aus))) {
                for (ZipEntry e : Collections.list(zf.entries())) {
                    byte[] daten;
                    try (InputStream in = zf.getInputStream(e)) { daten = in.readAllBytes(); }
                    String eintrag = e.getName();
                    if (eintrag.endsWith(".class")) {
                        daten = umschreiben(daten, namen, umbauNeu, umbenannt);
                        String alt = eintrag.substring(0, eintrag.length() - 6);
                        eintrag = namen.map(alt) + ".class";
                    }
                    ZipEntry n = new ZipEntry(eintrag);
                    n.setTime(e.getTime());
                    out.putNextEntry(n);
                    out.write(daten);
                    out.closeEntry();
                }
            }
        }
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(ziel.resolve("umbenennungen.txt")))) {
            pw.println("# Umbenannte Bezeichner (Original -> Java-Name), gilt für alle Bosch-Jars");
            umbenannt.forEach((a, b) -> pw.println(a + " -> " + b));
            pw.println();
            pw.println("# Anonyme Kotlin-Klassen, die als benannte verschachtelte Klasse ausgegeben werden");
            umbau.forEach((a, b) -> pw.println(a + "  (in " + b[0] + " als " + b[1] + ")"));
            pw.println();
            pw.println("# Umbenannte Klassen (Original -> neu)");
            klassenNamen.forEach((a, b) -> pw.println(a + " -> " + b));
        }
        System.out.println("Umbenannte Bezeichner: " + umbenannt.size());
        Bruecke.schreibeQuelltext(ziel.resolve("KotlinBruecke.java"));
        System.out.println("Brückenmethoden zur Kotlin-Bibliothek: " + Bruecke.ALLE.size());
    }

    /** Sammelt deklarierte Typparameter und benutzte Typvariablen einer Signatur. */
    static void typVariablen(String sig, Set<String> deklariert, Set<String> benutzt) {
        if (sig == null) return;
        new SignatureReader(sig).accept(new SignatureVisitor(Opcodes.ASM9) {
            @Override public void visitFormalTypeParameter(String name) { deklariert.add(name); }
            @Override public void visitTypeVariable(String name) { benutzt.add(name); }
        });
    }

    /**
     * Kotlin-Lambdas erben roh von kotlin.jvm.internal.Lambda, implementieren aber Function0<R>.
     * Java meldet dann "Function cannot be inherited with different arguments". Lambda<R> passt.
     */
    static String lambdaMitTypArgument(String sig) {
        String roh = "Lkotlin/jvm/internal/Lambda;";
        if (sig == null || !sig.contains(roh)) return sig;
        int f = sig.indexOf("Lkotlin/jvm/functions/Function");
        if (f < 0) return sig;
        int auf = sig.indexOf('<', f), semi = sig.indexOf(';', f);
        if (auf < 0 || auf > semi) return sig;
        // Typargumente der FunctionN auf oberster Ebene zerlegen, das letzte ist der Rückgabetyp R
        List<String> argumente = new ArrayList<>();
        int i = auf + 1;
        while (sig.charAt(i) != '>') {
            int start = i;
            char c = sig.charAt(i);
            if (c == '*') { i++; argumente.add("Ljava/lang/Object;"); continue; }
            if (c == '+' || c == '-') { i++; start = i; }
            i = typSignaturEnde(sig, i);
            argumente.add(sig.substring(start, i));
        }
        String r = argumente.get(argumente.size() - 1);
        return sig.replaceFirst(java.util.regex.Pattern.quote(roh),
                java.util.regex.Matcher.quoteReplacement("Lkotlin/jvm/internal/Lambda<" + r + ">;"));
    }

    /** Zerlegt "<T:Ljava/lang/Object;A::Lx/Y<TT;>;>..." in Name -> "T:Ljava/lang/Object;". */
    static Map<String, String> formaleTypParameter(String sig) {
        Map<String, String> m = new LinkedHashMap<>();
        if (sig == null || !sig.startsWith("<")) return m;
        int i = 1;
        while (sig.charAt(i) != '>') {
            int start = i;
            int doppelpunkt = sig.indexOf(':', i);
            String name = sig.substring(i, doppelpunkt);
            i = doppelpunkt;
            while (sig.charAt(i) == ':') {
                i++;
                if (sig.charAt(i) == ':') continue;          // leere Klassengrenze
                i = typSignaturEnde(sig, i);
            }
            m.put(name, sig.substring(start, i));
        }
        return m;
    }

    static int typSignaturEnde(String s, int i) {
        char c = s.charAt(i);
        if (c == '[') return typSignaturEnde(s, i + 1);
        if (c == 'T') return s.indexOf(';', i) + 1;
        if (c == 'L') {
            int tiefe = 0;
            for (; ; i++) {
                char d = s.charAt(i);
                if (d == '<') tiefe++;
                else if (d == '>') tiefe--;
                else if (d == ';' && tiefe == 0) return i + 1;
            }
        }
        return i + 1; // Basistyp
    }

    /** Sucht die Deklaration (mit Grenzen) einer Typvariablen in umschließender Methode und Klassen. */
    static String typParameterDeklaration(KlassenInfo k, String t) {
        for (KlassenInfo c = k; c != null; c = c.umschliessend == null ? null : INFOS.get(c.umschliessend)) {
            if (c != k && c.typParameter.containsKey(t)) return c.typParameter.get(t);
            if (c.umschliessend != null && c.umschliessendeMethode != null) {
                KlassenInfo o = INFOS.get(c.umschliessend);
                if (o != null) {
                    Map<String, String> mt = o.methodenTypParameter.get(c.umschliessendeMethode);
                    if (mt != null && mt.containsKey(t)) return mt.get(t);
                }
            }
        }
        return t + ":Ljava/lang/Object;";
    }

    /** Ergänzt fehlende Typvariablen (aus der früher umschließenden generischen Methode) als Klassen-Typparameter. */
    static String ergaenzeTypParameter(KlassenInfo k, String sig, String sup, String[] itf) {
        if (k == null || k.fehlendeTypVariablen.isEmpty()) return sig;
        StringBuilder neu = new StringBuilder();
        for (String t : k.fehlendeTypVariablen) neu.append(typParameterDeklaration(k, t));
        if (sig == null) {
            StringBuilder sb = new StringBuilder("<").append(neu).append(">L").append(sup).append(';');
            if (itf != null) for (String i : itf) sb.append('L').append(i).append(';');
            return sb.toString();
        }
        if (sig.startsWith("<")) return "<" + neu + sig.substring(1);
        return "<" + neu + ">" + sig;
    }

    static String neuerKlassenName(String k, Map<String, String[]> umbau, Map<String, String> fertig) {
        if (fertig.containsKey(k)) return fertig.get(k);
        String[] u = umbau.get(k);
        String neu = k;
        if (u != null) {
            String aeussere = neuerKlassenName(u[0], umbau, fertig);
            String einfach = u[1];
            if (!Character.isJavaIdentifierStart(einfach.charAt(0))) einfach = "$" + einfach;
            neu = aeussere + "$" + einfach;
        }
        fertig.put(k, neu);
        return neu;
    }

    /** Ungültige Zeichen in Klassennamen (z.B. "Foo$lambda-3$$inlined$map$1") werden zu "$". */
    static String javaKlassenName(String intern) {
        if (intern == null || intern.startsWith("[")) return intern;
        if (intern.endsWith("package-info") || intern.equals("module-info")) return intern; // feste Java-Namen
        StringBuilder sb = new StringBuilder();
        for (String teil : intern.split("/", -1)) {
            if (sb.length() > 0) sb.append('/');
            for (int i = 0; i < teil.length(); i++) {
                char c = teil.charAt(i);
                sb.append((i == 0 ? Character.isJavaIdentifierStart(c) : Character.isJavaIdentifierPart(c)) ? c : '$');
            }
        }
        return sb.toString();
    }

    static String javaName(String name, boolean methode) {
        if (name.equals("<init>") || name.equals("<clinit>")) return name;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            boolean ok = i == 0 ? Character.isJavaIdentifierStart(c) : Character.isJavaIdentifierPart(c);
            sb.append(ok ? c : '$');
        }
        String s = sb.toString();
        if (JAVA_SCHLUESSELWOERTER.contains(s)) s = s + "_";
        return s;
    }

    static void analysiere(byte[] daten) {
        ClassReader cr = new ClassReader(daten);
        KlassenInfo k = new KlassenInfo();
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            final Set<String> deklariert = new HashSet<>(), benutzt = new LinkedHashSet<>();
            @Override public void visit(int v, int acc, String name, String sig, String sup, String[] itf) {
                k.name = name; k.superName = sup; k.signatur = sig; k.interfaces = itf;
                typVariablen(sig, deklariert, benutzt);
                k.typParameter.putAll(formaleTypParameter(sig));
            }
            @Override public FieldVisitor visitField(int acc, String name, String desc, String sig, Object val) {
                typVariablen(sig, new HashSet<>(), benutzt);
                return null;
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                if (sig != null && sig.startsWith("<")) k.methodenTypParameter.put(name + desc, formaleTypParameter(sig));
                Set<String> eigene = new HashSet<>(), b = new LinkedHashSet<>();
                typVariablen(sig, eigene, b);
                b.removeAll(eigene);
                benutzt.addAll(b);
                return null;
            }
            @Override public void visitEnd() {
                benutzt.removeAll(deklariert);
                k.fehlendeTypVariablen.addAll(benutzt);
            }
            @Override public AnnotationVisitor visitAnnotation(String desc, boolean visible) {
                if (desc.equals("Lkotlin/Metadata;")) k.kotlin = true;
                return null;
            }
            @Override public void visitOuterClass(String owner, String name, String desc) {
                k.umschliessend = owner;
                if (name != null) k.umschliessendeMethode = name + desc;
            }
            @Override public void visitInnerClass(String name, String outer, String inner, int acc) {
                if (name.equals(k.name)) { k.innereKlasse = true; if (inner == null) k.anonym = true; }
            }
        }, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        INFOS.put(k.name, k);
    }

    static byte[] umschreiben(byte[] daten, Remapper namen, Map<String, String[]> umbau, Map<String, String> umbenannt) {
        ClassReader cr = new ClassReader(daten);
        ClassWriter cw = new ClassWriter(0);
        String[] selbst = new String[1];
        ClassVisitor umbauer = new ClassVisitor(Opcodes.ASM9, cw) {
            boolean umgebaut;
            @Override public void visit(int v, int acc, String name, String sig, String sup, String[] itf) {
                selbst[0] = name;
                umgebaut = umbau.containsKey(name);
                KlassenInfo info = INFOS.get(cr.getClassName());
                if (umgebaut || (info != null && !info.innereKlasse)) sig = ergaenzeTypParameter(info, sig, sup, itf);
                if (umgebaut) sig = lambdaMitTypArgument(sig);
                super.visit(v, acc, name, sig, sup, itf);
            }
            @Override public void visitOuterClass(String owner, String name, String desc) {
                if (!umgebaut) super.visitOuterClass(owner, name, desc); // EnclosingMethod fällt weg
            }
            @Override public void visitInnerClass(String name, String outer, String inner, int acc) {
                String[] u = umbau.get(name);
                if (u != null) super.visitInnerClass(name, u[0], u[1], acc | Opcodes.ACC_STATIC);
                else super.visitInnerClass(name, outer, inner, acc);
            }
            boolean kotlin() { KlassenInfo i = INFOS.get(cr.getClassName()); return i != null && i.kotlin; }
            // Kotlin ruft eigene synthetische Hilfen direkt auf (Companion(DefaultConstructorMarker),
            // access$..., foo$default). Vineflower blendet synthetische Member aus, die Aufrufe bleiben.
            // Daher in Kotlin-Klassen sichtbar machen (Brückenmethoden ausgenommen, die erzeugt javac neu).
            @Override public FieldVisitor visitField(int acc, String name, String desc, String sig, Object val) {
                if (umgebaut || kotlin()) acc &= ~Opcodes.ACC_SYNTHETIC;
                return super.visitField(acc, name, desc, sig, val);
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                if ((umgebaut || kotlin()) && (acc & Opcodes.ACC_BRIDGE) == 0) acc &= ~Opcodes.ACC_SYNTHETIC;
                // Kotlin schreibt Konstruktoren von Coroutine-Lambdas als (…, Continuation<? super Foo$1>);
                // der Superkonstruktor erwartet Continuation<Object>. Ohne Signatur: roher Typ, passt.
                if (umgebaut && name.equals("<init>")) sig = null;
                MethodVisitor mv = super.visitMethod(acc, name, desc, sig, ex);
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitLocalVariable(String n, String d, String s, Label a, Label b, int i) {
                        super.visitLocalVariable(n.equals("this") ? n : javaName(n, false), d, s, a, b, i);
                    }
                };
            }
        };
        ClassVisitor protokoll = new ClassVisitor(Opcodes.ASM9, new ClassRemapper(umbauer, namen)) {
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                String n = javaName(name, true);
                if (!n.equals(name)) umbenannt.put(cr.getClassName() + "." + name + desc, n);
                return new MethodVisitor(Opcodes.ASM9, super.visitMethod(acc, name, desc, sig, ex)) {
                    @Override public void visitMethodInsn(int op, String owner, String mName, String mDesc, boolean itf) {
                        boolean fremd = !INFOS.containsKey(owner) && !owner.startsWith("[") && !mName.equals("<init>");
                        if (fremd && (!javaName(mName, true).equals(mName) || bibliothekSynthetisch(owner, mName, mDesc))) {
                            Bruecke b = Bruecke.fuer(op, owner, mName, mDesc, itf);
                            super.visitMethodInsn(Opcodes.INVOKESTATIC, Bruecke.KLASSE, b.name, b.desc, false);
                        } else super.visitMethodInsn(op, owner, mName, mDesc, itf);
                    }
                };
            }
            @Override public FieldVisitor visitField(int acc, String name, String desc, String sig, Object val) {
                String n = javaName(name, false);
                if (!n.equals(name)) umbenannt.put(cr.getClassName() + "." + name, n);
                return super.visitField(acc, name, desc, sig, val);
            }
        };
        cr.accept(protokoll, 0);
        return cw.toByteArray();
    }

    /**
     * Aufrufe von Methoden in Fremdbibliotheken (v.a. kotlin-stdlib), deren Name in Java ungültig ist,
     * z.B. kotlin.UByte.constructor-impl(B)B. Sie werden auf statische Methoden einer generierten
     * Java-Klasse umgeleitet, die das Original per MethodHandle aufruft.
     */
    static final class Bruecke {
        static final String KLASSE = "kotlinbruecke/KotlinBruecke";
        static final Map<String, Bruecke> ALLE = new TreeMap<>();
        int op; String owner, origName, origDesc, name, desc; boolean itf;

        static Bruecke fuer(int op, String owner, String name, String desc, boolean itf) {
            String schluessel = op + " " + owner + "." + name + desc;
            return ALLE.computeIfAbsent(schluessel, x -> {
                Bruecke b = new Bruecke();
                b.op = op; b.owner = owner; b.origName = name; b.origDesc = desc; b.itf = itf;
                b.name = owner.substring(owner.lastIndexOf('/') + 1).replace('$', '_') + "_" + javaName(name, true);
                b.desc = op == Opcodes.INVOKESTATIC ? desc : "(L" + owner + ";" + desc.substring(1);
                return b;
            });
        }

        static String javaTyp(Type t) { return t.getClassName().replace('$', '.'); }

        static void schreibeQuelltext(Path datei) throws IOException {
            StringBuilder sb = new StringBuilder();
            sb.append("package kotlinbruecke;\n\n")
              .append("import java.lang.invoke.MethodHandle;\n")
              .append("import java.lang.invoke.MethodHandles;\n")
              .append("import java.lang.invoke.MethodType;\n\n")
              .append("/**\n")
              .append(" * Brücke zu Bibliotheksmethoden, die Java-Quelltext nicht direkt aufrufen kann:\n")
              .append(" * - JVM-Namen, die in Java ungültig sind, z.B. {@code kotlin.UByte.constructor-impl}\n")
              .append(" *   (Kotlin-Inline-Klassen) oder {@code kotlinx.coroutines.YieldKt.yield}\n")
              .append(" * - synthetische Methoden, die javac ausblendet, z.B. {@code StringsKt.startsWith$default}\n")
              .append(" *   (Kotlin-Standardargumente: Bitmaske gibt an, welche Parameter ihren Standardwert nehmen)\n")
              .append(" * Jeder Aufruf geht über ein MethodHandle auf genau die Originalmethode.\n")
              .append(" *\n")
              .append(" * Diese Datei wird von werkzeuge/BytecodeVorbereiten.java erzeugt – nicht von Hand ändern.\n")
              .append(" */\n")
              .append("public final class KotlinBruecke {\n")
              .append("   private KotlinBruecke() {\n   }\n\n")
              .append("   private static MethodHandle finde(Class<?> klasse, String name, boolean statisch, MethodType typ) {\n")
              .append("      try {\n")
              .append("         MethodHandles.Lookup l = MethodHandles.publicLookup();\n")
              .append("         return statisch ? l.findStatic(klasse, name, typ) : l.findVirtual(klasse, name, typ);\n")
              .append("      } catch (ReflectiveOperationException e) {\n")
              .append("         throw new IllegalStateException(\"Kotlin-Methode nicht gefunden: \" + klasse.getName() + \".\" + name, e);\n")
              .append("      }\n   }\n\n")
              .append("   private static RuntimeException weiter(Throwable t) {\n")
              .append("      if (t instanceof RuntimeException) return (RuntimeException) t;\n")
              .append("      if (t instanceof Error) throw (Error) t;\n")
              .append("      return new RuntimeException(t);\n   }\n");
            Map<String, Integer> felder = new HashMap<>();
            for (Bruecke b : ALLE.values()) {
                int nr = felder.merge(b.name, 1, Integer::sum);
                Type orig = Type.getMethodType(b.origDesc);
                Type neu = Type.getMethodType(b.desc);
                String feld = "MH_" + b.name + (nr > 1 ? "_" + nr : ""); // Überladungen
                boolean statisch = b.op == Opcodes.INVOKESTATIC;
                StringBuilder mt = new StringBuilder("MethodType.methodType(" + javaTyp(orig.getReturnType()) + ".class");
                for (Type a : orig.getArgumentTypes()) mt.append(", ").append(javaTyp(a)).append(".class");
                mt.append(")");
                sb.append("\n   private static final MethodHandle ").append(feld).append(" = finde(")
                  .append(javaTyp(Type.getObjectType(b.owner))).append(".class, \"").append(b.origName).append("\", ")
                  .append(statisch).append(", ").append(mt).append(");\n\n");
                sb.append("   /** Ruft {@code ").append(b.owner.replace('/', '.')).append('.').append(b.origName).append("} auf. */\n");
                String rueck = javaTyp(neu.getReturnType());
                sb.append("   public static ").append(rueck).append(' ').append(b.name).append('(');
                Type[] args = neu.getArgumentTypes();
                StringBuilder aufruf = new StringBuilder();
                for (int i = 0; i < args.length; i++) {
                    if (i > 0) { sb.append(", "); aufruf.append(", "); }
                    sb.append(javaTyp(args[i])).append(" a").append(i);
                    aufruf.append('a').append(i);
                }
                sb.append(") {\n      try {\n         ");
                if (!rueck.equals("void")) sb.append("return (").append(rueck).append(") ");
                sb.append(feld).append(".invokeExact(").append(aufruf).append(");\n")
                  .append("      } catch (Throwable t) {\n         throw weiter(t);\n      }\n   }\n");
            }
            sb.append("}\n");
            Files.writeString(datei, sb.toString());
        }
    }
}
