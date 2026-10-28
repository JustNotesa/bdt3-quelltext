package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.system;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.ApiException;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.ClientError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.InternalDateTimeException;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.ParseDateException;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.ServerError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Errors.TimeoutOrIOProblem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.GetObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.ReadCloudDateTime;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcSystemConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.SystemStatusApi;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ResponseType;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.SystemStatusResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.SystemStatusResponse.OverallStatus;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.Headers.Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0014J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001eH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$J\u0014\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020'0\u001eH\u0016J\b\u0010(\u001a\u00020'H\u0016J\u0012\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010+H\u0002J\u0012\u0010,\u001a\u00020\u00192\b\u0010-\u001a\u0004\u0018\u00010.H\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0084.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/system/SystemService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpServiceLegacy;",
         "()V",
         "actualDateFormat",
         "Ljava/time/format/DateTimeFormatter;",
         "kotlin.jvm.PlatformType",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/SystemStatusApi;",
         "getApi",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/SystemStatusApi;",
         "setApi",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/SystemStatusApi;)V",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcSystemConfiguration;",
         "getConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcSystemConfiguration;",
         "setConfig",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcSystemConfiguration;)V",
         "httpHelper",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;",
         "getHttpHelper",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;",
         "setHttpHelper",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;)V",
         "doInit",
         "",
         "getConfigurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getObcDateTime",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Ljava/time/OffsetDateTime;",
         "getObcStatus",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ObcStatus;",
         "getSystemStatus",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/ApiInfrastructureResponse;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse;",
         "isObcReachable",
         "",
         "isOnline",
         "isUrlReachable",
         "uri",
         "Ljava/net/URI;",
         "setBasePath",
         "basePath",
         "",
         "Companion",
         "eds-domain-obc"
   }
)
public class SystemService extends HttpServiceLegacy {
   @NotNull
   public static final SystemService.Companion Companion = new SystemService.Companion(null);
   private final DateTimeFormatter actualDateFormat = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
   @Inject
   protected ObcSystemConfiguration config;
   protected SystemStatusApi api;
   @Inject
   protected HttpHelper httpHelper;
   private static final Logger LOGGER = LoggerFactory.getLogger(SystemService.class);
   @NotNull
   private static final String HEADER_DATE = "Date";
   @NotNull
   public static final String IS_ONLINE_TEST_URL = "https://b2b.bosch-ebike.com/";

   @Inject
   public SystemService() {
      super(System.INSTANCE, CollectionsKt.emptyList(), ExternalSystemUrl.OBC_BASEPATH);
   }

   @NotNull
   protected final ObcSystemConfiguration getConfig() {
      if (this.config != null) {
         return this.config;
      }

      Intrinsics.throwUninitializedPropertyAccessException("config");
      return null;
   }

   protected final void setConfig(@NotNull ObcSystemConfiguration $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.config = $set$$$;
   }

   @NotNull
   protected final SystemStatusApi getApi() {
      if (this.api != null) {
         return this.api;
      }

      Intrinsics.throwUninitializedPropertyAccessException("api");
      return null;
   }

   protected final void setApi(@NotNull SystemStatusApi $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.api = $set$$$;
   }

   @NotNull
   protected final HttpHelper getHttpHelper() {
      if (this.httpHelper != null) {
         return this.httpHelper;
      }

      Intrinsics.throwUninitializedPropertyAccessException("httpHelper");
      return null;
   }

   protected final void setHttpHelper(@NotNull HttpHelper $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.httpHelper = $set$$$;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethodWrapped(GetObcStatus.INSTANCE, new SystemService.doInit$1(this));
      this.registerMethod(ReadCloudDateTime.INSTANCE, new SystemService.doInit$2(this));
   }

   @NotNull
   public final ApiInfrastructureResponse<SystemStatusResponse> getSystemStatus() {
      ApiInfrastructureResponse response = this.getApi().systemStatusGetWithHttpInfo(this.getUserAgent());
      LOGGER.debug("Health check of OBC succeeded");
      return response;
   }

