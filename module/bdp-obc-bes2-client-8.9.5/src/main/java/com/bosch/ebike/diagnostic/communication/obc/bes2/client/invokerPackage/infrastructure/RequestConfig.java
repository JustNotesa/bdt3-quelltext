package com.bosch.ebike.diagnostic.communication.obc.bes2.client.invokerPackage.infrastructure;

import java.util.LinkedHashMap;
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
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u00c6\u0003J\u001b\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\bH\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00018\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJf\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0006H\u00d6\u0001R\u0015\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestConfig;",
         "T",
         "",
         "method",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestMethod;",
         "path",
         "",
         "headers",
         "",
         "query",
         "",
         "body",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestMethod;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;)V",
         "getBody",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getHeaders",
         "()Ljava/util/Map;",
         "getMethod",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestMethod;",
         "getPath",
         "()Ljava/lang/String;",
         "getQuery",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestMethod;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/invokerPackage/infrastructure/RequestConfig;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class RequestConfig<T> {
   @NotNull
   private final RequestMethod method;
   @NotNull
   private final String path;
   @NotNull
   private final Map<String, String> headers;
   @NotNull
   private final Map<String, List<String>> query;
   @Nullable
   private final T body;

   public RequestConfig(
      @NotNull RequestMethod method, @NotNull String path, @NotNull Map<String, String> headers, @NotNull Map<String, List<String>> query, @Nullable T body
   ) {
      super();
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(headers, "headers");
      Intrinsics.checkNotNullParameter(query, "query");
      this.method = method;
      this.path = path;
      this.headers = headers;
      this.query = query;
      this.body = (T)body;
   }

   public RequestConfig(RequestMethod var1, String var2, Map var3, Map var4, Object var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 4) != 0) {
         var3 = new LinkedHashMap();
      }

      if ((var6 & 8) != 0) {
         var4 = new LinkedHashMap();
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, (T)var5);
   }

   @NotNull
   public final RequestMethod getMethod() {
      return this.method;
   }

   @NotNull
   public final String getPath() {
      return this.path;
   }

   @NotNull
   public final Map<String, String> getHeaders() {
      return this.headers;
   }

   @NotNull
   public final Map<String, List<String>> getQuery() {
      return this.query;
   }

   @Nullable
   public final T getBody() {
      return this.body;
   }

   @NotNull
   public final RequestMethod component1() {
      return this.method;
   }

   @NotNull
   public final String component2() {
      return this.path;
   }

   @NotNull
   public final Map<String, String> component3() {
      return this.headers;
   }

   @NotNull
   public final Map<String, List<String>> component4() {
      return this.query;
   }

   @Nullable
   public final T component5() {
      return this.body;
   }

   @NotNull
   public final RequestConfig<T> copy(
      @NotNull RequestMethod method, @NotNull String path, @NotNull Map<String, String> headers, @NotNull Map<String, List<String>> query, @Nullable T body
   ) {
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(headers, "headers");
      Intrinsics.checkNotNullParameter(query, "query");
      return new RequestConfig<>(method, path, headers, query, (T)body);
   }

   public static RequestConfig copy$default(RequestConfig var0, RequestMethod var1, String var2, Map var3, Map var4, Object var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.method;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.path;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.headers;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.query;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.body;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "RequestConfig(method="
         + this.method
         + ", path="
         + this.path
         + ", headers="
         + this.headers
         + ", query="
         + this.query
         + ", body="
         + this.body
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.method.hashCode();
      result = result * 31 + this.path.hashCode();
      result = result * 31 + this.headers.hashCode();
      result = result * 31 + this.query.hashCode();
      return result * 31 + (this.body == null ? 0 : this.body.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RequestConfig)) {
         return false;
      } else {
         RequestConfig var2 = (RequestConfig)other;
         if (this.method != var2.method) {
            return false;
         } else if (!Intrinsics.areEqual(this.path, var2.path)) {
            return false;
         } else if (!Intrinsics.areEqual(this.headers, var2.headers)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.query, var2.query) ? false : Intrinsics.areEqual(this.body, var2.body);
         }
      }
   }
}
