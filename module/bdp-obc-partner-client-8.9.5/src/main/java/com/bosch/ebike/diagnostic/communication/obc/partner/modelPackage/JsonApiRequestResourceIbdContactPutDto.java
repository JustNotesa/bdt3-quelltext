package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiRequestResourceIbdContactPutDto;",
         "",
         "id",
         "",
         "type",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactPutDto;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactPutDto;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdContactPutDto;",
         "getId",
         "()Ljava/lang/String;",
         "getType",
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
         "bdp-obc-partner-client"
   }
)
public final class JsonApiRequestResourceIbdContactPutDto {
   @NotNull
   private final String id;
   @NotNull
   private final String type;
   @NotNull
   private final IbdContactPutDto attributes;

   public JsonApiRequestResourceIbdContactPutDto(
      @Json(name = "id") @NotNull String id, @Json(name = "type") @NotNull String type, @Json(name = "attributes") @NotNull IbdContactPutDto attributes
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
   public final String getType() {
      return this.type;
   }

   @NotNull
   public final IbdContactPutDto getAttributes() {
      return this.attributes;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.type;
   }

   @NotNull
   public final IbdContactPutDto component3() {
      return this.attributes;
   }

   @NotNull
   public final JsonApiRequestResourceIbdContactPutDto copy(
      @Json(name = "id") @NotNull String id, @Json(name = "type") @NotNull String type, @Json(name = "attributes") @NotNull IbdContactPutDto attributes
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      return new JsonApiRequestResourceIbdContactPutDto(id, type, attributes);
   }

   public static JsonApiRequestResourceIbdContactPutDto copy$default(
      JsonApiRequestResourceIbdContactPutDto instance, String id, String type, IbdContactPutDto attributes, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         id = instance.id;
      }

      if ((mask & 2) != 0) {
         type = instance.type;
      }

      if ((mask & 4) != 0) {
         attributes = instance.attributes;
      }

      return instance.copy(id, type, attributes);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiRequestResourceIbdContactPutDto(id=" + this.id + ", type=" + this.type + ", attributes=" + this.attributes + ")";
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
      } else if (!(other instanceof JsonApiRequestResourceIbdContactPutDto otherJsonApiRequestResourceIbdContactPutDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherJsonApiRequestResourceIbdContactPutDto.id)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.type, otherJsonApiRequestResourceIbdContactPutDto.type) ? false : Intrinsics.areEqual(this.attributes, otherJsonApiRequestResourceIbdContactPutDto.attributes);
      }
   }
}