   @NotNull
   public Either<ErrorResult, OffsetDateTime> getObcDateTime() {
      String var2;
      try {
         List var11 = this.getSystemStatus().getHeaders().get("Date");
         var2 = var11 != null ? (String)var11.get(0) : null;
      } catch (ServerException e) {
         Logger var10000 = LOGGER;
         Object[] var4 = new Object[]{e.getStatusCode(), e.getMessage(), e};
         var10000.error("Cloud is not reachable to read time. (status code {}): {}", var4);
         Either var10 = Either.left(new ApiException(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(var10, "left(System.Errors.ApiException(e.message))");
         return var10;
      }

      String dateFromObc = var2;
      LOGGER.info("Got time from OBC: {}", dateFromObc);

      Either var9;
      try {
         Either var15 = Either.right(LocalDateTime.parse(dateFromObc, this.actualDateFormat).atOffset(ZoneOffset.UTC));
         Intrinsics.checkNotNullExpressionValue(var15, "{\n      Either.right(Loc\u2026et(ZoneOffset.UTC))\n    }");
         var9 = var15;
      } catch (DateTimeParseException e) {
         LOGGER.error("Could not parse date [{}] to format [{}]", dateFromObc, this.actualDateFormat);
         Either var14 = Either.left(ParseDateException.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var14, "{\n      LOGGER.error(\"Co\u2026ParseDateException)\n    }");
         var9 = var14;
      } catch (NullPointerException e) {
         LOGGER.error("Internal Error getting OBC date/time: {}", e.getMessage(), e);
         Either var13 = Either.left(new InternalDateTimeException(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(var13, "{\n      LOGGER.error(\"In\u2026ception(e.message))\n    }");
         var9 = var13;
      } catch (IndexOutOfBoundsException e) {
         LOGGER.error("Internal Error getting OBC date/time: {}", e.getMessage(), e);
         Either var12 = Either.left(new InternalDateTimeException(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n      LOGGER.error(\"In\u2026ception(e.message))\n    }");
         var9 = var12;
      }

      return var9;
   }

   @NotNull
   public ObcStatus getObcStatus() {
      Either isObcReachable = this.isObcReachable();
      if (isObcReachable.isLeft()) {
         ErrorResult var2 = (ErrorResult)isObcReachable.getLeft();
         ObcStatus var10000;
         if (var2 instanceof ServerError) {
            var10000 = ObcStatus.DOWN;
         } else if (var2 instanceof ClientError) {
            var10000 = ObcStatus.CLIENT_ERROR;
         } else {
            if (var2 instanceof TimeoutOrIOProblem) {
               return this.isOnline() ? ObcStatus.TIMEOUT_BUT_ONLINE : ObcStatus.TIMEOUT_AND_OFFLINE;
            }

            var10000 = ObcStatus.UP;
         }

         return var10000;
      } else if (isObcReachable.isRight()) {
         return Intrinsics.areEqual(Boolean.TRUE, isObcReachable.getRight()) ? ObcStatus.UP : ObcStatus.DOWN;
      } else {
         return ObcStatus.UP;
      }
   }

   @NotNull
   public Either<ErrorResult, Boolean> isObcReachable() {
      Either var1;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         ApiInfrastructureResponse obcStatus = this.getSystemStatus();
         SystemStatusResponse var11;
         if (obcStatus.getResponseType() == ResponseType.Success) {
            Intrinsics.checkNotNull(
               obcStatus,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Success<com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.SystemStatusResponse?>"
            );
            var11 = (SystemStatusResponse)((Success)obcStatus).getData();
         } else {
            if (obcStatus.getResponseType() == ResponseType.ClientError) {
               LOGGER.error("Client error trying to reach cloud: {}", obcStatus.getStatusCode());
               Either var12 = Either.left(ClientError.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var12, "left(System.Errors.ClientError)");
               return var12;
            }

            var11 = (SystemStatusResponse)null;
         }

         SystemStatusResponse response = var11;
         boolean isReachable = (response != null ? response.getOverallStatus() : null) == OverallStatus.uP;
         var1 = Either.right(isReachable);
         Intrinsics.checkNotNullExpressionValue(var1, "{\n      val obcStatus = \u2026.right(isReachable)\n    }");
         var1 = var1;
      } catch (ServerException e) {
         LOGGER.error("Server exception trying to reach cloud (status code {}): {}", e.getStatusCode(), e.getMessage());
         Either var10 = Either.left(ServerError.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10, "{\n      LOGGER.error(\"Se\u2026Errors.ServerError)\n    }");
         var1 = var10;
      } catch (IOException e) {
         LOGGER.error("Cloud is not reachable: {}", e.getMessage());
         Either var9 = Either.left(TimeoutOrIOProblem.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var9, "{ // e.g. timeouts\n     \u2026TimeoutOrIOProblem)\n    }");
         var1 = var9;
      } catch (ClientException e) {
         LOGGER.error("Client exception trying to reach cloud: {}", e.getMessage());
         Either var10000 = Either.left(ClientError.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.error(\"Cl\u2026Errors.ClientError)\n    }");
         var1 = var10000;
      }

      return var1;
   }

   public boolean isOnline() {
      URI testUri = URI.create("https://b2b.bosch-ebike.com/");
      return this.isUrlReachable(testUri);
   }

   private final boolean isUrlReachable(URI uri) {
      Headers requestHeaders = new Builder().add("Cache-Control", "no-cache").build();

      boolean timeout;
      try {
         Duration timeoutx = Duration.ofSeconds(5L);
         Response response = this.getHttpHelper().performRequestWithGivenTimeout(uri, "HEAD", requestHeaders, null, timeoutx);
         timeout = response != null;
      } catch (IOException e) {
         LOGGER.warn("User seems to be offline", e);
         timeout = false;
      }

      return timeout;
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.setApi(this.getConfig().getSystemStatusApi(basePath));
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      return CollectionsKt.listOf(this.getConfig());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/system/SystemService$Companion;",
            "",
            "()V",
            "HEADER_DATE",
            "",
            "IS_ONLINE_TEST_URL",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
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

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ObcStatus;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ObcStatus;"
      }
   )
   static final class doInit$1 extends Lambda<ObcStatus> implements Function1<Unit, ObcStatus> {
      final SystemService this$0;

      doInit$1(SystemService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ObcStatus invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getObcStatus();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/time/OffsetDateTime;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$2 extends Lambda<Either<ErrorResult, OffsetDateTime>> implements Function1<Unit, Either<ErrorResult, OffsetDateTime>> {
      final SystemService this$0;

      doInit$2(SystemService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, OffsetDateTime> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getObcDateTime();
      }
   }
}
