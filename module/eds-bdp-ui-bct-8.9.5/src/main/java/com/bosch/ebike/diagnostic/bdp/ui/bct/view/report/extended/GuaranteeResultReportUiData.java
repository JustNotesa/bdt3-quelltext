package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u00a2\u0006\u0002\u0010\u0011J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u00c6\u0003J\u0095\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u00c6\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010;\u001a\u00020<H\u00d6\u0001J\t\u0010=\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015\u00a8\u0006>",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportUiData;",
         "",
         "labelGuaranteeAssessmentTitle",
         "",
         "labelManufacturingDate",
         "manufacturingDate",
         "labelPurchaseDate",
         "purchaseDate",
         "labelBatteryUsage",
         "batteryUsage",
         "labelGuaranteeAssessment",
         "guaranteeAssessment",
         "Lkotlin/Pair;",
         "Ljavafx/beans/binding/StringBinding;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutBase$CalloutType;",
         "labelCapacityTestAssessment",
         "capacityTestAssessment",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Ljava/lang/String;Lkotlin/Pair;)V",
         "getBatteryUsage",
         "()Ljava/lang/String;",
         "setBatteryUsage",
         "(Ljava/lang/String;)V",
         "getCapacityTestAssessment",
         "()Lkotlin/Pair;",
         "setCapacityTestAssessment",
         "(Lkotlin/Pair;)V",
         "getGuaranteeAssessment",
         "setGuaranteeAssessment",
         "getLabelBatteryUsage",
         "setLabelBatteryUsage",
         "getLabelCapacityTestAssessment",
         "setLabelCapacityTestAssessment",
         "getLabelGuaranteeAssessment",
         "setLabelGuaranteeAssessment",
         "getLabelGuaranteeAssessmentTitle",
         "setLabelGuaranteeAssessmentTitle",
         "getLabelManufacturingDate",
         "setLabelManufacturingDate",
         "getLabelPurchaseDate",
         "setLabelPurchaseDate",
         "getManufacturingDate",
         "setManufacturingDate",
         "getPurchaseDate",
         "setPurchaseDate",
         "component1",
         "component10",
         "component11",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-bdp-ui-bct"
   }
)
public final class GuaranteeResultReportUiData {
   @NotNull
   private String labelGuaranteeAssessmentTitle;
   @NotNull
   private String labelManufacturingDate;
   @Nullable
   private String manufacturingDate;
   @NotNull
   private String labelPurchaseDate;
   @Nullable
   private String purchaseDate;
   @NotNull
   private String labelBatteryUsage;
   @Nullable
   private String batteryUsage;
   @NotNull
   private String labelGuaranteeAssessment;
   @NotNull
   private Pair<? extends StringBinding, ? extends CalloutType> guaranteeAssessment;
   @NotNull
   private String labelCapacityTestAssessment;
   @NotNull
   private Pair<? extends StringBinding, ? extends CalloutType> capacityTestAssessment;

   public GuaranteeResultReportUiData(
      @NotNull String labelGuaranteeAssessmentTitle,
      @NotNull String labelManufacturingDate,
      @Nullable String manufacturingDate,
      @NotNull String labelPurchaseDate,
      @Nullable String purchaseDate,
      @NotNull String labelBatteryUsage,
      @Nullable String batteryUsage,
      @NotNull String labelGuaranteeAssessment,
      @NotNull Pair<? extends StringBinding, ? extends CalloutType> guaranteeAssessment,
      @NotNull String labelCapacityTestAssessment,
      @NotNull Pair<? extends StringBinding, ? extends CalloutType> capacityTestAssessment
   ) {
      super();
      Intrinsics.checkNotNullParameter(labelGuaranteeAssessmentTitle, "labelGuaranteeAssessmentTitle");
      Intrinsics.checkNotNullParameter(labelManufacturingDate, "labelManufacturingDate");
      Intrinsics.checkNotNullParameter(labelPurchaseDate, "labelPurchaseDate");
      Intrinsics.checkNotNullParameter(labelBatteryUsage, "labelBatteryUsage");
      Intrinsics.checkNotNullParameter(labelGuaranteeAssessment, "labelGuaranteeAssessment");
      Intrinsics.checkNotNullParameter(guaranteeAssessment, "guaranteeAssessment");
      Intrinsics.checkNotNullParameter(labelCapacityTestAssessment, "labelCapacityTestAssessment");
      Intrinsics.checkNotNullParameter(capacityTestAssessment, "capacityTestAssessment");
      this.labelGuaranteeAssessmentTitle = labelGuaranteeAssessmentTitle;
      this.labelManufacturingDate = labelManufacturingDate;
      this.manufacturingDate = manufacturingDate;
      this.labelPurchaseDate = labelPurchaseDate;
      this.purchaseDate = purchaseDate;
      this.labelBatteryUsage = labelBatteryUsage;
      this.batteryUsage = batteryUsage;
      this.labelGuaranteeAssessment = labelGuaranteeAssessment;
      this.guaranteeAssessment = guaranteeAssessment;
      this.labelCapacityTestAssessment = labelCapacityTestAssessment;
      this.capacityTestAssessment = capacityTestAssessment;
   }

