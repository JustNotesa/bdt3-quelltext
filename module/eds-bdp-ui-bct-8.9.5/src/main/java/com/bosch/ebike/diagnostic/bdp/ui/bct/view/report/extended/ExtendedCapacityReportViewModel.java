package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;

public class ExtendedCapacityReportViewModel extends AbstractCapacityReportViewModel<ExtendedCapacityReportModel> {
   private final ExtendedCapacityReportGenerator generator;

   @Inject
   protected ExtendedCapacityReportViewModel(Bus bus, UIExecutor uiExecutor, ExtendedCapacityReportModel model, ExtendedCapacityReportGenerator generator) {
      super(bus, uiExecutor, model);
      this.generator = generator;
   }

   @Override
   public void load() {
      super.load();
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      super.unload();
      this.model.stopSubscriptions();
   }

   @Override
   protected String createReportJson() {
      ExtendedCapacityReportUiData reportData = this.createReportData();
      return this.generator.generateJson(reportData);
   }

   private ExtendedCapacityReportUiData createReportData() {
      ExtendedCapacityReportUiData dataUI = this.generator.generateReportUiData(this.model.getCapacityReportCumulatedDataProperty().get());
      ReportUserInputFormData[] userInput = this.getUserInput();
      if (userInput.length == 1) {
         this.updatePostalInformationWithUserInput(dataUI.getDealerInformation(), userInput[0]);
      }

      return dataUI;
   }

   @Override
   protected String getDefaultFileName() {
      return this.capacityReportTexts.extendedReport().get();
   }
}
