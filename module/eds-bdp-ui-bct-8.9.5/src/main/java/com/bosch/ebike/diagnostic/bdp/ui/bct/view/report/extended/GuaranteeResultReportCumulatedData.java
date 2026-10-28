package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\t\u0010\"\u001a\u00020\nH\u00c6\u0003JA\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;",
         "",
         "manufacturingDate",
         "",
         "purchaseDate",
         "batteryUsage",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "guaranteeAssessment",
         "",
         "capacityAssessment",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;ZLcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;)V",
         "getBatteryUsage",
         "()Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "setBatteryUsage",
         "(Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;)V",
         "getCapacityAssessment",
         "()Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "setCapacityAssessment",
         "(Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;)V",
         "getGuaranteeAssessment",
         "()Z",
         "setGuaranteeAssessment",
         "(Z)V",
         "getManufacturingDate",
         "()Ljava/lang/String;",
         "setManufacturingDate",
         "(Ljava/lang/String;)V",
         "getPurchaseDate",
         "setPurchaseDate",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-bdp-ui-bct"
   }
)
public final class GuaranteeResultReportCumulatedData {
   @Nullable
   private String manufacturingDate;
   @Nullable
   private String purchaseDate;
   @Nullable
   private BatteryUsage batteryUsage;
   private boolean guaranteeAssessment;
   @NotNull
   private TestResultAssessment capacityAssessment;

   public GuaranteeResultReportCumulatedData(
      @Nullable String manufacturingDate,
      @Nullable String purchaseDate,
      @Nullable BatteryUsage batteryUsage,
      boolean guaranteeAssessment,
      @NotNull TestResultAssessment capacityAssessment
   ) {
      super();
      Intrinsics.checkNotNullParameter(capacityAssessment, "capacityAssessment");
      this.manufacturingDate = manufacturingDate;
      this.purchaseDate = purchaseDate;
      this.batteryUsage = batteryUsage;
      this.guaranteeAssessment = guaranteeAssessment;
      this.capacityAssessment = capacityAssessment;
   }

   @Nullable
   public final String getManufacturingDate() {
      return this.manufacturingDate;
   }

   public final void setManufacturingDate(@Nullable String $set$$$) {
      this.manufacturingDate = $set$$$;
   }

   @Nullable
   public final String getPurchaseDate() {
      return this.purchaseDate;
   }

   public final void setPurchaseDate(@Nullable String $set$$$) {
      this.purchaseDate = $set$$$;
   }

   @Nullable
   public final BatteryUsage getBatteryUsage() {
      return this.batteryUsage;
   }

   public final void setBatteryUsage(@Nullable BatteryUsage $set$$$) {
      this.batteryUsage = $set$$$;
   }

   public final boolean getGuaranteeAssessment() {
      return this.guaranteeAssessment;
   }

   public final void setGuaranteeAssessment(boolean $set$$$) {
      this.guaranteeAssessment = $set$$$;
   }

   @NotNull
   public final TestResultAssessment getCapacityAssessment() {
      return this.capacityAssessment;
   }

   public final void setCapacityAssessment(@NotNull TestResultAssessment $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.capacityAssessment = $set$$$;
   }

   @Nullable
   public final String component1() {
      return this.manufacturingDate;
   }

   @Nullable
   public final String component2() {
      return this.purchaseDate;
   }

   @Nullable
   public final BatteryUsage component3() {
      return this.batteryUsage;
   }

   public final boolean component4() {
      return this.guaranteeAssessment;
   }

   @NotNull
   public final TestResultAssessment component5() {
      return this.capacityAssessment;
   }

   @NotNull
   public final GuaranteeResultReportCumulatedData copy(
      @Nullable String manufacturingDate,
      @Nullable String purchaseDate,
      @Nullable BatteryUsage batteryUsage,
      boolean guaranteeAssessment,
      @NotNull TestResultAssessment capacityAssessment
   ) {
      Intrinsics.checkNotNullParameter(capacityAssessment, "capacityAssessment");
      return new GuaranteeResultReportCumulatedData(manufacturingDate, purchaseDate, batteryUsage, guaranteeAssessment, capacityAssessment);
   }

   public static GuaranteeResultReportCumulatedData copy$default(
      GuaranteeResultReportCumulatedData var0, String var1, String var2, BatteryUsage var3, boolean var4, TestResultAssessment var5, int var6, Object var7
   ) {
      if ((var6 & 1) != 0) {
         var1 = var0.manufacturingDate;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.purchaseDate;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.batteryUsage;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.guaranteeAssessment;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.capacityAssessment;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "GuaranteeResultReportCumulatedData(manufacturingDate="
         + this.manufacturingDate
         + ", purchaseDate="
         + this.purchaseDate
         + ", batteryUsage="
         + this.batteryUsage
         + ", guaranteeAssessment="
         + this.guaranteeAssessment
         + ", capacityAssessment="
         + this.capacityAssessment
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.manufacturingDate == null ? 0 : this.manufacturingDate.hashCode();
      result = result * 31 + (this.purchaseDate == null ? 0 : this.purchaseDate.hashCode());
      result = result * 31 + (this.batteryUsage == null ? 0 : this.batteryUsage.hashCode());
      int var10000 = result * 31;
      int var10001 = this.guaranteeAssessment ? 1 : 0;
      if (this.guaranteeAssessment) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      return result * 31 + this.capacityAssessment.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GuaranteeResultReportCumulatedData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.manufacturingDate, var2.manufacturingDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.purchaseDate, var2.purchaseDate)) {
         return false;
      } else if (this.batteryUsage != var2.batteryUsage) {
         return false;
      } else {
         return this.guaranteeAssessment != var2.guaranteeAssessment ? false : this.capacityAssessment == var2.capacityAssessment;
      }
   }
}
