package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\b\u00a2\u0006\u0002\u0010\nR&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/Informational;",
         "T",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "statusText",
         "",
         "statusCode",
         "",
         "headers",
         "",
         "",
         "(Ljava/lang/String;ILjava/util/Map;)V",
         "getHeaders",
         "()Ljava/util/Map;",
         "getStatusCode",
         "()I",
         "getStatusText",
         "()Ljava/lang/String;",
         "bdp-service-case-SP-client"
   }
)
public final class Informational<T> extends ApiInfrastructureResponse<T> {
   @NotNull
   private final String statusText;
   private final int statusCode;
   @NotNull
   private final Map<String, List<String>> headers;

   public Informational(@NotNull String statusText, int statusCode, @NotNull Map<String, ? extends List<String>> headers) {
      super(ResponseType.Informational);
      Intrinsics.checkNotNullParameter(statusText, "statusText");
      Intrinsics.checkNotNullParameter(headers, "headers");
      this.statusText = statusText;
      this.statusCode = statusCode;
      this.headers = (Map)headers;
   }

   public Informational(String statusText, int statusCode, Map headers, int mask, DefaultConstructorMarker marker) {
      this(
         statusText,
         (int)((mask & 2) != 0 ? -1 : statusCode),
         (Map)((mask & 4) != 0 ? MapsKt.emptyMap() : headers)
      );
   }

   @NotNull
   public final String getStatusText() {
      return this.statusText;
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
