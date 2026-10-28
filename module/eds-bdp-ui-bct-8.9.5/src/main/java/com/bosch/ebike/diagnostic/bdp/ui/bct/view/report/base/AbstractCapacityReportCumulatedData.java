package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
         "",
         "()V",
         "bbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "getBbpDetails",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "setBbpDetails",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;)V",
         "capacityTestResultReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
         "getCapacityTestResultReportData",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
         "setCapacityTestResultReportData",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;)V",
         "eds-bdp-ui-bct"
   }
)
public abstract class AbstractCapacityReportCumulatedData {
   @Nullable
   private CapacityTestResultReportCumulatedData capacityTestResultReportData;
   @Nullable
   private BbpDetails bbpDetails;

   @Nullable
   public final CapacityTestResultReportCumulatedData getCapacityTestResultReportData() {
      return this.capacityTestResultReportData;
   }

   public final void setCapacityTestResultReportData(@Nullable CapacityTestResultReportCumulatedData $set$$$) {
      this.capacityTestResultReportData = $set$$$;
   }

   @Nullable
   public final BbpDetails getBbpDetails() {
      return this.bbpDetails;
   }

   public final void setBbpDetails(@Nullable BbpDetails $set$$$) {
      this.bbpDetails = $set$$$;
   }
}
