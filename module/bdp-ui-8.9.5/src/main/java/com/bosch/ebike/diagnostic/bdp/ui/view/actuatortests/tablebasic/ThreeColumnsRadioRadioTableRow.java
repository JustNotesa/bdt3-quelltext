package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.control.table.cells.RadioButtonCellProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import java.util.Objects;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ChangeListener;

public class ThreeColumnsRadioRadioTableRow extends ActuatorBasicTableRow {
   private final RadioButtonCellProperties secondColumnProperties = new RadioButtonCellProperties();
   private final RadioButtonCellProperties thirdColumnProperties = new RadioButtonCellProperties();
   private final ChangeListener<Boolean> listenerRadioButtonChangedSelection = (observable, oldValue, newValue) -> {
      if (Boolean.TRUE.equals(newValue)) {
         this.updateTestResultToUi();
      }
   };

   public ThreeColumnsRadioRadioTableRow(
      StringBinding resultTextInitial, StringBinding resultTextOk, StringBinding resultTextError, BdPopupProvider bdPopupProvider
   ) {
      super(resultTextInitial, resultTextOk, resultTextError, bdPopupProvider);
      this.secondColumnProperties.radioButton().selectedProperty().addListener(this.listenerRadioButtonChangedSelection);
      this.thirdColumnProperties.radioButton().selectedProperty().addListener(this.listenerRadioButtonChangedSelection);
   }

   public RadioButtonCellProperties secondColumnProperties() {
      return this.secondColumnProperties;
   }

   public RadioButtonCellProperties thirdColumnProperties() {
      return this.thirdColumnProperties;
   }

   @Override
   protected void updateUiToTestResult() {
      ActuatorBasicTableRow.TestResult testResult = this.testResultProperty().get();
      if (Objects.isNull(testResult)) {
         testResult = ActuatorBasicTableRow.TestResult.INITIAL;
      }

      switch (testResult) {
         case OK:
            this.secondColumnProperties.radioButton().selectedProperty().set(true);
            this.thirdColumnProperties.radioButton().selectedProperty().set(false);
            break;
         case ERROR:
            this.secondColumnProperties.radioButton().selectedProperty().set(false);
            this.thirdColumnProperties.radioButton().selectedProperty().set(true);
            break;
         case INITIAL:
         default:
            this.secondColumnProperties.radioButton().selectedProperty().set(false);
            this.thirdColumnProperties.radioButton().selectedProperty().set(false);
      }
   }

   private void updateTestResultToUi() {
      if (this.secondColumnProperties.radioButton().selectedProperty().get()) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.OK);
      } else if (this.thirdColumnProperties.radioButton().selectedProperty().get()) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.ERROR);
      }
   }
}
