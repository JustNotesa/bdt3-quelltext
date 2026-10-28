package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.beans.binding.StringBinding;

public class DealerReportViewModel extends AbstractReportViewModel<DealerReportModel> {
   @Inject
   private JsonReportGenerator jsonGenerator;
   @InjectTexts
   private DealerReportViewModel.FilenameTextProperties filenameTextProperties;

   @Inject
   public DealerReportViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor);
   }

   @Override
   String createReportJson(ReportUserInputFormData[] userInput) {
      DealerReportData reportData = this.reportsModel.getReportData().get();
      if (reportData != null) {
         if (userInput.length == 1) {
            this.updatePostalInformationWithUserInput(reportData.getDealerInformation(), userInput[0]);
         }

         return this.jsonGenerator.generateDealerReport(reportData);
      } else {
         return null;
      }
   }

   @Override
   String getDefaultFileName() {
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      String date = LocalDateTime.now().format(dateFormatter);
      String type = this.filenameTextProperties.bikeHistoryServiceReport().get();
      String oemBikeId = this.readAndCheckOemBikeId();
      return date + "_" + type + oemBikeId;
   }

   @Bundle(tag = "menu", prefix = "MenuModuleStarter")
   protected interface FilenameTextProperties extends TextProperties {
      StringBinding bikeHistoryServiceReport();
   }
}
