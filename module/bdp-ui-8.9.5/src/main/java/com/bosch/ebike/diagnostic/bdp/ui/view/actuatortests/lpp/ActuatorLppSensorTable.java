package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd.ThreeColumnsTests;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTableRow;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.scene.control.ToggleGroup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorLppSensorTable extends ThreeColumnsRadioRadioTable<ActuatorLppSensorTable.TESTS> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorLppSensorTable.class);
   private static final String ICON_COLOR = "bd-fill--black";
   private final LanguageWrapper language;
   private ActuatorTableLppSensorTexts texts;

   @Inject
   public ActuatorLppSensorTable(BdPropertiesFactory bdPropertiesFactory, LanguageWrapper language, BdPopupProvider bdPopupProvider) {
      super(bdPopupProvider);
      this.language = language;
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTableLppSensorTexts.class);
      this.firstColumnTitleTextProperty().bind(this.texts.titleColumnOne());
      this.secondColumnTitleTextProperty().bind(this.texts.titleColumnTwo());
      this.thirdColumnTitleTextProperty().bind(EMPTY_STRING_BINDING);
   }

   public ThreeColumnsRadioRadioTableRow createTableRow(ActuatorLppSensorTable.TESTS test, ReadOnlyBooleanProperty isActiveStateFirstColumn) {
      StringBinding testOkBinding = this.getSecondColumnLabel(test);
      StringBinding testErrorBinding = this.getThirdColumnLabel(test);
      ThreeColumnsRadioRadioTableRow row = new ThreeColumnsRadioRadioTableRow(EMPTY_STRING_BINDING, testOkBinding, testErrorBinding, this.bdPopupProvider);
      ToggleGroup toggleGroup = new ToggleGroup();
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().text().bind(this.createTextBindingColumnOne(test, isActiveStateFirstColumn));
      row.firstColumnProperties().textStyleClasses().set("bd-fill--black,bd-font-size--16");
      row.firstColumnProperties().iconStyleClasses().bind(this.createIconStyleBindingColumnOne(test, isActiveStateFirstColumn));
      row.firstColumnProperties().textVisible().set(true);
      row.firstColumnProperties().iconVisible().set(true);
      BdRadioButtonProperty rdbtnOk = row.secondColumnProperties().radioButton();
      rdbtnOk.toggleGroupProperty().set(toggleGroup);
      rdbtnOk.disableProperty().bind(this.testIsRunningProperty().not());
      rdbtnOk.visibleProperty().set(true);
      rdbtnOk.labelTextProperty().bind(this.getSecondColumnLabel(test));
      BdRadioButtonProperty rdbtnNok = row.thirdColumnProperties().radioButton();
      rdbtnNok.toggleGroupProperty().set(toggleGroup);
      rdbtnNok.disableProperty().bind(this.testIsRunningProperty().not());
      rdbtnNok.visibleProperty().set(true);
      rdbtnNok.labelTextProperty().bind(this.getThirdColumnLabel(test));
      row.errorHintVisibleProperty().bind(rdbtnNok.selectedProperty());
      row.errorHintTextProperty().bind(this.getHintColumnLabel(test));
      return row;
   }

   private StringBinding createTextBindingColumnOne(ActuatorLppSensorTable.TESTS test, ReadOnlyBooleanProperty isActiveStateFirstColumn) {
      return Bindings.createStringBinding(() -> {
         String text = "";
         if (Objects.isNull(test)) {
            LOGGER.warn("The selected light power port test is null and could not be handled. Empty text will be shown for the test name.");
         } else if (ActuatorLppSensorTable.TESTS.LIGHT == test) {
            text = isActiveStateFirstColumn.get() ? this.texts.lightOn().get() : this.texts.lightOff().get();
         } else {
            LOGGER.warn("The selected light power port test is not handled. Empty text will be shown for the test name.");
         }

         return text;
      }, isActiveStateFirstColumn, this.language.selectedLanguageProperty());
   }

   private StringBinding createIconStyleBindingColumnOne(ActuatorLppSensorTable.TESTS test, ReadOnlyBooleanProperty isActiveStateFirstColumn) {
      return Bindings.createStringBinding(() -> {
         String text = "bd-font-size--26";
         if (Objects.nonNull(test)) {
            text = text + "," + (isActiveStateFirstColumn.get() ? test.fillColor : "bd-fill--black") + "," + test.getIcon();
         } else {
            LOGGER.warn("light power port test is null and could not be handled. No icon will be shown.");
         }

         return text;
      }, isActiveStateFirstColumn);
   }

   protected StringBinding getFirstColumnLabel(ActuatorLppSensorTable.TESTS test) {
      return EMPTY_STRING_BINDING;
   }

   protected StringBinding getSecondColumnLabel(ActuatorLppSensorTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("light power port test is null and could not be handled. Empty text will be shown for the ok option text");
         return EMPTY_STRING_BINDING;
      }

      if (test == ActuatorLppSensorTable.TESTS.LIGHT) {
         return this.texts.resultOk();
      }

      LOGGER.warn("The selected light power port test is not handled. Empty text will be shown for the ok option text");
      return EMPTY_STRING_BINDING;
   }

   protected StringBinding getThirdColumnLabel(ActuatorLppSensorTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("light power port test is null and could not be handled. Empty text will be shown for the nok option text");
         return EMPTY_STRING_BINDING;
      }

      if (test == ActuatorLppSensorTable.TESTS.LIGHT) {
         return this.texts.resultError();
      }

      LOGGER.warn("The selected light power port test is not handled. Empty text will be shown for the nok option text");
      return EMPTY_STRING_BINDING;
   }

   protected StringBinding getHintColumnLabel(ActuatorLppSensorTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("light power port test is null and could not be handled. Empty text will be shown for the tooltip");
         return EMPTY_STRING_BINDING;
      }

      if (test == ActuatorLppSensorTable.TESTS.LIGHT) {
         return this.texts.tooltipLight();
      }

      LOGGER.warn("The selected light power port test is not handled. Empty text will be shown for the tooltip");
      return EMPTY_STRING_BINDING;
   }

   public enum TESTS implements ThreeColumnsTests {
      LIGHT(BdIcon.SUN.getStyleClass(), "bd-fill--light-green");

      private final String icon;
      private final String fillColor;

      TESTS(String icon, String iconAndTextColor) {
         this.icon = icon;
         this.fillColor = iconAndTextColor;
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
