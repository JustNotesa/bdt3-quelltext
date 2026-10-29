import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.ClassWriter;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.Type;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Setzt eine Klassen-Annotation mit einem Class-Wert nachträglich in eine übersetzte Klasse ein.
 * Nötig, wenn der Wert eine Klasse im Default-Paket ist – das kann Java-Quelltext aus einem benannten
 * Paket nicht ausdrücken (Bosch: {@code @ImplementedBy(UsbControlServiceImpl.class)} an UsbControlService).
 *
 * <pre>java -cp byte-buddy.jar AnnotationNachtragen.java &lt;Klassendatei&gt; &lt;Annotation-Deskriptor&gt; &lt;Wert-Deskriptor&gt;</pre>
 */
public class AnnotationNachtragen {
    public static void main(String[] a) throws Exception {
        Path datei = Path.of(a[0]);
        String annotation = a[1], wert = a[2];
        ClassReader leser = new ClassReader(Files.readAllBytes(datei));
        ClassWriter schreiber = new ClassWriter(0);
        boolean[] vorhanden = {false};
        leser.accept(new ClassVisitor(Opcodes.ASM9, schreiber) {
            @Override
            public AnnotationVisitor visitAnnotation(String desc, boolean sichtbar) {
                if (desc.equals(annotation)) vorhanden[0] = true;
                return super.visitAnnotation(desc, sichtbar);
            }

            @Override
            public void visitEnd() {
                if (!vorhanden[0]) {
                    AnnotationVisitor av = super.visitAnnotation(annotation, true);
                    av.visit("value", Type.getType(wert));
                    av.visitEnd();
                }
                super.visitEnd();
            }
        }, 0);
        Files.write(datei, schreiber.toByteArray());
        System.out.println((vorhanden[0] ? "schon vorhanden: " : "nachgetragen: ") + annotation + " an " + datei.getFileName());
    }
}
