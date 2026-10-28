package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableRow;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorAlsTable extends ThreeColumnsIconTextCheckboxTable {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorAlsTable.class);
   private static final String ICON_COLOR = "bd-fill--black";
   private ActuatorTableAlsTexts texts;
   private final BdPopupProvider bdPopupProvider;

   @Inject
   public ActuatorAlsTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      this.bdPopupProvider = bdPopupProvider;
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTableAlsTexts.class);
      this.firstColumnTitleTextProperty().bind(this.texts.titleColumnOne());
      this.secondColumnTitleTextProperty().bind(this.texts.titleColumnTwo());
      this.thirdColumnTitleTextProperty().bind(this.texts.titleColumnThree());
   }

   public ThreeColumnsIconTextCheckboxTableRow createTableRow(ActuatorAlsTable.TESTS test) {
      ThreeColumnsIconTextCheckboxTableRow row = new ThreeColumnsIconTextCheckboxTableRow(
         this.texts.stateInitial(), this.texts.stateOk(), this.texts.stateError(), this.bdPopupProvider
      );
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().textStyleClasses().set("bd-fill--black,bd-font-size--16");
      row.firstColumnProperties().iconStyleClasses().set("bd-fill--black," + (Objects.nonNull(test) ? test.iconClass + "," : "") + "bd-font-size--26");
      row.firstColumnProperties().iconVisible().set(true);
      row.firstColumnProperties().text().bind(this.getTestTextBinding(test));
      row.firstColumnProperties().textVisible().set(true);
      row.secondColumnProperties().spacing().set(15.0);
      row.secondColumnProperties().text().bind(row.getTestResultTextProperty());
      row.secondColumnProperties().iconStyleClasses().bind(row.getTestResultIconStyleProperty());
      row.secondColumnProperties().textStyleClasses().bind(row.getTestResultTextStyleProperty());
      row.secondColumnProperties().textVisible().set(true);
      row.secondColumnProperties().iconVisible().set(true);
      BdCheckboxProperty bdCheckBoxProperty = row.thirdColumnProperties().checkBox();
      bdCheckBoxProperty.visibleProperty().set(true);
      bdCheckBoxProperty.labelTextProperty().bind(this.texts.resultError());
      bdCheckBoxProperty.disableProperty().bind(this.testIsRunningProperty().not());
      row.errorHintVisibleProperty().bind(bdCheckBoxProperty.selectedProperty());
      row.errorHintTextProperty().bind(this.getTooltipText(test));
      return row;
   }

   private StringBinding getTestTextBinding(ActuatorAlsTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("Test was set to null. Empty text will be shown for the test text.");
         return EMPTY_STRING_BINDING;
      }

      switch (test) {
         case ILLUMINATE_SENSOR:
            return this.texts.sensorIlluminate();
         case DARKEN_SENSOR:
            return this.texts.sensorDarken();
         default:
            LOGGER.warn("Test is unknown. Empty text will be shown for the test text.");
            return EMPTY_STRING_BINDING;
      }
   }

   private StringBinding getTooltipText(ActuatorAlsTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("The selected test is null and could not be handled. Empty text will be shown for the tooltip");
         return EMPTY_STRING_BINDING;
      }

      switch (test) {
         case ILLUMINATE_SENSOR:
            return this.texts.tooltipSensorIlluminate();
         case DARKEN_SENSOR:
            return this.texts.tooltipSensorDarken();
         default:
            LOGGER.warn("The selected test is not handled. Empty text will be shown for the tooltip");
            return EMPTY_STRING_BINDING;
      }
   }

   public enum TESTS {
      ILLUMINATE_SENSOR(BdIcon.SUN.getStyleClass()),
      DARKEN_SENSOR(BdIcon.SUN_OFF_DISABLED_BOLD.getStyleClass());

      private final String iconClass;

      TESTS(String iconClass) {
         this.iconClass = iconClass;
      }

      String getIconClass() {
         return this.iconClass;
      }
   }
}
