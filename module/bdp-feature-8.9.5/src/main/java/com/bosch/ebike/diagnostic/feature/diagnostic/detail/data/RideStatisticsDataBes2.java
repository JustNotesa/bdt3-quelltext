package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes2;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "consumedEnergyTotal",
         "",
         "(I)V",
         "getConsumedEnergyTotal",
         "()I",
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
public final class RideStatisticsDataBes2 implements RideStatisticsData {
   private final int consumedEnergyTotal;

   public RideStatisticsDataBes2(int consumedEnergyTotal) {
      this.consumedEnergyTotal = consumedEnergyTotal;
   }

   public final int getConsumedEnergyTotal() {
      return this.consumedEnergyTotal;
   }

   public final int component1() {
      return this.consumedEnergyTotal;
   }

   @NotNull
   public final RideStatisticsDataBes2 copy(int consumedEnergyTotal) {
      return new RideStatisticsDataBes2(consumedEnergyTotal);
   }

   public static RideStatisticsDataBes2 copy$default(RideStatisticsDataBes2 this$0, int consumedEnergyTotal, int mask, Object marker) {
      if ((mask & 1) != 0) {
         consumedEnergyTotal = this$0.consumedEnergyTotal;
      }

      return this$0.copy(consumedEnergyTotal);
   }

   @NotNull
   @Override
   public String toString() {
      return "RideStatisticsDataBes2(consumedEnergyTotal=" + this.consumedEnergyTotal + ")";
   }

   @Override
   public int hashCode() {
      return Integer.hashCode(this.consumedEnergyTotal);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof RideStatisticsDataBes2 otherRideStatisticsDataBes2) ? false : this.consumedEnergyTotal == otherRideStatisticsDataBes2.consumedEnergyTotal;
      }
   }
}
