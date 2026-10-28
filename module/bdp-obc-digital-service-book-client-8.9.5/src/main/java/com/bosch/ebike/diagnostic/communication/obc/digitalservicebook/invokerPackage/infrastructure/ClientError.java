package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure;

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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\n\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n\u00a2\u0006\u0002\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ClientError;",
         "T",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "message",
         "",
         "body",
         "",
         "statusCode",
         "",
         "headers",
         "",
         "",
         "(Ljava/lang/String;Ljava/lang/Object;ILjava/util/Map;)V",
         "getBody",
         "()Ljava/lang/Object;",
         "getHeaders",
         "()Ljava/util/Map;",
         "getMessage",
         "()Ljava/lang/String;",
         "getStatusCode",
         "()I",
         "bdp-obc-digital-service-book-client"
   }
)
public final class ClientError<T> extends ApiInfrastructureResponse<T> {
   @Nullable
   private final String message;
   @Nullable
   private final Object body;
   private final int statusCode;
   @NotNull
   private final Map<String, List<String>> headers;

   public ClientError(@Nullable String message, @Nullable Object body, int statusCode, @NotNull Map<String, ? extends List<String>> headers) {
      super(ResponseType.ClientError);
      Intrinsics.checkNotNullParameter(headers, "headers");
      this.message = message;
      this.body = body;
      this.statusCode = statusCode;
      this.headers = headers;
   }

   public ClientError(String var1, Object var2, int var3, Map var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = -1;
      }

      if ((var5 & 8) != 0) {
         var4 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4);
   }

   @Nullable
   public final String getMessage() {
      return this.message;
   }

   @Nullable
   public final Object getBody() {
      return this.body;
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

   public ClientError() {
      this(null, null, 0, null, 15, null);
   }
}
