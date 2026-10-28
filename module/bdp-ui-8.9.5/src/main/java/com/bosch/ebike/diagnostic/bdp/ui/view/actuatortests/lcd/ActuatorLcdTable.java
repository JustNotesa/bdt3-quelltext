package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTable;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorLcdTable extends ThreeColumnsRadioRadioTable<ActuatorLcdTable.LCD_TESTS> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorLcdTable.class);
   private static final String ICON = BdIcon.CIRCLE.getStyleClass() + ",bd-font-size--16";
   private static final String ICON_CIRCLE_FRAME = BdIcon.CIRCLE_FRAME.getStyleClass() + ",bd-font-size--16";
   private ActuatorTableLcdTexts actuatorTableLcdTexts;

   @Inject
   public ActuatorLcdTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      super(bdPopupProvider);
      this.actuatorTableLcdTexts = bdPropertiesFactory.createTextProperties(ActuatorTableLcdTexts.class);
      this.firstColumnTitleTextProperty().bind(this.actuatorTableLcdTexts.titleColOne());
      this.secondColumnTitleTextProperty().bind(this.actuatorTableLcdTexts.titleColTwo());
      this.thirdColumnTitleTextProperty().bind(EMPTY_STRING_BINDING);
   }

   protected StringBinding getFirstColumnLabel(ActuatorLcdTable.LCD_TESTS lcdTest) {
      switch (lcdTest) {
         case RED:
            return this.actuatorTableLcdTexts.testRed();
         case BLUE:
            return this.actuatorTableLcdTexts.testBlue();
         case GREEN:
            return this.actuatorTableLcdTexts.testGreen();
         case WHITE:
            return this.actuatorTableLcdTexts.testWhite();
         default:
            LOGGER.warn("The lcd test is not handled. Empty text will be shown for the lcd test name.");
            return EMPTY_STRING_BINDING;
      }
   }

   protected StringBinding getSecondColumnLabel(ActuatorLcdTable.LCD_TESTS lcdTest) {
      switch (lcdTest) {
         case RED:
            return this.actuatorTableLcdTexts.testRedOptionOne();
         case BLUE:
            return this.actuatorTableLcdTexts.testBlueOptionOne();
         case GREEN:
            return this.actuatorTableLcdTexts.testGreenOptionOne();
         case WHITE:
            return this.actuatorTableLcdTexts.testWhiteOptionOne();
         default:
            LOGGER.warn("The lcd test is not handled. Empty text will be shown for the lcd option ok text.");
            return EMPTY_STRING_BINDING;
      }
   }

   protected StringBinding getThirdColumnLabel(ActuatorLcdTable.LCD_TESTS lcdTest) {
      return this.actuatorTableLcdTexts.testOptionTwo();
   }

   protected StringBinding getHintColumnLabel(ActuatorLcdTable.LCD_TESTS lcdTest) {
      return this.actuatorTableLcdTexts.testTooltip();
   }

   public enum LCD_TESTS implements ThreeColumnsTests {
      BLUE(ActuatorLcdTable.ICON, "bd-fill--light-blue"),
      GREEN(ActuatorLcdTable.ICON, "bd-fill--light-green"),
      RED(ActuatorLcdTable.ICON, "bd-fill--red"),
      WHITE(ActuatorLcdTable.ICON_CIRCLE_FRAME, "bd-fill--black");

      private final String textColor;
      private final String iconColor;
      private final String icon;

      LCD_TESTS(String icon, String fillColor) {
         this.icon = icon;
         this.iconColor = fillColor;
         this.textColor = fillColor;
      }

      @Override
      public String getTextColor() {
         return this.textColor;
      }

      @Override
      public String getIconColor() {
         return this.iconColor;
      }

      @Override
      public String getIcon() {
         return this.icon;
      }
   }
}
