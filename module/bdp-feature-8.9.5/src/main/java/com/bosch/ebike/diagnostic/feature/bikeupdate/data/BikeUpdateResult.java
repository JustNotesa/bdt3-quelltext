package com.bosch.ebike.diagnostic.feature.bikeupdate.data;

import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "",
         "reason",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason;",
         "disconnectedComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "(Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason;Ljava/util/Set;)V",
         "getDisconnectedComponents",
         "()Ljava/util/Set;",
         "getReason",
         "()Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "BikeUpdateFinishedReason",
         "bdp-feature"
   }
)
public final class BikeUpdateResult {
   @NotNull
   private final BikeUpdateResult.BikeUpdateFinishedReason reason;
   @NotNull
   private final Set<IbdUpdateComponentId> disconnectedComponents;

   public BikeUpdateResult(@NotNull BikeUpdateResult.BikeUpdateFinishedReason reason, @NotNull Set<? extends IbdUpdateComponentId> disconnectedComponents) {
      super();
      Intrinsics.checkNotNullParameter(reason, "reason");
      Intrinsics.checkNotNullParameter(disconnectedComponents, "disconnectedComponents");
      this.reason = reason;
      this.disconnectedComponents = (Set)disconnectedComponents;
   }

   public BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason reason, Set disconnectedComponents, int mask, DefaultConstructorMarker marker) {
      this(reason, ((mask & 2) != 0 ? SetsKt.emptySet() : disconnectedComponents));
   }

   @NotNull
   public final BikeUpdateResult.BikeUpdateFinishedReason getReason() {
      return this.reason;
   }

   @NotNull
   public final Set<IbdUpdateComponentId> getDisconnectedComponents() {
      return this.disconnectedComponents;
   }

   @NotNull
   public final BikeUpdateResult.BikeUpdateFinishedReason component1() {
      return this.reason;
   }

   @NotNull
   public final Set<IbdUpdateComponentId> component2() {
      return this.disconnectedComponents;
   }

   @NotNull
   public final BikeUpdateResult copy(
      @NotNull BikeUpdateResult.BikeUpdateFinishedReason reason, @NotNull Set<? extends IbdUpdateComponentId> disconnectedComponents
   ) {
      Intrinsics.checkNotNullParameter(reason, "reason");
      Intrinsics.checkNotNullParameter(disconnectedComponents, "disconnectedComponents");
      return new BikeUpdateResult(reason, disconnectedComponents);
   }

   public static BikeUpdateResult copy$default(BikeUpdateResult instance, BikeUpdateResult.BikeUpdateFinishedReason reason, Set disconnectedComponents, int mask, Object marker) {
      if ((mask & 1) != 0) {
         reason = instance.reason;
      }

      if ((mask & 2) != 0) {
         disconnectedComponents = instance.disconnectedComponents;
      }

      return instance.copy(reason, disconnectedComponents);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeUpdateResult(reason=" + this.reason + ", disconnectedComponents=" + this.disconnectedComponents + ")";
   }

   @Override
   public int hashCode() {
      int result = this.reason.hashCode();
      return result * 31 + this.disconnectedComponents.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeUpdateResult otherResult)) {
         return false;
      } else {
         return this.reason != otherResult.reason ? false : Intrinsics.areEqual(this.disconnectedComponents, otherResult.disconnectedComponents);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult$BikeUpdateFinishedReason;",
            "",
            "(Ljava/lang/String;I)V",
            "ALL_OK",
            "ERROR_LOW_BRC_CHARGE",
            "ERROR_LOW_BBP1_CHARGE",
            "ERROR_LOW_BBP2_CHARGE",
            "ERROR_COMPONENT_DISCONNECTED",
            "ERROR_TRANSFER_FAILED",
            "OTHER_ERROR",
            "bdp-feature"
      }
   )
   public enum BikeUpdateFinishedReason {
      ALL_OK,
      ERROR_LOW_BRC_CHARGE,
      ERROR_LOW_BBP1_CHARGE,
      ERROR_LOW_BBP2_CHARGE,
      ERROR_COMPONENT_DISCONNECTED,
      ERROR_TRANSFER_FAILED,
      OTHER_ERROR;

      private static final BikeUpdateResult.BikeUpdateFinishedReason[] $VALUES = $values();

      private static final BikeUpdateResult.BikeUpdateFinishedReason[] $values() {
         return new BikeUpdateResult.BikeUpdateFinishedReason[]{
            ALL_OK, ERROR_LOW_BRC_CHARGE, ERROR_LOW_BBP1_CHARGE, ERROR_LOW_BBP2_CHARGE, ERROR_COMPONENT_DISCONNECTED, ERROR_TRANSFER_FAILED, OTHER_ERROR
         };
      }
   }
}
