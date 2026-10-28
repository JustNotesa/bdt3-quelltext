package com.bosch.ebike.diagnostic.base.domain.obc.service.urls;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Dev;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.domain.framework.util.JsonUtils;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0014J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\u0018\u0010\u001f\u001a\u0004\u0018\u00010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002J\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020$0\u001b2\u0006\u0010\u001e\u001a\u00020\u000eJ\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001bJ\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020,0\u001bJ$\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020'H\u0002J\u0010\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)H\u0002J\u0017\u00101\u001a\u00020)2\b\b\u0002\u00102\u001a\u00020'H\u0000\u00a2\u0006\u0002\b3J\b\u00104\u001a\u00020\u0015H\u0002J\u0010\u00105\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u00010\u000fR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "dealerPortalUrlProvider",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/DealerPortalUrlProvider;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/DealerPortalUrlProvider;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "_customUrlsAreBeingUsed",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "cachedDealerPortalUrls",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;",
         "",
         "customUrlsAreBeingUsed",
         "Lkotlinx/coroutines/flow/Flow;",
         "getCustomUrlsAreBeingUsed",
         "()Lkotlinx/coroutines/flow/Flow;",
         "cacheDealerPortalUrlsOnLogin",
         "",
         "determinePathToResources",
         "externalUrls",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/data/ExternalUrls;",
         "doInit",
         "getDealerPortalUrlFromCache",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/ExternalSystemUrlFromJson;",
         "system",
         "getPathToAppdataFile",
         "Ljava/nio/file/Path;",
         "methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Filesystem$Methods;",
         "getUrl",
         "Ljava/net/URL;",
         "getUrlObject",
         "lookupMode",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
         "getUrlsFromResources",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/ExternalSystemUrlsFromJson;",
         "getUrlsPki",
         "getUrlsVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "handleDealerPortalUrlCaseWithFallback",
         "mode",
         "keepOnlyWhitelistedOnes",
         "urlsFromJson",
         "loadUrlsJsonFile",
         "fileLookupMode",
         "loadUrlsJsonFile$eds_domain_obc",
         "refreshDealerPortalUrlsCacheSync",
         "urlToUrlObject",
         "urlString",
         "Companion",
         "eds-domain-obc"
   }
)
public final class UrlProviderService extends AbstractService {
   @NotNull
   public static final UrlProviderService.Companion Companion = new UrlProviderService.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final DealerPortalUrlProvider dealerPortalUrlProvider;
   @NotNull
   private final Settings settings;
   @NotNull
   private final MutableStateFlow<Boolean> _customUrlsAreBeingUsed;
   @NotNull
   private final Map<ExternalSystemUrl, String> cachedDealerPortalUrls;
   private static final Logger LOGGER = LoggerFactory.getLogger(UrlProviderService.class);
   @NotNull
   public static final String EXTERNAL_URLS_JSON_FOLDERNAME = "urls";
   @NotNull
   public static final String EXTERNAL_URLS_JSON_FILENAME = "externalSystems.json";
   @NotNull
   public static final String EXTERNAL_URLS_JSON_FILENAME_RESOURCES_QA = "externalSystems_QA.json";
   @NotNull
   public static final String EXTERNAL_URLS_JSON_FILENAME_RESOURCES_PRODUCTION = "externalSystems_PRODUCTION.json";
   @NotNull
   public static final String EXTERNAL_URLS_JSON_FILENAME_RESOURCES_STAGE = "externalSystems_STAGE.json";
   @NotNull
   public static final String EXTERNAL_URLS_JSON_FILENAME_RESOURCES_DEV = "externalSystems_DEV.json";
   @NotNull
   private static final String SLASH = "/";
   @NotNull
   private static final List<String> whitelistedHosts;

