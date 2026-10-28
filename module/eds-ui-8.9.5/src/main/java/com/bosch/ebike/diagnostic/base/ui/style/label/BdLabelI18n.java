package com.bosch.ebike.diagnostic.base.ui.style.label;

import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.net.URL;
import javafx.scene.Scene;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum BdLabelI18n {
   LATIN("latin"),
   GLOBAL("global");

   private static final Logger LOGGER = LoggerFactory.getLogger(BdLabelI18n.class);
   private static String styleClass = "bd-label-i18n";
   private final String stylesheetSelector;

   public static String getStyleClass() {
      return styleClass;
   }

   public URL getStylesheet() {
      String stylesheetPath = "/"
         + BdLabelI18n.class.getPackageName().replace('.', '/')
         + "/"
         + BdLabelI18n.class.getSimpleName()
         + "-"
         + this.stylesheetSelector
         + ".css";
      return BdLabelI18n.class.getResource(stylesheetPath);
   }

   BdLabelI18n(String stylesheetSelector) {
      this.stylesheetSelector = stylesheetSelector;
   }

   public boolean isAssignedTo(Scene scene) {
      String stylesheetPath = this.getStylesheet().toExternalForm();
      return scene.getStylesheets().contains(stylesheetPath);
   }

   public void assignTo(Scene scene) {
      String stylesheetPath = this.getStylesheet().toExternalForm();
      if (!scene.getStylesheets().contains(stylesheetPath)) {
         for (BdLabelI18n labelI18N : values()) {
            labelI18N.unassignFrom(scene);
         }

         LOGGER.info(
            "Bind the "
               + this.name()
               + " label configuration to all nodes of the scene (root: \""
               + scene.getRoot().toString()
               + "\") that have added the style class \""
               + styleClass
               + "\""
         );
         scene.getStylesheets().add(stylesheetPath);
      }
   }

   public void unassignFrom(Scene scene) {
      String stylesheetPath = this.getStylesheet().toExternalForm();
      if (scene.getStylesheets().contains(stylesheetPath)) {
         LOGGER.info(
            "Unbind the "
               + this.name()
               + " label configuration from all nodes of the scene (root: \""
               + scene.getRoot().toString()
               + "\") that have added the style class \""
               + styleClass
               + "\""
         );
         scene.getStylesheets().remove(stylesheetPath);
      }
   }

   public static BdLabelI18n getLabelConfigurationForLanguage(BdLanguage lang) {
      return switch (lang) {
         case ENGLISH, SWEDISH, PORTUGUESE, POLISH, NORWEGIAN, DUTCH, ITALIAN, FRENCH, FINNISH, SPANISH, DANISH, CZECH, BULGARIAN, GERMAN -> LATIN;
         case JAPANESE -> GLOBAL;
         case CHINESE -> GLOBAL;
         case TAIWANESE -> GLOBAL;
         case KOREAN -> GLOBAL;
      };
   }
}
