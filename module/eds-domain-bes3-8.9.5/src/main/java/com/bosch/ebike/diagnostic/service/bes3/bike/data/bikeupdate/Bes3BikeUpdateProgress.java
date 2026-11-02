package com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate;

import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u00c6\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\bH\u0086\u0002J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "",
         "overallProgress",
         "",
         "overallState",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3OverallUpdateState;",
         "progressPerComponent",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentProgress;",
         "(DLcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3OverallUpdateState;Ljava/util/Map;)V",
         "getOverallProgress",
         "()D",
         "getOverallState",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3OverallUpdateState;",
         "getProgressPerComponent",
         "()Ljava/util/Map;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "get",
         "component",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes3"
   }
)
public final class Bes3BikeUpdateProgress {
   private final double overallProgress;
   @NotNull
   private final Bes3OverallUpdateState overallState;
   @NotNull
   private final Map<Bes3Component, Bes3BikeUpdateComponentProgress> progressPerComponent;

   public Bes3BikeUpdateProgress(
      double overallProgress, @NotNull Bes3OverallUpdateState overallState, @NotNull Map<Bes3Component, Bes3BikeUpdateComponentProgress> progressPerComponent
   ) {
      super();
      Intrinsics.checkNotNullParameter(overallState, "overallState");
      Intrinsics.checkNotNullParameter(progressPerComponent, "progressPerComponent");
      this.overallProgress = overallProgress;
      this.overallState = overallState;
      this.progressPerComponent = progressPerComponent;
   }

   public final double getOverallProgress() {
      return this.overallProgress;
   }

   @NotNull
   public final Bes3OverallUpdateState getOverallState() {
      return this.overallState;
   }

   @NotNull
   public final Map<Bes3Component, Bes3BikeUpdateComponentProgress> getProgressPerComponent() {
      return this.progressPerComponent;
   }

   @Nullable
   public final Bes3BikeUpdateComponentProgress get(@NotNull Bes3Component component) {
      Intrinsics.checkNotNullParameter(component, "component");
      return this.progressPerComponent.get(component);
   }

   public final double component1() {
      return this.overallProgress;
   }

   @NotNull
   public final Bes3OverallUpdateState component2() {
      return this.overallState;
   }

   @NotNull
   public final Map<Bes3Component, Bes3BikeUpdateComponentProgress> component3() {
      return this.progressPerComponent;
   }

   @NotNull
   public final Bes3BikeUpdateProgress copy(
      double overallProgress, @NotNull Bes3OverallUpdateState overallState, @NotNull Map<Bes3Component, Bes3BikeUpdateComponentProgress> progressPerComponent
   ) {
      Intrinsics.checkNotNullParameter(overallState, "overallState");
      Intrinsics.checkNotNullParameter(progressPerComponent, "progressPerComponent");
      return new Bes3BikeUpdateProgress(overallProgress, overallState, progressPerComponent);
   }

   public static Bes3BikeUpdateProgress copy$default(Bes3BikeUpdateProgress this$0, double overallProgress, Bes3OverallUpdateState overallState, Map progressPerComponent, int mask, Object marker) {
      if ((mask & 1) != 0) {
         overallProgress = this$0.overallProgress;
      }

      if ((mask & 2) != 0) {
         overallState = this$0.overallState;
      }

      if ((mask & 4) != 0) {
         progressPerComponent = this$0.progressPerComponent;
      }

      return this$0.copy(overallProgress, overallState, progressPerComponent);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3BikeUpdateProgress(overallProgress="
         + this.overallProgress
         + ", overallState="
         + this.overallState
         + ", progressPerComponent="
         + this.progressPerComponent
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Double.hashCode(this.overallProgress);
      result = result * 31 + this.overallState.hashCode();
      return result * 31 + this.progressPerComponent.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3BikeUpdateProgress otherBes3BikeUpdateProgress)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)Double.valueOf(this.overallProgress), (Object)Double.valueOf(otherBes3BikeUpdateProgress.overallProgress))) {
         return false;
      } else {
         return this.overallState != otherBes3BikeUpdateProgress.overallState ? false : Intrinsics.areEqual(this.progressPerComponent, otherBes3BikeUpdateProgress.progressPerComponent);
      }
   }
}
