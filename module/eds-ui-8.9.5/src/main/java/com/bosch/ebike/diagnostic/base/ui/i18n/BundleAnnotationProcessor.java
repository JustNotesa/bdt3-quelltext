package com.bosch.ebike.diagnostic.base.ui.i18n;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedOptions;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic.Kind;
import org.apache.commons.lang3.StringUtils;

@SupportedOptions({"path", "outputFile"})
@SupportedAnnotationTypes("com.bosch.ebike.diagnostic.base.ui.properties.Bundle")
@SupportedSourceVersion(SourceVersion.RELEASE_11)
public class BundleAnnotationProcessor extends AbstractProcessor {
   public static final String OUTPUT_FILE = "bundle-annotation.meta";
   private static final Set<String> INTERFACES = Set.of(
      "com.bosch.ebike.diagnostic.base.ui.properties.BdProperties",
      "com.bosch.ebike.diagnostic.base.ui.properties.EnumProperties",
      "com.bosch.ebike.diagnostic.base.ui.properties.FontProperties",
      "com.bosch.ebike.diagnostic.base.ui.properties.ImageProperties",
      "com.bosch.ebike.diagnostic.base.ui.properties.TextProperties"
   );
   private Messager messager;
   private Types typeUtils;
   private TypeMirror baseProperiesType;
   private String path;
   private String outputFile;

   @Override
   public synchronized void init(ProcessingEnvironment processingEnv) {
      super.init(processingEnv);
      this.messager = processingEnv.getMessager();
      this.typeUtils = processingEnv.getTypeUtils();
      Map<String, String> options = processingEnv.getOptions();
      Elements elementUtils = processingEnv.getElementUtils();
      this.path = StringUtils.appendIfMissing(StringUtils.defaultIfEmpty(options.get("path"), "bundle"), "/");
      this.outputFile = StringUtils.defaultIfEmpty(options.get("outputFile"), "bundle-annotation.meta");
      this.baseProperiesType = elementUtils.getTypeElement(BdProperties.class.getName()).asType();
      this.removeFile();
   }

   @Override
   public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
      this.checkBdPropertiesInheritance(roundEnv.getRootElements());
      Set<String> keys = new HashSet<>();

      for (TypeElement annotation : annotations) {
         for (Element element : roundEnv.getElementsAnnotatedWith(annotation)) {
            if (element.getKind() != ElementKind.INTERFACE) {
               this.messager.printMessage(Kind.WARNING, element + " is not an interface. Bundle annotation could be used only on an interface.", element);
            } else {
               keys.add(this.processElement(element));
            }
         }
      }

      this.writeToFile(keys);
      return false;
   }

   private String processElement(Element element) {
      Bundle bundle = element.getAnnotation(Bundle.class);
      String tag = StringUtils.defaultIfEmpty(bundle.tag(), "main");
      String prefix = bundle.prefix();
      String file = this.path + tag;
      return String.join(";", List.of(file, tag, prefix));
   }

   private void removeFile() {
      try {
         Files.deleteIfExists(Path.of(this.outputFile));
      } catch (IOException e) {
         this.messager.printMessage(Kind.ERROR, "Failed to delete Bundle annotation meta: " + this.outputFile + ". Error: " + e.getMessage());
      }
   }

   private void writeToFile(Set<String> keys) {
      if (!keys.isEmpty()) {
         try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.outputFile, true), StandardCharsets.UTF_8))) {
            for (String key : keys) {
               writer.write(key);
               writer.newLine();
            }
         } catch (IOException e) {
            this.messager.printMessage(Kind.ERROR, "Failed to write Bundle annotation meta into: " + this.outputFile + ". Error: " + e.getMessage());
         }
      }
   }

   private void checkBdPropertiesInheritance(Collection<? extends Element> elements) {
      elements.forEach(element -> {
         this.checkBdPropertiesInheritance(element);
         this.checkBdPropertiesInheritance(element.getEnclosedElements());
      });
   }

   private void checkBdPropertiesInheritance(Element element) {
      boolean aClass = element.getKind() == ElementKind.CLASS;
      if ((aClass || element.getKind() == ElementKind.INTERFACE) && this.typeUtils.isAssignable(element.asType(), this.baseProperiesType)) {
         if (aClass) {
            this.messager.printMessage(Kind.ERROR, element + " is a class. BdProperties interface can be extended only by an interface", element);
         } else if (element.getAnnotation(Bundle.class) == null && !INTERFACES.contains(String.valueOf(element))) {
            this.messager.printMessage(Kind.ERROR, element + " interface is not marked with Bundle annotation", element);
         }
      }
   }
}
