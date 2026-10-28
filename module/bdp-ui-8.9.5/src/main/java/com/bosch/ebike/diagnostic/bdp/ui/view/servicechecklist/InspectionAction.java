package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataChecks;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

public class InspectionAction implements InspectionReportDataChecks {
   private final StringBinding displayTextBinding;
   private final SimpleObjectProperty<ServiceActionResult> result;
   private final SimpleBooleanProperty validationResult;

   public InspectionAction(StringBinding displayTextBinding) {
      this.displayTextBinding = displayTextBinding;
      this.result = new SimpleObjectProperty<>(ServiceActionResult.NOT_CHECKED);
      this.validationResult = new SimpleBooleanProperty(false);
      this.result.addListener((observable, oldValue, newValue) -> this.validate());
   }

   @Override
   public String getCheckText() {
      return this.getDisplayTextBinding().get();
   }

   @Override
   public ServiceActionResult getResult() {
      return this.result.get();
   }

   public void setResult(ServiceActionResult result) {
      if (result == null) {
         result = ServiceActionResult.NOT_CHECKED;
      }

      this.result.set(result);
   }

   public SimpleObjectProperty<ServiceActionResult> resultProperty() {
      return this.result;
   }

   public StringBinding getDisplayTextBinding() {
      return this.displayTextBinding;
   }

   public boolean isValidResult() {
      return this.validationResult.get();
   }

   public ReadOnlyBooleanProperty validationResult() {
      return this.validationResult;
   }

   private void validate() {
      this.validationResult.set(this.result.get() != null && this.result.get() != ServiceActionResult.NOT_CHECKED);
   }
}
