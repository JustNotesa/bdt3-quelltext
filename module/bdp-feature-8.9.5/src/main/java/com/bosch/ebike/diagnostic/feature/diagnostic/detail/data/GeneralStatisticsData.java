package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJH\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "",
         "manipulationDetectionCount",
         "",
         "isManipulated",
         "",
         "totalDistanceDriven",
         "",
         "powerOnTime",
         "powerOnTimeWithMotorSupport",
         "(Ljava/lang/Integer;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V",
         "()Z",
         "getManipulationDetectionCount",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getPowerOnTime",
         "getPowerOnTimeWithMotorSupport",
         "getTotalDistanceDriven",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Ljava/lang/Integer;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "",
         "bdp-feature"
   }
)
public final class GeneralStatisticsData {
   @Nullable
   private final Integer manipulationDetectionCount;
   private final boolean isManipulated;
   @Nullable
   private final Long totalDistanceDriven;
   @Nullable
   private final Integer powerOnTime;
   @Nullable
   private final Integer powerOnTimeWithMotorSupport;

   public GeneralStatisticsData(
      @Nullable Integer manipulationDetectionCount,
      boolean isManipulated,
      @Nullable Long totalDistanceDriven,
      @Nullable Integer powerOnTime,
      @Nullable Integer powerOnTimeWithMotorSupport
   ) {
      this.manipulationDetectionCount = manipulationDetectionCount;
      this.isManipulated = isManipulated;
      this.totalDistanceDriven = totalDistanceDriven;
      this.powerOnTime = powerOnTime;
      this.powerOnTimeWithMotorSupport = powerOnTimeWithMotorSupport;
   }

   @Nullable
   public final Integer getManipulationDetectionCount() {
      return this.manipulationDetectionCount;
   }

   public final boolean isManipulated() {
      return this.isManipulated;
   }

   @Nullable
   public final Long getTotalDistanceDriven() {
      return this.totalDistanceDriven;
   }

   @Nullable
   public final Integer getPowerOnTime() {
      return this.powerOnTime;
   }

   @Nullable
   public final Integer getPowerOnTimeWithMotorSupport() {
      return this.powerOnTimeWithMotorSupport;
   }

   @Nullable
   public final Integer component1() {
      return this.manipulationDetectionCount;
   }

   public final boolean component2() {
      return this.isManipulated;
   }

   @Nullable
   public final Long component3() {
      return this.totalDistanceDriven;
   }

   @Nullable
   public final Integer component4() {
      return this.powerOnTime;
   }

   @Nullable
   public final Integer component5() {
      return this.powerOnTimeWithMotorSupport;
   }

   @NotNull
   public final GeneralStatisticsData copy(
      @Nullable Integer manipulationDetectionCount,
      boolean isManipulated,
      @Nullable Long totalDistanceDriven,
      @Nullable Integer powerOnTime,
      @Nullable Integer powerOnTimeWithMotorSupport
   ) {
      return new GeneralStatisticsData(manipulationDetectionCount, isManipulated, totalDistanceDriven, powerOnTime, powerOnTimeWithMotorSupport);
   }

   public static GeneralStatisticsData copy$default(
      GeneralStatisticsData this$0, Integer manipulationDetectionCount, boolean isManipulated, Long totalDistanceDriven, Integer powerOnTime, Integer powerOnTimeWithMotorSupport, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         manipulationDetectionCount = this$0.manipulationDetectionCount;
      }

      if ((mask & 2) != 0) {
         isManipulated = this$0.isManipulated;
      }

      if ((mask & 4) != 0) {
         totalDistanceDriven = this$0.totalDistanceDriven;
      }

      if ((mask & 8) != 0) {
         powerOnTime = this$0.powerOnTime;
      }

      if ((mask & 16) != 0) {
         powerOnTimeWithMotorSupport = this$0.powerOnTimeWithMotorSupport;
      }

      return this$0.copy(manipulationDetectionCount, isManipulated, totalDistanceDriven, powerOnTime, powerOnTimeWithMotorSupport);
   }

   @NotNull
   @Override
   public String toString() {
      return "GeneralStatisticsData(manipulationDetectionCount="
         + this.manipulationDetectionCount
         + ", isManipulated="
         + this.isManipulated
         + ", totalDistanceDriven="
         + this.totalDistanceDriven
         + ", powerOnTime="
         + this.powerOnTime
         + ", powerOnTimeWithMotorSupport="
         + this.powerOnTimeWithMotorSupport
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.manipulationDetectionCount == null ? 0 : this.manipulationDetectionCount.hashCode();
      int resultTimes31 = result * 31;
      byte isManipulatedFlag = (byte)(this.isManipulated ? 1 : 0);

      result = resultTimes31 + isManipulatedFlag;
      result = result * 31 + (this.totalDistanceDriven == null ? 0 : this.totalDistanceDriven.hashCode());
      result = result * 31 + (this.powerOnTime == null ? 0 : this.powerOnTime.hashCode());
      return result * 31 + (this.powerOnTimeWithMotorSupport == null ? 0 : this.powerOnTimeWithMotorSupport.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GeneralStatisticsData otherGeneralStatisticsData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.manipulationDetectionCount, otherGeneralStatisticsData.manipulationDetectionCount)) {
         return false;
      } else if (this.isManipulated != otherGeneralStatisticsData.isManipulated) {
         return false;
      } else if (!Intrinsics.areEqual(this.totalDistanceDriven, otherGeneralStatisticsData.totalDistanceDriven)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.powerOnTime, otherGeneralStatisticsData.powerOnTime)
            ? false
            : Intrinsics.areEqual(this.powerOnTimeWithMotorSupport, otherGeneralStatisticsData.powerOnTimeWithMotorSupport);
      }
   }
}
