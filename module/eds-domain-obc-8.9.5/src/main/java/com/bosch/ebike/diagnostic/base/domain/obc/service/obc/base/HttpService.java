package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.DataPoints.State;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.http.client.utils.URIBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 #2\u00020\u0001:\u0001#B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H&J&\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00110\u001cH\u0014J:\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001f2\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00110\u001cH\u0014J\u0012\u0010 \u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u0012\u0010\n\u001a\u00020\u000b8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "dependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "defaultBasePath",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;",
         "urlProviderService",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;)V",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "configurations",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getConfigurations",
         "()Ljava/util/List;",
         "doInit",
         "",
         "forceRefreshOfToken",
         "getUserAgent",
         "",
         "setAccessTokenForHttpClient",
         "encodedToken",
         "setBasePath",
         "basePath",
         "setBasePathGetParameters",
         "externalSystemUrl",
         "setBasePathFunction",
         "Lkotlin/Function1;",
         "",
         "urlFileLookupMode",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
         "setProxySelectorForHttpClient",
         "proxySelector",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
         "Companion",
         "eds-domain-obc"
   }
)
public abstract class HttpService extends AbstractService {
   @NotNull
   public static final HttpService.Companion Companion = new HttpService.Companion(null);
   @NotNull
   private final ExternalSystemUrl defaultBasePath;
   @NotNull
   private final UrlProviderService urlProviderService;
   @Inject
   private Bus bus;
   private static final Logger LOGGER = LoggerFactory.getLogger(HttpService.class);
   @NotNull
   private static final String USER_AGENT_PREFIX = "bdp/";

   public HttpService(
      @NotNull List<? extends IService> dependencies, @NotNull ExternalSystemUrl defaultBasePath, @NotNull UrlProviderService urlProviderService
   ) {
      super(CollectionsKt.plus(dependencies, urlProviderService));
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      Intrinsics.checkNotNullParameter(defaultBasePath, "defaultBasePath");
      Intrinsics.checkNotNullParameter(urlProviderService, "urlProviderService");
      this.defaultBasePath = defaultBasePath;
      this.urlProviderService = urlProviderService;
   }

   @Override
   protected void doInit() {
      Iterable $this$forEach$iv = this.getConfigurations();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         ApiConfiguration p0 = (ApiConfiguration)element$iv;
         int $i$a$$forEach$HttpService$doInit$1 = 0;
         p0.configure();
      }

