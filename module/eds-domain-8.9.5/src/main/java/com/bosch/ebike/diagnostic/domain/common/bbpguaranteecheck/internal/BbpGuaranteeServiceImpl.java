package com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.internal;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryGuaranteeAssessmentKt;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryGuaranteeAssessmentParams;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BbpGuaranteeDetails;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BbpGuaranteeService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.Clock;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/internal/BbpGuaranteeServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "clock",
         "Ljava/time/Clock;",
         "(Ljava/time/Clock;)V",
         "dateIsWithinLastNMonths",
         "",
         "today",
         "Ljava/time/LocalDate;",
         "date",
         "months",
         "",
         "doInit",
         "",
         "getCapacityThreshold",
         "",
         "nominalCapacity",
         "isInGuarantee",
         "bbpGuaranteeDetails",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeDetails;",
         "isWithinSpec",
         "measuredCapacity",
         "eds-domain"
   }
)
public final class BbpGuaranteeServiceImpl extends AbstractService implements BbpGuaranteeService {
   @NotNull
   private final Clock clock;

   @Inject
   public BbpGuaranteeServiceImpl(@NotNull Clock clock) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(clock, "clock");
      this.clock = clock;
   }

   @Override
   protected void doInit() {
   }

   @Override
   public boolean isInGuarantee(@NotNull BbpGuaranteeDetails bbpGuaranteeDetails) {
      Intrinsics.checkNotNullParameter(bbpGuaranteeDetails, "bbpGuaranteeDetails");
      LocalDate today = LocalDate.now(this.clock);
      BatteryGuaranteeAssessmentParams guaranteeParams = BatteryGuaranteeAssessmentKt.getGuaranteeParams(bbpGuaranteeDetails.getBatteryUsage());
      Intrinsics.checkNotNullExpressionValue(today, "today");
      return this.dateIsWithinLastNMonths(today, bbpGuaranteeDetails.getPurchasingDate(), guaranteeParams.getPurchasedWithin())
         && this.dateIsWithinLastNMonths(today, bbpGuaranteeDetails.getManufacturingDate(), guaranteeParams.getManufacturedWithin())
         && bbpGuaranteeDetails.getFullChargeCycles() <= guaranteeParams.getMaxNumberOfChargeCycles();
   }

   @Override
   public boolean isWithinSpec(int nominalCapacity, int measuredCapacity) {
      if (nominalCapacity > 0 && measuredCapacity >= 0) {
         double measuredPercentage = (double)measuredCapacity / nominalCapacity;
         return measuredPercentage >= this.getCapacityThreshold(nominalCapacity);
      } else {
         throw new IllegalArgumentException("Nominal capacity must be greater than 0. Measured capacity must be positive.");
      }
   }

   private final double getCapacityThreshold(int nominalCapacity) {
      return 0.6;
   }

   private final boolean dateIsWithinLastNMonths(LocalDate today, LocalDate date, int months) {
      return !date.isBefore(today.minusMonths(months));
   }
}
