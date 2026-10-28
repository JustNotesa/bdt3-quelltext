package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;

public class CustomerCapacityReportViewModel extends AbstractCapacityReportViewModel<CustomerCapacityReportModel> {
   private final CustomerCapacityReportGenerator generator;

   @Inject
   protected CustomerCapacityReportViewModel(Bus bus, UIExecutor uiExecutor, CustomerCapacityReportModel model, CustomerCapacityReportGenerator generator) {
      super(bus, uiExecutor, model);
      this.generator = generator;
   }

   @Override
   protected String createReportJson() {
      CustomerCapacityReportUiData reportData = this.createReportData();
      return this.generator.generateJson(reportData);
   }

   private CustomerCapacityReportUiData createReportData() {
      CustomerCapacityReportUiData dataUI = this.generator.generateReportUiData(this.model.getCapacityReportCumulatedDataProperty().get());
      ReportUserInputFormData[] userInput = this.getUserInput();
      if (userInput.length == 2) {
         this.updatePostalInformationWithUserInput(dataUI.getDealerInformation(), userInput[1]);
         this.updatePostalInformationWithUserInput(dataUI.getCustomerInformation(), userInput[0]);
      }

      return dataUI;
   }

   @Override
   protected String getDefaultFileName() {
      return this.capacityReportTexts.customerReport().get();
   }
}
