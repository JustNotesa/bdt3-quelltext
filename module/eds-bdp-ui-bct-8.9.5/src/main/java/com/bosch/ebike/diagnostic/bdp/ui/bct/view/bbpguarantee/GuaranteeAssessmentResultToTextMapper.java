package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee;

import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeAssessmentResultToTextMapper;",
         "",
         "capacityTestMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/CapacityTestAssessmentToTextMapper;",
         "guaranteeResultMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeResultToTextMapper;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/CapacityTestAssessmentToTextMapper;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeResultToTextMapper;)V",
         "getCapacityTestMapper",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/CapacityTestAssessmentToTextMapper;",
         "getGuaranteeResultMapper",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeResultToTextMapper;",
         "eds-bdp-ui-bct"
   }
)
public final class GuaranteeAssessmentResultToTextMapper {
   @NotNull
   private final CapacityTestAssessmentToTextMapper capacityTestMapper;
   @NotNull
   private final GuaranteeResultToTextMapper guaranteeResultMapper;

   @Inject
   public GuaranteeAssessmentResultToTextMapper(
      @NotNull CapacityTestAssessmentToTextMapper capacityTestMapper, @NotNull GuaranteeResultToTextMapper guaranteeResultMapper
   ) {
      super();
      Intrinsics.checkNotNullParameter(capacityTestMapper, "capacityTestMapper");
      Intrinsics.checkNotNullParameter(guaranteeResultMapper, "guaranteeResultMapper");
      this.capacityTestMapper = capacityTestMapper;
      this.guaranteeResultMapper = guaranteeResultMapper;
   }

   @NotNull
   public final CapacityTestAssessmentToTextMapper getCapacityTestMapper() {
      return this.capacityTestMapper;
   }

   @NotNull
   public final GuaranteeResultToTextMapper getGuaranteeResultMapper() {
      return this.guaranteeResultMapper;
   }
}
