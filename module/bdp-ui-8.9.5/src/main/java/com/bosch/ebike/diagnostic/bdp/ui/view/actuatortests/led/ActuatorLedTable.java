package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.led;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd.ThreeColumnsTests;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTable;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorLedTable extends ThreeColumnsRadioRadioTable<ActuatorLedTable.LED_TESTS> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorLedTable.class);
   private static final String ICON = BdIcon.LIGHTBULB.getStyleClass() + ",bd-font-size--26";
   private ActuatorTableLedTexts ledTexts;

   @Inject
   public ActuatorLedTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      super(bdPopupProvider);
      this.ledTexts = bdPropertiesFactory.createTextProperties(ActuatorTableLedTexts.class);
      this.firstColumnTitleTextProperty().bind(this.ledTexts.titleColOne());
      this.secondColumnTitleTextProperty().bind(this.ledTexts.titleColTwo());
      this.thirdColumnTitleTextProperty().bind(EMPTY_STRING_BINDING);
   }

   protected StringBinding getFirstColumnLabel(ActuatorLedTable.LED_TESTS ledTest) {
      switch (ledTest) {
         case RED:
            return this.ledTexts.testRed();
         case BLUE:
            return this.ledTexts.testBlue();
         case GREEN:
            return this.ledTexts.testGreen();
         case ORANGE:
            return this.ledTexts.testOrange();
         default:
            LOGGER.warn("The selected led test is not handled. Empty text will be shown for the led test name.");
            return EMPTY_STRING_BINDING;
      }
   }

   protected StringBinding getSecondColumnLabel(ActuatorLedTable.LED_TESTS ledTest) {
      switch (ledTest) {
         case RED:
            return this.ledTexts.testRedOptionOne();
         case BLUE:
            return this.ledTexts.testBlueOptionOne();
         case GREEN:
            return this.ledTexts.testGreenOptionOne();
         case ORANGE:
            return this.ledTexts.testOrangeOptionOne();
         default:
            LOGGER.warn("The selected led test is not handled. Empty text will be shown for the led option ok text.");
            return EMPTY_STRING_BINDING;
      }
   }

   protected StringBinding getThirdColumnLabel(ActuatorLedTable.LED_TESTS ledTest) {
      switch (ledTest) {
         case RED:
            return this.ledTexts.testRedOptionTwo();
         case BLUE:
            return this.ledTexts.testBlueOptionTwo();
         case GREEN:
            return this.ledTexts.testGreenOptionTwo();
         case ORANGE:
            return this.ledTexts.testOrangeOptionTwo();
         default:
            LOGGER.warn("The selected led test is not handled. Empty text will be shown for the led test result text.");
            return EMPTY_STRING_BINDING;
      }
   }

   protected StringBinding getHintColumnLabel(ActuatorLedTable.LED_TESTS ledTest) {
      switch (ledTest) {
         case RED:
            return this.ledTexts.testRedTooltip();
         case BLUE:
            return this.ledTexts.testBlueTooltip();
         case GREEN:
            return this.ledTexts.testGreenTooltip();
         case ORANGE:
            return this.ledTexts.testOrangeTooltip();
         default:
            LOGGER.warn("The selected test is not handled. Empty text will be shown for the tooltip");
            return EMPTY_STRING_BINDING;
      }
   }

   public enum LED_TESTS implements ThreeColumnsTests {
      BLUE(ActuatorLedTable.ICON, "bd-fill--light-blue"),
      GREEN(ActuatorLedTable.ICON, "bd-fill--light-green"),
      RED(ActuatorLedTable.ICON, "bd-fill--red"),
      ORANGE(ActuatorLedTable.ICON, "bd-fill--warning");

      private final String fillColor;
      private final String icon;

      LED_TESTS(String icon, String fillColor) {
         this.icon = icon;
         this.fillColor = fillColor;
      }

      @Override
      public String getTextColor() {
         return this.fillColor;
      }

      @Override
      public String getIconColor() {
         return this.fillColor;
      }

      @Override
      public String getIcon() {
         return this.icon;
      }
   }
}
