package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\rJL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes3;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "consumedEnergyMotorSupportWh",
         "",
         "consumedEnergyOthersWh",
         "lastReset",
         "Ljava/time/Instant;",
         "totalDistanceMeter",
         "totalDistanceInOffModeMeter",
         "averageRiderCadence",
         "",
         "(IILjava/time/Instant;IILjava/lang/Short;)V",
         "getAverageRiderCadence",
         "()Ljava/lang/Short;",
         "Ljava/lang/Short;",
         "getConsumedEnergyMotorSupportWh",
         "()I",
         "getConsumedEnergyOthersWh",
         "getLastReset",
         "()Ljava/time/Instant;",
         "getTotalDistanceInOffModeMeter",
         "getTotalDistanceMeter",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "(IILjava/time/Instant;IILjava/lang/Short;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes3;",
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
public final class RideStatisticsDataBes3 implements RideStatisticsData {
   private final int consumedEnergyMotorSupportWh;
   private final int consumedEnergyOthersWh;
   @NotNull
   private final Instant lastReset;
   private final int totalDistanceMeter;
   private final int totalDistanceInOffModeMeter;
   @Nullable
   private final Short averageRiderCadence;

   public RideStatisticsDataBes3(
      int consumedEnergyMotorSupportWh,
      int consumedEnergyOthersWh,
      @NotNull Instant lastReset,
      int totalDistanceMeter,
      int totalDistanceInOffModeMeter,
      @Nullable Short averageRiderCadence
   ) {
      super();
      Intrinsics.checkNotNullParameter(lastReset, "lastReset");
      this.consumedEnergyMotorSupportWh = consumedEnergyMotorSupportWh;
      this.consumedEnergyOthersWh = consumedEnergyOthersWh;
      this.lastReset = lastReset;
      this.totalDistanceMeter = totalDistanceMeter;
      this.totalDistanceInOffModeMeter = totalDistanceInOffModeMeter;
      this.averageRiderCadence = averageRiderCadence;
   }

   public final int getConsumedEnergyMotorSupportWh() {
      return this.consumedEnergyMotorSupportWh;
   }

   public final int getConsumedEnergyOthersWh() {
      return this.consumedEnergyOthersWh;
   }

   @NotNull
   public final Instant getLastReset() {
      return this.lastReset;
   }

   public final int getTotalDistanceMeter() {
      return this.totalDistanceMeter;
   }

   public final int getTotalDistanceInOffModeMeter() {
      return this.totalDistanceInOffModeMeter;
   }

   @Nullable
   public final Short getAverageRiderCadence() {
      return this.averageRiderCadence;
   }

   public final int component1() {
      return this.consumedEnergyMotorSupportWh;
   }

   public final int component2() {
      return this.consumedEnergyOthersWh;
   }

   @NotNull
   public final Instant component3() {
      return this.lastReset;
   }

   public final int component4() {
      return this.totalDistanceMeter;
   }

   public final int component5() {
      return this.totalDistanceInOffModeMeter;
   }

   @Nullable
   public final Short component6() {
      return this.averageRiderCadence;
   }

   @NotNull
   public final RideStatisticsDataBes3 copy(
      int consumedEnergyMotorSupportWh,
      int consumedEnergyOthersWh,
      @NotNull Instant lastReset,
      int totalDistanceMeter,
      int totalDistanceInOffModeMeter,
      @Nullable Short averageRiderCadence
   ) {
      Intrinsics.checkNotNullParameter(lastReset, "lastReset");
      return new RideStatisticsDataBes3(
         consumedEnergyMotorSupportWh, consumedEnergyOthersWh, lastReset, totalDistanceMeter, totalDistanceInOffModeMeter, averageRiderCadence
      );
   }

   public static RideStatisticsDataBes3 copy$default(
      RideStatisticsDataBes3 this$0, int consumedEnergyMotorSupportWh, int consumedEnergyOthersWh, Instant lastReset, int totalDistanceMeter, int totalDistanceInOffModeMeter, Short averageRiderCadence, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         consumedEnergyMotorSupportWh = this$0.consumedEnergyMotorSupportWh;
      }

      if ((mask & 2) != 0) {
         consumedEnergyOthersWh = this$0.consumedEnergyOthersWh;
      }

      if ((mask & 4) != 0) {
         lastReset = this$0.lastReset;
      }

      if ((mask & 8) != 0) {
         totalDistanceMeter = this$0.totalDistanceMeter;
      }

      if ((mask & 16) != 0) {
         totalDistanceInOffModeMeter = this$0.totalDistanceInOffModeMeter;
      }

      if ((mask & 32) != 0) {
         averageRiderCadence = this$0.averageRiderCadence;
      }

      return this$0.copy(consumedEnergyMotorSupportWh, consumedEnergyOthersWh, lastReset, totalDistanceMeter, totalDistanceInOffModeMeter, averageRiderCadence);
   }

   @NotNull
   @Override
   public String toString() {
      return "RideStatisticsDataBes3(consumedEnergyMotorSupportWh="
         + this.consumedEnergyMotorSupportWh
         + ", consumedEnergyOthersWh="
         + this.consumedEnergyOthersWh
         + ", lastReset="
         + this.lastReset
         + ", totalDistanceMeter="
         + this.totalDistanceMeter
         + ", totalDistanceInOffModeMeter="
         + this.totalDistanceInOffModeMeter
         + ", averageRiderCadence="
         + this.averageRiderCadence
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.consumedEnergyMotorSupportWh);
      result = result * 31 + Integer.hashCode(this.consumedEnergyOthersWh);
      result = result * 31 + this.lastReset.hashCode();
      result = result * 31 + Integer.hashCode(this.totalDistanceMeter);
      result = result * 31 + Integer.hashCode(this.totalDistanceInOffModeMeter);
      return result * 31 + (this.averageRiderCadence == null ? 0 : this.averageRiderCadence.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RideStatisticsDataBes3 otherRideStatisticsDataBes3)) {
         return false;
      } else if (this.consumedEnergyMotorSupportWh != otherRideStatisticsDataBes3.consumedEnergyMotorSupportWh) {
         return false;
      } else if (this.consumedEnergyOthersWh != otherRideStatisticsDataBes3.consumedEnergyOthersWh) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastReset, otherRideStatisticsDataBes3.lastReset)) {
         return false;
      } else if (this.totalDistanceMeter != otherRideStatisticsDataBes3.totalDistanceMeter) {
         return false;
      } else {
         return this.totalDistanceInOffModeMeter != otherRideStatisticsDataBes3.totalDistanceInOffModeMeter
            ? false
            : Intrinsics.areEqual(this.averageRiderCadence, otherRideStatisticsDataBes3.averageRiderCadence);
      }
   }
}
