package com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeDetails;",
         "",
         "manufacturingDate",
         "Ljava/time/LocalDate;",
         "purchasingDate",
         "fullChargeCycles",
         "",
         "batteryUsage",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "(Ljava/time/LocalDate;Ljava/time/LocalDate;DLcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;)V",
         "getBatteryUsage",
         "()Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "getFullChargeCycles",
         "()D",
         "getManufacturingDate",
         "()Ljava/time/LocalDate;",
         "getPurchasingDate",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain"
   }
)
public final class BbpGuaranteeDetails {
   @NotNull
   private final LocalDate manufacturingDate;
   @NotNull
   private final LocalDate purchasingDate;
   private final double fullChargeCycles;
   @NotNull
   private final BatteryUsage batteryUsage;

   public BbpGuaranteeDetails(
      @NotNull LocalDate manufacturingDate, @NotNull LocalDate purchasingDate, double fullChargeCycles, @NotNull BatteryUsage batteryUsage
   ) {
      super();
      Intrinsics.checkNotNullParameter(manufacturingDate, "manufacturingDate");
      Intrinsics.checkNotNullParameter(purchasingDate, "purchasingDate");
      Intrinsics.checkNotNullParameter(batteryUsage, "batteryUsage");
      this.manufacturingDate = manufacturingDate;
      this.purchasingDate = purchasingDate;
      this.fullChargeCycles = fullChargeCycles;
      this.batteryUsage = batteryUsage;
   }

   @NotNull
   public final LocalDate getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   public final LocalDate getPurchasingDate() {
      return this.purchasingDate;
   }

   public final double getFullChargeCycles() {
      return this.fullChargeCycles;
   }

   @NotNull
   public final BatteryUsage getBatteryUsage() {
      return this.batteryUsage;
   }

   @NotNull
   public final LocalDate component1() {
      return this.manufacturingDate;
   }

   @NotNull
   public final LocalDate component2() {
      return this.purchasingDate;
   }

   public final double component3() {
      return this.fullChargeCycles;
   }

   @NotNull
   public final BatteryUsage component4() {
      return this.batteryUsage;
   }

   @NotNull
   public final BbpGuaranteeDetails copy(
      @NotNull LocalDate manufacturingDate, @NotNull LocalDate purchasingDate, double fullChargeCycles, @NotNull BatteryUsage batteryUsage
   ) {
      Intrinsics.checkNotNullParameter(manufacturingDate, "manufacturingDate");
      Intrinsics.checkNotNullParameter(purchasingDate, "purchasingDate");
      Intrinsics.checkNotNullParameter(batteryUsage, "batteryUsage");
      return new BbpGuaranteeDetails(manufacturingDate, purchasingDate, fullChargeCycles, batteryUsage);
   }

   public static BbpGuaranteeDetails copy$default(
      BbpGuaranteeDetails this$0,
      LocalDate manufacturingDate,
      LocalDate purchasingDate,
      double fullChargeCycles,
      BatteryUsage batteryUsage,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         manufacturingDate = this$0.manufacturingDate;
      }

      if ((mask & 2) != 0) {
         purchasingDate = this$0.purchasingDate;
      }

      if ((mask & 4) != 0) {
         fullChargeCycles = this$0.fullChargeCycles;
      }

      if ((mask & 8) != 0) {
         batteryUsage = this$0.batteryUsage;
      }

      return this$0.copy(manufacturingDate, purchasingDate, fullChargeCycles, batteryUsage);
   }

   @NotNull
   @Override
   public String toString() {
      return "BbpGuaranteeDetails(manufacturingDate="
         + this.manufacturingDate
         + ", purchasingDate="
         + this.purchasingDate
         + ", fullChargeCycles="
         + this.fullChargeCycles
         + ", batteryUsage="
         + this.batteryUsage
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.manufacturingDate.hashCode();
      result = result * 31 + this.purchasingDate.hashCode();
      result = result * 31 + Double.hashCode(this.fullChargeCycles);
      return result * 31 + this.batteryUsage.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BbpGuaranteeDetails otherBbpGuaranteeDetails)) {
         return false;
      } else if (!Intrinsics.areEqual(this.manufacturingDate, otherBbpGuaranteeDetails.manufacturingDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.purchasingDate, otherBbpGuaranteeDetails.purchasingDate)) {
         return false;
      } else {
         return !Intrinsics.areEqual((Object)Double.valueOf(this.fullChargeCycles), (Object)Double.valueOf(otherBbpGuaranteeDetails.fullChargeCycles))
            ? false
            : this.batteryUsage == otherBbpGuaranteeDetails.batteryUsage;
      }
   }
}
