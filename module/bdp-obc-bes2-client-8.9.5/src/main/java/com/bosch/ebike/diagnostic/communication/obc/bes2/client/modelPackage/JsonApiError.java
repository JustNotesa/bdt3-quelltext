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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/JsonApiError;",
         "",
         "code",
         "",
         "id",
         "title",
         "detail",
         "source",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/Source;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/Source;)V",
         "getCode",
         "()Ljava/lang/String;",
         "getDetail",
         "getId",
         "getSource",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/Source;",
         "getTitle",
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
         "bdp-obc-bes2-client"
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

   public JsonApiError(
      @Json(name = "code") @NotNull String code,
      @Json(name = "id") @Nullable String id,
      @Json(name = "title") @Nullable String title,
      @Json(name = "detail") @Nullable String detail,
      @Json(name = "source") @Nullable Source source
   ) {
      super();
      Intrinsics.checkNotNullParameter(code, "code");
      this.code = code;
      this.id = id;
      this.title = title;
      this.detail = detail;
      this.source = source;
   }

   public JsonApiError(String var1, String var2, String var3, String var4, Source var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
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

   @NotNull
   public final JsonApiError copy(
      @Json(name = "code") @NotNull String code,
      @Json(name = "id") @Nullable String id,
      @Json(name = "title") @Nullable String title,
      @Json(name = "detail") @Nullable String detail,
      @Json(name = "source") @Nullable Source source
   ) {
      Intrinsics.checkNotNullParameter(code, "code");
      return new JsonApiError(code, id, title, detail, source);
   }

   public static JsonApiError copy$default(JsonApiError var0, String var1, String var2, String var3, String var4, Source var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.code;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.title;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.detail;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.source;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "JsonApiError(code=" + this.code + ", id=" + this.id + ", title=" + this.title + ", detail=" + this.detail + ", source=" + this.source + ')';
   }

   @Override
   public int hashCode() {
      int result = this.code.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      result = result * 31 + (this.title == null ? 0 : this.title.hashCode());
      result = result * 31 + (this.detail == null ? 0 : this.detail.hashCode());
      return result * 31 + (this.source == null ? 0 : this.source.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof JsonApiError)) {
         return false;
      } else {
         JsonApiError var2 = (JsonApiError)other;
         if (!Intrinsics.areEqual(this.code, var2.code)) {
            return false;
         } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.detail, var2.detail) ? false : Intrinsics.areEqual(this.source, var2.source);
         }
      }
   }
}