   @Inject
   public UrlProviderService(@NotNull Bus bus, @NotNull DealerPortalUrlProvider dealerPortalUrlProvider, @NotNull Settings settings) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(dealerPortalUrlProvider, "dealerPortalUrlProvider");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bus = bus;
      this.dealerPortalUrlProvider = dealerPortalUrlProvider;
      this.settings = settings;
      this._customUrlsAreBeingUsed = AbstractService.Companion.state(false);
      this.cachedDealerPortalUrls = new EnumMap<>(ExternalSystemUrl.class);
   }

   @NotNull
   public final Flow<Boolean> getCustomUrlsAreBeingUsed() {
      return FlowKt.asStateFlow(this._customUrlsAreBeingUsed);
   }

   @Override
   protected void doInit() {
      this.cacheDealerPortalUrlsOnLogin();
   }

   private final void cacheDealerPortalUrlsOnLogin() {
      FlowKt.launchIn(
         FlowKt.onEach(BusFlowKt.busFlow(this.bus, IsLoggedIn.INSTANCE), new UrlProviderService.cacheDealerPortalUrlsOnLogin$1(this, null)), this.getScope()
      );
   }

   private final void refreshDealerPortalUrlsCacheSync() {
      this.getUrl(ExternalSystemUrl.DEALER_PORTAL_URLS)
         .handle(EitherUtils.log(LOGGER, "Couldn't resolve URL to update dealer portal urls"), x$0 -> UrlProviderService.refreshDealerPortalUrlsCacheSync$lambda$0(this, (URL)x$0));
   }

   @NotNull
   public final Either<ErrorResult, URL> getUrl(@NotNull ExternalSystemUrl system) {
      Intrinsics.checkNotNullParameter(system, "system");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var5;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$UrlProviderService$getUrl$1 = 0;
         Either var11 = this.getUrlObject(system, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS).andThen(x$0 -> UrlProviderService.getUrl$lambda$3$lambda$2(this, (ExternalSystemUrlFromJson)x$0));
         Intrinsics.checkNotNullExpressionValue(var11, "getUrlObject(system, Url\u2026ect.toUrl()\n      }\n    }");
         var5 = var11;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var10 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var10, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var5 = var10;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var5 = var10000;
      }

      return var5;
   }

   @NotNull
   public final Either<ErrorResult, ExternalSystemUrlFromJson> getUrlObject(@NotNull ExternalSystemUrl system, @NotNull UrlFileLookupMode lookupMode) {
      Intrinsics.checkNotNullParameter(system, "system");
      Intrinsics.checkNotNullParameter(lookupMode, "lookupMode");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var9;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$UrlProviderService$getUrlObject$1 = 0;
         Either var15;
         if (system.isUrlFromHttp()) {
            var15 = this.handleDealerPortalUrlCaseWithFallback(system, lookupMode);
         } else {
            ExternalSystemUrlsFromJson urls = this.loadUrlsJsonFile$eds_domain_obc(lookupMode);
            ExternalSystemUrlFromJson url = urls.getUrls().get(system.name());
            Either var8 = url == null ? Either.left(new ErrorMessage("Not found")) : Either.right(url);
            Intrinsics.checkNotNullExpressionValue(var8, "{\n      val urls = loadU\u2026.right(url)\n      }\n    }");
            var15 = var8;
         }

         var9 = var15;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var14 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var14, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var9 = var14;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var9 = var10000;
      }

      return var9;
   }

   private final Either<ErrorResult, ExternalSystemUrlFromJson> handleDealerPortalUrlCaseWithFallback(ExternalSystemUrl system, UrlFileLookupMode mode) {
      Either result = this.getDealerPortalUrlFromCache(system);
      if (result.isRight()) {
         return result;
      }

      LOGGER.warn("Could not resolve dealer portal url {}, will refresh URLs and try again...", system);
      this.refreshDealerPortalUrlsCacheSync();
      result = this.getDealerPortalUrlFromCache(system);
      if (result.isRight()) {
         return result;
      }

      LOGGER.warn("Using fallback for dealer portal url {}", system);
      return this.getUrlObject(ExternalSystemUrl.DEALER_PORTAL_HOME_FALLBACK, mode);
   }

   private final Either<ErrorResult, ExternalSystemUrlFromJson> getDealerPortalUrlFromCache(ExternalSystemUrl system) {
      try {
         if (this.cachedDealerPortalUrls.containsKey(system)) {
            String url = this.cachedDealerPortalUrls.get(system);
            ExternalSystemUrlFromJson urlObj = this.urlToUrlObject(url);
            Either var5 = Either.right(urlObj);
            Intrinsics.checkNotNullExpressionValue(var5, "right(urlObj)");
            return var5;
         }

         LOGGER.warn("Did not find dealer portal url {}", system);
      } catch (MalformedURLException e) {
         LOGGER.error("Malformed URL received for dealer portal URL: {}", e.getMessage());
      }

      Either var10000 = Either.left(new ErrorMessage("Could not find valid url for dealer portal in cache"));
      Intrinsics.checkNotNullExpressionValue(var10000, "left(ErrorResult.ErrorMe\u2026dealer portal in cache\"))");
      return var10000;
   }

   @NotNull
   public final ExternalSystemUrlFromJson urlToUrlObject(@Nullable String urlString) throws MalformedURLException {
      URL url = new URL(urlString);
      ExternalSystemUrlFromJson urlObj = new ExternalSystemUrlFromJson();
      urlObj.setScheme(url.getProtocol());
      urlObj.setHost(url.getHost());
      urlObj.setPath(url.getFile());
      return urlObj;
   }

   @NotNull
   public final ExternalSystemUrlsFromJson loadUrlsJsonFile$eds_domain_obc(@NotNull UrlFileLookupMode fileLookupMode) throws IOException {
      Intrinsics.checkNotNullParameter(fileLookupMode, "fileLookupMode");
      if (fileLookupMode != UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS) {
         ExternalUrls externalUrls = switch (UrlProviderService.WhenMappings.$EnumSwitchMapping$0[fileLookupMode.ordinal()]) {
            case 1 -> ExternalUrls.PROD;
            case 2 -> ExternalUrls.QA;
            default -> ExternalUrls.PROD;
         };
         return this.keepOnlyWhitelistedOnes(this.getUrlsFromResources(externalUrls));
      } else {
         Path pathToDevAppdata = this.getPathToAppdataFile(Dev.INSTANCE);
         this._customUrlsAreBeingUsed.setValue(FileTools.fileExists(pathToDevAppdata));
         if (FileTools.fileExists(pathToDevAppdata)) {
            LOGGER.info("Reading external URLs from custom externalSystems file.");
            Object var10001 = JsonUtils.jsonFileToObject(pathToDevAppdata, ExternalSystemUrlsFromJson.class);
            Intrinsics.checkNotNullExpressionValue(var10001, "jsonFileToObject(pathToD\u2026UrlsFromJson::class.java)");
            return this.keepOnlyWhitelistedOnes((ExternalSystemUrlsFromJson)var10001);
         } else {
            ExternalUrls externalUrls = this.settings.get(Setting.ExternalUrls);
            LOGGER.info("Reading external URLs from " + externalUrls + " externalSystems file.");
            Intrinsics.checkNotNullExpressionValue(externalUrls, "externalUrls");
            return this.keepOnlyWhitelistedOnes(this.getUrlsFromResources(externalUrls));
         }
      }
   }

   public static ExternalSystemUrlsFromJson loadUrlsJsonFile$eds_domain_obc$default(UrlProviderService var0, UrlFileLookupMode var1, int var2, Object var3) throws IOException {
      if ((var2 & 1) != 0) {
         var1 = UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS;
      }

      return var0.loadUrlsJsonFile$eds_domain_obc(var1);
   }

   private final ExternalSystemUrlsFromJson keepOnlyWhitelistedOnes(ExternalSystemUrlsFromJson urlsFromJson) throws IOException {
      if (urlsFromJson.getUrls() == null) {
         return urlsFromJson;
      }

      Iterable $this$filterNot$iv = urlsFromJson.getUrls().entrySet();
      int $i$f$filterNot = 0;
      Iterable $this$filterNotTo$iv$iv = $this$filterNot$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterNotTo = 0;

      for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
         Entry var10 = (Entry)element$iv$iv;
         int $i$a$$filterNot$UrlProviderService$keepOnlyWhitelistedOnes$manipulatedEntries$1 = 0;
         ExternalSystemUrlFromJson v = (ExternalSystemUrlFromJson)var10.getValue();
         if (!UrlProviderService.Companion.access$isWhitelisted(Companion, v)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List manipulatedEntries = (List)destination$iv$iv;
      if (!manipulatedEntries.isEmpty()) {
         LOGGER.error(
            "Manipulated URL detected, will fallback to defaults. Not whitelisted: {} - {}",
            ((Entry)manipulatedEntries.get(0)).getKey(),
            ((ExternalSystemUrlFromJson)((Entry)manipulatedEntries.get(0)).getValue()).getHost()
         );
         return this.getUrlsFromResources(ExternalUrls.PROD);
      } else {
         return urlsFromJson;
      }
   }

   private final ExternalSystemUrlsFromJson getUrlsFromResources(ExternalUrls externalUrls) throws IOException {
      String pathToResource = this.determinePathToResources(externalUrls);
      Object var10000 = JsonUtils.jsonResourceToObject(pathToResource, ExternalSystemUrlsFromJson.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "jsonResourceToObject(pat\u2026UrlsFromJson::class.java)");
      return (ExternalSystemUrlsFromJson)var10000;
   }

   private final String determinePathToResources(ExternalUrls externalUrls) {
      String pathToResource = "/urls/";

      return pathToResource + switch (UrlProviderService.WhenMappings.$EnumSwitchMapping$1[externalUrls.ordinal()]) {
         case 1 -> "externalSystems_PRODUCTION.json";
         case 2 -> "externalSystems_STAGE.json";
         case 3 -> "externalSystems_QA.json";
         case 4 -> "externalSystems_DEV.json";
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final Path getPathToAppdataFile(Methods<Path> methods) {
      return (Path)this.bus.rpcSync(methods).mapRight(UrlProviderService::getPathToAppdataFile$lambda$6).observeLeft(EitherUtils.log(LOGGER)).orElse(null);
   }

   @NotNull
   public final Either<ErrorResult, Semver> getUrlsVersion() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var8;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$UrlProviderService$getUrlsVersion$1 = 0;
         ExternalSystemUrlsFromJson urlsFile = loadUrlsJsonFile$eds_domain_obc$default(this, null, 1, null);
         Either var13 = Either.right(new Semver(urlsFile.getVersion()));
         Intrinsics.checkNotNullExpressionValue(var13, "right(actual())");
         var8 = var13;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var12 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var8 = var12;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var8 = var10000;
      }

      return var8;
   }

   @NotNull
   public final Either<ErrorResult, String> getUrlsPki() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var8;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$UrlProviderService$getUrlsPki$1 = 0;
         ExternalSystemUrlsFromJson urlsFile = loadUrlsJsonFile$eds_domain_obc$default(this, null, 1, null);
         Either var13 = Either.right(urlsFile.getPki());
         Intrinsics.checkNotNullExpressionValue(var13, "right(actual())");
         var8 = var13;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var12 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var8 = var12;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var8 = var10000;
      }

      return var8;
   }

   private static final void refreshDealerPortalUrlsCacheSync$lambda$0(UrlProviderService this$0, URL url) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(url, "url");
      Map var10000 = this$0.dealerPortalUrlProvider.loadDealerPortalUrlsViaHttp(url);
      Intrinsics.checkNotNullExpressionValue(var10000, "dealerPortalUrlProvider.\u2026lerPortalUrlsViaHttp(url)");
      Map urls = var10000;
      this$0.cachedDealerPortalUrls.putAll(urls);
   }

   private static final Either getUrl$lambda$3$lambda$2(UrlProviderService this$0, ExternalSystemUrlFromJson urlObject) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      AbstractService this_$iv = this$0;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var8;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$UrlProviderService$getUrl$1$1$1 = 0;
         Either var13 = Either.right(urlObject.toUrl());
         Intrinsics.checkNotNullExpressionValue(var13, "right(actual())");
         var8 = var13;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var12 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var8 = var12;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var8 = var10000;
      }

      return var8;
   }

   private static final Path getPathToAppdataFile$lambda$6(Path appDataPath) {
      return appDataPath.resolve("externalSystems.json");
   }

   public static final List<String> access$getWhitelistedHosts$cp() {
      return whitelistedHosts;
   }

   public static final void access$refreshDealerPortalUrlsCacheSync(UrlProviderService $this) {
      $this.refreshDealerPortalUrlsCacheSync();
   }

   static {
      String[] var0 = new String[]{
         "bosch.com",
         "connected-biking.cloud",
         "bosch-ebike.net",
         "bosch-ebike.biz",
         "bosch-ebike.com",
         "bosch-ebike.de",
         "bosch.tech",
         "force.com",
         "google-analytics.com",
         "bosch.form.cloud"
      };
      whitelistedHosts = CollectionsKt.listOf(var0);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService$Companion;",
            "",
            "()V",
            "EXTERNAL_URLS_JSON_FILENAME",
            "",
            "EXTERNAL_URLS_JSON_FILENAME_RESOURCES_DEV",
            "EXTERNAL_URLS_JSON_FILENAME_RESOURCES_PRODUCTION",
            "EXTERNAL_URLS_JSON_FILENAME_RESOURCES_QA",
            "EXTERNAL_URLS_JSON_FILENAME_RESOURCES_STAGE",
            "EXTERNAL_URLS_JSON_FOLDERNAME",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "SLASH",
            "whitelistedHosts",
            "",
            "isWhitelisted",
            "",
            "value",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/ExternalSystemUrlFromJson;",
            "eds-domain-obc"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final boolean isWhitelisted(ExternalSystemUrlFromJson value) {
         String var10000 = value != null ? value.getHost() : null;
         if (var10000 == null) {
            return false;
         }

         String host = var10000;

         for (String whitelistedHost : UrlProviderService.access$getWhitelistedHosts$cp()) {
            if (KotlinBruecke.StringsKt_endsWith$default(host, whitelistedHost, false, 2, null)) {
               return true;
            }
         }

         return false;
      }

      public static final boolean access$isWhitelisted(UrlProviderService.Companion $this, ExternalSystemUrlFromJson value) {
         return $this.isWhitelisted(value);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "UrlProviderService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService$cacheDealerPortalUrlsOnLogin$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "isLoggedIn", ""}
   )
   static final class cacheDealerPortalUrlsOnLogin$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final UrlProviderService this$0;

      cacheDealerPortalUrlsOnLogin$1(UrlProviderService $receiver, Continuation $completion) {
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
               Boolean isLoggedIn = (Boolean)this.L$0;
               if (Intrinsics.areEqual(isLoggedIn, Boxing.boxBoolean(true))) {
                  UrlProviderService.access$refreshDealerPortalUrlsCacheSync(this.this$0);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UrlProviderService.cacheDealerPortalUrlsOnLogin$1 var3 = new UrlProviderService.cacheDealerPortalUrlsOnLogin$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation)var3;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((UrlProviderService.cacheDealerPortalUrlsOnLogin$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode.FORCE_PRODUCTION_URLS_FROM_RESOURCES.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode.FORCE_DEV_URLS_FROM_RESOURCES.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
         var0 = new int[com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls.PROD.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls.STAGE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls.QA.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls.DEV.ordinal()] = 4;
         $EnumSwitchMapping$1 = var0;
      }
   }
}
