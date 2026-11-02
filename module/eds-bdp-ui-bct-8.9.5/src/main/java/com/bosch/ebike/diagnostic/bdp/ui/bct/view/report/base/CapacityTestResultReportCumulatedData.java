package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u001d\u001a\u00020\bH\u00c6\u0003JH\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
         "",
         "nominalCapacity",
         "",
         "fullChargeCycles",
         "measuredCapacity",
         "measuredCapacityPercentage",
         "testWasCanceled",
         "",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V",
         "getFullChargeCycles",
         "()Ljava/lang/Integer;",
         "setFullChargeCycles",
         "(Ljava/lang/Integer;)V",
         "Ljava/lang/Integer;",
         "getMeasuredCapacity",
         "setMeasuredCapacity",
         "getMeasuredCapacityPercentage",
         "setMeasuredCapacityPercentage",
         "getNominalCapacity",
         "setNominalCapacity",
         "getTestWasCanceled",
         "()Z",
         "setTestWasCanceled",
         "(Z)V",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "",
         "eds-bdp-ui-bct"
   }
)
public final class CapacityTestResultReportCumulatedData {
   @Nullable
   private Integer nominalCapacity;
   @Nullable
   private Integer fullChargeCycles;
   @Nullable
   private Integer measuredCapacity;
   @Nullable
   private Integer measuredCapacityPercentage;
   private boolean testWasCanceled;

   public CapacityTestResultReportCumulatedData(
      @Nullable Integer nominalCapacity,
      @Nullable Integer fullChargeCycles,
      @Nullable Integer measuredCapacity,
      @Nullable Integer measuredCapacityPercentage,
      boolean testWasCanceled
   ) {
      this.nominalCapacity = nominalCapacity;
      this.fullChargeCycles = fullChargeCycles;
      this.measuredCapacity = measuredCapacity;
      this.measuredCapacityPercentage = measuredCapacityPercentage;
      this.testWasCanceled = testWasCanceled;
   }

   public CapacityTestResultReportCumulatedData(Integer nominalCapacity, Integer fullChargeCycles, Integer measuredCapacity, Integer measuredCapacityPercentage, boolean testWasCanceled, int mask, DefaultConstructorMarker constructorMarker) {
      this(nominalCapacity, fullChargeCycles, measuredCapacity, measuredCapacityPercentage, (mask & 16) != 0 ? false : testWasCanceled);
   }

   @Nullable
   public final Integer getNominalCapacity() {
      return this.nominalCapacity;
   }

   public final void setNominalCapacity(@Nullable Integer $set$$$) {
      this.nominalCapacity = $set$$$;
   }

   @Nullable
   public final Integer getFullChargeCycles() {
      return this.fullChargeCycles;
   }

   public final void setFullChargeCycles(@Nullable Integer $set$$$) {
      this.fullChargeCycles = $set$$$;
   }

   @Nullable
   public final Integer getMeasuredCapacity() {
      return this.measuredCapacity;
   }

   public final void setMeasuredCapacity(@Nullable Integer $set$$$) {
      this.measuredCapacity = $set$$$;
   }

   @Nullable
   public final Integer getMeasuredCapacityPercentage() {
      return this.measuredCapacityPercentage;
   }

   public final void setMeasuredCapacityPercentage(@Nullable Integer $set$$$) {
      this.measuredCapacityPercentage = $set$$$;
   }

   public final boolean getTestWasCanceled() {
      return this.testWasCanceled;
   }

   public final void setTestWasCanceled(boolean $set$$$) {
      this.testWasCanceled = $set$$$;
   }

   @Nullable
   public final Integer component1() {
      return this.nominalCapacity;
   }

   @Nullable
   public final Integer component2() {
      return this.fullChargeCycles;
   }

   @Nullable
   public final Integer component3() {
      return this.measuredCapacity;
   }

   @Nullable
   public final Integer component4() {
      return this.measuredCapacityPercentage;
   }

   public final boolean component5() {
      return this.testWasCanceled;
   }

   @NotNull
   public final CapacityTestResultReportCumulatedData copy(
      @Nullable Integer nominalCapacity,
      @Nullable Integer fullChargeCycles,
      @Nullable Integer measuredCapacity,
      @Nullable Integer measuredCapacityPercentage,
      boolean testWasCanceled
   ) {
      return new CapacityTestResultReportCumulatedData(nominalCapacity, fullChargeCycles, measuredCapacity, measuredCapacityPercentage, testWasCanceled);
   }

   public static CapacityTestResultReportCumulatedData copy$default(
      CapacityTestResultReportCumulatedData this$0, Integer nominalCapacity, Integer fullChargeCycles, Integer measuredCapacity, Integer measuredCapacityPercentage, boolean testWasCanceled, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         nominalCapacity = this$0.nominalCapacity;
      }

      if ((mask & 2) != 0) {
         fullChargeCycles = this$0.fullChargeCycles;
      }

      if ((mask & 4) != 0) {
         measuredCapacity = this$0.measuredCapacity;
      }

      if ((mask & 8) != 0) {
         measuredCapacityPercentage = this$0.measuredCapacityPercentage;
      }

      if ((mask & 16) != 0) {
         testWasCanceled = this$0.testWasCanceled;
      }

      return this$0.copy(nominalCapacity, fullChargeCycles, measuredCapacity, measuredCapacityPercentage, testWasCanceled);
   }

   @NotNull
   @Override
   public String toString() {
      return "CapacityTestResultReportCumulatedData(nominalCapacity="
         + this.nominalCapacity
         + ", fullChargeCycles="
         + this.fullChargeCycles
         + ", measuredCapacity="
         + this.measuredCapacity
         + ", measuredCapacityPercentage="
         + this.measuredCapacityPercentage
         + ", testWasCanceled="
         + this.testWasCanceled
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.nominalCapacity == null ? 0 : this.nominalCapacity.hashCode();
      result = result * 31 + (this.fullChargeCycles == null ? 0 : this.fullChargeCycles.hashCode());
      result = result * 31 + (this.measuredCapacity == null ? 0 : this.measuredCapacity.hashCode());
      result = result * 31 + (this.measuredCapacityPercentage == null ? 0 : this.measuredCapacityPercentage.hashCode());
      int resultTimes31 = result * 31;
      int booleanFlag = this.testWasCanceled ? 1 : 0;
      if (this.testWasCanceled) {
         booleanFlag = 1;
      }

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CapacityTestResultReportCumulatedData otherCapacityTestResultReportCumulatedData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.nominalCapacity, otherCapacityTestResultReportCumulatedData.nominalCapacity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fullChargeCycles, otherCapacityTestResultReportCumulatedData.fullChargeCycles)) {
         return false;
      } else if (!Intrinsics.areEqual(this.measuredCapacity, otherCapacityTestResultReportCumulatedData.measuredCapacity)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.measuredCapacityPercentage, otherCapacityTestResultReportCumulatedData.measuredCapacityPercentage) ? false : this.testWasCanceled == otherCapacityTestResultReportCumulatedData.testWasCanceled;
      }
   }
}
