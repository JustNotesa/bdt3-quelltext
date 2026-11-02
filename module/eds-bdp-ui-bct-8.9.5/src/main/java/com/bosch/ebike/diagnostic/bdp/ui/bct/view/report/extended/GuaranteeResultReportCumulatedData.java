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
      GuaranteeResultReportCumulatedData this$0, String manufacturingDate, String purchaseDate, BatteryUsage batteryUsage, boolean guaranteeAssessment, TestResultAssessment capacityAssessment, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         manufacturingDate = this$0.manufacturingDate;
      }

      if ((mask & 2) != 0) {
         purchaseDate = this$0.purchaseDate;
      }

      if ((mask & 4) != 0) {
         batteryUsage = this$0.batteryUsage;
      }

      if ((mask & 8) != 0) {
         guaranteeAssessment = this$0.guaranteeAssessment;
      }

      if ((mask & 16) != 0) {
         capacityAssessment = this$0.capacityAssessment;
      }

      return this$0.copy(manufacturingDate, purchaseDate, batteryUsage, guaranteeAssessment, capacityAssessment);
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
      int resultTimes31 = result * 31;
      int booleanFlag = this.guaranteeAssessment ? 1 : 0;
      if (this.guaranteeAssessment) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      return result * 31 + this.capacityAssessment.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GuaranteeResultReportCumulatedData otherGuaranteeResultReportCumulatedData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.manufacturingDate, otherGuaranteeResultReportCumulatedData.manufacturingDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.purchaseDate, otherGuaranteeResultReportCumulatedData.purchaseDate)) {
         return false;
      } else if (this.batteryUsage != otherGuaranteeResultReportCumulatedData.batteryUsage) {
         return false;
      } else {
         return this.guaranteeAssessment != otherGuaranteeResultReportCumulatedData.guaranteeAssessment ? false : this.capacityAssessment == otherGuaranteeResultReportCumulatedData.capacityAssessment;
      }
   }
}
