package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.BasicReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.domain.reports.NextServiceData;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J*\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;",
         "",
         "baseFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsBaseFormatter;",
         "customerFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsCustomerFormatter;",
         "dealerFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsDealerFormatter;",
         "manufacturerFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsManufacturerFormatter;",
         "pdfReportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsBaseFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsCustomerFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsDealerFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsManufacturerFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;)V",
         "formatCustomerReport",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/CustomerReportData;",
         "data",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "context",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "deactivatedServiceBookEntries",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "formatCustomerServiceBookReport",
         "nextServiceData",
         "Lcom/bosch/ebike/diagnostic/domain/reports/NextServiceData;",
         "formatDealerReport",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/DealerReportData;",
         "formatManufacturerReport",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public class ReportsFormatter {
   @NotNull
   private final ReportsBaseFormatter baseFormatter;
   @NotNull
   private final ReportsCustomerFormatter customerFormatter;
   @NotNull
   private final ReportsDealerFormatter dealerFormatter;
   @NotNull
   private final ReportsManufacturerFormatter manufacturerFormatter;
   @NotNull
   private final PdfReportUtils pdfReportUtils;

   @Inject
   public ReportsFormatter(
      @NotNull ReportsBaseFormatter baseFormatter,
      @NotNull ReportsCustomerFormatter customerFormatter,
      @NotNull ReportsDealerFormatter dealerFormatter,
      @NotNull ReportsManufacturerFormatter manufacturerFormatter,
      @NotNull PdfReportUtils pdfReportUtils
   ) {
      super();
      Intrinsics.checkNotNullParameter(baseFormatter, "baseFormatter");
      Intrinsics.checkNotNullParameter(customerFormatter, "customerFormatter");
      Intrinsics.checkNotNullParameter(dealerFormatter, "dealerFormatter");
      Intrinsics.checkNotNullParameter(manufacturerFormatter, "manufacturerFormatter");
      Intrinsics.checkNotNullParameter(pdfReportUtils, "pdfReportUtils");
      this.baseFormatter = baseFormatter;
      this.customerFormatter = customerFormatter;
      this.dealerFormatter = dealerFormatter;
      this.manufacturerFormatter = manufacturerFormatter;
      this.pdfReportUtils = pdfReportUtils;
   }

   @NotNull
   public final CustomerReportData formatCustomerReport(
      @NotNull ReportData data, @NotNull Context context, @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries
   ) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(context, "context");
      CustomerReportData report = new CustomerReportData();
      this.baseFormatter.addBaseReportData(data, report, true, context);
      this.customerFormatter.addCustomerSpecificData(data, report);
      this.customerFormatter.addDeactivatedServiceBookEntriesCallout(deactivatedServiceBookEntries, report);
      this.pdfReportUtils.addNextServiceInformation(report, this.pdfReportUtils.getActualNextServiceData());
      return report;
   }

   @NotNull
   public final CustomerReportData formatCustomerServiceBookReport(
      @NotNull ReportData data,
      @NotNull Context context,
      @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries,
      @Nullable NextServiceData nextServiceData
   ) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(context, "context");
      CustomerReportData report = new CustomerReportData();
      this.baseFormatter.addBaseServiceBookData(data, report, true, context);
      this.customerFormatter.addCustomerSpecificData(data, report);
      this.customerFormatter.addDeactivatedServiceBookEntriesCallout(deactivatedServiceBookEntries, report);
      BasicReportData basicReportData = report;
      NextServiceData effectiveNextServiceData = nextServiceData;
      if (nextServiceData == null) {
         effectiveNextServiceData = new NextServiceData(null, null, null, 7, null);
      }

      this.pdfReportUtils.addNextServiceInformation(basicReportData, effectiveNextServiceData);
      return report;
   }

   @NotNull
   public final DealerReportData formatDealerReport(@NotNull ReportData data, @NotNull Context context) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(context, "context");
      DealerReportData report = new DealerReportData();
      this.baseFormatter.addBaseReportData(data, report, false, context);
      this.dealerFormatter.addDealerSpecificData(data, report);
      return report;
   }

   @NotNull
   public final DealerReportData formatManufacturerReport(@NotNull ReportData data, @NotNull Context context) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(context, "context");
      DealerReportData report = new DealerReportData();
      this.baseFormatter.addBaseReportData(data, report, false, context);
      this.manufacturerFormatter.addManufacturerSpecificData(data, report);
      return report;
   }
}
