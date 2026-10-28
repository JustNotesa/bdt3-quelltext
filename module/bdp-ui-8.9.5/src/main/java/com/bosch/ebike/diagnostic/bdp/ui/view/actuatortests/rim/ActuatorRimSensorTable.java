package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.rim;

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

public class ActuatorRimSensorTable extends TwoColumnsCheckboxTable {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorRimSensorTable.class);
   private ActuatorTableRimSensorTexts texts;
   private final BdPopupProvider bdPopupProvider;

   @Inject
   public ActuatorRimSensorTable(BdPropertiesFactory bdPropertiesFactory, BdPopupProvider bdPopupProvider) {
      this.bdPopupProvider = bdPopupProvider;
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTableRimSensorTexts.class);
      this.firstColumnTitleTextProperty().bind(this.texts.titleColumnOne());
      this.secondColumnTitleTextProperty().bind(this.texts.titleColumnTwo());
   }

   public TwoColumnsCheckboxTableRow createTableRow(ActuatorRimSensorTable.TESTS test) {
      TwoColumnsCheckboxTableRow row = new TwoColumnsCheckboxTableRow(
         this.texts.stateInitial(), this.texts.stateOk(), this.texts.stateError(), this.bdPopupProvider
      );
      row.firstColumnProperties().spacing().set(15.0);
      row.firstColumnProperties().text().bind(row.getTestResultTextProperty());
      row.firstColumnProperties().textStyleClasses().bind(row.getTestResultTextStyleProperty());
      row.firstColumnProperties().iconStyleClasses().bind(row.getTestResultIconStyleProperty());
      row.firstColumnProperties().textVisible().set(true);
      row.firstColumnProperties().iconVisible().set(true);
      BdCheckboxProperty bdCheckBoxProperty = row.secondColumnProperties().checkBox();
      bdCheckBoxProperty.disableProperty().bind(this.testIsRunningProperty().not());
      bdCheckBoxProperty.visibleProperty().set(true);
      bdCheckBoxProperty.labelTextProperty().bind(this.texts.resultError());
      row.errorHintVisibleProperty().bind(bdCheckBoxProperty.selectedProperty());
      row.errorHintTextProperty().bind(this.getTooltipText(test));
      return row;
   }

   private StringBinding getTooltipText(ActuatorRimSensorTable.TESTS test) {
      if (Objects.isNull(test)) {
         LOGGER.warn("rim test is null and could not be handled. Empty text will be shown for the tooltip");
         return EMPTY_STRING_BINDING;
      }

      if (test == ActuatorRimSensorTable.TESTS.ROTATION_SENSOR) {
         return this.texts.tooltipSensorRotation();
      }

      LOGGER.warn("The selected rim test is not handled. Empty text will be shown for the tooltip");
      return EMPTY_STRING_BINDING;
   }

   public enum TESTS {
      ROTATION_SENSOR;
   }
}
