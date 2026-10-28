package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportCumulatedData;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportCumulatedData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
         "()V",
         "bctDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "getBctDetails",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "setBctDetails",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;)V",
         "bctIssues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "getBctIssues",
         "()Ljava/util/List;",
         "setBctIssues",
         "(Ljava/util/List;)V",
         "capacityTestIssues",
         "getCapacityTestIssues",
         "setCapacityTestIssues",
         "guaranteeReportCumulatedData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;",
         "getGuaranteeReportCumulatedData",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;",
         "setGuaranteeReportCumulatedData",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;)V",
         "eds-bdp-ui-bct"
   }
)
public final class ExtendedCapacityReportCumulatedData extends AbstractCapacityReportCumulatedData {
   @Nullable
   private BctDetails bctDetails;
   @NotNull
   private List<BctIssue> bctIssues = CollectionsKt.emptyList();
   @NotNull
   private List<BctIssue> capacityTestIssues = CollectionsKt.emptyList();
   @Nullable
   private GuaranteeResultReportCumulatedData guaranteeReportCumulatedData;

   @Nullable
   public final BctDetails getBctDetails() {
      return this.bctDetails;
   }

   public final void setBctDetails(@Nullable BctDetails $set$$$) {
      this.bctDetails = $set$$$;
   }

   @NotNull
   public final List<BctIssue> getBctIssues() {
      return this.bctIssues;
   }

   public final void setBctIssues(@NotNull List<BctIssue> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bctIssues = $set$$$;
   }

   @NotNull
   public final List<BctIssue> getCapacityTestIssues() {
      return this.capacityTestIssues;
   }

   public final void setCapacityTestIssues(@NotNull List<BctIssue> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.capacityTestIssues = $set$$$;
   }

   @Nullable
   public final GuaranteeResultReportCumulatedData getGuaranteeReportCumulatedData() {
      return this.guaranteeReportCumulatedData;
   }

   public final void setGuaranteeReportCumulatedData(@Nullable GuaranteeResultReportCumulatedData $set$$$) {
      this.guaranteeReportCumulatedData = $set$$$;
   }
}
