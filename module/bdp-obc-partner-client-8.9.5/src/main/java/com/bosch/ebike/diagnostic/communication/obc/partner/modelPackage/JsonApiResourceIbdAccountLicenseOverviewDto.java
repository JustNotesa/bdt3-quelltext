package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0016\b\u0003\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0006H\u00c6\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00c6\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u00c6\u0003JW\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0003\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiResourceIbdAccountLicenseOverviewDto;",
         "",
         "id",
         "",
         "type",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountLicenseOverviewDto;",
         "relationships",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiRelationship;",
         "links",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountLicenseOverviewDto;Ljava/util/Map;Ljava/util/Map;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/IbdAccountLicenseOverviewDto;",
         "getId",
         "()Ljava/lang/String;",
         "getLinks",
         "()Ljava/util/Map;",
         "getRelationships",
         "getType",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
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
public final class JsonApiResourceIbdAccountLicenseOverviewDto {
   @NotNull
   private final String id;
   @NotNull
   private final String type;
   @NotNull
   private final IbdAccountLicenseOverviewDto attributes;
   @Nullable
   private final Map<String, JsonApiRelationship> relationships;
   @Nullable
   private final Map<String, String> links;

   public JsonApiResourceIbdAccountLicenseOverviewDto(
      @Json(name = "id") @NotNull String id,
      @Json(name = "type") @NotNull String type,
      @Json(name = "attributes") @NotNull IbdAccountLicenseOverviewDto attributes,
      @Json(name = "relationships") @Nullable Map<String, JsonApiRelationship> relationships,
      @Json(name = "links") @Nullable Map<String, String> links
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      this.id = id;
      this.type = type;
      this.attributes = attributes;
      this.relationships = relationships;
      this.links = links;
   }

   public JsonApiResourceIbdAccountLicenseOverviewDto(
      String id, String type, IbdAccountLicenseOverviewDto attributes, Map relationships, Map links, int mask, DefaultConstructorMarker marker
   ) {
      this(
         id,
         type,
         attributes,
         (Map)((mask & 8) != 0 ? null : relationships),
         (Map)((mask & 16) != 0 ? null : links)
      );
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
   public final IbdAccountLicenseOverviewDto getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final Map<String, JsonApiRelationship> getRelationships() {
      return this.relationships;
   }

   @Nullable
   public final Map<String, String> getLinks() {
      return this.links;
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
   public final IbdAccountLicenseOverviewDto component3() {
      return this.attributes;
   }

   @Nullable
   public final Map<String, JsonApiRelationship> component4() {
      return this.relationships;
   }

   @Nullable
   public final Map<String, String> component5() {
      return this.links;
   }

   @NotNull
   public final JsonApiResourceIbdAccountLicenseOverviewDto copy(
      @Json(name = "id") @NotNull String id,
      @Json(name = "type") @NotNull String type,
      @Json(name = "attributes") @NotNull IbdAccountLicenseOverviewDto attributes,
      @Json(name = "relationships") @Nullable Map<String, JsonApiRelationship> relationships,
      @Json(name = "links") @Nullable Map<String, String> links
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      return new JsonApiResourceIbdAccountLicenseOverviewDto(id, type, attributes, relationships, links);
   }

   public static JsonApiResourceIbdAccountLicenseOverviewDto copy$default(
      JsonApiResourceIbdAccountLicenseOverviewDto instance, String id, String type, IbdAccountLicenseOverviewDto attributes, Map relationships, Map links, int mask, Object marker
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

      if ((mask & 8) != 0) {
         relationships = instance.relationships;
      }

      if ((mask & 16) != 0) {
         links = instance.links;
      }

      return instance.copy(id, type, attributes, relationships, links);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiResourceIbdAccountLicenseOverviewDto(id="
         + this.id
         + ", type="
         + this.type
         + ", attributes="
         + this.attributes
         + ", relationships="
         + this.relationships
         + ", links="
         + this.links
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.type.hashCode();
      result = result * 31 + this.attributes.hashCode();
      result = result * 31 + (this.relationships == null ? 0 : this.relationships.hashCode());
      return result * 31 + (this.links == null ? 0 : this.links.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiResourceIbdAccountLicenseOverviewDto otherJsonApiResourceIbdAccountLicenseOverviewDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherJsonApiResourceIbdAccountLicenseOverviewDto.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.type, otherJsonApiResourceIbdAccountLicenseOverviewDto.type)) {
         return false;
      } else if (!Intrinsics.areEqual(this.attributes, otherJsonApiResourceIbdAccountLicenseOverviewDto.attributes)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.relationships, otherJsonApiResourceIbdAccountLicenseOverviewDto.relationships) ? false : Intrinsics.areEqual(this.links, otherJsonApiResourceIbdAccountLicenseOverviewDto.links);
      }
   }
}
