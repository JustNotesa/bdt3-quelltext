package com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentProgress;",
         "",
         "progress",
         "",
         "state",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStatus;",
         "step",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStep;",
         "errorMessage",
         "",
         "(DLcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStatus;Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStep;Ljava/lang/String;)V",
         "getErrorMessage",
         "()Ljava/lang/String;",
         "getProgress",
         "()D",
         "getState",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStatus;",
         "getStep",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStep;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-domain-bes3"
   }
)
public final class Bes3BikeUpdateComponentProgress {
   private final double progress;
   @NotNull
   private final Bes3BikeUpdateComponentStatus state;
   @NotNull
   private final Bes3BikeUpdateComponentStep step;
   @Nullable
   private final String errorMessage;

   public Bes3BikeUpdateComponentProgress(
      double progress, @NotNull Bes3BikeUpdateComponentStatus state, @NotNull Bes3BikeUpdateComponentStep step, @Nullable String errorMessage
   ) {
      super();
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(step, "step");
      this.progress = progress;
      this.state = state;
      this.step = step;
      this.errorMessage = errorMessage;
   }

   public final double getProgress() {
      return this.progress;
   }

   @NotNull
   public final Bes3BikeUpdateComponentStatus getState() {
      return this.state;
   }

   @NotNull
   public final Bes3BikeUpdateComponentStep getStep() {
      return this.step;
   }

   @Nullable
   public final String getErrorMessage() {
      return this.errorMessage;
   }

   public final double component1() {
      return this.progress;
   }

   @NotNull
   public final Bes3BikeUpdateComponentStatus component2() {
      return this.state;
   }

   @NotNull
   public final Bes3BikeUpdateComponentStep component3() {
      return this.step;
   }

   @Nullable
   public final String component4() {
      return this.errorMessage;
   }

   @NotNull
   public final Bes3BikeUpdateComponentProgress copy(
      double progress, @NotNull Bes3BikeUpdateComponentStatus state, @NotNull Bes3BikeUpdateComponentStep step, @Nullable String errorMessage
   ) {
      Intrinsics.checkNotNullParameter(state, "state");
      Intrinsics.checkNotNullParameter(step, "step");
      return new Bes3BikeUpdateComponentProgress(progress, state, step, errorMessage);
   }

   public static Bes3BikeUpdateComponentProgress copy$default(
      Bes3BikeUpdateComponentProgress this$0,
      double progress,
      Bes3BikeUpdateComponentStatus state,
      Bes3BikeUpdateComponentStep step,
      String errorMessage,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         progress = this$0.progress;
      }

      if ((mask & 2) != 0) {
         state = this$0.state;
      }

      if ((mask & 4) != 0) {
         step = this$0.step;
      }

      if ((mask & 8) != 0) {
         errorMessage = this$0.errorMessage;
      }

      return this$0.copy(progress, state, step, errorMessage);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3BikeUpdateComponentProgress(progress="
         + this.progress
         + ", state="
         + this.state
         + ", step="
         + this.step
         + ", errorMessage="
         + this.errorMessage
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Double.hashCode(this.progress);
      result = result * 31 + this.state.hashCode();
      result = result * 31 + this.step.hashCode();
      return result * 31 + (this.errorMessage == null ? 0 : this.errorMessage.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3BikeUpdateComponentProgress otherBes3BikeUpdateComponentProgress)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)Double.valueOf(this.progress), (Object)Double.valueOf(otherBes3BikeUpdateComponentProgress.progress))) {
         return false;
      } else if (this.state != otherBes3BikeUpdateComponentProgress.state) {
         return false;
      } else {
         return this.step != otherBes3BikeUpdateComponentProgress.step ? false : Intrinsics.areEqual(this.errorMessage, otherBes3BikeUpdateComponentProgress.errorMessage);
      }
   }
}
