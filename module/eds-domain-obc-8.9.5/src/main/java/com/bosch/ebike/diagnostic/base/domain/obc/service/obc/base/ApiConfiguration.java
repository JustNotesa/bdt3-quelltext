package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.UpdateTokens;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpsConfigurationProvider;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.LoggingInterceptor;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.proxy.ProxyAuthenticatorFactory;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.burgstaller.okhttp.DispatchingAuthenticator;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import java.io.IOException;
import java.net.ProxySelector;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Authenticator;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.OkHttpClient.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u00100\u001a\u000201H\u0002J\u0006\u00102\u001a\u000201J\u000e\u00103\u001a\u0002012\u0006\u00104\u001a\u00020'J\b\u00105\u001a\u000201H\u0002J\b\u00106\u001a\u000201H\u0002J\b\u00107\u001a\u000201H\u0014J\b\u00108\u001a\u000201H\u0014J\r\u00109\u001a\u00020:H\u0000\u00a2\u0006\u0002\b;J\b\u0010<\u001a\u00020:H\u0002R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u00020!8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/\u00a8\u0006=",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "",
         "()V",
         "accessToken",
         "",
         "getAccessToken",
         "()Ljava/lang/String;",
         "setAccessToken",
         "(Ljava/lang/String;)V",
         "builder",
         "Lokhttp3/OkHttpClient$Builder;",
         "getBuilder",
         "()Lokhttp3/OkHttpClient$Builder;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "setBus",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "defaultProxySelectorProvider",
         "Lcom/google/inject/Provider;",
         "Ljava/net/ProxySelector;",
         "getDefaultProxySelectorProvider",
         "()Lcom/google/inject/Provider;",
         "setDefaultProxySelectorProvider",
         "(Lcom/google/inject/Provider;)V",
         "httpClient",
         "Lokhttp3/OkHttpClient;",
         "getHttpClient",
         "()Lokhttp3/OkHttpClient;",
         "isConfigured",
         "",
         "proxyAuthFactory",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/proxy/ProxyAuthenticatorFactory;",
         "getProxyAuthFactory",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/proxy/ProxyAuthenticatorFactory;",
         "setProxyAuthFactory",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/proxy/ProxyAuthenticatorFactory;)V",
         "proxyState",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
         "getProxyState",
         "()Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "addLoggingInterceptor",
         "",
         "configure",
         "configureProxy",
         "newProxyState",
         "configureProxyAndAuthenticationInitial",
         "configureSslFactory",
         "configureTimeouts",
         "doConfigure",
         "makeAuthenticator",
         "Lokhttp3/Authenticator;",
         "makeAuthenticator$eds_domain_obc",
         "makeProxyAuthenticator",
         "eds-domain-obc"
   }
)
public abstract class ApiConfiguration {
   @Inject
   protected Settings settings;
   @Inject
   protected ProxyAuthenticatorFactory proxyAuthFactory;
   @Inject
   protected Bus bus;
   @Inject
   @Named("defaultProxySelector")
   protected Provider<ProxySelector> defaultProxySelectorProvider;
   private boolean isConfigured;

   @NotNull
   protected final Settings getSettings() {
      if (this.settings != null) {
         return this.settings;
      }

      Intrinsics.throwUninitializedPropertyAccessException("settings");
      return null;
   }

   protected final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @NotNull
   protected final ProxyAuthenticatorFactory getProxyAuthFactory() {
      if (this.proxyAuthFactory != null) {
         return this.proxyAuthFactory;
      }

      Intrinsics.throwUninitializedPropertyAccessException("proxyAuthFactory");
      return null;
   }

   protected final void setProxyAuthFactory(@NotNull ProxyAuthenticatorFactory $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.proxyAuthFactory = $set$$$;
   }

   @NotNull
   protected final Bus getBus() {
      if (this.bus != null) {
         return this.bus;
      }

      Intrinsics.throwUninitializedPropertyAccessException("bus");
      return null;
   }

   protected final void setBus(@NotNull Bus $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bus = $set$$$;
   }

   @NotNull
   protected final Provider<ProxySelector> getDefaultProxySelectorProvider() {
      if (this.defaultProxySelectorProvider != null) {
         return this.defaultProxySelectorProvider;
      }

      Intrinsics.throwUninitializedPropertyAccessException("defaultProxySelectorProvider");
      return null;
   }

