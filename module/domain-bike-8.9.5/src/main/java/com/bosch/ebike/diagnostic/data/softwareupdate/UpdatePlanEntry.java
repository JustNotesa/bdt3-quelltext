package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\tJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlanEntry;",
         "T",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "",
         "isApplicable",
         "",
         "id",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "c",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;)Z",
         "isUpToDate",
         "(Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;)Z",
         "domain-bike"
   }
)
public interface UpdatePlanEntry<T extends BikeUpdateComponentInfo> {
   boolean isApplicable(@NotNull IbdUpdateComponentId var1, @NotNull T var2);

   boolean isUpToDate(@NotNull T var1);
}
