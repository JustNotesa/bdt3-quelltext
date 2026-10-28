package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.Inject;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.beans.binding.StringBinding;

public class ManufacturerReportViewModel extends AbstractReportViewModel<ManufacturerReportModel> {
   @Inject
   private JsonReportGenerator jsonGenerator;
   @InjectTexts
   private ManufacturerReportViewModel.FilenameTextProperties filenameTextProperties;

   @Inject
   public ManufacturerReportViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor);
   }

   @Override
   String getDefaultFileName() {
      String type = this.filenameTextProperties.bikeHistoryServiceReportManufacturer().get();
      String oemBikeId = this.readAndCheckOemBikeId();
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      String date = LocalDateTime.now().format(dateFormatter);
      String role = "";
      Context currentContext = this.reportsModel.getSystemStateService().getCurrentContextNow();
      switch (currentContext) {
         case OEM:
            role = "_OEM";
            break;
         case SP:
            role = "_SP";
      }

      return date + "_" + type + oemBikeId + role;
   }

   @Override
   String createReportJson(ReportUserInputFormData[] userInput) {
      DealerReportData reportData = this.reportsModel.getReportData().get();
      if (reportData == null) {
         return null;
      }

      if (userInput.length == 1) {
         this.updatePostalInformationWithUserInput(reportData.getDealerInformation(), userInput[0]);
      }

      return this.jsonGenerator.generateDealerReport(reportData);
   }

   @Bundle(tag = "menu", prefix = "MenuModuleStarter")
   protected interface FilenameTextProperties extends TextProperties {
      StringBinding bikeHistoryServiceReportManufacturer();
   }
}
