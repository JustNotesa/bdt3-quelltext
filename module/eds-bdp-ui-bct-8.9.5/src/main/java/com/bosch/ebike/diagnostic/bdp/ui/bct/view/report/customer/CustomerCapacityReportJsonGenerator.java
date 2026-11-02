package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportJsonGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.CapacityTestResultReportUiData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportJsonGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportJsonGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportUiData;",
         "()V",
         "generateReport",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/Report;",
         "reportData",
         "eds-bdp-ui-bct"
   }
)
public final class CustomerCapacityReportJsonGenerator extends AbstractCapacityReportJsonGenerator<CustomerCapacityReportUiData> {
   @NotNull
   public Report generateReport(@NotNull CustomerCapacityReportUiData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      Report report = this.generateBaseReport(reportData);
      report.addContent(this.generateDealerAndCustomerAddressTableContent(reportData.getDealerInformation(), reportData.getCustomerInformation(), true, true));
      ComponentReportData bbpComponentReportDataRaw = reportData.getBbpComponentReportData();
      if (bbpComponentReportDataRaw != null) {
         ComponentReportData it = bbpComponentReportDataRaw;
         report.addContent(this.generateComponentContent(it));
      }

      CapacityTestResultReportUiData capacityTestResultReportDataRaw = reportData.getCapacityTestResultReportData();
      if (capacityTestResultReportDataRaw != null) {
         CapacityTestResultReportUiData it = capacityTestResultReportDataRaw;
         report.addContent(this.generateCapacityTestContent(it));
      }

      return report;
   }
}
