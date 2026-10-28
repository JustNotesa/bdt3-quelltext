package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class CustomerReportViewModel extends AbstractReportViewModel<CustomerReportModel> {
   @Inject
   private JsonReportGenerator jsonGenerator;
   @Inject
   private PdfReportUtils pdfReportUtils;
   @InjectTexts
   private CustomerReportViewModel.FilenameTextProperties filenameTextProperties;
   private final BooleanProperty viewIsLoadedProperty = new SimpleBooleanProperty(false);
   private final BdButtonProperty addToServiceBookButtonProperty = new BdButtonProperty();

   @Inject
   public CustomerReportViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor);
   }

   @Override
   String createReportJson(ReportUserInputFormData[] userInput) {
      CustomerReportData reportData = this.reportsModel.getReportData().get();
      if (reportData != null) {
         if (userInput.length == 2) {
            this.updatePostalInformationWithUserInput(reportData.getDealerInformation(), userInput[1]);
            this.updatePostalInformationWithUserInput(reportData.getCustomerInformation(), userInput[0]);
         }

         return this.jsonGenerator.generateCustomerReport(reportData);
      } else {
         return null;
      }
   }

   @Override
   String getDefaultFileName() {
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      String date = LocalDateTime.now().format(dateFormatter);
      String type = this.filenameTextProperties.bikeHistoryClientReport().get();
      String oemBikeId = this.readAndCheckOemBikeId();
      return date + "_" + type + oemBikeId;
   }

   @Override
   void initActionBarButtons() {
      super.initActionBarButtons();
      this.addToServiceBookButtonProperty.setType(ButtonType.TERTIARY);
      this.addToServiceBookButtonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.addToServiceBookButtonProperty.setIcon(BdIcon.DOCUMENT);
      this.addToServiceBookButtonProperty
         .setOnAction(
            event -> {
               ReportUserInputFormData[] userInput = this.getUserInput();
               ReportUserInputFormData userInputDealerAddress = userInput.length > 1 ? userInput[1] : null;
               DeactivatedServiceBookEntries deactivatedServiceBookEntries = this.getBus().read(DeactivatedEntriesOfCurrentBike.INSTANCE);
               this.reportsModel
                  .addLatestReportToServiceBook(
                     userInputDealerAddress,
                     deactivatedServiceBookEntries,
                     this.pdfReportUtils.getActualNextServiceData(),
                     this.getEncodedSupportModeChartImage()
                  );
            }
         );
      this.addToServiceBookButtonProperty.labelTextProperty().bind(this.getReportActionBarViewTexts().addToServiceBook());
      this.addToServiceBookButtonProperty.visibleProperty().bind(this.reportsModel.getMayAddServiceBookEntry());
      this.addToServiceBookButtonProperty
         .disableProperty()
         .bind(
            this.reportsModel
               .isIbd()
               .not()
               .or(this.reportsModel.isLoggedIn().not().or(this.reportsModel.getHasIdConflictProperty()).or(this.viewIsLoadedProperty.not()))
         );
   }

   String getEncodedSupportModeChartImage() {
      CustomerReportData reportData = this.reportsModel.getReportData().get();
      return reportData != null && reportData.getSupportModeChartData() != null ? reportData.getSupportModeChartData().getHtmlImageString() : null;
   }

   public BdButtonProperty getAddToServiceBookButtonProperty() {
      return this.addToServiceBookButtonProperty;
   }

   void bindViewIsLoadedProperty(ReadOnlyBooleanProperty viewIsLoadedProperty) {
      this.viewIsLoadedProperty.bind(viewIsLoadedProperty);
   }

   @Bundle(tag = "menu", prefix = "MenuModuleStarter")
   protected interface FilenameTextProperties extends TextProperties {
      StringBinding bikeHistoryClientReport();
   }
}
