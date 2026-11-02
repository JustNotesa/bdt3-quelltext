package com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;",
         "",
         "oldBrcBikeId",
         "Ljava/util/UUID;",
         "newBrcBikeId",
         "typeVariantBrc",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "(Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;)V",
         "getNewBrcBikeId",
         "()Ljava/util/UUID;",
         "getOldBrcBikeId",
         "getTypeVariantBrc",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-domain"
   }
)
public final class BikeIdChangeResult {
   @Nullable
   private final UUID oldBrcBikeId;
   @NotNull
   private final UUID newBrcBikeId;
   @NotNull
   private final TYPE_VARIANT typeVariantBrc;

   public BikeIdChangeResult(@Nullable UUID oldBrcBikeId, @NotNull UUID newBrcBikeId, @NotNull TYPE_VARIANT typeVariantBrc) {
      super();
      Intrinsics.checkNotNullParameter(newBrcBikeId, "newBrcBikeId");
      Intrinsics.checkNotNullParameter(typeVariantBrc, "typeVariantBrc");
      this.oldBrcBikeId = oldBrcBikeId;
      this.newBrcBikeId = newBrcBikeId;
      this.typeVariantBrc = typeVariantBrc;
   }

   @Nullable
   public final UUID getOldBrcBikeId() {
      return this.oldBrcBikeId;
   }

   @NotNull
   public final UUID getNewBrcBikeId() {
      return this.newBrcBikeId;
   }

   @NotNull
   public final TYPE_VARIANT getTypeVariantBrc() {
      return this.typeVariantBrc;
   }

   @Nullable
   public final UUID component1() {
      return this.oldBrcBikeId;
   }

   @NotNull
   public final UUID component2() {
      return this.newBrcBikeId;
   }

   @NotNull
   public final TYPE_VARIANT component3() {
      return this.typeVariantBrc;
   }

   @NotNull
   public final BikeIdChangeResult copy(@Nullable UUID oldBrcBikeId, @NotNull UUID newBrcBikeId, @NotNull TYPE_VARIANT typeVariantBrc) {
      Intrinsics.checkNotNullParameter(newBrcBikeId, "newBrcBikeId");
      Intrinsics.checkNotNullParameter(typeVariantBrc, "typeVariantBrc");
      return new BikeIdChangeResult(oldBrcBikeId, newBrcBikeId, typeVariantBrc);
   }

   public static BikeIdChangeResult copy$default(BikeIdChangeResult this$0, UUID oldBrcBikeId, UUID newBrcBikeId, TYPE_VARIANT typeVariantBrc, int mask, Object marker) {
      if ((mask & 1) != 0) {
         oldBrcBikeId = this$0.oldBrcBikeId;
      }

      if ((mask & 2) != 0) {
         newBrcBikeId = this$0.newBrcBikeId;
      }

      if ((mask & 4) != 0) {
         typeVariantBrc = this$0.typeVariantBrc;
      }

      return this$0.copy(oldBrcBikeId, newBrcBikeId, typeVariantBrc);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeIdChangeResult(oldBrcBikeId=" + this.oldBrcBikeId + ", newBrcBikeId=" + this.newBrcBikeId + ", typeVariantBrc=" + this.typeVariantBrc + ")";
   }

   @Override
   public int hashCode() {
      int result = this.oldBrcBikeId == null ? 0 : this.oldBrcBikeId.hashCode();
      result = result * 31 + this.newBrcBikeId.hashCode();
      return result * 31 + this.typeVariantBrc.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeIdChangeResult otherBikeIdChangeResult)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oldBrcBikeId, otherBikeIdChangeResult.oldBrcBikeId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.newBrcBikeId, otherBikeIdChangeResult.newBrcBikeId) ? false : this.typeVariantBrc == otherBikeIdChangeResult.typeVariantBrc;
      }
   }
}
