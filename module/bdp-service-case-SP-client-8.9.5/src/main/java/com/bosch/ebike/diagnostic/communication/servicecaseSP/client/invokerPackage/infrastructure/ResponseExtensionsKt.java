package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0003\u00a8\u0006\t",
   d2 = {
         "isClientError",
         "",
         "Lokhttp3/Response;",
         "(Lokhttp3/Response;)Z",
         "isInformational",
         "isRedirect",
         "isRedirect$annotations",
         "(Lokhttp3/Response;)V",
         "isServerError",
         "bdp-service-case-SP-client"
   }
)
public final class ResponseExtensionsKt {
   private ResponseExtensionsKt() {
   }

   public static final boolean isInformational(@NotNull okhttp3.Response $this$isInformational) {
      Intrinsics.checkNotNullParameter($this$isInformational, "<this>");
      int var1 = $this$isInformational.code();
      return 100 <= var1 ? var1 < 200 : false;
   }

   public static final boolean isRedirect(@NotNull okhttp3.Response $this$isRedirect) {
      Intrinsics.checkNotNullParameter($this$isRedirect, "<this>");
      int var1 = $this$isRedirect.code();
      return 300 <= var1 ? var1 < 400 : false;
   }

   /** @deprecated */
   public static void isRedirect$annotations(okhttp3.Response $this$) {
   }

   public static final boolean isClientError(@NotNull okhttp3.Response $this$isClientError) {
      Intrinsics.checkNotNullParameter($this$isClientError, "<this>");
      int var1 = $this$isClientError.code();
      return 400 <= var1 ? var1 < 500 : false;
   }

   public static final boolean isServerError(@NotNull okhttp3.Response $this$isServerError) {
      Intrinsics.checkNotNullParameter($this$isServerError, "<this>");
      int var1 = $this$isServerError.code();
      return 500 <= var1 ? var1 < 1000 : false;
   }
}