   @NotNull
   public final String getLabelGuaranteeAssessmentTitle() {
      return this.labelGuaranteeAssessmentTitle;
   }

   public final void setLabelGuaranteeAssessmentTitle(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.labelGuaranteeAssessmentTitle = $set$$$;
   }

   @NotNull
   public final String getLabelManufacturingDate() {
      return this.labelManufacturingDate;
   }

   public final void setLabelManufacturingDate(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.labelManufacturingDate = $set$$$;
   }

   @Nullable
   public final String getManufacturingDate() {
      return this.manufacturingDate;
   }

   public final void setManufacturingDate(@Nullable String $set$$$) {
      this.manufacturingDate = $set$$$;
   }

   @NotNull
   public final String getLabelPurchaseDate() {
      return this.labelPurchaseDate;
   }

   public final void setLabelPurchaseDate(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.labelPurchaseDate = $set$$$;
   }

   @Nullable
   public final String getPurchaseDate() {
      return this.purchaseDate;
   }

   public final void setPurchaseDate(@Nullable String $set$$$) {
      this.purchaseDate = $set$$$;
   }

   @NotNull
   public final String getLabelBatteryUsage() {
      return this.labelBatteryUsage;
   }

   public final void setLabelBatteryUsage(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.labelBatteryUsage = $set$$$;
   }

   @Nullable
   public final String getBatteryUsage() {
      return this.batteryUsage;
   }

   public final void setBatteryUsage(@Nullable String $set$$$) {
      this.batteryUsage = $set$$$;
   }

   @NotNull
   public final String getLabelGuaranteeAssessment() {
      return this.labelGuaranteeAssessment;
   }

   public final void setLabelGuaranteeAssessment(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.labelGuaranteeAssessment = $set$$$;
   }

   @NotNull
   public final Pair<StringBinding, CalloutType> getGuaranteeAssessment() {
      return (Pair<StringBinding, CalloutType>)(Object)this.guaranteeAssessment;
   }

   public final void setGuaranteeAssessment(@NotNull Pair<? extends StringBinding, ? extends CalloutType> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.guaranteeAssessment = $set$$$;
   }

   @NotNull
   public final String getLabelCapacityTestAssessment() {
      return this.labelCapacityTestAssessment;
   }

   public final void setLabelCapacityTestAssessment(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.labelCapacityTestAssessment = $set$$$;
   }

   @NotNull
   public final Pair<StringBinding, CalloutType> getCapacityTestAssessment() {
      return (Pair<StringBinding, CalloutType>)(Object)this.capacityTestAssessment;
   }

   public final void setCapacityTestAssessment(@NotNull Pair<? extends StringBinding, ? extends CalloutType> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.capacityTestAssessment = $set$$$;
   }

   @NotNull
   public final String component1() {
      return this.labelGuaranteeAssessmentTitle;
   }

   @NotNull
   public final String component2() {
      return this.labelManufacturingDate;
   }

   @Nullable
   public final String component3() {
      return this.manufacturingDate;
   }

   @NotNull
   public final String component4() {
      return this.labelPurchaseDate;
   }

   @Nullable
   public final String component5() {
      return this.purchaseDate;
   }

   @NotNull
   public final String component6() {
      return this.labelBatteryUsage;
   }

   @Nullable
   public final String component7() {
      return this.batteryUsage;
   }

   @NotNull
   public final String component8() {
      return this.labelGuaranteeAssessment;
   }

   @NotNull
   public final Pair<StringBinding, CalloutType> component9() {
      return (Pair<StringBinding, CalloutType>)(Object)this.guaranteeAssessment;
   }

   @NotNull
   public final String component10() {
      return this.labelCapacityTestAssessment;
   }

   @NotNull
   public final Pair<StringBinding, CalloutType> component11() {
      return (Pair<StringBinding, CalloutType>)(Object)this.capacityTestAssessment;
   }

