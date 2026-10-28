package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IbdUpdateAllOkBes2;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IUpdatePlanEntryBes2;",
         "componentsAtStart",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "(Ljava/util/Set;)V",
         "isApplicable",
         "",
         "id",
         "c",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes2;",
         "isUpToDate",
         "domain-bike"
   }
)
public final class IbdUpdateAllOkBes2 implements IUpdatePlanEntryBes2 {
   @NotNull
   private final Set<IbdUpdateComponentId> componentsAtStart;

   public IbdUpdateAllOkBes2(@NotNull Set<? extends IbdUpdateComponentId> componentsAtStart) {
      super();
      Intrinsics.checkNotNullParameter(componentsAtStart, "componentsAtStart");
      this.componentsAtStart = (Set)componentsAtStart;
   }

   public boolean isApplicable(@NotNull IbdUpdateComponentId id, @NotNull BikeUpdateComponentInfoBes2 c) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(c, "c");
      return this.componentsAtStart.contains(id);
   }

   public boolean isUpToDate(@NotNull BikeUpdateComponentInfoBes2 c) {
      Intrinsics.checkNotNullParameter(c, "c");
      return true;
   }
}
