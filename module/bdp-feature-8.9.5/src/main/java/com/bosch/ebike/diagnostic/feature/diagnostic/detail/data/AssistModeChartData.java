package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0001\u0003\f\r\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "",
         "()V",
         "distanceValue",
         "",
         "getDistanceValue",
         "()I",
         "energyValue",
         "getEnergyValue",
         "ActualAssistModeChartData",
         "OffAssistModeChartData",
         "OtherAssistModeChartData",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$OffAssistModeChartData;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$OtherAssistModeChartData;",
         "bdp-feature"
   }
)
public abstract sealed class AssistModeChartData
   permits AssistModeChartData.ActualAssistModeChartData,
   AssistModeChartData.OffAssistModeChartData,
   AssistModeChartData.OtherAssistModeChartData {
   private AssistModeChartData() {
   }

   public abstract int getDistanceValue();

   public abstract int getEnergyValue();

   public AssistModeChartData(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001a",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "distanceValue",
            "",
            "energyValue",
            "displayName",
            "",
            "tooltipName",
            "(IILjava/lang/String;Ljava/lang/String;)V",
            "getDisplayName",
            "()Ljava/lang/String;",
            "getDistanceValue",
            "()I",
            "getEnergyValue",
            "getTooltipName",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "bdp-feature"
      }
   )
   public static final class ActualAssistModeChartData extends AssistModeChartData {
      private final int distanceValue;
      private final int energyValue;
      @NotNull
      private final String displayName;
      @NotNull
      private final String tooltipName;

      public ActualAssistModeChartData(int distanceValue, int energyValue, @NotNull String displayName, @NotNull String tooltipName) {
         super(null);
         Intrinsics.checkNotNullParameter(displayName, "displayName");
         Intrinsics.checkNotNullParameter(tooltipName, "tooltipName");
         this.distanceValue = distanceValue;
         this.energyValue = energyValue;
         this.displayName = displayName;
         this.tooltipName = tooltipName;
      }

      @Override
      public int getDistanceValue() {
         return this.distanceValue;
      }

      @Override
      public int getEnergyValue() {
         return this.energyValue;
      }

      @NotNull
      public final String getDisplayName() {
         return this.displayName;
      }

      @NotNull
      public final String getTooltipName() {
         return this.tooltipName;
      }

      public final int component1() {
         return this.getDistanceValue();
      }

      public final int component2() {
         return this.getEnergyValue();
      }

      @NotNull
      public final String component3() {
         return this.displayName;
      }

      @NotNull
      public final String component4() {
         return this.tooltipName;
      }

      @NotNull
      public final AssistModeChartData.ActualAssistModeChartData copy(
         int distanceValue, int energyValue, @NotNull String displayName, @NotNull String tooltipName
      ) {
         Intrinsics.checkNotNullParameter(displayName, "displayName");
         Intrinsics.checkNotNullParameter(tooltipName, "tooltipName");
         return new AssistModeChartData.ActualAssistModeChartData(distanceValue, energyValue, displayName, tooltipName);
      }

      public static AssistModeChartData.ActualAssistModeChartData copy$default(
         AssistModeChartData.ActualAssistModeChartData this$0, int distanceValue, int energyValue, String displayName, String tooltipName, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            distanceValue = this$0.getDistanceValue();
         }

         if ((mask & 2) != 0) {
            energyValue = this$0.getEnergyValue();
         }

         if ((mask & 4) != 0) {
            displayName = this$0.displayName;
         }

         if ((mask & 8) != 0) {
            tooltipName = this$0.tooltipName;
         }

         return this$0.copy(distanceValue, energyValue, displayName, tooltipName);
      }

      @NotNull
      @Override
      public String toString() {
         return "ActualAssistModeChartData(distanceValue="
            + this.getDistanceValue()
            + ", energyValue="
            + this.getEnergyValue()
            + ", displayName="
            + this.displayName
            + ", tooltipName="
            + this.tooltipName
            + ")";
      }

      @Override
      public int hashCode() {
         int result = Integer.hashCode(this.getDistanceValue());
         result = result * 31 + Integer.hashCode(this.getEnergyValue());
         result = result * 31 + this.displayName.hashCode();
         return result * 31 + this.tooltipName.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AssistModeChartData.ActualAssistModeChartData otherActualAssistModeChartData)) {
            return false;
         } else if (this.getDistanceValue() != otherActualAssistModeChartData.getDistanceValue()) {
            return false;
         } else if (this.getEnergyValue() != otherActualAssistModeChartData.getEnergyValue()) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.displayName, otherActualAssistModeChartData.displayName) ? false : Intrinsics.areEqual(this.tooltipName, otherActualAssistModeChartData.tooltipName);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$OffAssistModeChartData;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "distanceValue",
            "",
            "(I)V",
            "getDistanceValue",
            "()I",
            "energyValue",
            "getEnergyValue",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "",
            "bdp-feature"
      }
   )
   public static final class OffAssistModeChartData extends AssistModeChartData {
      private final int distanceValue;
      private final int energyValue;

      public OffAssistModeChartData(int distanceValue) {
         super(null);
         this.distanceValue = distanceValue;
         // Original-Bytecode: das Feld energyValue wird im Konstruktor nie geschrieben
         // (es bleibt daher immer 0). Kotlin deklariert es als "open val energyValue: Int"
         // ohne Initialisierer. Fuer Java muss das finale Feld zwingend zugewiesen werden.
         this.energyValue = 0;
      }

      @Override
      public int getDistanceValue() {
         return this.distanceValue;
      }

      @Override
      public int getEnergyValue() {
         return this.energyValue;
      }

      public final int component1() {
         return this.getDistanceValue();
      }

      @NotNull
      public final AssistModeChartData.OffAssistModeChartData copy(int distanceValue) {
         return new AssistModeChartData.OffAssistModeChartData(distanceValue);
      }

      public static AssistModeChartData.OffAssistModeChartData copy$default(AssistModeChartData.OffAssistModeChartData this$0, int distanceValue, int mask, Object marker) {
         if ((mask & 1) != 0) {
            distanceValue = this$0.getDistanceValue();
         }

         return this$0.copy(distanceValue);
      }

      @NotNull
      @Override
      public String toString() {
         return "OffAssistModeChartData(distanceValue=" + this.getDistanceValue() + ")";
      }

      @Override
      public int hashCode() {
         return Integer.hashCode(this.getDistanceValue());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof AssistModeChartData.OffAssistModeChartData otherOffAssistModeChartData) ? false : this.getDistanceValue() == otherOffAssistModeChartData.getDistanceValue();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$OtherAssistModeChartData;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "distanceValue",
            "",
            "energyValue",
            "(II)V",
            "getDistanceValue",
            "()I",
            "getEnergyValue",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "",
            "bdp-feature"
      }
   )
   public static final class OtherAssistModeChartData extends AssistModeChartData {
      private final int distanceValue;
      private final int energyValue;

      public OtherAssistModeChartData(int distanceValue, int energyValue) {
         super(null);
         this.distanceValue = distanceValue;
         this.energyValue = energyValue;
      }

      @Override
      public int getDistanceValue() {
         return this.distanceValue;
      }

      @Override
      public int getEnergyValue() {
         return this.energyValue;
      }

      public final int component1() {
         return this.getDistanceValue();
      }

      public final int component2() {
         return this.getEnergyValue();
      }

      @NotNull
      public final AssistModeChartData.OtherAssistModeChartData copy(int distanceValue, int energyValue) {
         return new AssistModeChartData.OtherAssistModeChartData(distanceValue, energyValue);
      }

      public static AssistModeChartData.OtherAssistModeChartData copy$default(
         AssistModeChartData.OtherAssistModeChartData this$0, int distanceValue, int energyValue, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            distanceValue = this$0.getDistanceValue();
         }

         if ((mask & 2) != 0) {
            energyValue = this$0.getEnergyValue();
         }

         return this$0.copy(distanceValue, energyValue);
      }

      @NotNull
      @Override
      public String toString() {
         return "OtherAssistModeChartData(distanceValue=" + this.getDistanceValue() + ", energyValue=" + this.getEnergyValue() + ")";
      }

      @Override
      public int hashCode() {
         int result = Integer.hashCode(this.getDistanceValue());
         return result * 31 + Integer.hashCode(this.getEnergyValue());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AssistModeChartData.OtherAssistModeChartData otherOtherAssistModeChartData)) {
            return false;
         } else {
            return this.getDistanceValue() != otherOtherAssistModeChartData.getDistanceValue() ? false : this.getEnergyValue() == otherOtherAssistModeChartData.getEnergyValue();
         }
      }
   }
}
