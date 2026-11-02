package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse;",
         "",
         "id",
         "Ljava/util/UUID;",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse$Type;",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponseAttributes;",
         "(Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse$Type;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponseAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponseAttributes;",
         "getId",
         "()Ljava/util/UUID;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse$Type;",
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
         "Type",
         "bdp-obc-client"
   }
)
public final class ReleaseSetOemResponse {
   @Nullable
   private final UUID id;
   @Nullable
   private final ReleaseSetOemResponse.Type type;
   @Nullable
   private final ReleaseSetOemResponseAttributes attributes;

   public ReleaseSetOemResponse(
      @Json(name = "id") @Nullable UUID id,
      @Json(name = "type") @Nullable ReleaseSetOemResponse.Type type,
      @Json(name = "attributes") @Nullable ReleaseSetOemResponseAttributes attributes
   ) {
      this.id = id;
      this.type = type;
      this.attributes = attributes;
   }

   public ReleaseSetOemResponse(
      UUID id, ReleaseSetOemResponse.Type type, ReleaseSetOemResponseAttributes attributes, int mask, DefaultConstructorMarker marker
   ) {
      this(
         (UUID)((mask & 1) != 0 ? null : id),
         (ReleaseSetOemResponse.Type)((mask & 2) != 0 ? null : type),
         (ReleaseSetOemResponseAttributes)((mask & 4) != 0 ? null : attributes)
      );
   }

   @Nullable
   public final UUID getId() {
      return this.id;
   }

   @Nullable
   public final ReleaseSetOemResponse.Type getType() {
      return this.type;
   }

   @Nullable
   public final ReleaseSetOemResponseAttributes getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final UUID component1() {
      return this.id;
   }

   @Nullable
   public final ReleaseSetOemResponse.Type component2() {
      return this.type;
   }

   @Nullable
   public final ReleaseSetOemResponseAttributes component3() {
      return this.attributes;
   }

   @NotNull
   public final ReleaseSetOemResponse copy(
      @Json(name = "id") @Nullable UUID id,
      @Json(name = "type") @Nullable ReleaseSetOemResponse.Type type,
      @Json(name = "attributes") @Nullable ReleaseSetOemResponseAttributes attributes
   ) {
      return new ReleaseSetOemResponse(id, type, attributes);
   }

   public static ReleaseSetOemResponse copy$default(
      ReleaseSetOemResponse self, UUID id, ReleaseSetOemResponse.Type type, ReleaseSetOemResponseAttributes attributes, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         type = self.type;
      }

      if ((mask & 4) != 0) {
         attributes = self.attributes;
      }

      return self.copy(id, type, attributes);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReleaseSetOemResponse(id=" + this.id + ", type=" + this.type + ", attributes=" + this.attributes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.type == null ? 0 : this.type.hashCode());
      return result * 31 + (this.attributes == null ? 0 : this.attributes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReleaseSetOemResponse otherReleaseSetOemResponse)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherReleaseSetOemResponse.id)) {
         return false;
      } else {
         return this.type != otherReleaseSetOemResponse.type ? false : Intrinsics.areEqual(this.attributes, otherReleaseSetOemResponse.attributes);
      }
   }

   public ReleaseSetOemResponse() {
      this(null, null, null, 7, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse$Type;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "releaseMinusSetMinusMetadata",
            "bdp-obc-client"
      }
   )
   public enum Type {
      @Json(name = "release-set-metadata")
      releaseMinusSetMinusMetadata("release-set-metadata");

      @NotNull
      private final String value;
      private static final ReleaseSetOemResponse.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final ReleaseSetOemResponse.Type[] $values() {
         return new ReleaseSetOemResponse.Type[]{releaseMinusSetMinusMetadata};
      }
   }
}
