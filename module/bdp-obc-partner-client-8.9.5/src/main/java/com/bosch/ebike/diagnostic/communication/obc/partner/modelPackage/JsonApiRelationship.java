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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J9\u0010\f\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0004H\u00d6\u0001R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiRelationship;",
         "",
         "meta",
         "",
         "",
         "links",
         "(Ljava/util/Map;Ljava/util/Map;)V",
         "getLinks",
         "()Ljava/util/Map;",
         "getMeta",
         "component1",
         "component2",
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
public final class JsonApiRelationship {
   @Nullable
   private final Map<String, Object> meta;
   @Nullable
   private final Map<String, String> links;

   public JsonApiRelationship(@Json(name = "meta") @Nullable Map<String, ? extends Object> meta, @Json(name = "links") @Nullable Map<String, String> links) {
      this.meta = (Map)meta;
      this.links = links;
   }

   public JsonApiRelationship(Map meta, Map links, int mask, DefaultConstructorMarker marker) {
      this(
         (Map)((mask & 1) != 0 ? null : meta),
         (Map)((mask & 2) != 0 ? null : links)
      );
   }

   @Nullable
   public final Map<String, Object> getMeta() {
      return this.meta;
   }

   @Nullable
   public final Map<String, String> getLinks() {
      return this.links;
   }

   @Nullable
   public final Map<String, Object> component1() {
      return this.meta;
   }

   @Nullable
   public final Map<String, String> component2() {
      return this.links;
   }

   @NotNull
   public final JsonApiRelationship copy(
      @Json(name = "meta") @Nullable Map<String, ? extends Object> meta, @Json(name = "links") @Nullable Map<String, String> links
   ) {
      return new JsonApiRelationship(meta, links);
   }

   public static JsonApiRelationship copy$default(JsonApiRelationship instance, Map meta, Map links, int mask, Object marker) {
      if ((mask & 1) != 0) {
         meta = instance.meta;
      }

      if ((mask & 2) != 0) {
         links = instance.links;
      }

      return instance.copy(meta, links);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiRelationship(meta=" + this.meta + ", links=" + this.links + ")";
   }

   @Override
   public int hashCode() {
      int result = this.meta == null ? 0 : this.meta.hashCode();
      return result * 31 + (this.links == null ? 0 : this.links.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiRelationship otherJsonApiRelationship)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.meta, otherJsonApiRelationship.meta) ? false : Intrinsics.areEqual(this.links, otherJsonApiRelationship.links);
      }
   }

   public JsonApiRelationship() {
      this(null, null, 3, null);
   }
}
