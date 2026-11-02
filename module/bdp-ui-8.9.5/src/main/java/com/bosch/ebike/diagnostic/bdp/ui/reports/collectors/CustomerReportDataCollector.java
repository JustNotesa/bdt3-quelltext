package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.CustomerReportDetails;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportHeaderTexts;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.CustomerJsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.google.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/CustomerReportDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/AbstractServiceBookEntryDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/CustomerReportData;",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "eBikeInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;",
         "reportsFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;",
         "customerReportGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/CustomerJsonReportGenerator;",
         "pdfReportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/CustomerJsonReportGenerator;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "createServiceBookReportHeader",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportHeaderTexts;",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "generateJson",
         "",
         "reportData",
         "getReportData",
         "serviceBookEntry",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class CustomerReportDataCollector extends AbstractServiceBookEntryDataCollector<CustomerReportData> {
   @NotNull
   private final ReportsFormatter reportsFormatter;
   @NotNull
   private final CustomerJsonReportGenerator customerReportGenerator;
   @NotNull
   private final CommonPdfReportUtils pdfReportUtils;
   @NotNull
   private final SystemStateService systemStateService;

   @Inject
   public CustomerReportDataCollector(
      @NotNull PostalInformationReportCollector postalInformationReportCollector,
      @NotNull EBikeInformationReportCollector eBikeInformationReportCollector,
      @NotNull ReportsFormatter reportsFormatter,
      @NotNull CustomerJsonReportGenerator customerReportGenerator,
      @NotNull CommonPdfReportUtils pdfReportUtils,
      @NotNull SystemStateService systemStateService
   ) {
      super(postalInformationReportCollector, eBikeInformationReportCollector);
      Intrinsics.checkNotNullParameter(postalInformationReportCollector, "postalInformationReportCollector");
      Intrinsics.checkNotNullParameter(eBikeInformationReportCollector, "eBikeInformationReportCollector");
      Intrinsics.checkNotNullParameter(reportsFormatter, "reportsFormatter");
      Intrinsics.checkNotNullParameter(customerReportGenerator, "customerReportGenerator");
      Intrinsics.checkNotNullParameter(pdfReportUtils, "pdfReportUtils");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.reportsFormatter = reportsFormatter;
      this.customerReportGenerator = customerReportGenerator;
      this.pdfReportUtils = pdfReportUtils;
      this.systemStateService = systemStateService;
   }

   @Nullable
   public String generateJson(@NotNull CustomerReportData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      return this.customerReportGenerator.generateServiceBookEntry(reportData);
   }

   @NotNull
   public CustomerReportData getReportData(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      EntryDetails entryDetailsRaw = serviceBookEntry.getEntryDetails();
      Intrinsics.checkNotNull(
         entryDetailsRaw, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.CustomerReportDetails"
      );
      CustomerReportDetails customerReportDetails = (CustomerReportDetails)entryDetailsRaw;
      CustomerReportData reportData = this.reportsFormatter
         .formatCustomerServiceBookReport(
            customerReportDetails.getReportData(),
            this.systemStateService.getCurrentContextNow(),
            customerReportDetails.getDeactivatedServiceBookEntries(),
            customerReportDetails.getNextServiceData()
         );
      reportData.setDealerInformation(this.getPostalInformation(serviceBookEntry));
      reportData.setReportHeaderTexts(this.createServiceBookReportHeader(serviceBookEntry));
      reportData.setReportFooterTexts(this.pdfReportUtils.getReportFooterTexts());
      this.pdfReportUtils
         .addTitleWithExecutedOnInSubtitle(
            reportData, this.pdfReportUtils.getReportsViewTexts().customerReportTitle().get(), serviceBookEntry.getDate(), serviceBookEntry.getOdometer()
         );
      return reportData;
   }

   private final ReportHeaderTexts createServiceBookReportHeader(ServiceBookEntry entry) {
      return this.pdfReportUtils.getServiceBookReportHeaderTexts(entry.getDate(), entry.getToolVersion());
   }
}
