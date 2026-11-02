package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0080\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020\fH\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;",
         "",
         "labelCapacityTest",
         "",
         "labelFullChargeCycles",
         "fullChargeCycles",
         "labelNominalEnergyCapacity",
         "nominalEnergyCapacity",
         "labelAvailableCapacity",
         "labelNominalValue",
         "labelTestResult",
         "measuredCapacityPercentage",
         "",
         "measuredEnergyCapacity",
         "errorText",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V",
         "getErrorText",
         "()Ljava/lang/String;",
         "getFullChargeCycles",
         "getLabelAvailableCapacity",
         "getLabelCapacityTest",
         "getLabelFullChargeCycles",
         "getLabelNominalEnergyCapacity",
         "getLabelNominalValue",
         "getLabelTestResult",
         "getMeasuredCapacityPercentage",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getMeasuredEnergyCapacity",
         "getNominalEnergyCapacity",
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
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "eds-bdp-ui-bct"
   }
)
public final class CapacityTestResultReportUiData {
   @NotNull
   private final String labelCapacityTest;
   @NotNull
   private final String labelFullChargeCycles;
   @NotNull
   private final String fullChargeCycles;
   @NotNull
   private final String labelNominalEnergyCapacity;
   @NotNull
   private final String nominalEnergyCapacity;
   @NotNull
   private final String labelAvailableCapacity;
   @NotNull
   private final String labelNominalValue;
   @NotNull
   private final String labelTestResult;
   @Nullable
   private final Integer measuredCapacityPercentage;
   @NotNull
   private final String measuredEnergyCapacity;
   @Nullable
   private final String errorText;

   public CapacityTestResultReportUiData(
      @NotNull String labelCapacityTest,
      @NotNull String labelFullChargeCycles,
      @NotNull String fullChargeCycles,
      @NotNull String labelNominalEnergyCapacity,
      @NotNull String nominalEnergyCapacity,
      @NotNull String labelAvailableCapacity,
      @NotNull String labelNominalValue,
      @NotNull String labelTestResult,
      @Nullable Integer measuredCapacityPercentage,
      @NotNull String measuredEnergyCapacity,
      @Nullable String errorText
   ) {
      super();
      Intrinsics.checkNotNullParameter(labelCapacityTest, "labelCapacityTest");
      Intrinsics.checkNotNullParameter(labelFullChargeCycles, "labelFullChargeCycles");
      Intrinsics.checkNotNullParameter(fullChargeCycles, "fullChargeCycles");
      Intrinsics.checkNotNullParameter(labelNominalEnergyCapacity, "labelNominalEnergyCapacity");
      Intrinsics.checkNotNullParameter(nominalEnergyCapacity, "nominalEnergyCapacity");
      Intrinsics.checkNotNullParameter(labelAvailableCapacity, "labelAvailableCapacity");
      Intrinsics.checkNotNullParameter(labelNominalValue, "labelNominalValue");
      Intrinsics.checkNotNullParameter(labelTestResult, "labelTestResult");
      Intrinsics.checkNotNullParameter(measuredEnergyCapacity, "measuredEnergyCapacity");
      this.labelCapacityTest = labelCapacityTest;
      this.labelFullChargeCycles = labelFullChargeCycles;
      this.fullChargeCycles = fullChargeCycles;
      this.labelNominalEnergyCapacity = labelNominalEnergyCapacity;
      this.nominalEnergyCapacity = nominalEnergyCapacity;
      this.labelAvailableCapacity = labelAvailableCapacity;
      this.labelNominalValue = labelNominalValue;
      this.labelTestResult = labelTestResult;
      this.measuredCapacityPercentage = measuredCapacityPercentage;
      this.measuredEnergyCapacity = measuredEnergyCapacity;
      this.errorText = errorText;
   }

   @NotNull
   public final String getLabelCapacityTest() {
      return this.labelCapacityTest;
   }

   @NotNull
   public final String getLabelFullChargeCycles() {
      return this.labelFullChargeCycles;
   }

   @NotNull
   public final String getFullChargeCycles() {
      return this.fullChargeCycles;
   }

   @NotNull
   public final String getLabelNominalEnergyCapacity() {
      return this.labelNominalEnergyCapacity;
   }

