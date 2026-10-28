package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportUiData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportUiData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;",
         "()V",
         "customerInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "getCustomerInformation",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "eds-bdp-ui-bct"
   }
)
public final class CustomerCapacityReportUiData extends AbstractCapacityReportUiData {
   @NotNull
   private final PostalInformationReportData customerInformation = new PostalInformationReportData();

   @NotNull
   public final PostalInformationReportData getCustomerInformation() {
      return this.customerInformation;
   }
}
