package com.bosch.ebike.diagnostic.bdp.communication.adapter.obc.tuning;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.BikeConfigConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection.ObcResetTuningDetectionFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection.TuningDetectionData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.apiPackage.BikeServiceApi;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.BikeComponent;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.ResetTuningDetectionContainerRequest;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/obc/tuning/ObcResetTuningDetectionFacadeImpl;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/resettuningdetection/ObcResetTuningDetectionFacade;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/BikeConfigConfiguration;",
         "urlProviderService",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/BikeConfigConfiguration;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;)V",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/apiPackage/BikeServiceApi;",
         "configurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getConfigurations",
         "()Ljava/util/List;",
         "createRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/ResetTuningDetectionContainerRequest;",
         "data",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/resettuningdetection/TuningDetectionData;",
         "getContainerFromObc",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "setBasePath",
         "",
         "basePath",
         "",
         "Companion",
         "eds-adapter-obc"
   }
)
public final class ObcResetTuningDetectionFacadeImpl extends HttpService implements ObcResetTuningDetectionFacade {
   @NotNull
   public static final ObcResetTuningDetectionFacadeImpl.Companion Companion = new ObcResetTuningDetectionFacadeImpl.Companion(null);
   @NotNull
   private final BikeConfigConfiguration config;
   private BikeServiceApi api;
   private static final Logger LOGGER = LoggerFactory.getLogger(ObcResetTuningDetectionFacadeImpl.class);

   @Inject
   public ObcResetTuningDetectionFacadeImpl(@NotNull BikeConfigConfiguration config, @NotNull UrlProviderService urlProviderService) {
      super(CollectionsKt.emptyList(), ExternalSystemUrl.OBC_CONTAINER_BASEPATH, urlProviderService);
      Intrinsics.checkNotNullParameter(config, "config");
      Intrinsics.checkNotNullParameter(urlProviderService, "urlProviderService");
      this.config = config;
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      return CollectionsKt.listOf(this.config);
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.api = this.config.getBikeServiceApi(basePath);
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getContainerFromObc(@NotNull TuningDetectionData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      ResetTuningDetectionContainerRequest body = this.createRequestBody(data);

      Either result;
      try {
         BikeServiceApi bikeServiceApi = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            bikeServiceApi = null;
         }

         String containerBase64 = bikeServiceApi.resetTuningDetectionPost(this.getUserAgent(), body).component1();
         byte[] container = Base64.decode(containerBase64);
         Either rightResult = Either.right(container);
         Intrinsics.checkNotNullExpressionValue(rightResult, "{\n      val (containerBa\u2026er.right(container)\n    }");
         result = rightResult;
      } catch (ServerException e) {
         LOGGER.error("Error getting reset tuning detection container", e);
         Either serverErrorResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(serverErrorResult, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         result = serverErrorResult;
      } catch (ClientException e) {
         LOGGER.error("Error getting reset tuning detection container", e);
         Either clientErrorResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(clientErrorResult, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         result = clientErrorResult;
      }

      return result;
   }

   private final ResetTuningDetectionContainerRequest createRequestBody(TuningDetectionData data) {
      int duTuningDetectionNonce = data.getDuTuningDetectionNonce();
      String duProductCode = data.getDuProductCode();
      String duSerialNumber = data.getDuSerialNumber();
      String duPartNumber = data.getDuPartNumber();
      String duSoftwareVersion = data.getDuSoftwareVersion().toString();
      Intrinsics.checkNotNullExpressionValue(duSoftwareVersion, "data.duSoftwareVersion.toString()");
      String duHardwareSoftwareVersion = data.getDuHardwareSoftwareVersion().toString();
      Intrinsics.checkNotNullExpressionValue(duHardwareSoftwareVersion, "data.duHardwareSoftwareVersion.toString()");
      BikeComponent bikeComponent = new BikeComponent(duTuningDetectionNonce, duProductCode, duSerialNumber, duPartNumber, duSoftwareVersion, duHardwareSoftwareVersion);
      ResetTuningDetectionContainerRequest body = new ResetTuningDetectionContainerRequest(bikeComponent, data.getDuSystemId());
      LOGGER.debug("Reset tuning detection request body: '{}'", body);
      return body;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/obc/tuning/ObcResetTuningDetectionFacadeImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-obc"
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
