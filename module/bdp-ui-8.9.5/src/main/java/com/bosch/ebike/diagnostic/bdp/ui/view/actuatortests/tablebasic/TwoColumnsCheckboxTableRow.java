package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.control.table.cells.CheckBoxCellProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ChangeListener;

public class TwoColumnsCheckboxTableRow extends ActuatorBasicTableRow {
   private final CheckBoxCellProperties secondColumnNokProperties = new CheckBoxCellProperties();
   private final ChangeListener<Boolean> listenerRadioButtonChangedSelection = (observable, oldValue, newValue) -> this.updateTestResultToUi();

   public TwoColumnsCheckboxTableRow(
      StringBinding resultTextInitial, StringBinding resultTextOk, StringBinding resultTextError, BdPopupProvider bdPopupProvider
   ) {
      super(resultTextInitial, resultTextOk, resultTextError, bdPopupProvider);
      this.secondColumnNokProperties.checkBox().selectedProperty().addListener(this.listenerRadioButtonChangedSelection);
   }

   public CheckBoxCellProperties secondColumnProperties() {
      return this.secondColumnNokProperties;
   }

   @Override
   public Object thirdColumnProperties() {
      return null;
   }

   @Override
   protected void updateUiToTestResult() {
      this.secondColumnNokProperties.checkBox().selectedProperty().set(ActuatorBasicTableRow.TestResult.ERROR == this.testResultProperty().get());
   }

   private void updateTestResultToUi() {
      if (this.secondColumnNokProperties.checkBox().selectedProperty().get()) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.ERROR);
      } else if (this.wasTestSuccessfulBefore()) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.OK);
      } else {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.INITIAL);
      }
   }
}
