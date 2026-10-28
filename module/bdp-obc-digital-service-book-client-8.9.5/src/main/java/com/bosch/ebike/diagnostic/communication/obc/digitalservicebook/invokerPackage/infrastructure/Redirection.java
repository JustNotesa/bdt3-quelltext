package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u00a2\u0006\u0002\u0010\tR&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/Redirection;",
         "T",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "statusCode",
         "",
         "headers",
         "",
         "",
         "",
         "(ILjava/util/Map;)V",
         "getHeaders",
         "()Ljava/util/Map;",
         "getStatusCode",
         "()I",
         "bdp-obc-digital-service-book-client"
   }
)
public final class Redirection<T> extends ApiInfrastructureResponse<T> {
   private final int statusCode;
   @NotNull
   private final Map<String, List<String>> headers;

   public Redirection(int statusCode, @NotNull Map<String, ? extends List<String>> headers) {
      super(ResponseType.Redirection);
      Intrinsics.checkNotNullParameter(headers, "headers");
      this.statusCode = statusCode;
      this.headers = headers;
   }

   public Redirection(int var1, Map var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = -1;
      }

      if ((var3 & 2) != 0) {
         var2 = MapsKt.emptyMap();
      }

      this(var1, var2);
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

   public Redirection() {
      this(0, null, 3, null);
   }
}
