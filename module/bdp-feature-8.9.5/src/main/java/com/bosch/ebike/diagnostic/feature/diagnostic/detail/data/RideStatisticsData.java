package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003\u00a8\u0006\u0004",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes2;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes3;",
         "bdp-feature"
   }
)
public sealed interface RideStatisticsData permits RideStatisticsDataBes2, RideStatisticsDataBes3 {
}