   @NotNull
   public final String getNominalEnergyCapacity() {
      return this.nominalEnergyCapacity;
   }

   @NotNull
   public final String getLabelAvailableCapacity() {
      return this.labelAvailableCapacity;
   }

   @NotNull
   public final String getLabelNominalValue() {
      return this.labelNominalValue;
   }

   @NotNull
   public final String getLabelTestResult() {
      return this.labelTestResult;
   }

   @Nullable
   public final Integer getMeasuredCapacityPercentage() {
      return this.measuredCapacityPercentage;
   }

   @NotNull
   public final String getMeasuredEnergyCapacity() {
      return this.measuredEnergyCapacity;
   }

   @Nullable
   public final String getErrorText() {
      return this.errorText;
   }

   @NotNull
   public final String component1() {
      return this.labelCapacityTest;
   }

   @NotNull
   public final String component2() {
      return this.labelFullChargeCycles;
   }

   @NotNull
   public final String component3() {
      return this.fullChargeCycles;
   }

   @NotNull
   public final String component4() {
      return this.labelNominalEnergyCapacity;
   }

   @NotNull
   public final String component5() {
      return this.nominalEnergyCapacity;
   }

   @NotNull
   public final String component6() {
      return this.labelAvailableCapacity;
   }

   @NotNull
   public final String component7() {
      return this.labelNominalValue;
   }

   @NotNull
   public final String component8() {
      return this.labelTestResult;
   }

   @Nullable
   public final Integer component9() {
      return this.measuredCapacityPercentage;
   }

   @NotNull
   public final String component10() {
      return this.measuredEnergyCapacity;
   }

   @Nullable
   public final String component11() {
      return this.errorText;
   }

   @NotNull
   public final CapacityTestResultReportUiData copy(
      @NotNull String labelCapacityTest,
      @NotNull String labelFullChargeCycles,
      @NotNull String fullChargeCycles,
      @NotNull String labelNominalEnergyCapacity,
      @NotNull String nominalEnergyCapacity,
      @NotNull String labelAvailableCapacity,
      @NotNull String labelNominalValue,
      @NotNull String labelTestResult,
      @Nullable Integer measuredCapacityPercentage,
      @NotNull String measuredEnergyCapacity,
      @Nullable String errorText
   ) {
      Intrinsics.checkNotNullParameter(labelCapacityTest, "labelCapacityTest");
      Intrinsics.checkNotNullParameter(labelFullChargeCycles, "labelFullChargeCycles");
      Intrinsics.checkNotNullParameter(fullChargeCycles, "fullChargeCycles");
      Intrinsics.checkNotNullParameter(labelNominalEnergyCapacity, "labelNominalEnergyCapacity");
      Intrinsics.checkNotNullParameter(nominalEnergyCapacity, "nominalEnergyCapacity");
      Intrinsics.checkNotNullParameter(labelAvailableCapacity, "labelAvailableCapacity");
      Intrinsics.checkNotNullParameter(labelNominalValue, "labelNominalValue");
      Intrinsics.checkNotNullParameter(labelTestResult, "labelTestResult");
      Intrinsics.checkNotNullParameter(measuredEnergyCapacity, "measuredEnergyCapacity");
      return new CapacityTestResultReportUiData(
         labelCapacityTest,
         labelFullChargeCycles,
         fullChargeCycles,
         labelNominalEnergyCapacity,
         nominalEnergyCapacity,
         labelAvailableCapacity,
         labelNominalValue,
         labelTestResult,
         measuredCapacityPercentage,
         measuredEnergyCapacity,
         errorText
      );
   }

   public static CapacityTestResultReportUiData copy$default(
      CapacityTestResultReportUiData this$0,
      String labelCapacityTest,
      String labelFullChargeCycles,
      String fullChargeCycles,
      String labelNominalEnergyCapacity,
      String nominalEnergyCapacity,
      String labelAvailableCapacity,
      String labelNominalValue,
      String labelTestResult,
      Integer measuredCapacityPercentage,
      String measuredEnergyCapacity,
      String errorText,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         labelCapacityTest = this$0.labelCapacityTest;
      }

      if ((mask & 2) != 0) {
         labelFullChargeCycles = this$0.labelFullChargeCycles;
      }

