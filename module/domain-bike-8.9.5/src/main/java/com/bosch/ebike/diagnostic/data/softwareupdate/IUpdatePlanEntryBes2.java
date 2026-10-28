package com.bosch.ebike.diagnostic.data.softwareupdate;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IUpdatePlanEntryBes2;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlanEntry;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes2;",
         "domain-bike"
   }
)
public interface IUpdatePlanEntryBes2 extends UpdatePlanEntry<BikeUpdateComponentInfoBes2> {
}
