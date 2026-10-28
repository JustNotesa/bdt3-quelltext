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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u00c6\u0003J[\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/JsonApiError;",
         "",
         "code",
         "",
         "id",
         "title",
         "detail",
         "source",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/Source;",
         "meta",
         "",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/Source;Ljava/util/Map;)V",
         "getCode",
         "()Ljava/lang/String;",
         "getDetail",
         "getId",
         "getMeta",
         "()Ljava/util/Map;",
         "getSource",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/partner/modelPackage/Source;",
         "getTitle",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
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
public final class JsonApiError {
   @NotNull
   private final String code;
   @Nullable
   private final String id;
   @Nullable
   private final String title;
   @Nullable
   private final String detail;
   @Nullable
   private final Source source;
   @Nullable
   private final Map<String, Object> meta;

   public JsonApiError(
      @Json(name = "code") @NotNull String code,
      @Json(name = "id") @Nullable String id,
      @Json(name = "title") @Nullable String title,
      @Json(name = "detail") @Nullable String detail,
      @Json(name = "source") @Nullable Source source,
      @Json(name = "meta") @Nullable Map<String, ? extends Object> meta
   ) {
      super();
      Intrinsics.checkNotNullParameter(code, "code");
      this.code = code;
      this.id = id;
      this.title = title;
      this.detail = detail;
      this.source = source;
      this.meta = meta;
   }

   public JsonApiError(String var1, String var2, String var3, String var4, Source var5, Map var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 2) != 0) {
         var2 = null;
      }

      if ((var7 & 4) != 0) {
         var3 = null;
      }

      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = null;
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   public final String getCode() {
      return this.code;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getTitle() {
      return this.title;
   }

   @Nullable
   public final String getDetail() {
      return this.detail;
   }

   @Nullable
   public final Source getSource() {
      return this.source;
   }

   @Nullable
   public final Map<String, Object> getMeta() {
      return this.meta;
   }

   @NotNull
   public final String component1() {
      return this.code;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final String component3() {
      return this.title;
   }

   @Nullable
   public final String component4() {
      return this.detail;
   }

   @Nullable
   public final Source component5() {
      return this.source;
   }

   @Nullable
   public final Map<String, Object> component6() {
      return this.meta;
   }

   @NotNull
   public final JsonApiError copy(
      @Json(name = "code") @NotNull String code,
      @Json(name = "id") @Nullable String id,
      @Json(name = "title") @Nullable String title,
      @Json(name = "detail") @Nullable String detail,
      @Json(name = "source") @Nullable Source source,
      @Json(name = "meta") @Nullable Map<String, ? extends Object> meta
   ) {
      Intrinsics.checkNotNullParameter(code, "code");
      return new JsonApiError(code, id, title, detail, source, meta);
   }

   public static JsonApiError copy$default(JsonApiError var0, String var1, String var2, String var3, String var4, Source var5, Map var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.code;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.title;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.detail;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.source;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.meta;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiError(code="
         + this.code
         + ", id="
         + this.id
         + ", title="
         + this.title
         + ", detail="
         + this.detail
         + ", source="
         + this.source
         + ", meta="
         + this.meta
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.code.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      result = result * 31 + (this.title == null ? 0 : this.title.hashCode());
      result = result * 31 + (this.detail == null ? 0 : this.detail.hashCode());
      result = result * 31 + (this.source == null ? 0 : this.source.hashCode());
      return result * 31 + (this.meta == null ? 0 : this.meta.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiError var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.code, var2.code)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.detail, var2.detail)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.source, var2.source) ? false : Intrinsics.areEqual(this.meta, var2.meta);
      }
   }
}
