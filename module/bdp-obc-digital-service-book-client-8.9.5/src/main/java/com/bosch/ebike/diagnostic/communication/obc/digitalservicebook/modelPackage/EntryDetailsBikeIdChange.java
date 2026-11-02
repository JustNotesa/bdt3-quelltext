package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;",
         "",
         "newBikeId",
         "Ljava/util/UUID;",
         "brcBikeId",
         "typeVariantBrc",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariantBrc;",
         "(Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariantBrc;)V",
         "getBrcBikeId",
         "()Ljava/util/UUID;",
         "getNewBikeId",
         "getTypeVariantBrc",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariantBrc;",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsBikeIdChange {
   @NotNull
   private final UUID newBikeId;
   @Nullable
   private final UUID brcBikeId;
   @Nullable
   private final ServiceBookTypeVariantBrc typeVariantBrc;

   public EntryDetailsBikeIdChange(
      @Json(name = "newBikeId") @NotNull UUID newBikeId,
      @Json(name = "brcBikeId") @Nullable UUID brcBikeId,
      @Json(name = "typeVariantBrc") @Nullable ServiceBookTypeVariantBrc typeVariantBrc
   ) {
      super();
      Intrinsics.checkNotNullParameter(newBikeId, "newBikeId");
      this.newBikeId = newBikeId;
      this.brcBikeId = brcBikeId;
      this.typeVariantBrc = typeVariantBrc;
   }

   public EntryDetailsBikeIdChange(UUID newBikeId, UUID brcBikeId, ServiceBookTypeVariantBrc typeVariantBrc, int mask, DefaultConstructorMarker marker) {
      this(newBikeId, ((mask & 2) != 0 ? null : brcBikeId), ((mask & 4) != 0 ? null : typeVariantBrc));
   }

   @NotNull
   public final UUID getNewBikeId() {
      return this.newBikeId;
   }

   @Nullable
   public final UUID getBrcBikeId() {
      return this.brcBikeId;
   }

   @Nullable
   public final ServiceBookTypeVariantBrc getTypeVariantBrc() {
      return this.typeVariantBrc;
   }

   @NotNull
   public final UUID component1() {
      return this.newBikeId;
   }

   @Nullable
   public final UUID component2() {
      return this.brcBikeId;
   }

   @Nullable
   public final ServiceBookTypeVariantBrc component3() {
      return this.typeVariantBrc;
   }

   @NotNull
   public final EntryDetailsBikeIdChange copy(
      @Json(name = "newBikeId") @NotNull UUID newBikeId,
      @Json(name = "brcBikeId") @Nullable UUID brcBikeId,
      @Json(name = "typeVariantBrc") @Nullable ServiceBookTypeVariantBrc typeVariantBrc
   ) {
      Intrinsics.checkNotNullParameter(newBikeId, "newBikeId");
      return new EntryDetailsBikeIdChange(newBikeId, brcBikeId, typeVariantBrc);
   }

   public static EntryDetailsBikeIdChange copy$default(
      EntryDetailsBikeIdChange instance, UUID newBikeId, UUID brcBikeId, ServiceBookTypeVariantBrc typeVariantBrc, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         newBikeId = instance.newBikeId;
      }

      if ((mask & 2) != 0) {
         brcBikeId = instance.brcBikeId;
      }

      if ((mask & 4) != 0) {
         typeVariantBrc = instance.typeVariantBrc;
      }

      return instance.copy(newBikeId, brcBikeId, typeVariantBrc);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsBikeIdChange(newBikeId=" + this.newBikeId + ", brcBikeId=" + this.brcBikeId + ", typeVariantBrc=" + this.typeVariantBrc + ")";
   }

   @Override
   public int hashCode() {
      int result = this.newBikeId.hashCode();
      result = result * 31 + (this.brcBikeId == null ? 0 : this.brcBikeId.hashCode());
      return result * 31 + (this.typeVariantBrc == null ? 0 : this.typeVariantBrc.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsBikeIdChange otherEntryDetailsBikeIdChange)) {
         return false;
      } else if (!Intrinsics.areEqual(this.newBikeId, otherEntryDetailsBikeIdChange.newBikeId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.brcBikeId, otherEntryDetailsBikeIdChange.brcBikeId) ? false : this.typeVariantBrc == otherEntryDetailsBikeIdChange.typeVariantBrc;
      }
   }
}
