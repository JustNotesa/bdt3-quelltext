package com.bosch.ebike.diagnostic.bdp.communication.adapter.ibdupdate;

import com.bosch.ebike.bes3.messagebus.BootloaderErrorStates;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BikeInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpService;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.container.InstallationReportStringWrapper;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3IbdUpdateFacade;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes3InstallationResultStatus;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade.Errors.HttpError;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.IndividualBikeUpdateApi;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Response;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.BikeCategory;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.Client;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequestBootloaderErrorStatesFromBrc;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequest;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplications;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsAssistModes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsGear;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsProduct;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsSpeed;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestComponents;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplications;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsAssistModes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsProduct;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareBootloader;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesSoftwareFirmware;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.Client.Type;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest.Status;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributes.ReleaseState;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsProduct.Pki;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import com.vdurmont.semver4j.Semver.SemverType;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.lang3.EnumUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00f4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 _2\u00020\u00012\u00020\u0002:\u0001_B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)J\u001c\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010-\u001a\u0004\u0018\u00010+J\u0010\u0010.\u001a\u00020/2\u0006\u0010$\u001a\u00020%H\u0002J\b\u00100\u001a\u00020\u0014H\u0002J\"\u00101\u001a\u0014\u0012\u0004\u0012\u000203\u0012\n\u0012\b\u0012\u0004\u0012\u00020504022\u0006\u00106\u001a\u000207H\u0016J\u0014\u00108\u001a\u00020#2\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:J\b\u0010<\u001a\u00020\u0014H\u0002J\u0016\u0010=\u001a\u0004\u0018\u00010\u00162\n\u0010>\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u0014\u0010?\u001a\u00020\u001e2\n\u0010>\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u0010\u0010@\u001a\u00020A2\u0006\u00106\u001a\u000207H\u0002J\u0018\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020AH\u0002J\u001c\u0010F\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020/022\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020;H\u0002J\u0012\u0010M\u001a\u00020\u00142\b\u0010D\u001a\u0004\u0018\u00010\u0014H\u0002J\f\u0010N\u001a\u00020O*\u00020;H\u0002J\f\u0010P\u001a\u00020Q*\u00020RH\u0002J$\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u000f*\n\u0012\u0004\u0012\u00020U\u0018\u00010\u000f2\b\u0010V\u001a\u0004\u0018\u00010\u0014H\u0002J$\u0010W\u001a\b\u0012\u0004\u0012\u00020T0\u000f*\n\u0012\u0004\u0012\u00020X\u0018\u00010\u000f2\b\u0010V\u001a\u0004\u0018\u00010\u0014H\u0002J$\u0010Y\u001a\b\u0012\u0004\u0012\u00020T0\u000f*\n\u0012\u0004\u0012\u00020Z\u0018\u00010\u000f2\b\u0010V\u001a\u0004\u0018\u00010\u0014H\u0002J\u0016\u0010[\u001a\u00020T*\u00020\\2\b\u0010V\u001a\u0004\u0018\u00010\u0014H\u0002J\u0016\u0010]\u001a\u00020T*\u00020\\2\b\u0010V\u001a\u0004\u0018\u00010\u0014H\u0002J\u0016\u0010^\u001a\u00020T*\u00020\\2\b\u0010V\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00060\u0017j\u0002`\u00188BX\u0082\u0004\u00a2\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u001e*\u00060\u0017j\u0002`\u00188BX\u0082\u0004\u00a2\u0006\f\u0012\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!\u00a8\u0006`",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/ibdupdate/Bes3IbdUpdateFacadeImpl;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3IbdUpdateFacade;",
         "urlProviderService",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/IndividualBikeUpdateApi;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;",
         "configurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getConfigurations",
         "()Ljava/util/List;",
         "updateSessionId",
         "Ljava/util/UUID;",
         "response",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/Response;",
         "Ljava/lang/RuntimeException;",
         "Lkotlin/RuntimeException;",
         "getResponse$annotations",
         "(Ljava/lang/RuntimeException;)V",
         "getResponse",
         "(Ljava/lang/RuntimeException;)Lcom/bosch/ebike/diagnostic/communication/obc/client/invokerPackage/infrastructure/Response;",
         "statusCode",
         "",
         "getStatusCode$annotations",
         "getStatusCode",
         "(Ljava/lang/RuntimeException;)I",
         "computeErrorStatusFromBdp",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/container/InstallationReportStringWrapper;",
         "installationStatus",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3InstallationResultStatus;",
         "convertBootLoaderErrorStates",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequestBootloaderErrorStatesFromBrc;",
         "bootLoaderErrorStates",
         "Lcom/bosch/ebike/bes3/messagebus/BootloaderErrorStates;",
         "createAssistModeDescription",
         "",
         "longName",
         "description",
         "createInstallationReportRequest",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest;",
         "createNewSession",
         "getAvailableReleaseSets",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "input",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
         "getIbdBodyComponents",
         "forComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getOrCreateRequestId",
         "getResponseFrom",
         "e",
         "getStatusCodeFrom",
         "getUpdateSetIbdRequestBody",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequest;",
         "getUpdateSetsIbdSync",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponse;",
         "bikeId",
         "body",
         "reportInstallationResult",
         "setBasePath",
         "",
         "basePath",
         "toIbdBodyComponents",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestComponents;",
         "c",
         "useBikeIdIfNotNullElseFallback",
         "determineHardwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "toApplications",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplications;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
         "transformAssistModes",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes;",
         "updateSetId",
         "transformBootloader",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader;",
         "transformFirmware",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareFirmware;",
         "transformGear",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;",
         "transformProduct",
         "transformSpeedRegion",
         "Companion",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class Bes3IbdUpdateFacadeImpl extends HttpService implements Bes3IbdUpdateFacade {
   @NotNull
   public static final Bes3IbdUpdateFacadeImpl.Companion Companion = new Bes3IbdUpdateFacadeImpl.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final Bus bus;
   @Inject
   private ObcConfiguration config;
   private IndividualBikeUpdateApi api;
   @Nullable
   private volatile UUID updateSessionId;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3IbdUpdateFacadeImpl.class);
   private static final UUID FALLBACK_UUID = UUID.fromString("00000000-0000-0000-0000-000000000000");
   @NotNull
   private static final String UNKNOWN = "unknown";

   @Inject
   public Bes3IbdUpdateFacadeImpl(@NotNull UrlProviderService urlProviderService, @NotNull Settings settings, @NotNull Bus bus) {
      super(CollectionsKt.emptyList(), ExternalSystemUrl.OBC_BASEPATH, urlProviderService);
      Intrinsics.checkNotNullParameter(urlProviderService, "urlProviderService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.settings = settings;
      this.bus = bus;
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      ObcConfiguration configLocal = this.config;
      if (this.config == null) {
         Intrinsics.throwUninitializedPropertyAccessException("config");
         configLocal = null;
      }

      this.api = configLocal.getIndividualBikeUpdateApi(basePath);
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      ObcConfiguration configLocal = this.config;
      if (this.config == null) {
         Intrinsics.throwUninitializedPropertyAccessException("config");
         configLocal = null;
      }

      return CollectionsKt.listOf(configLocal);
   }

   @NotNull
   @Override
   public Either<ErrorResult, Set<IbdUpdateReleaseSetBes3>> getAvailableReleaseSets(@NotNull BikeInformation input) {
      Intrinsics.checkNotNullParameter(input, "input");
      UpdateSetIbdRequest body = this.getUpdateSetIbdRequestBody(input);
      UUID bikeId = this.useBikeIdIfNotNullElseFallback(input.getBikeId());

      Either result;
      try {
         List updateSetsResponseDataRaw = this.getUpdateSetsIbdSync(bikeId, body).getData();
         Intrinsics.checkNotNull(updateSetsResponseDataRaw);
         List updateSetsResponseData = updateSetsResponseDataRaw;
         Either rightResult = Either.right(updateSetsResponseData.stream().map(releaseSetData -> Bes3IbdUpdateFacadeImpl.getAvailableReleaseSets$lambda$0(this, input, (UpdateSetsResponseData)releaseSetData)).collect(Collectors.toSet()));
         Intrinsics.checkNotNullExpressionValue(rightResult, "{\n      val updateSetsRe\u2026ollectors.toSet()))\n    }");
         result = rightResult;
      } catch (SocketTimeoutException e) {
         LOGGER.error("Socket timeout while getting latest firmware version");
         Either leftResult = Either.left(new HttpError(0, e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n      LOGGER.error(\"So\u2026rror(0, e.message))\n    }");
         result = leftResult;
      } catch (InterruptedIOException e) {
         Thread.currentThread().interrupt();
         Either leftResult = Either.left(new Interrupted("release check interrupted"));
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n      Thread.currentTh\u2026heck interrupted\"))\n    }");
         result = leftResult;
      } catch (ServerException e) {
         Logger logger = LOGGER;
         Object[] logArguments = new Object[]{e.getMessage(), e.getStatusCode(), e.getResponse()};
         logger.error("Error getting latest firmware versions: {}, code: {}, body: {}", logArguments);
         Either leftResult = Either.left(new HttpError(e.getStatusCode(), e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n      LOGGER.error(\"Er\u2026usCode, e.message))\n    }");
         result = leftResult;
      } catch (ClientException e) {
         Logger logger = LOGGER;
         Object[] logArguments = new Object[]{e.getMessage(), e.getStatusCode(), e.getResponse()};
         logger.error("Error getting latest firmware versions: {}, code: {}, body: {}", logArguments);
         Either leftResult = Either.left(new HttpError(e.getStatusCode(), e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n      LOGGER.error(\"Er\u2026usCode, e.message))\n    }");
         result = leftResult;
      }

      return result;
   }

   private final UpdateSetIbdRequest getUpdateSetIbdRequestBody(BikeInformation input) {
      Iterable $this$map$iv = input.getIdentificationData().values();
      int $i$f$map = 0;
      Iterable requestClient = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : requestClient) {
         IdentificationData p0 = (IdentificationData)item$iv$iv;
         Collection components = destination$iv$iv;
         components.add(this.toIbdBodyComponents(p0));
      }

      List obcComponents = (List)destination$iv$iv;
      BduApplications bduApplications = input.getApplications();
      UpdateSetIbdRequestApplications applications = bduApplications != null ? this.toApplications(bduApplications) : null;
      BikeCategory obcBikeCategory = EnumUtils.getEnumIgnoreCase(
         BikeCategory.class, KotlinBruecke.StringsKt_replace$default(String.valueOf(input.getBikeCategory()), "_", "", false, 4, null)
      );
      Type clientType = Type.bdp;
      String bdpVersion = input.getBdpVersion().getValue();
      Intrinsics.checkNotNullExpressionValue(bdpVersion, "input.bdpVersion.value");
      Client requestClientx = new Client(clientType, bdpVersion);
      return new UpdateSetIbdRequest(obcComponents, requestClientx, input.getOemBrandIdentifier(), obcBikeCategory, applications);
   }

   private final UpdateSetIbdRequestComponents toIbdBodyComponents(IdentificationData c) {
      Semver hwVersion = this.determineHardwareVersion(c);
      String productCode = c.getProductCode();
      String softwareVersion = c.getSoftwareVersion().toString();
      Intrinsics.checkNotNullExpressionValue(softwareVersion, "c.softwareVersion.toString()");
      String hardwareSoftwareVersion = c.getHardwareSoftwareVersion().toString();
      Intrinsics.checkNotNullExpressionValue(hardwareSoftwareVersion, "c.hardwareSoftwareVersion.toString()");
      String bootloaderVersion = c.getBootloaderVersion().toString();
      Intrinsics.checkNotNullExpressionValue(bootloaderVersion, "c.bootloaderVersion.toString()");
      return new UpdateSetIbdRequestComponents(productCode, softwareVersion, hardwareSoftwareVersion, bootloaderVersion, c.getPartNumber(), c.getSerialNumber(), hwVersion.toString());
   }

   private final UpdateSetIbdRequestApplications toApplications(BduApplications $this$toApplications) {
      UpdateSetIbdRequestApplicationsProduct product = new UpdateSetIbdRequestApplicationsProduct(
         $this$toApplications.getProduct().getConfigId(), $this$toApplications.getProduct().getConfigVersion()
      );
      UpdateSetIbdRequestApplicationsGear gear = new UpdateSetIbdRequestApplicationsGear(
         $this$toApplications.getGearshift().getConfigId(), $this$toApplications.getGearshift().getConfigVersion()
      );
      UpdateSetIbdRequestApplicationsSpeed speed = new UpdateSetIbdRequestApplicationsSpeed(
         $this$toApplications.getSpeedRegion().getConfigId(), $this$toApplications.getSpeedRegion().getConfigVersion()
      );
      Set activeAssistModeIdsRaw = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getActiveAssistModes());
      if (activeAssistModeIdsRaw == null) {
         activeAssistModeIdsRaw = SetsKt.emptySet();
      }

      Set activeAssistModeIds = activeAssistModeIdsRaw;
      Iterable $this$map$iv = $this$toApplications.getAssistModes();
      Bes3IbdUpdateFacadeImpl.Companion $i$f$map = Companion;
      Iterable destination$iv$iv = $this$map$iv;
      var destination$iv$ivx = new ArrayList();

      for (Object element$iv$iv : destination$iv$iv) {
         BduApplication p0 = (BduApplication)element$iv$iv;
         if (!Bes3IbdUpdateFacadeImpl.Companion.access$isKnownBadAssistModeEntry($i$f$map, p0)) {
            destination$iv$ivx.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$ivx;
      Iterable assistModes = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : assistModes) {
         BduApplication assistMode = (BduApplication)item$iv$iv;
         Collection assistModeList = (Collection)destination$iv$iv;
         String configId = assistMode.component1();
         int configVersion = assistMode.component2();
         assistModeList.add(new UpdateSetIbdRequestApplicationsAssistModes(configId, configVersion, activeAssistModeIds.contains(configId)));
      }

      List am = (List)destination$iv$iv;
      return new UpdateSetIbdRequestApplications(product, gear, speed, am, null, 16, null);
   }

   private final Semver determineHardwareVersion(IdentificationData $this$determineHardwareVersion) {
      Semver minimumVersionAcceptedByObc = new Semver("0.1.0");
      Semver hwVersion = $this$determineHardwareVersion.getHardwareVersion();
      if (hwVersion == null) {
         LOGGER.warn("hardware version not set for {}, will use dummy one", $this$determineHardwareVersion.getProductCode());
         return minimumVersionAcceptedByObc;
      } else {
         Comparable maxVersion = ComparisonsKt.maxOf(hwVersion.withClearedSuffixAndBuild(), minimumVersionAcceptedByObc);
         Intrinsics.checkNotNullExpressionValue(maxVersion, "maxOf(hwVersion.withClea\u2026imumVersionAcceptedByObc)");
         return (Semver)maxVersion;
      }
   }

   private final UpdateSetsResponse getUpdateSetsIbdSync(UUID bikeId, UpdateSetIbdRequest body) throws InterruptedIOException {
      this.createNewSession();
      String locale = this.settings.get(Setting.Language).getLanguageTag();

      try {
         String jsonBody = new ObjectMapper().writer().writeValueAsString(body);
         LOGGER.info("Post IBD update request for bike id '{}' with body '{}'", bikeId, jsonBody);
      } catch (JsonProcessingException e) {
         LOGGER.error("Write body as json failed. body is: {}", body);
      }

      IndividualBikeUpdateApi apiLocal = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         apiLocal = null;
      }

      UpdateSetsResponse releaseSetsResponse = apiLocal.bikesBikeIdUpdateSetsPost(bikeId, this.getUserAgent(), body, locale, this.getOrCreateRequestId());
      LOGGER.info("Received UpdateSetsResponse from OBC: {}", releaseSetsResponse.getData());
      return releaseSetsResponse;
   }

   private final UUID useBikeIdIfNotNullElseFallback(UUID bikeId) {
      if (bikeId == null) {
         LOGGER.warn("BikeId was null, will use dummy one.");
         UUID fallbackBikeId = FALLBACK_UUID;
         Intrinsics.checkNotNullExpressionValue(FALLBACK_UUID, "FALLBACK_UUID");
         return fallbackBikeId;
      } else {
         return bikeId;
      }
   }

   private final synchronized UUID createNewSession() {
      UUID newSessionId = UUID.randomUUID();
      UUID it = newSessionId;
      this.updateSessionId = it;
      Intrinsics.checkNotNullExpressionValue(newSessionId, "randomUUID().also {\n    \u2026pdateSessionId = it\n    }");
      return newSessionId;
   }

   private final synchronized UUID getOrCreateRequestId() {
      UUID requestId = this.updateSessionId;
      if (this.updateSessionId == null) {
         requestId = this.createNewSession();
      }

      return requestId;
   }

   private final List<IbdVersionInfoBes3> transformFirmware(List<UpdateSetsResponseAttributesSoftwareFirmware> $this$transformFirmware, UUID updateSetId) {
      if ($this$transformFirmware == null) {
         return CollectionsKt.emptyList();
      }

      Iterable $this$map$iv = $this$transformFirmware;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         UpdateSetsResponseAttributesSoftwareFirmware it = (UpdateSetsResponseAttributesSoftwareFirmware)item$iv$iv;
         Collection firmwareVersionInfos = destination$iv$iv;
         firmwareVersionInfos.add(
            new IbdVersionInfoBes3(
               updateSetId,
               null,
               null,
               it.getProductCode(),
               it.getSerialNumber(),
               null,
               com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type.FIRMWARE,
               new Semver(it.getSoftwareVersion()),
               new Semver(it.getHardwareSoftwareVersion()),
               it.getDownloadUrl(),
               it.getLocalizedReleaseNotes(),
               it.getPki().name()
            )
         );
      }

      return (List<IbdVersionInfoBes3>)destination$iv$iv;
   }

   private final List<IbdVersionInfoBes3> transformBootloader(List<UpdateSetsResponseAttributesSoftwareBootloader> $this$transformBootloader, UUID updateSetId) {
      if ($this$transformBootloader == null) {
         return CollectionsKt.emptyList();
      }

      Iterable $this$map$iv = $this$transformBootloader;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         UpdateSetsResponseAttributesSoftwareBootloader it = (UpdateSetsResponseAttributesSoftwareBootloader)item$iv$iv;
         Collection bootloaderVersionInfos = destination$iv$iv;
         bootloaderVersionInfos.add(
            new IbdVersionInfoBes3(
               updateSetId,
               null,
               null,
               it.getProductCode(),
               it.getSerialNumber(),
               null,
               com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type.BOOTLOADER,
               new Semver(it.getSoftwareVersion()),
               new Semver(it.getHardwareSoftwareVersion()),
               it.getDownloadUrl(),
               it.getLocalizedReleaseNotes(),
               it.getPki().name()
            )
         );
      }

      return (List<IbdVersionInfoBes3>)destination$iv$iv;
   }

   private final IbdVersionInfoBes3 transformProduct(UpdateSetsResponseAttributesApplicationsProduct $this$transformProduct, UUID updateSetId) {
      String pkiName;
      IbdVersionInfoBes3 versionInfo;
      String id;
      String name;
      String productCode;
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type type;
      Semver version;
      String downloadUrl;
      String releaseNotes;
      label11: {

         id = $this$transformProduct.getId();
         name = $this$transformProduct.getName();
         productCode = $this$transformProduct.getProductCode();
         type = com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type.APPLICATION;
         version = new Semver("1." + $this$transformProduct.getVersion() + ".0");
         downloadUrl = $this$transformProduct.getDownloadUrl();
         releaseNotes = $this$transformProduct.getLocalizedReleaseNotes();
         Pki pki = $this$transformProduct.getPki();
         if (pki != null) {
            pkiName = pki.name();
            if (pkiName != null) {
               break label11;
            }
         }

         pkiName = "unknown";
      }

      versionInfo = new IbdVersionInfoBes3(
         updateSetId, id, name, productCode, null, null, type, version, null, downloadUrl, releaseNotes, pkiName
      );
      return versionInfo;
   }

   private final IbdVersionInfoBes3 transformGear(UpdateSetsResponseAttributesApplicationsProduct $this$transformGear, UUID updateSetId) {
      String pkiName;
      IbdVersionInfoBes3 versionInfo;
      String id;
      String name;
      String productCode;
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type type;
      Semver version;
      String downloadUrl;
      String releaseNotes;
      label11: {

         id = $this$transformGear.getId();
         name = $this$transformGear.getName();
         productCode = $this$transformGear.getProductCode();
         type = com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type.APPLICATION;
         version = new Semver("1." + $this$transformGear.getVersion() + ".0");
         downloadUrl = $this$transformGear.getDownloadUrl();
         releaseNotes = $this$transformGear.getLocalizedReleaseNotes();
         Pki pki = $this$transformGear.getPki();
         if (pki != null) {
            pkiName = pki.name();
            if (pkiName != null) {
               break label11;
            }
         }

         pkiName = "unknown";
      }

      versionInfo = new IbdVersionInfoBes3(
         updateSetId, id, name, productCode, null, null, type, version, null, downloadUrl, releaseNotes, pkiName
      );
      return versionInfo;
   }

   private final IbdVersionInfoBes3 transformSpeedRegion(UpdateSetsResponseAttributesApplicationsProduct $this$transformSpeedRegion, UUID updateSetId) {
      String pkiName;
      IbdVersionInfoBes3 versionInfo;
      String id;
      String name;
      String productCode;
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type type;
      Semver version;
      String downloadUrl;
      String releaseNotes;
      label11: {

         id = $this$transformSpeedRegion.getId();
         name = $this$transformSpeedRegion.getName();
         productCode = $this$transformSpeedRegion.getProductCode();
         type = com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type.APPLICATION;
         version = new Semver("1." + $this$transformSpeedRegion.getVersion() + ".0");
         downloadUrl = $this$transformSpeedRegion.getDownloadUrl();
         releaseNotes = $this$transformSpeedRegion.getLocalizedReleaseNotes();
         Pki pki = $this$transformSpeedRegion.getPki();
         if (pki != null) {
            pkiName = pki.name();
            if (pkiName != null) {
               break label11;
            }
         }

         pkiName = "unknown";
      }

      versionInfo = new IbdVersionInfoBes3(
         updateSetId, id, name, productCode, null, null, type, version, null, downloadUrl, releaseNotes, pkiName
      );
      return versionInfo;
   }

   @Nullable
   public final String createAssistModeDescription(@Nullable String longName, @Nullable String description) {
      String descriptionValue = description;
      if (description == null) {
         descriptionValue = "";
      }

      String descriptionPart = descriptionValue;
      String separator = descriptionPart.length() > 0 ? " - " : "";
      String longNamePart = longName != null && longName.length() > 0 ? longName + separator : "";
      return longNamePart + descriptionPart;
   }

   private final List<IbdVersionInfoBes3> transformAssistModes(
      List<UpdateSetsResponseAttributesApplicationsAssistModes> $this$transformAssistModes, UUID updateSetId
   ) {
      if ($this$transformAssistModes == null) {
         return CollectionsKt.emptyList();
      }

      Iterable $this$map$iv = $this$transformAssistModes;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Collection assistModeVersionInfos;
         String pkiName;
         IbdVersionInfoBes3 versionInfo;
         String id;
         String shortName;
         String productCode;
         String assistModeDescription;
         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type type;
         Semver version;
         String downloadUrl;
         String releaseNotes;
         label20: {
            UpdateSetsResponseAttributesApplicationsAssistModes it = (UpdateSetsResponseAttributesApplicationsAssistModes)item$iv$iv;
            assistModeVersionInfos = destination$iv$iv;

            id = it.getId();
            shortName = it.getShortName();
            productCode = it.getProductCode();
            assistModeDescription = this.createAssistModeDescription(it.getLocalizedName(), it.getLocalizedDescription());
            type = com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type.APPLICATION;
            version = new Semver("1." + it.getVersion() + ".0");
            downloadUrl = it.getDownloadUrl();
            releaseNotes = it.getLocalizedReleaseNotes();
            com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributesApplicationsAssistModes.Pki pki = it.getPki();
            if (pki != null) {
               pkiName = pki.name();
               if (pkiName != null) {
                  break label20;
               }
            }

            pkiName = "unknown";
         }

         versionInfo = new IbdVersionInfoBes3(
            updateSetId, id, shortName, productCode, null, assistModeDescription, type, version, null, downloadUrl, releaseNotes, pkiName
         );
         assistModeVersionInfos.add(versionInfo);
      }

      return (List<IbdVersionInfoBes3>)destination$iv$iv;
   }

   private final int getStatusCode(RuntimeException $this$statusCode) {
      if ($this$statusCode instanceof ClientException) {
         return ((ClientException)$this$statusCode).getStatusCode();
      } else {
         return $this$statusCode instanceof ServerException ? ((ServerException)$this$statusCode).getStatusCode() : 0;
      }
   }

   /** @deprecated */
   private static void getStatusCode$annotations(RuntimeException $this$) {
   }

   private final Response getResponse(RuntimeException $this$response) {
      if ($this$response instanceof ClientException) {
         return ((ClientException)$this$response).getResponse();
      } else {
         return $this$response instanceof ServerException ? ((ServerException)$this$response).getResponse() : null;
      }
   }

   /** @deprecated */
   private static void getResponse$annotations(RuntimeException $this$) {
   }

   @NotNull
   @Override
   public Either<ErrorResult, InstallationReportRequest> reportInstallationResult(@NotNull Bes3InstallationResultStatus installationStatus) {
      Intrinsics.checkNotNullParameter(installationStatus, "installationStatus");
      UUID requestId = this.getOrCreateRequestId();
      InstallationReportRequest installationResult = this.createInstallationReportRequest(installationStatus);
      UUID uuidOrNull = installationStatus.getUpdateSet().getBikeInformation().getBikeId();
      if (uuidOrNull == null) {
         Either unknownBikeIdResult = Either.left(new ErrorMessage("Cannot send installation result if bike id is unknown"));
         Intrinsics.checkNotNullExpressionValue(unknownBikeIdResult, "left(\n      ErrorResult.\u2026 if bike id is unknown\"))");
         return unknownBikeIdResult;
      }

      UUID bikeId = uuidOrNull;
      uuidOrNull = installationStatus.getUpdateSet().getId();
      if (uuidOrNull == null) {
         Either unknownUpdateSetIdResult = Either.left(new ErrorMessage("Cannot send installation result if update set id is unknown"));
         Intrinsics.checkNotNullExpressionValue(unknownUpdateSetIdResult, "left(\n      ErrorResult.\u2026date set id is unknown\"))");
         return unknownUpdateSetIdResult;
      }

      UUID updateSetId = uuidOrNull;
      Logger logger = LOGGER;
      Object[] logArguments = new Object[]{installationResult.getStatus().getValue(), installationStatus.getUpdateSet().getId(), requestId, installationResult};
      logger.info("Posting installation result {} for release set {} (requestId: {}), with result: ({})", logArguments);
      Either result;

      try {
         IndividualBikeUpdateApi apiLocal = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            apiLocal = null;
         }

         apiLocal.bikesBikeIdUpdateSetsUpdateSetIdInstallationReportPost(bikeId, updateSetId, this.getUserAgent(), installationResult, requestId);
         LOGGER.info("Posting installation result for release set {} (xUpdateSessionId: {}), successful", installationStatus.getUpdateSet().getId(), requestId);
         this.createNewSession();
         result = Either.right(installationResult);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      api.bikesBikeIdU\u2026installationResult)\n    }");
         result = result;
      } catch (ServerException e) {
         Logger serverLogger = LOGGER;
         Object[] serverLogArguments = new Object[]{e.getMessage(), this.getStatusCodeFrom(e), this.getResponseFrom(e)};
         serverLogger.error("Error reporting installation result: {}, code: {}, body: {}", serverLogArguments);
         Either serverErrorResult = Either.left(new HttpError(e.getStatusCode(), e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(serverErrorResult, "{\n      LOGGER.error(\"Er\u2026usCode, e.message))\n    }");
         result = serverErrorResult;
      } catch (ClientException e) {
         Logger clientLogger = LOGGER;
         Object[] clientLogArguments = new Object[]{e.getMessage(), this.getStatusCodeFrom(e), this.getResponseFrom(e)};
         clientLogger.error("Error reporting installation result: {}, code: {}, body: {}", clientLogArguments);
         Either clientErrorResult = Either.left(new HttpError(e.getStatusCode(), e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(clientErrorResult, "{\n      LOGGER.error(\"Er\u2026usCode, e.message))\n    }");
         result = clientErrorResult;
      } catch (Exception e) {
         LOGGER.error("Error reporting installation result: {}", e.getMessage());
         ErrorMessage errorMessage;
         String errorText = e.getMessage();
         if (errorText == null) {
            errorText = e.toString();
         }

         errorMessage = new ErrorMessage(errorText);
         Either generalErrorResult = Either.left(errorMessage);
         Intrinsics.checkNotNullExpressionValue(generalErrorResult, "{\n      LOGGER.error(\"Er\u2026e ?: e.toString()))\n    }");
         result = generalErrorResult;
      }

      return result;
   }

   private final Response getResponseFrom(RuntimeException e) {
      if (e instanceof ClientException) {
         return ((ClientException)e).getResponse();
      } else {
         return e instanceof ServerException ? ((ServerException)e).getResponse() : null;
      }
   }

   private final int getStatusCodeFrom(RuntimeException e) {
      if (e instanceof ClientException) {
         return ((ClientException)e).getStatusCode();
      } else {
         return e instanceof ServerException ? ((ServerException)e).getStatusCode() : 0;
      }
   }

   private final InstallationReportRequest createInstallationReportRequest(Bes3InstallationResultStatus installationStatus) {
      Bes3BikeUpdateProgress statusBrc = installationStatus.getBrcStatus();
      BootloaderErrorStates bootLoaderErrorStates = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBootloaderErrorStates());
      Status overallStatus = Companion.bes3InstallationResultStatusToObcStatus(installationStatus);
      String brandId = installationStatus.getUpdateSet().getBikeInformation().getOemBrandIdentifier();
      InstallationReportStringWrapper errorStatusFromBdp = this.computeErrorStatusFromBdp(installationStatus);
      InstallationReportStringWrapper softwareUpdateStatusFromBrc = new InstallationReportStringWrapper(statusBrc != null ? statusBrc.toString() : null);
      InstallationReportStringWrapper bikeInformation = this.getIbdBodyComponents(
         installationStatus.getUpdateSet().getBikeInformation().getIdentificationData().values()
      );
      InstallationReportRequestBootloaderErrorStatesFromBrc installationReportRequestBootloaderErrorStatesFromBrc = this.convertBootLoaderErrorStates(
         bootLoaderErrorStates
      );
      try {
         LOGGER.info("bootloaderErrorStatesFromBrc: {}", new ObjectMapper().writeValueAsString(installationReportRequestBootloaderErrorStatesFromBrc));
      } catch (com.fasterxml.jackson.core.JsonProcessingException $e) {
         throw Bes3IbdUpdateFacadeImpl.<RuntimeException>$sneakyThrow($e);
      }
      return new InstallationReportRequest(
         overallStatus, brandId, errorStatusFromBdp, softwareUpdateStatusFromBrc, installationReportRequestBootloaderErrorStatesFromBrc, bikeInformation
      );
   }

   @NotNull
   public final InstallationReportRequestBootloaderErrorStatesFromBrc convertBootLoaderErrorStates(@Nullable BootloaderErrorStates bootLoaderErrorStates) {
      return bootLoaderErrorStates == null
         ? new InstallationReportRequestBootloaderErrorStatesFromBrc(null, null, null, null, null, null, null, 127, null)
         : new InstallationReportRequestBootloaderErrorStatesFromBrc(
            bootLoaderErrorStates.getAntiLockBrakeSystemBootloaderErrorState().getValue().toStringUtf8(),
            bootLoaderErrorStates.getBatteryPack1BootloaderErrorState().getValue().toStringUtf8(),
            bootLoaderErrorStates.getBatteryPack2BootloaderErrorState().getValue().toStringUtf8(),
            bootLoaderErrorStates.getConnectModuleBootloaderErrorState().getValue().toStringUtf8(),
            bootLoaderErrorStates.getDriveUnitBootloaderErrorState().getValue().toStringUtf8(),
            bootLoaderErrorStates.getHeadUnitBootloaderErrorState().getValue().toStringUtf8(),
            bootLoaderErrorStates.getRemoteControlBootloaderErrorState().getValue().toStringUtf8()
         );
   }

   private final InstallationReportStringWrapper computeErrorStatusFromBdp(Bes3InstallationResultStatus installationStatus) {
      String errorMessage = installationStatus.getMessage();
      return new InstallationReportStringWrapper(errorMessage);
   }

   @NotNull
   public final InstallationReportStringWrapper getIbdBodyComponents(@NotNull Collection<? extends IdentificationData> forComponents) {
      Intrinsics.checkNotNullParameter(forComponents, "forComponents");
      List bikeInformation = forComponents.stream().map(data -> Bes3IbdUpdateFacadeImpl.getIbdBodyComponents$lambda$7(this, data)).collect(Collectors.toList());
      List data = (List)((List)Objects.requireNonNullElse(bikeInformation, CollectionsKt.emptyList()))
         .stream()
         .filter(Bes3IbdUpdateFacadeImpl::getIbdBodyComponents$lambda$8)
         .collect(Collectors.toList());
      return new InstallationReportStringWrapper(data.toString());
   }

   private static final IbdUpdateReleaseSetBes3 getAvailableReleaseSets$lambda$0(
      Bes3IbdUpdateFacadeImpl this$0, BikeInformation $input, UpdateSetsResponseData releaseSetData
   ) {
      UUID id;
      UpdateSetsResponseAttributes attributes;
      IbdVersionInfoBes3 productVersionInfo;
      IbdUpdateReleaseSetBes3 releaseSet;
      String name;
      ReleaseState releaseState;
      OffsetDateTime releaseStateChangedAt;
      Semver minimumBdpVersion;
      List firmwareVersions;
      List bootloaderVersions;
      label35: {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         Intrinsics.checkNotNullParameter($input, "$input");
         Intrinsics.checkNotNullParameter(releaseSetData, "<name for destructuring parameter 0>");
         id = releaseSetData.component1();
         attributes = releaseSetData.component3();

         Intrinsics.checkNotNull(attributes);
         name = attributes.getName();
         releaseState = attributes.getReleaseState();
         releaseStateChangedAt = attributes.getReleaseStateChangedAt();
         minimumBdpVersion = new Semver(attributes.getMinimumBdpVersion(), SemverType.LOOSE);
         firmwareVersions = this$0.transformFirmware(attributes.getSoftware().getFirmware(), id);
         bootloaderVersions = this$0.transformBootloader(attributes.getSoftware().getBootloader(), id);
         UpdateSetsResponseAttributesApplications applications = attributes.getApplications();
         if (applications != null) {
            UpdateSetsResponseAttributesApplicationsProduct product = applications.getProduct();
            if (product != null) {
               productVersionInfo = this$0.transformProduct(product, id);
               break label35;
            }
         }

         productVersionInfo = null;
      }

      IbdVersionInfoBes3 gearVersionInfo;
      label30: {
         UpdateSetsResponseAttributesApplications gearApplications = attributes.getApplications();
         if (gearApplications != null) {
            UpdateSetsResponseAttributesApplicationsProduct gear = gearApplications.getGear();
            if (gear != null) {
               gearVersionInfo = this$0.transformGear(gear, id);
               break label30;
            }
         }

         gearVersionInfo = null;
      }

      IbdVersionInfoBes3 speedRegionVersionInfo;
      label25: {
         UpdateSetsResponseAttributesApplications speedRegionApplications = attributes.getApplications();
         if (speedRegionApplications != null) {
            UpdateSetsResponseAttributesApplicationsProduct speedRegion = speedRegionApplications.getSpeedRegion();
            if (speedRegion != null) {
               speedRegionVersionInfo = this$0.transformSpeedRegion(speedRegion, id);
               break label25;
            }
         }

         speedRegionVersionInfo = null;
      }

      UpdateSetsResponseAttributesApplications assistModeApplications = attributes.getApplications();
      releaseSet = new IbdUpdateReleaseSetBes3(
         id,
         name,
         releaseState,
         releaseStateChangedAt,
         minimumBdpVersion,
         firmwareVersions,
         bootloaderVersions,
         productVersionInfo,
         gearVersionInfo,
         speedRegionVersionInfo,
         this$0.transformAssistModes(assistModeApplications != null ? assistModeApplications.getAssistModes() : null, id),
         $input
      );
      return releaseSet;
   }

   private static final UpdateSetIbdRequestComponents getIbdBodyComponents$lambda$7(Bes3IbdUpdateFacadeImpl this$0, IdentificationData data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(data, "data");
      return this$0.toIbdBodyComponents(data);
   }

   private static final boolean getIbdBodyComponents$lambda$8(Object obj) {
      return Objects.nonNull(obj);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/ibdupdate/Bes3IbdUpdateFacadeImpl$Companion;",
            "",
            "()V",
            "FALLBACK_UUID",
            "Ljava/util/UUID;",
            "kotlin.jvm.PlatformType",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "UNKNOWN",
            "",
            "bes3InstallationResultStatusToObcStatus",
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
            "installationStatus",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3InstallationResultStatus;",
            "isKnownBadAssistModeEntry",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
            "bdp-communication-adapter"
      }
   )
   public static final class Companion {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] installationStatusMapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.values().length];
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.UNKNOWN.ordinal()] = 1;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.SUCCESSFUL.ordinal()] = 2;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.ERROR_GENERAL.ordinal()] = 3;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.ERROR_NETWORK.ordinal()] = 4;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.ERROR_PRECONDITIONS.ordinal()] = 5;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.ERROR_TRANSFER_FAILED.ordinal()] = 6;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BRC_FAILED.ordinal()] = 7;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BDU_FAILED.ordinal()] = 8;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BHU_FAILED.ordinal()] = 9;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BAS_FAILED.ordinal()] = 10;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BBP1_FAILED.ordinal()] = 11;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BBP2_FAILED.ordinal()] = 12;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BBP3_FAILED.ordinal()] = 13;
         installationStatusMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus.BCM_FAILED.ordinal()] = 14;
         $EnumSwitchMapping$0 = installationStatusMapping;
      }
   }

      private Companion() {
      }

      private final boolean isKnownBadAssistModeEntry(BduApplication it) {
         return Intrinsics.areEqual("1", it.getConfigId()) && it.getConfigVersion() == 0;
      }

      @NotNull
      public final Status bes3InstallationResultStatusToObcStatus(@NotNull Bes3InstallationResultStatus installationStatus) {
         Intrinsics.checkNotNullParameter(installationStatus, "installationStatus");

         return switch (WhenMappings.$EnumSwitchMapping$0[installationStatus.getStatus().ordinal()]) {
            case 1 -> Status.iNSTALLATIONUNKNOWN;
            case 2 -> Status.iNSTALLATIONSUCCESSFUL;
            case 3 -> Status.iNSTALLATIONERRORGENERAL;
            case 4 -> Status.iNSTALLATIONERRORNETWORK;
            case 5 -> Status.iNSTALLATIONERRORPRECONDITIONS;
            case 6 -> Status.tRANSFERFAILED;
            case 7 -> Status.iNSTALLATIONBRCFAILED;
            case 8 -> Status.iNSTALLATIONBDUFAILED;
            case 9 -> Status.iNSTALLATIONBHUFAILED;
            case 10 -> Status.iNSTALLATIONBASFAILED;
            case 11 -> Status.iNSTALLATIONBBP1FAILED;
            case 12 -> Status.iNSTALLATIONBBP2FAILED;
            case 13 -> Status.iNSTALLATIONBBP3FAILED;
            case 14 -> Status.iNSTALLATIONBCMFAILED;
            default -> throw new NoWhenBranchMatchedException();
         };
      }

      public static final boolean access$isKnownBadAssistModeEntry(Bes3IbdUpdateFacadeImpl.Companion $this, BduApplication it) {
         return $this.isKnownBadAssistModeEntry(it);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }
}