   @NotNull
   public final GuaranteeResultReportUiData copy(
      @NotNull String labelGuaranteeAssessmentTitle,
      @NotNull String labelManufacturingDate,
      @Nullable String manufacturingDate,
      @NotNull String labelPurchaseDate,
      @Nullable String purchaseDate,
      @NotNull String labelBatteryUsage,
      @Nullable String batteryUsage,
      @NotNull String labelGuaranteeAssessment,
      @NotNull Pair<? extends StringBinding, ? extends CalloutType> guaranteeAssessment,
      @NotNull String labelCapacityTestAssessment,
      @NotNull Pair<? extends StringBinding, ? extends CalloutType> capacityTestAssessment
   ) {
      Intrinsics.checkNotNullParameter(labelGuaranteeAssessmentTitle, "labelGuaranteeAssessmentTitle");
      Intrinsics.checkNotNullParameter(labelManufacturingDate, "labelManufacturingDate");
      Intrinsics.checkNotNullParameter(labelPurchaseDate, "labelPurchaseDate");
      Intrinsics.checkNotNullParameter(labelBatteryUsage, "labelBatteryUsage");
      Intrinsics.checkNotNullParameter(labelGuaranteeAssessment, "labelGuaranteeAssessment");
      Intrinsics.checkNotNullParameter(guaranteeAssessment, "guaranteeAssessment");
      Intrinsics.checkNotNullParameter(labelCapacityTestAssessment, "labelCapacityTestAssessment");
      Intrinsics.checkNotNullParameter(capacityTestAssessment, "capacityTestAssessment");
      return new GuaranteeResultReportUiData(
         labelGuaranteeAssessmentTitle,
         labelManufacturingDate,
         manufacturingDate,
         labelPurchaseDate,
         purchaseDate,
         labelBatteryUsage,
         batteryUsage,
         labelGuaranteeAssessment,
         guaranteeAssessment,
         labelCapacityTestAssessment,
         capacityTestAssessment
      );
   }

   public static GuaranteeResultReportUiData copy$default(
      GuaranteeResultReportUiData var0,
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      Pair var9,
      String var10,
      Pair var11,
      int var12,
      Object var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = var0.labelGuaranteeAssessmentTitle;
      }

      if ((var12 & 2) != 0) {
         var2 = var0.labelManufacturingDate;
      }

      if ((var12 & 4) != 0) {
         var3 = var0.manufacturingDate;
      }

      if ((var12 & 8) != 0) {
         var4 = var0.labelPurchaseDate;
      }

      if ((var12 & 16) != 0) {
         var5 = var0.purchaseDate;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.labelBatteryUsage;
      }

      if ((var12 & 64) != 0) {
         var7 = var0.batteryUsage;
      }

      if ((var12 & 128) != 0) {
         var8 = var0.labelGuaranteeAssessment;
      }

      if ((var12 & 256) != 0) {
         var9 = var0.guaranteeAssessment;
      }

      if ((var12 & 512) != 0) {
         var10 = var0.labelCapacityTestAssessment;
      }

      if ((var12 & 1024) != 0) {
         var11 = var0.capacityTestAssessment;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   @Override
   public String toString() {
      return "GuaranteeResultReportUiData(labelGuaranteeAssessmentTitle="
         + this.labelGuaranteeAssessmentTitle
         + ", labelManufacturingDate="
         + this.labelManufacturingDate
         + ", manufacturingDate="
         + this.manufacturingDate
         + ", labelPurchaseDate="
         + this.labelPurchaseDate
         + ", purchaseDate="
         + this.purchaseDate
         + ", labelBatteryUsage="
         + this.labelBatteryUsage
         + ", batteryUsage="
         + this.batteryUsage
         + ", labelGuaranteeAssessment="
         + this.labelGuaranteeAssessment
         + ", guaranteeAssessment="
         + this.guaranteeAssessment
         + ", labelCapacityTestAssessment="
         + this.labelCapacityTestAssessment
         + ", capacityTestAssessment="
         + this.capacityTestAssessment
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.labelGuaranteeAssessmentTitle.hashCode();
      result = result * 31 + this.labelManufacturingDate.hashCode();
      result = result * 31 + (this.manufacturingDate == null ? 0 : this.manufacturingDate.hashCode());
      result = result * 31 + this.labelPurchaseDate.hashCode();
      result = result * 31 + (this.purchaseDate == null ? 0 : this.purchaseDate.hashCode());
      result = result * 31 + this.labelBatteryUsage.hashCode();
      result = result * 31 + (this.batteryUsage == null ? 0 : this.batteryUsage.hashCode());
      result = result * 31 + this.labelGuaranteeAssessment.hashCode();
      result = result * 31 + this.guaranteeAssessment.hashCode();
      result = result * 31 + this.labelCapacityTestAssessment.hashCode();
      return result * 31 + this.capacityTestAssessment.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GuaranteeResultReportUiData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelGuaranteeAssessmentTitle, var2.labelGuaranteeAssessmentTitle)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelManufacturingDate, var2.labelManufacturingDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.manufacturingDate, var2.manufacturingDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelPurchaseDate, var2.labelPurchaseDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.purchaseDate, var2.purchaseDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelBatteryUsage, var2.labelBatteryUsage)) {
         return false;
      } else if (!Intrinsics.areEqual(this.batteryUsage, var2.batteryUsage)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelGuaranteeAssessment, var2.labelGuaranteeAssessment)) {
         return false;
      } else if (!Intrinsics.areEqual(this.guaranteeAssessment, var2.guaranteeAssessment)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.labelCapacityTestAssessment, var2.labelCapacityTestAssessment)
            ? false
            : Intrinsics.areEqual(this.capacityTestAssessment, var2.capacityTestAssessment);
      }
   }
}
