package com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001J\u0011\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u00a2\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryGuaranteeAssessmentParams;",
         "",
         "purchasedWithin",
         "",
         "manufacturedWithin",
         "maxNumberOfChargeCycles",
         "(III)V",
         "getManufacturedWithin",
         "()I",
         "getMaxNumberOfChargeCycles",
         "getPurchasedWithin",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toArray",
         "",
         "()[Ljava/lang/Integer;",
         "toString",
         "",
         "eds-domain"
   }
)
public final class BatteryGuaranteeAssessmentParams {
   private final int purchasedWithin;
   private final int manufacturedWithin;
   private final int maxNumberOfChargeCycles;

   public BatteryGuaranteeAssessmentParams(int purchasedWithin, int manufacturedWithin, int maxNumberOfChargeCycles) {
      this.purchasedWithin = purchasedWithin;
      this.manufacturedWithin = manufacturedWithin;
      this.maxNumberOfChargeCycles = maxNumberOfChargeCycles;
   }

   public final int getPurchasedWithin() {
      return this.purchasedWithin;
   }

   public final int getManufacturedWithin() {
      return this.manufacturedWithin;
   }

   public final int getMaxNumberOfChargeCycles() {
      return this.maxNumberOfChargeCycles;
   }

   @NotNull
   public final Integer[] toArray() {
      return new Integer[]{this.purchasedWithin, this.manufacturedWithin, this.maxNumberOfChargeCycles};
   }

   public final int component1() {
      return this.purchasedWithin;
   }

   public final int component2() {
      return this.manufacturedWithin;
   }

   public final int component3() {
      return this.maxNumberOfChargeCycles;
   }

   @NotNull
   public final BatteryGuaranteeAssessmentParams copy(int purchasedWithin, int manufacturedWithin, int maxNumberOfChargeCycles) {
      return new BatteryGuaranteeAssessmentParams(purchasedWithin, manufacturedWithin, maxNumberOfChargeCycles);
   }

   public static BatteryGuaranteeAssessmentParams copy$default(BatteryGuaranteeAssessmentParams this$0, int purchasedWithin, int manufacturedWithin, int maxNumberOfChargeCycles, int mask, Object marker) {
      if ((mask & 1) != 0) {
         purchasedWithin = this$0.purchasedWithin;
      }

      if ((mask & 2) != 0) {
         manufacturedWithin = this$0.manufacturedWithin;
      }

      if ((mask & 4) != 0) {
         maxNumberOfChargeCycles = this$0.maxNumberOfChargeCycles;
      }

      return this$0.copy(purchasedWithin, manufacturedWithin, maxNumberOfChargeCycles);
   }

   @NotNull
   @Override
   public String toString() {
      return "BatteryGuaranteeAssessmentParams(purchasedWithin="
         + this.purchasedWithin
         + ", manufacturedWithin="
         + this.manufacturedWithin
         + ", maxNumberOfChargeCycles="
         + this.maxNumberOfChargeCycles
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.purchasedWithin);
      result = result * 31 + Integer.hashCode(this.manufacturedWithin);
      return result * 31 + Integer.hashCode(this.maxNumberOfChargeCycles);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BatteryGuaranteeAssessmentParams otherBatteryGuaranteeAssessmentParams)) {
         return false;
      } else if (this.purchasedWithin != otherBatteryGuaranteeAssessmentParams.purchasedWithin) {
         return false;
      } else {
         return this.manufacturedWithin != otherBatteryGuaranteeAssessmentParams.manufacturedWithin
            ? false
            : this.maxNumberOfChargeCycles == otherBatteryGuaranteeAssessmentParams.maxNumberOfChargeCycles;
      }
   }
}
