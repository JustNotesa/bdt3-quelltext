package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import javafx.beans.binding.StringBinding;

public class ThreeColumnsIconTextCheckboxTableRow extends ThreeColumnsIconTextCheckboxTableRowBase {
   private final boolean rememberAnSuccessTestResult;

   public ThreeColumnsIconTextCheckboxTableRow(
      StringBinding resultTextInitial, StringBinding resultTextOk, StringBinding resultTextError, BdPopupProvider bdPopupProvider
   ) {
      this(resultTextInitial, resultTextOk, resultTextError, true, bdPopupProvider);
   }

   public ThreeColumnsIconTextCheckboxTableRow(
      StringBinding resultTextInitial,
      StringBinding resultTextOk,
      StringBinding resultTextError,
      boolean rememberAnSuccessTestResult,
      BdPopupProvider bdPopupProvider
   ) {
      super(resultTextInitial, resultTextOk, resultTextError, bdPopupProvider);
      ListenerHandle.createReadableFor(this.thirdColumnProperties.checkBox().selectedProperty(), this::onCheckboxSelectionChanged).subscribe();
      this.rememberAnSuccessTestResult = rememberAnSuccessTestResult;
   }

   @Override
   protected void updateUiToTestResult() {
      this.thirdColumnProperties.checkBox().selectedProperty().set(ActuatorBasicTableRow.TestResult.ERROR == this.testResultProperty().get());
   }

   protected void onCheckboxSelectionChanged(Boolean checked) {
      if (this.thirdColumnProperties.checkBox().selectedProperty().get()) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.ERROR);
      } else if (this.rememberAnSuccessTestResult && this.wasTestSuccessfulBefore()) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.OK);
      } else if (this.testResultProperty().get() != ActuatorBasicTableRow.TestResult.OK) {
         this.testResultProperty().set(ActuatorBasicTableRow.TestResult.INITIAL);
      }
   }
}
