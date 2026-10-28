package com.bosch.ebike.diagnostic.base.ui.style.font;

import com.bosch.ebike.diagnostic.base.ui.style.BdFont;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.net.URL;
import javafx.scene.Scene;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum BdFontI18n {
   SANS(BdFont.BOSCH_SANS, "sans"),
   SANS_JP(BdFont.BOSCH_SANS_JP, "sans-jp"),
   SANS_CHS(BdFont.BOSCH_SANS_CHS, "sans-chs"),
   SANS_CHT(BdFont.BOSCH_SANS_CHT, "sans-cht"),
   SANS_KO(BdFont.BOSCH_SANS_KO, "sans-ko");

   private static final Logger LOGGER = LoggerFactory.getLogger(BdFontI18n.class);
   private static String styleClass = "bd-font-i18n";
   private final BdFont font;
   private final String stylesheetSelector;

   public static String getStyleClass() {
      return styleClass;
   }

   public BdFont getFont() {
      return this.font;
   }

   public URL getStylesheet() {
      String stylesheetPath = "/"
         + BdFontI18n.class.getPackageName().replace('.', '/')
         + "/"
         + BdFontI18n.class.getSimpleName()
         + "-"
         + this.stylesheetSelector
         + ".css";
      return BdFontI18n.class.getResource(stylesheetPath);
   }

   BdFontI18n(BdFont font, String stylesheetSelector) {
      this.font = font;
      this.stylesheetSelector = stylesheetSelector;
   }

   public boolean isAssignedTo(Scene scene) {
      String stylesheetPath = this.getStylesheet().toExternalForm();
      return scene.getStylesheets().contains(stylesheetPath);
   }

   public void assignTo(Scene scene) {
      String stylesheetPath = this.getStylesheet().toExternalForm();
      if (!scene.getStylesheets().contains(stylesheetPath)) {
         for (BdFontI18n fontI18N : values()) {
            fontI18N.unassignFrom(scene);
         }

         LOGGER.info(
            "Bind the font "
               + this.font.name()
               + " to all nodes of the scene (root: \""
               + scene.getRoot().toString()
               + "\") that have added the style class \""
               + styleClass
               + "\""
         );
         this.font.load();
         scene.getStylesheets().add(stylesheetPath);
      }
   }

   public void unassignFrom(Scene scene) {
      String stylesheetPath = this.getStylesheet().toExternalForm();
      if (scene.getStylesheets().contains(stylesheetPath)) {
         LOGGER.info(
            "Unbind the font "
               + this.font.name()
               + " from all nodes of the scene (root: \""
               + scene.getRoot().toString()
               + "\") that have added the style class \""
               + styleClass
               + "\""
         );
         scene.getStylesheets().remove(stylesheetPath);
      }
   }

   public static BdFontI18n getFontForLanguage(BdLanguage lang) {
      return switch (lang) {
         case ENGLISH, SWEDISH, PORTUGUESE, POLISH, NORWEGIAN, DUTCH, ITALIAN, FRENCH, FINNISH, SPANISH, DANISH, CZECH, BULGARIAN, GERMAN -> SANS;
         case JAPANESE -> SANS_JP;
         case CHINESE -> SANS_CHS;
         case TAIWANESE -> SANS_CHT;
         case KOREAN -> SANS_KO;
      };
   }
}
