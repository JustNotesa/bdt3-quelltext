package com.bosch.ebike.diagnostic.feature.bikeupdate.data;

import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "",
         "overallProgress",
         "",
         "updateFinished",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "componentProgresses",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentProgress;",
         "(DLcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;Ljava/util/Map;)V",
         "getComponentProgresses",
         "()Ljava/util/Map;",
         "getOverallProgress",
         "()D",
         "getUpdateFinished",
         "()Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "bdp-feature"
   }
)
public final class BikeUpdateProgress {
   private final double overallProgress;
   @Nullable
   private final BikeUpdateResult updateFinished;
   @NotNull
   private final Map<IbdUpdateComponentId, BikeUpdateComponentProgress> componentProgresses;

   public BikeUpdateProgress(
      double overallProgress, @Nullable BikeUpdateResult updateFinished, @NotNull Map<IbdUpdateComponentId, BikeUpdateComponentProgress> componentProgresses
   ) {
      super();
      Intrinsics.checkNotNullParameter(componentProgresses, "componentProgresses");
      this.overallProgress = overallProgress;
      this.updateFinished = updateFinished;
      this.componentProgresses = componentProgresses;
   }

   public final double getOverallProgress() {
      return this.overallProgress;
   }

   @Nullable
   public final BikeUpdateResult getUpdateFinished() {
      return this.updateFinished;
   }

   @NotNull
   public final Map<IbdUpdateComponentId, BikeUpdateComponentProgress> getComponentProgresses() {
      return this.componentProgresses;
   }
}
