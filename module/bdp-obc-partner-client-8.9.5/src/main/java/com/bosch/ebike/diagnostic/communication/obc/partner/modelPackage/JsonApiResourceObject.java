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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0001\u0012\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0001H\u00c6\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H\u00c6\u0003JU\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00012\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00072\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiResourceObject;",
         "",
         "id",
         "",
         "type",
         "attributes",
         "relationships",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiRelationship;",
         "links",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;)V",
         "getAttributes",
         "()Ljava/lang/Object;",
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
public final class JsonApiResourceObject {
   @NotNull
   private final String id;
   @NotNull
   private final String type;
   @NotNull
   private final Object attributes;
   @NotNull
   private final Map<String, JsonApiRelationship> relationships;
   @Nullable
   private final Map<String, String> links;

   public JsonApiResourceObject(
      @Json(name = "id") @NotNull String id,
      @Json(name = "type") @NotNull String type,
      @Json(name = "attributes") @NotNull Object attributes,
      @Json(name = "relationships") @NotNull Map<String, JsonApiRelationship> relationships,
      @Json(name = "links") @Nullable Map<String, String> links
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      Intrinsics.checkNotNullParameter(relationships, "relationships");
      this.id = id;
      this.type = type;
      this.attributes = attributes;
      this.relationships = relationships;
      this.links = links;
   }

   public JsonApiResourceObject(String id, String type, Object attributes, Map relationships, Map links, int mask, DefaultConstructorMarker marker) {
      this(
         id,
         type,
         attributes,
         relationships,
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
   public final Object getAttributes() {
      return this.attributes;
   }

   @NotNull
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
   public final Object component3() {
      return this.attributes;
   }

   @NotNull
   public final Map<String, JsonApiRelationship> component4() {
      return this.relationships;
   }

   @Nullable
   public final Map<String, String> component5() {
      return this.links;
   }

   @NotNull
   public final JsonApiResourceObject copy(
      @Json(name = "id") @NotNull String id,
      @Json(name = "type") @NotNull String type,
      @Json(name = "attributes") @NotNull Object attributes,
      @Json(name = "relationships") @NotNull Map<String, JsonApiRelationship> relationships,
      @Json(name = "links") @Nullable Map<String, String> links
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      Intrinsics.checkNotNullParameter(relationships, "relationships");
      return new JsonApiResourceObject(id, type, attributes, relationships, links);
   }

   public static JsonApiResourceObject copy$default(
      JsonApiResourceObject self, String id, String type, Object attributes, Map relationships, Map links, int mask, Object marker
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

      if ((mask & 8) != 0) {
         relationships = self.relationships;
      }

      if ((mask & 16) != 0) {
         links = self.links;
      }

      return self.copy(id, type, attributes, relationships, links);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiResourceObject(id="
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
      result = result * 31 + this.relationships.hashCode();
      return result * 31 + (this.links == null ? 0 : this.links.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiResourceObject otherJsonApiResourceObject)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherJsonApiResourceObject.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.type, otherJsonApiResourceObject.type)) {
         return false;
      } else if (!Intrinsics.areEqual(this.attributes, otherJsonApiResourceObject.attributes)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.relationships, otherJsonApiResourceObject.relationships) ? false : Intrinsics.areEqual(this.links, otherJsonApiResourceObject.links);
      }
   }
}
