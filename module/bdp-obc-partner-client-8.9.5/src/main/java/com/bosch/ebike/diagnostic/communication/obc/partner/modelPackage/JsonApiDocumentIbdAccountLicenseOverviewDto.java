package com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u00c6\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00c6\u0003JU\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiDocumentIbdAccountLicenseOverviewDto;",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiResourceIbdAccountLicenseOverviewDto;",
         "meta",
         "",
         "",
         "links",
         "included",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiResourceObject;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiResourceIbdAccountLicenseOverviewDto;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V",
         "getData",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiResourceIbdAccountLicenseOverviewDto;",
         "getIncluded",
         "()Ljava/util/List;",
         "getLinks",
         "()Ljava/util/Map;",
         "getMeta",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class JsonApiDocumentIbdAccountLicenseOverviewDto {
   @NotNull
   private final JsonApiResourceIbdAccountLicenseOverviewDto data;
   @Nullable
   private final Map<String, Object> meta;
   @Nullable
   private final Map<String, String> links;
   @Nullable
   private final List<JsonApiResourceObject> included;

   public JsonApiDocumentIbdAccountLicenseOverviewDto(
      @Json(name = "data") @NotNull JsonApiResourceIbdAccountLicenseOverviewDto data,
      @Json(name = "meta") @Nullable Map<String, ? extends Object> meta,
      @Json(name = "links") @Nullable Map<String, String> links,
      @Json(name = "included") @Nullable List<JsonApiResourceObject> included
   ) {
      super();
      Intrinsics.checkNotNullParameter(data, "data");
      this.data = data;
      this.meta = (Map)meta;
      this.links = links;
      this.included = included;
   }

   public JsonApiDocumentIbdAccountLicenseOverviewDto(
      JsonApiResourceIbdAccountLicenseOverviewDto data, Map meta, Map links, List included, int mask, DefaultConstructorMarker marker
   ) {
      this(
         data,
         (Map)((mask & 2) != 0 ? null : meta),
         (Map)((mask & 4) != 0 ? null : links),
         (List)((mask & 8) != 0 ? null : included)
      );
   }

   @NotNull
   public final JsonApiResourceIbdAccountLicenseOverviewDto getData() {
      return this.data;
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
   public final List<JsonApiResourceObject> getIncluded() {
      return this.included;
   }

   @NotNull
   public final JsonApiResourceIbdAccountLicenseOverviewDto component1() {
      return this.data;
   }

   @Nullable
   public final Map<String, Object> component2() {
      return this.meta;
   }

   @Nullable
   public final Map<String, String> component3() {
      return this.links;
   }

   @Nullable
   public final List<JsonApiResourceObject> component4() {
      return this.included;
   }

   @NotNull
   public final JsonApiDocumentIbdAccountLicenseOverviewDto copy(
      @Json(name = "data") @NotNull JsonApiResourceIbdAccountLicenseOverviewDto data,
      @Json(name = "meta") @Nullable Map<String, ? extends Object> meta,
      @Json(name = "links") @Nullable Map<String, String> links,
      @Json(name = "included") @Nullable List<JsonApiResourceObject> included
   ) {
      Intrinsics.checkNotNullParameter(data, "data");
      return new JsonApiDocumentIbdAccountLicenseOverviewDto(data, meta, links, included);
   }

   public static JsonApiDocumentIbdAccountLicenseOverviewDto copy$default(
      JsonApiDocumentIbdAccountLicenseOverviewDto instance, JsonApiResourceIbdAccountLicenseOverviewDto data, Map meta, Map links, List included, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         data = instance.data;
      }

      if ((mask & 2) != 0) {
         meta = instance.meta;
      }

      if ((mask & 4) != 0) {
         links = instance.links;
      }

      if ((mask & 8) != 0) {
         included = instance.included;
      }

      return instance.copy(data, meta, links, included);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiDocumentIbdAccountLicenseOverviewDto(data="
         + this.data
         + ", meta="
         + this.meta
         + ", links="
         + this.links
         + ", included="
         + this.included
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.data.hashCode();
      result = result * 31 + (this.meta == null ? 0 : this.meta.hashCode());
      result = result * 31 + (this.links == null ? 0 : this.links.hashCode());
      return result * 31 + (this.included == null ? 0 : this.included.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiDocumentIbdAccountLicenseOverviewDto otherJsonApiDocumentIbdAccountLicenseOverviewDto)) {
         return false;
      } else if (!Intrinsics.areEqual(this.data, otherJsonApiDocumentIbdAccountLicenseOverviewDto.data)) {
         return false;
      } else if (!Intrinsics.areEqual(this.meta, otherJsonApiDocumentIbdAccountLicenseOverviewDto.meta)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.links, otherJsonApiDocumentIbdAccountLicenseOverviewDto.links) ? false : Intrinsics.areEqual(this.included, otherJsonApiDocumentIbdAccountLicenseOverviewDto.included);
      }
   }
}
