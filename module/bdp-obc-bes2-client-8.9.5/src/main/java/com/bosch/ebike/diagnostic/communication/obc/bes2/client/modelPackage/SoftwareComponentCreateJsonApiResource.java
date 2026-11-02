package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCreateJsonApiResource;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModel;",
         "id",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModel;Ljava/lang/String;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModel;",
         "getId",
         "()Ljava/lang/String;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;",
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
         "bdp-obc-bes2-client"
   }
)
public final class SoftwareComponentCreateJsonApiResource {
   @NotNull
   private final SoftwareComponentType type;
   @NotNull
   private final CreateSoftwareComponentRestModel attributes;
   @Nullable
   private final String id;

   public SoftwareComponentCreateJsonApiResource(
      @Json(name = "type") @NotNull SoftwareComponentType type,
      @Json(name = "attributes") @NotNull CreateSoftwareComponentRestModel attributes,
      @Json(name = "id") @Nullable String id
   ) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      this.type = type;
      this.attributes = attributes;
      this.id = id;
   }

   public SoftwareComponentCreateJsonApiResource(
      SoftwareComponentType type, CreateSoftwareComponentRestModel attributes, String id, int mask, DefaultConstructorMarker marker
   ) {
      this(type, attributes, ((mask & 4) != 0 ? null : id));
   }

   @NotNull
   public final SoftwareComponentType getType() {
      return this.type;
   }

   @NotNull
   public final CreateSoftwareComponentRestModel getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final SoftwareComponentType component1() {
      return this.type;
   }

   @NotNull
   public final CreateSoftwareComponentRestModel component2() {
      return this.attributes;
   }

   @Nullable
   public final String component3() {
      return this.id;
   }

   @NotNull
   public final SoftwareComponentCreateJsonApiResource copy(
      @Json(name = "type") @NotNull SoftwareComponentType type,
      @Json(name = "attributes") @NotNull CreateSoftwareComponentRestModel attributes,
      @Json(name = "id") @Nullable String id
   ) {
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      return new SoftwareComponentCreateJsonApiResource(type, attributes, id);
   }

   public static SoftwareComponentCreateJsonApiResource copy$default(
      SoftwareComponentCreateJsonApiResource self, SoftwareComponentType type, CreateSoftwareComponentRestModel attributes, String id, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         type = self.type;
      }

      if ((mask & 2) != 0) {
         attributes = self.attributes;
      }

      if ((mask & 4) != 0) {
         id = self.id;
      }

      return self.copy(type, attributes, id);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareComponentCreateJsonApiResource(type=" + this.type + ", attributes=" + this.attributes + ", id=" + this.id + ')';
   }

   @Override
   public int hashCode() {
      int result = this.type.hashCode();
      result = result * 31 + this.attributes.hashCode();
      return result * 31 + (this.id == null ? 0 : this.id.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareComponentCreateJsonApiResource)) {
         return false;
      } else {
         SoftwareComponentCreateJsonApiResource otherResource = (SoftwareComponentCreateJsonApiResource)other;
         if (this.type != otherResource.type) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.attributes, otherResource.attributes) ? false : Intrinsics.areEqual(this.id, otherResource.id);
         }
      }
   }
}
