package com.bosch.ebike.diagnostic.communication.obc.partner.invokerPackage.infrastructure;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007\u00a2\u0006\u0002\u0010\nR\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/Success;",
         "T",
         "Lcom/bosch/ebike/diagnostic/communication/obc/partner/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "data",
         "statusCode",
         "",
         "headers",
         "",
         "",
         "",
         "(Ljava/lang/Object;ILjava/util/Map;)V",
         "getData",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "getHeaders",
         "()Ljava/util/Map;",
         "getStatusCode",
         "()I",
         "bdp-obc-partner-client"
   }
)
public final class Success<T> extends ApiInfrastructureResponse<T> {
   @Nullable
   private final T data;
   private final int statusCode;
   @NotNull
   private final Map<String, List<String>> headers;

   public Success(@Nullable T data, int statusCode, @NotNull Map<String, ? extends List<String>> headers) {
      super(ResponseType.Success);
      Intrinsics.checkNotNullParameter(headers, "headers");
      this.data = (T)data;
      this.statusCode = statusCode;
      this.headers = (Map)headers;
   }

   public Success(Object data, int statusCode, Map headers, int mask, DefaultConstructorMarker marker) {
      this(
         (T)data,
         (int)((mask & 2) != 0 ? -1 : statusCode),
         (Map)((mask & 4) != 0 ? MapsKt.emptyMap() : headers)
      );
   }

   @Nullable
   public final T getData() {
      return this.data;
   }

   @Override
   public int getStatusCode() {
      return this.statusCode;
   }

   @NotNull
   @Override
   public Map<String, List<String>> getHeaders() {
      return this.headers;
   }
}