      Bus var10000 = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         var10000 = null;
      }

      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(var10000, AccessToken.INSTANCE), new HttpService.doInit$2(this, null)), this.getScope());
      var10000 = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         var10000 = null;
      }

      FlowKt.launchIn(FlowKt.onEach(BusFlowKt.busFlow(var10000, State.INSTANCE), new HttpService.doInit$3(this)), this.getScope());
      this.setBasePathGetParameters(this.defaultBasePath, new HttpService.doInit$4(this));
   }

   public abstract void setBasePath(@Nullable String var1);

   protected void setAccessTokenForHttpClient(@Nullable String encodedToken) {
      Iterable $this$forEach$iv = this.getConfigurations();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         ApiConfiguration config = (ApiConfiguration)element$iv;
         int $i$a$$forEach$HttpService$setAccessTokenForHttpClient$1 = 0;
         config.setAccessToken(encodedToken);
      }
   }

   @NotNull
   protected abstract List<ApiConfiguration> getConfigurations();

   protected void forceRefreshOfToken() {
      Bus var10000 = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         var10000 = null;
      }

      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token = var10000.read(AccessToken.INSTANCE);
      this.setAccessTokenForHttpClient(token != null ? token.encodedForm() : null);
   }

   public void setProxySelectorForHttpClient(@Nullable ProxyState proxySelector) {
      if (proxySelector != null) {
         Iterable $this$forEach$iv = this.getConfigurations();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            ApiConfiguration client = (ApiConfiguration)element$iv;
            int $i$a$$forEach$HttpService$setProxySelectorForHttpClient$1 = 0;
            client.configureProxy(proxySelector);
         }
      }
   }

   @NotNull
   public String getUserAgent() {
      Bus var10000 = this.bus;
      if (this.bus == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bus");
         var10000 = null;
      }

      Semver bdpVersion = var10000.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0"));
      return "bdp/" + bdpVersion;
   }

   protected void setBasePathGetParameters(@NotNull ExternalSystemUrl externalSystemUrl, @NotNull Function1<? super String, Unit> setBasePathFunction) {
      Intrinsics.checkNotNullParameter(externalSystemUrl, "externalSystemUrl");
      Intrinsics.checkNotNullParameter(setBasePathFunction, "setBasePathFunction");
      this.setBasePathGetParameters(externalSystemUrl, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS, setBasePathFunction);
   }

   @NotNull
   protected Map<String, String> setBasePathGetParameters(
      @NotNull ExternalSystemUrl externalSystemUrl, @NotNull UrlFileLookupMode urlFileLookupMode, @NotNull Function1<? super String, Unit> setBasePathFunction
   ) {
      Intrinsics.checkNotNullParameter(externalSystemUrl, "externalSystemUrl");
      Intrinsics.checkNotNullParameter(urlFileLookupMode, "urlFileLookupMode");
      Intrinsics.checkNotNullParameter(setBasePathFunction, "setBasePathFunction");
      Object var10000 = this.urlProviderService
         .getUrlObject(externalSystemUrl, urlFileLookupMode)
         .andThen(x$0 -> HttpService.setBasePathGetParameters$lambda$2(externalSystemUrl, (ExternalSystemUrlFromJson)x$0))
         .observeLeft(x$0 -> HttpService.setBasePathGetParameters$lambda$3(setBasePathFunction, (ErrorResult)x$0))
         .mapRight(x$0 -> HttpService.setBasePathGetParameters$lambda$4(setBasePathFunction, (Pair)x$0))
         .orElse(MapsKt.emptyMap());
      Intrinsics.checkNotNullExpressionValue(var10000, "urlProviderService.getUr\u2026f()\n    }.orElse(mapOf())");
      return (Map<String, String>)var10000;
   }

   private static final Object doInit$setProxySelectorForHttpClient(
      HttpService $this$doInit_u24setProxySelectorForHttpClient, ProxyState p0, Continuation $completion
   ) {
      $this$doInit_u24setProxySelectorForHttpClient.setProxySelectorForHttpClient(p0);
      return Unit.INSTANCE;
   }

   private static final Either setBasePathGetParameters$lambda$2(ExternalSystemUrl $externalSystemUrl, ExternalSystemUrlFromJson urlObject) {
      Intrinsics.checkNotNullParameter($externalSystemUrl, "$externalSystemUrl");
      URIBuilder builder = new URIBuilder();
      builder.setScheme(urlObject.getScheme());
      builder.setHost(urlObject.getHost());
      builder.setPath(urlObject.getPath());

      Either url;
      try {
         URL urlx = builder.build().toURL();
         url = Either.right(new Pair<>(urlx, urlObject.getParameters()));
      } catch (MalformedURLException e) {
         LOGGER.error("Could not set default base path to {}: some features may not work.", $externalSystemUrl);
         url = Either.left(new ExceptionThrown(e));
      } catch (URISyntaxException e) {
         LOGGER.error("Could not set default base path to {}: some features may not work.", $externalSystemUrl);
         url = Either.left(new ExceptionThrown(e));
      }

      return url;
   }

   private static final void setBasePathGetParameters$lambda$3(Function1 $setBasePathFunction, ErrorResult e) {
      Intrinsics.checkNotNullParameter($setBasePathFunction, "$setBasePathFunction");
      EitherUtils.log(LOGGER, e);
      $setBasePathFunction.invoke(null);
   }

   private static final Map setBasePathGetParameters$lambda$4(Function1 $setBasePathFunction, Pair var1) {
      Intrinsics.checkNotNullParameter($setBasePathFunction, "$setBasePathFunction");
      URL url = (URL)var1.component1();
      Map params = (Map)var1.component2();
      $setBasePathFunction.invoke(url.toString());
      Map var10000 = params;
      if (params == null) {
         var10000 = MapsKt.emptyMap();
      }

      return var10000;
   }

   public static final Object access$doInit$setProxySelectorForHttpClient(HttpService $receiver, ProxyState p0, Continuation $completion) {
      return doInit$setProxySelectorForHttpClient($receiver, p0, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "USER_AGENT_PREFIX",
            "",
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

   @DebugMetadata(
      f = "HttpService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "token", "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/AccessToken;"}
   )
   static final class doInit$2
      extends SuspendLambda
      implements Function2<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HttpService this$0;

      doInit$2(HttpService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken token = (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)this.L$0;
               this.this$0.setAccessTokenForHttpClient(token != null ? token.encodedForm() : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HttpService.doInit$2 var3 = new HttpService.doInit$2(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation)var3;
      }

      @Nullable
      public final Object invoke(
         @Nullable com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken p1, @Nullable Continuation<? super Unit> p2
      ) {
         return ((HttpService.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // REKONSTRUIERT aus Bytecode: HttpService$doInit$3 (gebundene, suspendierte Funktionsreferenz
   // this::setProxySelectorForHttpClient) - von Vineflower ausgelassen.
   static final class doInit$3
      extends kotlin.jvm.internal.AdaptedFunctionReference
      implements kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.SuspendFunction {
      doInit$3(Object receiver) {
         super(
            2,
            receiver,
            HttpService.class,
            "setProxySelectorForHttpClient",
            "setProxySelectorForHttpClient(Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;)V",
            4
         );
      }

      public final Object invoke(ProxyState p0, Continuation p1) {
         return HttpService.access$doInit$setProxySelectorForHttpClient((HttpService)access$getReceiver$p(this), p0, p1);
      }

      // Brueckenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p0, Object p1) {
         return this.invoke((ProxyState)p0, (Continuation)p1);
      }

      public static final Object access$getReceiver$p(doInit$3 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: HttpService$doInit$4 (gebundene Funktionsreferenz this::setBasePath)
   // - von Vineflower ausgelassen.
   static final class doInit$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$4(Object receiver) {
         super(1, receiver, HttpService.class, "setBasePath", "setBasePath(Ljava/lang/String;)V", 0);
      }

      public final void invoke(String p0) {
         ((HttpService)this.receiver).setBasePath(p0);
      }

      // Brueckenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p0) {
         this.invoke((String)p0);
         return Unit.INSTANCE;
      }
   }
}
