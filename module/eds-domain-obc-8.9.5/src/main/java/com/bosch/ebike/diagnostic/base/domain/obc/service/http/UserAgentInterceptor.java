package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import java.io.IOException;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Interceptor.Chain;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/UserAgentInterceptor;",
         "Lokhttp3/Interceptor;",
         "determineBdpVersion",
         "Ljava/util/function/Supplier;",
         "",
         "(Ljava/util/function/Supplier;)V",
         "cachedUserAgent",
         "getAndCacheUserAgent",
         "intercept",
         "Lokhttp3/Response;",
         "chain",
         "Lokhttp3/Interceptor$Chain;",
         "updateCachedUserAgent",
         "",
         "Companion",
         "eds-domain-obc"
   }
)
public final class UserAgentInterceptor implements Interceptor {
   @NotNull
   public static final UserAgentInterceptor.Companion Companion = new UserAgentInterceptor.Companion(null);
   @NotNull
   private Supplier<String> determineBdpVersion;
   @Nullable
   private String cachedUserAgent;
   @NotNull
   public static final String HEADER_NAME_USER_AGENT = "User-Agent";
   @NotNull
   private static final String USER_AGENT_PREFIX = "bdp/";

   public UserAgentInterceptor(@NotNull Supplier<String> determineBdpVersion) {
      super();
      Intrinsics.checkNotNullParameter(determineBdpVersion, "determineBdpVersion");
      this.determineBdpVersion = UserAgentInterceptor::determineBdpVersion$lambda$0;
      this.determineBdpVersion = determineBdpVersion;
   }

   @NotNull
   @Override
   public Response intercept(@NotNull Chain chain) throws IOException {
      Intrinsics.checkNotNullParameter(chain, "chain");
      String userAgent = this.getAndCacheUserAgent();
      Request requestWithUserAgent = chain.request().newBuilder().header("User-Agent", userAgent).build();
      return chain.proceed(requestWithUserAgent);
   }

   private final String getAndCacheUserAgent() {
      if (this.cachedUserAgent == null) {
         this.updateCachedUserAgent();
      }

      String var10000 = this.cachedUserAgent;
      Intrinsics.checkNotNull(this.cachedUserAgent);
      return var10000;
   }

   private final void updateCachedUserAgent() {
      this.cachedUserAgent = "bdp/" + this.determineBdpVersion.get();
   }

   private static final String determineBdpVersion$lambda$0() {
      return "";
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/UserAgentInterceptor$Companion;",
            "",
            "()V",
            "HEADER_NAME_USER_AGENT",
            "",
            "USER_AGENT_PREFIX",
            "eds-domain-obc"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
