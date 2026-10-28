package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.absrear;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.TwoColumnsCheckboxTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.TwoColumnsCheckboxTableRow;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorAbsRearSensorTable extends TwoColumnsCheckboxTable {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorAbsRearSensorTable.class);
   private ActuatorTableAbsRearSensorTexts texts;
   private final BdPopupProvider bdPopupProvider;

   @Inject
   public ActuatorAbsRearSensorTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      this.bdPopupProvider = bdPopupProvider;
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTableAbsRearSensorTexts.class);
      this.firstColumnTitleTextProperty().bind(this.texts.titleColumnOne());
      this.secondColumnTitleTextProperty().bind(this.texts.titleColumnTwo());
   }

   public TwoColumnsCheckboxTableRow createTableRow(ActuatorAbsRearSensorTable.TESTS test) {
      TwoColumnsCheckboxTableRow row = new TwoColumnsCheckboxTableRow(
         this.texts.stateInitial(), this.texts.stateOk(), this.texts.stateError(), this.bdPopupProvider
      );
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().text().bind(row.getTestResultTextProperty());
      row.firstColumnProperties().textStyleClasses().bind(row.getTestResultTextStyleProperty());
      row.firstColumnProperties().textVisible().set(true);
      row.firstColumnProperties().iconVisible().set(true);
      row.firstColumnProperties().iconStyleClasses().bind(row.getTestResultIconStyleProperty());
      BdCheckboxProperty bdCheckBoxProperty = row.secondColumnProperties().checkBox();
      bdCheckBoxProperty.visibleProperty().set(true);
      bdCheckBoxProperty.disableProperty().bind(this.testIsRunningProperty().not());
      bdCheckBoxProperty.labelTextProperty().bind(this.texts.resultError());
      row.errorHintVisibleProperty().bind(bdCheckBoxProperty.selectedProperty());
      row.errorHintTextProperty().bind(this.getTooltipText(test));
      return row;
   }

   private StringBinding getTooltipText(ActuatorAbsRearSensorTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("ABS test is null and could not be handled. Empty text will be shown for the tooltip");
         return EMPTY_STRING_BINDING;
      }

      if (test == ActuatorAbsRearSensorTable.TESTS.ROTATION_SENSOR) {
         return this.texts.tooltipSensorRotation();
      }

      LOGGER.warn("The selected ABS test is not handled. Empty text will be shown for the tooltip");
      return EMPTY_STRING_BINDING;
   }

   public enum TESTS {
      ROTATION_SENSOR;
   }
}