   protected final void setDefaultProxySelectorProvider(@NotNull Provider<ProxySelector> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.defaultProxySelectorProvider = $set$$$;
   }

   public final synchronized void configure() {
      if (!this.isConfigured) {
         this.doConfigure();
         this.isConfigured = true;
      }
   }

   protected void doConfigure() {
      this.configureTimeouts();
      this.configureProxyAndAuthenticationInitial();
      this.configureSslFactory();
      this.addLoggingInterceptor();
   }

   private final Authenticator makeProxyAuthenticator() {
      return (x$0, x$1) -> ApiConfiguration.makeProxyAuthenticator$lambda$0(this, (Route)x$0, (Response)x$1);
   }

   @NotNull
   public final Authenticator makeAuthenticator$eds_domain_obc() {
      return (x$0, x$1) -> ApiConfiguration.makeAuthenticator$lambda$1(this, (Route)x$0, (Response)x$1);
   }

   private final void configureProxyAndAuthenticationInitial() {
      this.getBuilder().proxySelector(new ProxyState(this.getDefaultProxySelectorProvider(), ProxyMode.DISABLE));
      this.getBuilder().proxyAuthenticator(this.makeProxyAuthenticator());
      this.getBuilder().authenticator(this.makeAuthenticator$eds_domain_obc());
   }

   public final void configureProxy(@NotNull ProxyState newProxyState) {
      Intrinsics.checkNotNullParameter(newProxyState, "newProxyState");
      this.getProxyState().setFrom(newProxyState);
   }

   @Nullable
   public abstract String getAccessToken();

   public abstract void setAccessToken(@Nullable String var1);

   private final void configureSslFactory() {
      HttpsConfigurationProvider.configureTlsOfHttpClient(this.getBuilder());
   }

   private final void addLoggingInterceptor() {
      this.getBuilder().addInterceptor(new LoggingInterceptor());
   }

   protected void configureTimeouts() {
      this.getBuilder().connectTimeout(this.getSettings().get(Setting.TimeoutHttpConnectionSeconds).longValue(), TimeUnit.SECONDS);
      this.getBuilder().readTimeout(this.getSettings().get(Setting.TimeoutHttpDownloadSmallSeconds).longValue(), TimeUnit.SECONDS);
      this.getBuilder().writeTimeout(this.getSettings().get(Setting.TimeoutHttpUploadSmallSeconds).longValue(), TimeUnit.SECONDS);
   }

   @NotNull
   protected abstract Builder getBuilder();

   @NotNull
   public abstract OkHttpClient getHttpClient();

   private final ProxyState getProxyState() {
      ProxySelector var10000 = this.getHttpClient().proxySelector();
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.domain.persistence.ProxyState");
      return (ProxyState)var10000;
   }

   private static final Request makeProxyAuthenticator$lambda$0(ApiConfiguration this$0, Route route, Response response) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(response, "response");
      DispatchingAuthenticator var10000 = this$0.getProxyAuthFactory().createProxyAuthenticator(this$0.getProxyState());
      if (var10000 == null) {
         return response.request();
      }

      DispatchingAuthenticator authenticator = var10000;
      try {
         return authenticator.authenticate(route, response);
      } catch (IOException e) {
         // Kotlin kennt keine geprueften Ausnahmen: IOException unveraendert weiterwerfen (sneakyThrow)
         throw ApiConfiguration.<RuntimeException>sneakyThrow(e);
      }
   }

   // REKONSTRUIERT: Kotlin-Sneaky-Throw (Bytecode: IOException wird ohne Exception-Tabelle weitergereicht)
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private static final Request makeAuthenticator$lambda$1(ApiConfiguration this$0, Route var1, Response response) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(response, "response");
      AccessToken tokenObject = this$0.getBus()
         .read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      if (tokenObject != null && tokenObject.hasExpired()) {
         this$0.getBus().rpcSync(UpdateTokens.INSTANCE, Unit.INSTANCE);
         AccessToken var10001 = this$0.getBus()
            .read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
         this$0.setAccessToken(var10001 != null ? var10001.encodedForm() : null);
      }

      String var10000 = this$0.getAccessToken();
      if (var10000 == null) {
         return response.request();
      }

      String token = var10000;
      return response.request().newBuilder().header("Authorization", "Bearer " + token).build();
   }
}