      if ((mask & 4) != 0) {
         fullChargeCycles = this$0.fullChargeCycles;
      }

      if ((mask & 8) != 0) {
         labelNominalEnergyCapacity = this$0.labelNominalEnergyCapacity;
      }

      if ((mask & 16) != 0) {
         nominalEnergyCapacity = this$0.nominalEnergyCapacity;
      }

      if ((mask & 32) != 0) {
         labelAvailableCapacity = this$0.labelAvailableCapacity;
      }

      if ((mask & 64) != 0) {
         labelNominalValue = this$0.labelNominalValue;
      }

      if ((mask & 128) != 0) {
         labelTestResult = this$0.labelTestResult;
      }

      if ((mask & 256) != 0) {
         measuredCapacityPercentage = this$0.measuredCapacityPercentage;
      }

      if ((mask & 512) != 0) {
         measuredEnergyCapacity = this$0.measuredEnergyCapacity;
      }

      if ((mask & 1024) != 0) {
         errorText = this$0.errorText;
      }

      return this$0.copy(labelCapacityTest, labelFullChargeCycles, fullChargeCycles, labelNominalEnergyCapacity, nominalEnergyCapacity, labelAvailableCapacity, labelNominalValue, labelTestResult, measuredCapacityPercentage, measuredEnergyCapacity, errorText);
   }

   @NotNull
   @Override
   public String toString() {
      return "CapacityTestResultReportUiData(labelCapacityTest="
         + this.labelCapacityTest
         + ", labelFullChargeCycles="
         + this.labelFullChargeCycles
         + ", fullChargeCycles="
         + this.fullChargeCycles
         + ", labelNominalEnergyCapacity="
         + this.labelNominalEnergyCapacity
         + ", nominalEnergyCapacity="
         + this.nominalEnergyCapacity
         + ", labelAvailableCapacity="
         + this.labelAvailableCapacity
         + ", labelNominalValue="
         + this.labelNominalValue
         + ", labelTestResult="
         + this.labelTestResult
         + ", measuredCapacityPercentage="
         + this.measuredCapacityPercentage
         + ", measuredEnergyCapacity="
         + this.measuredEnergyCapacity
         + ", errorText="
         + this.errorText
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.labelCapacityTest.hashCode();
      result = result * 31 + this.labelFullChargeCycles.hashCode();
      result = result * 31 + this.fullChargeCycles.hashCode();
      result = result * 31 + this.labelNominalEnergyCapacity.hashCode();
      result = result * 31 + this.nominalEnergyCapacity.hashCode();
      result = result * 31 + this.labelAvailableCapacity.hashCode();
      result = result * 31 + this.labelNominalValue.hashCode();
      result = result * 31 + this.labelTestResult.hashCode();
      result = result * 31 + (this.measuredCapacityPercentage == null ? 0 : this.measuredCapacityPercentage.hashCode());
      result = result * 31 + this.measuredEnergyCapacity.hashCode();
      return result * 31 + (this.errorText == null ? 0 : this.errorText.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CapacityTestResultReportUiData otherCapacityTestResultReportUiData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelCapacityTest, otherCapacityTestResultReportUiData.labelCapacityTest)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelFullChargeCycles, otherCapacityTestResultReportUiData.labelFullChargeCycles)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fullChargeCycles, otherCapacityTestResultReportUiData.fullChargeCycles)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelNominalEnergyCapacity, otherCapacityTestResultReportUiData.labelNominalEnergyCapacity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.nominalEnergyCapacity, otherCapacityTestResultReportUiData.nominalEnergyCapacity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelAvailableCapacity, otherCapacityTestResultReportUiData.labelAvailableCapacity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelNominalValue, otherCapacityTestResultReportUiData.labelNominalValue)) {
         return false;
      } else if (!Intrinsics.areEqual(this.labelTestResult, otherCapacityTestResultReportUiData.labelTestResult)) {
         return false;
      } else if (!Intrinsics.areEqual(this.measuredCapacityPercentage, otherCapacityTestResultReportUiData.measuredCapacityPercentage)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.measuredEnergyCapacity, otherCapacityTestResultReportUiData.measuredEnergyCapacity) ? false : Intrinsics.areEqual(this.errorText, otherCapacityTestResultReportUiData.errorText);
      }
   }
}
