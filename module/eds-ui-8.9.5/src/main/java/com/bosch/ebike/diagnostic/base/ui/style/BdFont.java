package com.bosch.ebike.diagnostic.base.ui.style;

import java.io.InputStream;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum BdFont {
   BOSCH_ICON("bd-font-family--icon"),
   BOSCH_SANS("bd-font-family--sans"),
   BOSCH_SANS_JP("bd-font-family--sans-jp"),
   BOSCH_SANS_CHS("bd-font-family--sans-chs"),
   BOSCH_SANS_CHT("bd-font-family--sans-cht"),
   BOSCH_SANS_KO("bd-font-family--sans-ko");

   static final Logger LOGGER = LoggerFactory.getLogger(BdFont.class);
   private final String styleClass;

   public String getStyleClass() {
      return this.styleClass;
   }

   BdFont(String styleClass) {
      this.styleClass = styleClass;
   }

   public void load() {
      int fontSize = 12;

      for (BdFont.BdExplicitFont explicitFont : BdFont.BdExplicitFont.values()) {
         if (this == explicitFont.getBase()) {
            explicitFont.load(fontSize);
         }
      }
   }

   public BdFont.BdExplicitFont load(FontWeight weight, FontPosture posture) {
      int fontSize = 12;

      for (BdFont.BdExplicitFont explicitFont : BdFont.BdExplicitFont.values()) {
         if (this == explicitFont.getBase() && weight == explicitFont.getWeight() && posture == explicitFont.getPosture()) {
            return explicitFont.load(fontSize);
         }
      }

      return null;
   }

   public enum BdExplicitFont {
      BOSCH_ICON_NORMAL_REGULAR(BdFont.BOSCH_ICON, "Bosch Icon", FontWeight.NORMAL, FontPosture.REGULAR, "/fonts/BoschIcon.ttf"),
      BOSCH_SANS_NORMAL_REGULAR(BdFont.BOSCH_SANS, "Bosch Sans Regular", FontWeight.NORMAL, FontPosture.REGULAR, "/fonts/BoschSans-NormalRegular.ttf"),
      BOSCH_SANS_NORMAL_ITALIC(BdFont.BOSCH_SANS, "Bosch Sans Regular", FontWeight.NORMAL, FontPosture.ITALIC, "/fonts/BoschSans-NormalItalic.ttf"),
      BOSCH_SANS_BLACK_REGULAR(BdFont.BOSCH_SANS, "Bosch Sans Black", FontWeight.BLACK, FontPosture.REGULAR, "/fonts/BoschSans-BlackRegular.ttf"),
      BOSCH_SANS_BLACK_ITALIC(BdFont.BOSCH_SANS, "Bosch Sans Black", FontWeight.BLACK, FontPosture.ITALIC, "/fonts/BoschSans-BlackItalic.ttf"),
      BOSCH_SANS_BOLD_REGULAR(BdFont.BOSCH_SANS, "Bosch Sans Bold", FontWeight.BOLD, FontPosture.REGULAR, "/fonts/BoschSans-BoldRegular.ttf"),
      BOSCH_SANS_BOLD_ITALIC(BdFont.BOSCH_SANS, "Bosch Sans Bold", FontWeight.BOLD, FontPosture.ITALIC, "/fonts/BoschSans-BoldItalic.ttf"),
      BOSCH_SANS_LIGHT_REGULAR(BdFont.BOSCH_SANS, "Bosch Sans Light", FontWeight.LIGHT, FontPosture.REGULAR, "/fonts/BoschSans-LightRegular.ttf"),
      BOSCH_SANS_LIGHT_ITALIC(BdFont.BOSCH_SANS, "Bosch Sans Light", FontWeight.LIGHT, FontPosture.ITALIC, "/fonts/BoschSans-LightItalic.ttf"),
      BOSCH_SANS_MEDIUM_REGULAR(BdFont.BOSCH_SANS, "Bosch Sans Medium", FontWeight.MEDIUM, FontPosture.REGULAR, "/fonts/BoschSans-MediumRegular.ttf"),
      BOSCH_SANS_MEDIUM_ITALIC(BdFont.BOSCH_SANS, "Bosch Sans Medium", FontWeight.MEDIUM, FontPosture.ITALIC, "/fonts/BoschSans-MediumItalic.ttf"),
      BOSCH_SANS_JP_NORMAL_REGULAR(BdFont.BOSCH_SANS_JP, "Bosch Sans JP", FontWeight.NORMAL, FontPosture.REGULAR, "/fonts/BoschSans-JP-NormalRegular.ttf"),
      BOSCH_SANS_JP_BOLD_REGULAR(BdFont.BOSCH_SANS_JP, "Bosch Sans JP Bold", FontWeight.BOLD, FontPosture.REGULAR, "/fonts/BoschSans-JP-BoldRegular.ttf"),
      BOSCH_SANS_CHS_NORMAL_REGULAR(BdFont.BOSCH_SANS_CHS, "Bosch Sans CHS", FontWeight.NORMAL, FontPosture.REGULAR, "/fonts/BoschSans-CHS-NormalRegular.ttf"),
      BOSCH_SANS_CHS_BOLD_REGULAR(BdFont.BOSCH_SANS_CHS, "Bosch Sans CHS Bold", FontWeight.BOLD, FontPosture.REGULAR, "/fonts/BoschSans-CHS-BoldRegular.ttf"),
      BOSCH_SANS_CHT_NORMAL_REGULAR(BdFont.BOSCH_SANS_CHT, "Bosch Sans CHT", FontWeight.NORMAL, FontPosture.REGULAR, "/fonts/BoschSans-CHT-NormalRegular.ttf"),
      BOSCH_SANS_CHT_BOLD_REGULAR(BdFont.BOSCH_SANS_CHT, "Bosch Sans CHT Bold", FontWeight.BOLD, FontPosture.REGULAR, "/fonts/BoschSans-CHT-BoldRegular.ttf"),
      BOSCH_SANS_KO_NORMAL_REGULAR(BdFont.BOSCH_SANS_KO, "Bosch Sans KO", FontWeight.NORMAL, FontPosture.REGULAR, "/fonts/BoschSans-KO-NormalRegular.ttf"),
      BOSCH_SANS_KO_BOLD_REGULAR(BdFont.BOSCH_SANS_KO, "Bosch Sans KO Bold", FontWeight.BOLD, FontPosture.REGULAR, "/fonts/BoschSans-KO-BoldRegular.ttf");

      BdFont base;
      String name;
      BdFont.BdExplicitFont.Status status;
      FontWeight weight;
      FontPosture posture;
      String pathToFile;
      Font font;

      BdExplicitFont(BdFont base, String name, FontWeight weight, FontPosture posture, String pathToFile) {
         this.base = base;
         this.name = name;
         this.weight = weight;
         this.posture = posture;
         this.pathToFile = pathToFile;
      }

      public BdFont getBase() {
         return this.base;
      }

      public String getName() {
         return this.name;
      }

      public BdFont.BdExplicitFont.Status getStatus() {
         this.lazyInit();
         return this.status;
      }

      public FontWeight getWeight() {
         return this.weight;
      }

      public FontPosture getPosture() {
         return this.posture;
      }

      public Font getFont() {
         return this.font;
      }

      public BdFont.BdExplicitFont load(int fontSize) {
         this.lazyInit();
         if (BdFont.BdExplicitFont.Status.LOADABLE == this.status) {
            this.font = load(this.name, this.posture, this.pathToFile, fontSize);
            this.status = null != this.font ? BdFont.BdExplicitFont.Status.LOADED : BdFont.BdExplicitFont.Status.ERRONEOUS;
         }

         return this;
      }

      private void lazyInit() {
         if (this.status == null) {
            if (this.pathToFile != null) {
               this.status = BdFont.BdExplicitFont.Status.LOADABLE;
            } else {
               this.status = BdFont.BdExplicitFont.Status.NOT_AVAILABLE;
               BdFont.LOGGER.error("\"{}\" font: no file path supported", this.name);
            }
         }
      }

      static Font load(String expectedName, FontPosture expectedPosture, String pathToFile, int fontSize) {
         if (null == pathToFile) {
            BdFont.LOGGER.error("\"{}\" font: could not load \"{}\" posture\nDETAILS: no file path supported", expectedName, expectedPosture);
            return null;
         } else {
            InputStream inStream = BdFont.class.getResourceAsStream(pathToFile);
            if (null == inStream) {
               BdFont.LOGGER
                  .error("\"{}\" font: could not load \"{}\" posture\nDETAILS: unable to open file \"{}\"", expectedName, expectedPosture, pathToFile);
               return null;
            } else {
               Font font = Font.loadFont(inStream, fontSize);
               if (null == font) {
                  BdFont.LOGGER
                     .error("\"{}\" font: could not load \"{}\" posture\nDETAILS: unable to load font from \"{}\"", expectedName, expectedPosture, pathToFile);
                  return null;
               } else {
                  String family = font.getFamily();
                  if (!family.equals(expectedName)) {
                     BdFont.LOGGER
                        .error(
                           "\"{}\" font: could not load \"{}\" posture\nDETAILS: font of \"{}\" belongs to another family (\"{}\")",
                           expectedName,
                           expectedPosture,
                           pathToFile,
                           family
                        );
                     return null;
                  } else {
                     String posture = font.getStyle().toUpperCase();
                     if (!posture.equals(expectedPosture.toString())) {
                        BdFont.LOGGER
                           .error(
                              "\"{}\" font: could not load \"{}\" posture\nDETAILS: font of \"{}\" belongs to another posture (\"{}\")",
                              expectedName,
                              expectedPosture,
                              pathToFile,
                              posture
                           );
                        return null;
                     } else {
                        BdFont.LOGGER.trace("\"{}\" font family: \"{}\" posture loaded", family, posture);
                        return font;
                     }
                  }
               }
            }
         }
      }

      public enum Status {
         NOT_AVAILABLE,
         LOADABLE,
         LOADED,
         ERRONEOUS;
      }
   }
}
