package com.bosch.ebike.diagnostic.feature.bikeupdate.data;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentProgress;",
         "",
         "progress",
         "",
         "state",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentStatus;",
         "(ILcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentStatus;)V",
         "getProgress",
         "()I",
         "getState",
         "()Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentStatus;",
         "bdp-feature"
   }
)
public final class BikeUpdateComponentProgress {
   private final int progress;
   @Nullable
   private final BikeUpdateComponentStatus state;

   public BikeUpdateComponentProgress(int progress, @Nullable BikeUpdateComponentStatus state) {
      this.progress = progress;
      this.state = state;
   }

   public final int getProgress() {
      return this.progress;
   }

   @Nullable
   public final BikeUpdateComponentStatus getState() {
      return this.state;
   }
}
