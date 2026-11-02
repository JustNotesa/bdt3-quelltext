package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentResponseJsonApiResource;",
         "",
         "id",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentResponseJsonApiResource$Type;",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModel;",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentResponseJsonApiResource$Type;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModel;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModel;",
         "getId",
         "()Ljava/lang/String;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentResponseJsonApiResource$Type;",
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
         "Type",
         "bdp-obc-bes2-client"
   }
)
public final class SoftwareComponentResponseJsonApiResource {
   @NotNull
   private final String id;
   @NotNull
   private final SoftwareComponentResponseJsonApiResource.Type type;
   @NotNull
   private final SoftwareComponentRestModel attributes;

   public SoftwareComponentResponseJsonApiResource(
      @Json(name = "id") @NotNull String id,
      @Json(name = "type") @NotNull SoftwareComponentResponseJsonApiResource.Type type,
      @Json(name = "attributes") @NotNull SoftwareComponentRestModel attributes
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      this.id = id;
      this.type = type;
      this.attributes = attributes;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final SoftwareComponentResponseJsonApiResource.Type getType() {
      return this.type;
   }

   @NotNull
   public final SoftwareComponentRestModel getAttributes() {
      return this.attributes;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final SoftwareComponentResponseJsonApiResource.Type component2() {
      return this.type;
   }

   @NotNull
   public final SoftwareComponentRestModel component3() {
      return this.attributes;
   }

   @NotNull
   public final SoftwareComponentResponseJsonApiResource copy(
      @Json(name = "id") @NotNull String id,
      @Json(name = "type") @NotNull SoftwareComponentResponseJsonApiResource.Type type,
      @Json(name = "attributes") @NotNull SoftwareComponentRestModel attributes
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      return new SoftwareComponentResponseJsonApiResource(id, type, attributes);
   }

   public static SoftwareComponentResponseJsonApiResource copy$default(
      SoftwareComponentResponseJsonApiResource self,
      String id,
      SoftwareComponentResponseJsonApiResource.Type type,
      SoftwareComponentRestModel attributes,
      int mask,
      Object marker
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
      return "SoftwareComponentResponseJsonApiResource(id=" + this.id + ", type=" + this.type + ", attributes=" + this.attributes + ')';
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.type.hashCode();
      return result * 31 + this.attributes.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareComponentResponseJsonApiResource)) {
         return false;
      } else {
         SoftwareComponentResponseJsonApiResource otherResource = (SoftwareComponentResponseJsonApiResource)other;
         if (!Intrinsics.areEqual(this.id, otherResource.id)) {
            return false;
         } else {
            return this.type != otherResource.type ? false : Intrinsics.areEqual(this.attributes, otherResource.attributes);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentResponseJsonApiResource$Type;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "fLASHDRV",
            "aPP",
            "fRONTENDAPP",
            "bACKENDAPP",
            "bdp-obc-bes2-client"
      }
   )
   public enum Type {
      @Json(name = "FLASH_DRV")
      fLASHDRV("FLASH_DRV"),
      @Json(name = "APP")
      aPP("APP"),
      @Json(name = "FRONTEND_APP")
      fRONTENDAPP("FRONTEND_APP"),
      @Json(name = "BACKEND_APP")
      bACKENDAPP("BACKEND_APP");

      @NotNull
      private final String value;
      private static final SoftwareComponentResponseJsonApiResource.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SoftwareComponentResponseJsonApiResource.Type[] $values() {
         return new SoftwareComponentResponseJsonApiResource.Type[]{fLASHDRV, aPP, fRONTENDAPP, bACKENDAPP};
      }
   }
}
