package com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "COMMERCIAL_MANUFACTURED_WITHIN",
         "",
         "COMMERCIAL_PURCHASED_WITHIN",
         "MAX_NUMBER_OF_CHARGE_CYCLES",
         "PRIVATE_MANUFACTURED_WITHIN",
         "PRIVATE_PURCHASED_WITHIN",
         "commercialBatteryGuaranteeAssessmentParams",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryGuaranteeAssessmentParams;",
         "privateBatteryGuaranteeAssessmentParams",
         "getGuaranteeParams",
         "batteryUsage",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "eds-domain"
   }
)
public final class BatteryGuaranteeAssessmentKt {
   public static final int PRIVATE_PURCHASED_WITHIN = 24;
   public static final int PRIVATE_MANUFACTURED_WITHIN = 36;
   public static final int COMMERCIAL_PURCHASED_WITHIN = 12;
   public static final int COMMERCIAL_MANUFACTURED_WITHIN = 24;
   public static final int MAX_NUMBER_OF_CHARGE_CYCLES = 500;
   @NotNull
   private static final BatteryGuaranteeAssessmentParams privateBatteryGuaranteeAssessmentParams = new BatteryGuaranteeAssessmentParams(24, 36, 500);
   @NotNull
   private static final BatteryGuaranteeAssessmentParams commercialBatteryGuaranteeAssessmentParams = new BatteryGuaranteeAssessmentParams(12, 24, 500);

   @NotNull
   public static final BatteryGuaranteeAssessmentParams getGuaranteeParams(@NotNull BatteryUsage batteryUsage) {
      Intrinsics.checkNotNullParameter(batteryUsage, "batteryUsage");
      return batteryUsage == BatteryUsage.PRIVATE ? privateBatteryGuaranteeAssessmentParams : commercialBatteryGuaranteeAssessmentParams;
   }
}
