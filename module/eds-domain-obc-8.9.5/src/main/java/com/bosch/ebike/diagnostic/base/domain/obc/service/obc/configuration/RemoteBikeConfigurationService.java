package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.configuration;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdToOemPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdUploadConfigurationArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemRejectRequestArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemToIbdPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemUploadConfigurationArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.HsmDongleBlocked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.NotProcessedByOem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.RequestRejected;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.SchemaVersionMismatch;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Errors.TicketNotFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.IbdDownloadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.IbdUploadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.OemDownloadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.OemRejectRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.OemUploadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.base.domain.service.obc.configuration.DeSerializers;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.RemoteConfigurationChangeApi;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesGetResponseBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesGetResponseBodyData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesGetResponseBodyDataAttributes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBodyData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBodyDataAttributes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBodyDataAttributesOemHsmProof;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostRequestBodyData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostRequestBodyDataAttributes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostResponseBody;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostResponseBodyData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPostRequestBodyData.Type;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriverProvider;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleProofUtil;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.module.kotlin.KotlinModule.Builder;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.codec.digest.DigestUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 D2\u00020\u0001:\u0001DB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010&\u001a\u00020'H\u0014J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0014J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,2\u0006\u0010/\u001a\u000200H\u0002J\u001c\u00101\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002020,2\u0006\u0010/\u001a\u000200H\u0002J\u001c\u00103\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002020,2\u0006\u00104\u001a\u000205H\u0016J\u001c\u00106\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002050,2\u0006\u00107\u001a\u000208H\u0016J\u001c\u00109\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,2\u0006\u00107\u001a\u000205H\u0016J\u001c\u0010:\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'0,2\u0006\u0010;\u001a\u00020<H\u0016J\u001c\u0010=\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'0,2\u0006\u0010;\u001a\u00020>H\u0016J\u0012\u0010?\u001a\u00020'2\b\u0010@\u001a\u0004\u0018\u000105H\u0016J\u001c\u0010A\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,2\u0006\u0010B\u001a\u00020.H\u0016J\u001c\u0010C\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002020,2\u0006\u0010B\u001a\u000202H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0084.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u00168DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u0006E",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/configuration/RemoteBikeConfigurationService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpServiceLegacy;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "smDriverProvider",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;",
         "smProofUtil",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleProofUtil;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleProofUtil;)V",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/RemoteConfigurationChangeApi;",
         "getApi",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/RemoteConfigurationChangeApi;",
         "setApi",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/apiPackage/RemoteConfigurationChangeApi;)V",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;",
         "getConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;",
         "setConfig",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/ObcConfiguration;)V",
         "mapper",
         "Lcom/fasterxml/jackson/databind/ObjectMapper;",
         "getMapper",
         "()Lcom/fasterxml/jackson/databind/ObjectMapper;",
         "mapper$delegate",
         "Lkotlin/Lazy;",
         "recoveringMapper",
         "getRecoveringMapper",
         "recoveringMapper$delegate",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "getSmDriverProvider",
         "()Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;",
         "getSmProofUtil",
         "()Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleProofUtil;",
         "doInit",
         "",
         "getConfigurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "getOemDownloadConfigurationFromObcResponse",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemDownloadConfigurationResult;",
         "data",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBody;",
         "getOemToIbdPayloadMetadataFromObcResponse",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdDownloadConfigurationResult;",
         "ibdDownloadConfiguration",
         "caseId",
         "",
         "ibdUploadConfiguration",
         "input",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdUploadConfigurationArgs;",
         "oemDownloadConfiguration",
         "oemRejectRequest",
         "args",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemRejectRequestArgs;",
         "oemUploadConfiguration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemUploadConfigurationArgs;",
         "setBasePath",
         "basePath",
         "validateIbdToOem",
         "result",
         "validateOemToIbd",
         "Companion",
         "eds-domain-obc"
   }
)
public class RemoteBikeConfigurationService extends HttpServiceLegacy {
   @NotNull
   public static final RemoteBikeConfigurationService.Companion Companion = new RemoteBikeConfigurationService.Companion(null);
   @NotNull
   private Settings settings;
   @NotNull
   private final SecurityModuleDriverProvider smDriverProvider;
   @NotNull
   private final SecurityModuleProofUtil smProofUtil;
   @Inject
   protected ObcConfiguration config;
   protected RemoteConfigurationChangeApi api;
   @NotNull
   private final Lazy mapper$delegate;
   @NotNull
   private final Lazy recoveringMapper$delegate;
   private static final Logger LOGGER = LoggerFactory.getLogger(RemoteBikeConfigurationService.class);

   @Inject
   public RemoteBikeConfigurationService(
      @NotNull Settings settings, @NotNull SecurityModuleDriverProvider smDriverProvider, @NotNull SecurityModuleProofUtil smProofUtil
   ) {
      super(RemoteBikeConfiguration.INSTANCE, CollectionsKt.emptyList(), ExternalSystemUrl.OBC_BASEPATH);
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(smDriverProvider, "smDriverProvider");
      Intrinsics.checkNotNullParameter(smProofUtil, "smProofUtil");
      this.settings = settings;
      this.smDriverProvider = smDriverProvider;
      this.smProofUtil = smProofUtil;
      this.mapper$delegate = LazyKt.lazy(new RemoteBikeConfigurationService.mapper$2(Companion));
      this.recoveringMapper$delegate = LazyKt.lazy(new RemoteBikeConfigurationService.recoveringMapper$2(Companion));
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   public final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @NotNull
   public final SecurityModuleDriverProvider getSmDriverProvider() {
      return this.smDriverProvider;
   }

   @NotNull
   public final SecurityModuleProofUtil getSmProofUtil() {
      return this.smProofUtil;
   }

   @NotNull
   protected final ObcConfiguration getConfig() {
      if (this.config != null) {
         return this.config;
      }

      Intrinsics.throwUninitializedPropertyAccessException("config");
      return null;
   }

   protected final void setConfig(@NotNull ObcConfiguration $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.config = $set$$$;
   }

   @NotNull
   protected final RemoteConfigurationChangeApi getApi() {
      if (this.api != null) {
         return this.api;
      }

      Intrinsics.throwUninitializedPropertyAccessException("api");
      return null;
   }

   protected final void setApi(@NotNull RemoteConfigurationChangeApi $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.api = $set$$$;
   }

   @NotNull
   protected final ObjectMapper getMapper() {
      Lazy var1 = this.mapper$delegate;
      return (ObjectMapper)var1.getValue();
   }

   @NotNull
   protected final ObjectMapper getRecoveringMapper() {
      Lazy var1 = this.recoveringMapper$delegate;
      return (ObjectMapper)var1.getValue();
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethod(IbdUploadConfiguration.INSTANCE, new RemoteBikeConfigurationService.doInit$1(this));
      this.registerMethod(OemDownloadConfiguration.INSTANCE, new RemoteBikeConfigurationService.doInit$2(this));
      this.registerMethod(OemUploadConfiguration.INSTANCE, new RemoteBikeConfigurationService.doInit$3(this));
      this.registerMethod(OemRejectRequest.INSTANCE, new RemoteBikeConfigurationService.doInit$4(this));
      this.registerMethod(IbdDownloadConfiguration.INSTANCE, new RemoteBikeConfigurationService.doInit$5(this));
   }

   @NotNull
   public Either<ErrorResult, String> ibdUploadConfiguration(@NotNull IbdUploadConfigurationArgs input) {
      Intrinsics.checkNotNullParameter(input, "input");
      String email = input.getEmail();
      String description = input.getDescription();
      IbdToOemPayload payload = input.getPayload();
      String internalReference = input.getInternalReference();
      String oemEmail = input.getOemEmail();
      String oemBikeId = input.getOemBikeId();

      String attributes;
      try {
         attributes = this.getMapper().writeValueAsString(payload);
      } catch (IOException ex) {
         LOGGER.error("Error serializing ibd service case payload", ex);
         Either var10000 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var10000, "left(ExceptionThrown(ex))");
         return var10000;
      }

      String originalConfiguration = attributes;
      Intrinsics.checkNotNullExpressionValue(originalConfiguration, "originalConfiguration");
      CasesPostRequestBodyDataAttributes attributesx = new CasesPostRequestBodyDataAttributes(
         description, email, originalConfiguration, internalReference, oemEmail, oemBikeId, null, 64, null
      );
      Type body = Type.configurationMinusChangeMinusCase;
      CasesPostRequestBodyData bodyData = new CasesPostRequestBodyData(body, attributesx);
      CasesPostRequestBody bodyx = new CasesPostRequestBody(bodyData);
      if (input.getFileToPrintJson() != null) {
         try {
            this.getMapper().writeValue(input.getFileToPrintJson(), bodyx);
            LOGGER.info("Write requested change request from ibd to file successful");
         } catch (IOException ex) {
            LOGGER.error("Error storing ibd service case locally to file", ex);
         }
      }

      Either ex;
      try {
         RemoteConfigurationChangeApi var23 = this.getApi();
         String var10001 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
         CasesPostResponseBody document = var23.configurationCasesPost(var10001, bodyx, this.settings.get(Setting.Language).getLanguageTag());
         CasesPostResponseBodyData var24 = document.getData();
         Intrinsics.checkNotNull(var24);
         ex = Either.right(var24.getId());
         Intrinsics.checkNotNullExpressionValue(ex, "{\n      val document = a\u2026document.data!!.id)\n    }");
         ex = ex;
      } catch (ServerException exx) {
         LOGGER.error("Error creating service case: Server error with status code {}, message {}", exx.getStatusCode(), exx.getMessage());
         Either var22 = Either.left(new ExceptionThrown(exx));
         Intrinsics.checkNotNullExpressionValue(var22, "{\n      LOGGER.error(\"Er\u2026xceptionThrown(ex))\n    }");
         ex = var22;
      } catch (ClientException exx) {
         LOGGER.error("Error creating service case: Client error with status code {}, message {}", exx.getStatusCode(), exx.getMessage());
         Either var21 = Either.left(new ExceptionThrown(exx));
         Intrinsics.checkNotNullExpressionValue(var21, "{\n      LOGGER.error(\"Er\u2026xceptionThrown(ex))\n    }");
         ex = var21;
      }

      return ex;
   }

   @NotNull
   public Either<ErrorResult, OemDownloadConfigurationResult> oemDownloadConfiguration(@NotNull String input) {
      Intrinsics.checkNotNullParameter(input, "input");

      Either response;
      try {
         RemoteConfigurationChangeApi var8 = this.getApi();
         String var10002 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10002, "userAgent");
         CasesGetResponseBody responsex = var8.configurationCasesCaseIdGet(input, var10002, null);
         response = this.getOemDownloadConfigurationFromObcResponse(responsex);
      } catch (ServerException ex) {
         LOGGER.error("Error patching service case: status code {}, message {}", ex.getStatusCode(), ex.getMessage());
         Either var7 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var7, "{\n      LOGGER.error(\"Er\u2026xceptionThrown(ex))\n    }");
         response = var7;
      } catch (ClientException ex) {
         LOGGER.error("Error patching service case: status code {}, message {}", ex.getStatusCode(), ex.getMessage());
         Either var10000 = ex.getStatusCode() == 404 ? Either.left(TicketNotFound.INSTANCE) : Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.error(\"Er\u2026Thrown(ex))\n      }\n    }");
         response = var10000;
      }

      return response;
   }

   @NotNull
   public Either<ErrorResult, OemDownloadConfigurationResult> validateIbdToOem(@NotNull OemDownloadConfigurationResult result) {
      Intrinsics.checkNotNullParameter(result, "result");
      int version = result.getPayload().getSchemaVersion();
      if (version <= 1) {
         result.getPayload().getBikeProductionData().getConfigurationData().setConnectModuleReadiness(EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED);
      }

      if (version <= 2) {
         result.getPayload().getBikeProductionData().getConfigurationData().setRangeExtenderReadiness(false);
      }

      if (version <= 3) {
         result.getPayload().getBikeProductionData().getConfigurationData().setMultiPurposePortStatus(null);
         result.getPayload().getBikeProductionData().getConfigurationData().setMultiPurposePortConfigurableIbd(true);
      }

      if (version <= 4) {
         Map identifications = new LinkedHashMap();
         Iterable $this$forEach$iv = result.getPayload().getIdentificationDatas();
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            IdentificationData id = (IdentificationData)element$iv;
            int $i$a$$forEach$RemoteBikeConfigurationService$validateIbdToOem$1 = 0;
            ComponentId componentId = Companion.productCodeToComponentId(id.getProductCode());
            if (!identifications.containsKey(componentId)) {
               identifications.put(componentId, id);
            }
         }

         result.getPayload().setComponentIdentifications(identifications);
      }

      if (version <= this.settings.get(Setting.RemoteBikeConfigurationSchemaVersion).intValue()) {
         Either var11 = Either.right(result);
         Intrinsics.checkNotNullExpressionValue(var11, "right(result)");
         return var11;
      } else {
         Either var10000 = Either.left(SchemaVersionMismatch.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "left(RemoteBikeConfigura\u2026rs.SchemaVersionMismatch)");
         return var10000;
      }
   }

   @NotNull
   public Either<ErrorResult, Unit> oemUploadConfiguration(@NotNull OemUploadConfigurationArgs args) {
      Intrinsics.checkNotNullParameter(args, "args");

      String updatedConfigurationHash;
      try {
         updatedConfigurationHash = this.getMapper().writeValueAsString(args.getPayload());
      } catch (IOException ex) {
         LOGGER.error("Error serializing oem service case", ex);
         Either var10000 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var10000, "left(ExceptionThrown(ex))");
         return var10000;
      }

      String updatedConfiguration = updatedConfigurationHash;
      byte[] updatedConfigurationHashx = DigestUtils.sha512(updatedConfiguration);
      Either var7 = this.smDriverProvider
         .get()
         .andThen(x$0 -> RemoteBikeConfigurationService.oemUploadConfiguration$lambda$2(this, updatedConfigurationHashx, (SecurityModuleDriver)x$0))
         .andThen(x$0 -> RemoteBikeConfigurationService.oemUploadConfiguration$lambda$3(updatedConfiguration, args, this, (Pair)x$0));
      Intrinsics.checkNotNullExpressionValue(var7, "smDriverProvider.get().a\u2026)\n        }\n      }\n    }");
      return var7;
   }

   @NotNull
   public Either<ErrorResult, Unit> oemRejectRequest(@NotNull OemRejectRequestArgs args) {
      Intrinsics.checkNotNullParameter(args, "args");

      Either var2;
      try {
         CasesPatchRequestBodyDataAttributes attributes = new CasesPatchRequestBodyDataAttributes(null, args.getMsg(), null, 5, null);
         CasesPatchRequestBodyData data = new CasesPatchRequestBodyData(
            com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBodyData.Type.configurationMinusChangeMinusCase, attributes
         );
         CasesPatchRequestBody body = new CasesPatchRequestBody(data);
         RemoteConfigurationChangeApi var10 = this.getApi();
         String var10001 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
         var10.configurationCasesCaseIdPatch(var10001, args.getId(), body);
         var2 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var2, "{\n      val attributes =\u2026 Either.right(Unit)\n    }");
         var2 = var2;
      } catch (ServerException ex) {
         LOGGER.error("Error uploading to OBC: {}", ex.getStatusCode(), ex);
         Either var9 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var9, "{\n      LOGGER.error(ERR\u2026xceptionThrown(ex))\n    }");
         var2 = var9;
      } catch (ClientException ex) {
         LOGGER.error("Error uploading to OBC: {}", ex.getStatusCode(), ex);
         Either var10000 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.error(ERR\u2026xceptionThrown(ex))\n    }");
         var2 = var10000;
      }

      return var2;
   }

   @NotNull
   public Either<ErrorResult, IbdDownloadConfigurationResult> ibdDownloadConfiguration(@NotNull String caseId) {
      Intrinsics.checkNotNullParameter(caseId, "caseId");

      Either response;
      try {
         RemoteConfigurationChangeApi var8 = this.getApi();
         String var10002 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10002, "userAgent");
         CasesGetResponseBody responsex = var8.configurationCasesCaseIdGet(caseId, var10002, null);
         response = this.getOemToIbdPayloadMetadataFromObcResponse(responsex);
      } catch (ClientException ex) {
         LOGGER.error("Error getting service case: Client error with status code {}, message {}", ex.getStatusCode(), ex.getMessage());
         Either var7 = ex.getStatusCode() == 404 ? Either.left(TicketNotFound.INSTANCE) : Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var7, "{\n      LOGGER.error(\"Er\u2026Thrown(ex))\n      }\n    }");
         response = var7;
      } catch (ServerException ex) {
         LOGGER.error("Error getting service case: status code {}, message {}", ex.getStatusCode(), ex.getMessage());
         Either var10000 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      LOGGER.error(\"Er\u2026xceptionThrown(ex))\n    }");
         response = var10000;
      }

      return response;
   }

   @NotNull
   public Either<ErrorResult, IbdDownloadConfigurationResult> validateOemToIbd(@NotNull IbdDownloadConfigurationResult result) {
      Intrinsics.checkNotNullParameter(result, "result");
      int version = result.getPayload().getSchemaVersion();
      if (version >= this.settings.get(Setting.RemoteBikeConfigurationSchemaVersion).intValue()) {
         Either var3 = Either.right(result);
         Intrinsics.checkNotNullExpressionValue(var3, "right(result)");
         return var3;
      } else {
         Either var10000 = Either.left(SchemaVersionMismatch.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "left(RemoteBikeConfigura\u2026rs.SchemaVersionMismatch)");
         return var10000;
      }
   }

   private final Either<ErrorResult, OemDownloadConfigurationResult> getOemDownloadConfigurationFromObcResponse(CasesGetResponseBody data) {
      CasesGetResponseBodyData var10000 = data.getData();
      CasesGetResponseBodyDataAttributes attributes = var10000 != null ? var10000.getAttributes() : null;
      if (data.getData() != null && attributes != null) {
         String denyingReason = attributes.getDenyingReason();
         if (denyingReason != null) {
            Either var10 = Either.left(new RequestRejected(attributes.getIbdInternalReference(), denyingReason));
            Intrinsics.checkNotNullExpressionValue(var10, "left(\n          RemoteBi\u2026eference, denyingReason))");
            return var10;
         }

         Either var4;
         try {
            IbdToOemPayload config = this.getMapper().readValue(attributes.getOriginalConfiguration(), IbdToOemPayload.class);
            String var10002 = attributes.getDescription();
            Intrinsics.checkNotNullExpressionValue(config, "config");
            LocalDateTime var10004 = attributes.getCreatedAt().toLocalDateTime();
            OffsetDateTime var10005 = attributes.getLastModified();
            var4 = Either.right(new OemDownloadConfigurationResult(var10002, config, var10004, var10005 != null ? var10005.toLocalDateTime() : null));
            Intrinsics.checkNotNullExpressionValue(var4, "{\n        val config = m\u2026LocalDateTime()))\n      }");
            var4 = var4;
         } catch (IOException ex) {
            LOGGER.error("Error deserializing at oem", ex);
            Either var9 = Either.left(new ExceptionThrown(ex));
            Intrinsics.checkNotNullExpressionValue(var9, "{\n        LOGGER.error(\"\u2026eptionThrown(ex))\n      }");
            var4 = var9;
         }

         return var4;
      } else {
         LOGGER.error("Received invalid OemDownloadConfiguration from OBC");
         Either var8 = Either.left(new ErrorMessage("Received invalid OemDownloadConfiguration from OBC"));
         Intrinsics.checkNotNullExpressionValue(var8, "left(ErrorResult.ErrorMe\u2026Configuration from OBC\"))");
         return var8;
      }
   }

   private final Either<ErrorResult, IbdDownloadConfigurationResult> getOemToIbdPayloadMetadataFromObcResponse(CasesGetResponseBody data) {
      if (data.getData() != null) {
         CasesGetResponseBodyData var10000 = data.getData();
         Intrinsics.checkNotNull(var10000);
         if (var10000.getAttributes() != null) {
            var10000 = data.getData();
            Intrinsics.checkNotNull(var10000);
            CasesGetResponseBodyDataAttributes attributes = var10000.getAttributes();
            if ((attributes != null ? attributes.getCreatedAt() : null) != null) {
               OffsetDateTime var10 = attributes.getLastModified();
               if (var10 != null ? var10.isAfter(attributes.getCreatedAt()) : false) {
                  String denyingReason = attributes.getDenyingReason();
                  if (denyingReason != null) {
                     Either var13 = Either.left(new RequestRejected(attributes.getIbdInternalReference(), denyingReason));
                     Intrinsics.checkNotNullExpressionValue(var13, "left(\n          RemoteBi\u2026eference, denyingReason))");
                     return var13;
                  }

                  Either var4;
                  try {
                     OemToIbdPayload config = this.getRecoveringMapper().readValue(attributes.getUpdatedConfiguration(), OemToIbdPayload.class);
                     String var10002 = attributes.getIbdInternalReference();
                     Intrinsics.checkNotNullExpressionValue(config, "config");
                     LocalDateTime var10004 = attributes.getCreatedAt().toLocalDateTime();
                     OffsetDateTime var10005 = attributes.getLastModified();
                     var4 = Either.right(new IbdDownloadConfigurationResult(var10002, config, var10004, var10005 != null ? var10005.toLocalDateTime() : null));
                     Intrinsics.checkNotNullExpressionValue(var4, "{\n\n        // use recove\u2026LocalDateTime()))\n      }");
                     var4 = var4;
                  } catch (IOException ex) {
                     LOGGER.error("Error deserializing at ibd", ex);
                     Either var12 = Either.left(new ExceptionThrown(ex));
                     Intrinsics.checkNotNullExpressionValue(var12, "{\n        LOGGER.error(\"\u2026eptionThrown(ex))\n      }");
                     var4 = var12;
                  }

                  return var4;
               }
            }

            Either var11 = Either.left(new NotProcessedByOem(attributes != null ? attributes.getIbdInternalReference() : null));
            Intrinsics.checkNotNullExpressionValue(var11, "left(RemoteBikeConfigura\u2026s?.ibdInternalReference))");
            return var11;
         }
      }

      LOGGER.error("Received invalid IbdDownloadConfiguration from OBC");
      Either var8 = Either.left(new ErrorMessage("Received invalid IbdDownloadConfiguration from OBC"));
      Intrinsics.checkNotNullExpressionValue(var8, "left(ErrorResult.ErrorMe\u2026Configuration from OBC\"))");
      return var8;
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.setApi(this.getConfig().getRemoteConfigurationChangeApi(basePath));
   }

   @NotNull
   @Override
   protected List<ApiConfiguration> getConfigurations() {
      return CollectionsKt.listOf(this.getConfig());
   }

   private static final Either oemUploadConfiguration$lambda$2(
      RemoteBikeConfigurationService this$0, byte[] $updatedConfigurationHash, SecurityModuleDriver driver
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      var var3 = driver;
      Throwable var4 = null;

      try {
         SecurityModuleDriver it = (SecurityModuleDriver)var3;
         int $i$a$$use$RemoteBikeConfigurationService$oemUploadConfiguration$1$1 = 0;
         SecurityModuleProofUtil var10000 = this$0.smProofUtil;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         Intrinsics.checkNotNullExpressionValue($updatedConfigurationHash, "updatedConfigurationHash");
         return var10000.getSignatureAndChain(it, $updatedConfigurationHash);
      } catch (Throwable var9) {
         var4 = var9;
         throw var9;
      } finally {
         AutoCloseableKt.closeFinally(var3, var4);
      }
   }

   private static final Either oemUploadConfiguration$lambda$3(
      String $updatedConfiguration, OemUploadConfigurationArgs $args, RemoteBikeConfigurationService this$0, Pair var3
   ) {
      Intrinsics.checkNotNullParameter($args, "$args");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      String signature = (String)var3.component1();
      List certificateChain = (List)var3.component2();
      CasesPatchRequestBodyDataAttributesOemHsmProof oemHsmProof = new CasesPatchRequestBodyDataAttributesOemHsmProof(signature, certificateChain);
      CasesPatchRequestBodyDataAttributes attributes = new CasesPatchRequestBodyDataAttributes($updatedConfiguration, null, oemHsmProof, 2, null);
      com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBodyData.Type body = com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CasesPatchRequestBodyData.Type.configurationMinusChangeMinusCase;
      CasesPatchRequestBodyData data = new CasesPatchRequestBodyData(body, attributes);
      CasesPatchRequestBody bodyx = new CasesPatchRequestBody(data);
      if ($args.getFileToPrintJson() != null) {
         try {
            this$0.getMapper().writeValue($args.getFileToPrintJson(), bodyx);
            LOGGER.info("Write change request answere from oem to file successful");
         } catch (IOException ex) {
            LOGGER.error("Error storing oem service case locally to file", ex);
         }
      }

      Either ex;
      try {
         RemoteConfigurationChangeApi var10000 = this$0.getApi();
         String var10001 = this$0.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
         var10000.configurationCasesCaseIdPatch(var10001, $args.getId(), bodyx);
         ex = Either.right(Unit.INSTANCE);
      } catch (ServerException exx) {
         LOGGER.error("Error uploading to OBC: {}", exx.getStatusCode(), exx);
         ex = Either.left(new ExceptionThrown(exx));
      } catch (ClientException exx) {
         LOGGER.error("Error uploading to OBC: {}", exx.getStatusCode(), exx);
         ex = exx.getStatusCode() == 403 ? Either.left(HsmDongleBlocked.INSTANCE) : Either.left(new ExceptionThrown(exx));
      }

      return ex;
   }

   @JvmStatic
   @Nullable
   public static final Component componentIdToBikeComponent(@NotNull ComponentId componentId) {
      return Companion.componentIdToBikeComponent(componentId);
   }

   @JvmStatic
   @NotNull
   public static final ComponentId bikeComponentToComponentId(@NotNull Component component) {
      return Companion.bikeComponentToComponentId(component);
   }

   @JvmStatic
   @NotNull
   public static final ComponentId productCodeToComponentId(@NotNull String productCode) {
      return Companion.productCodeToComponentId(productCode);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0007J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/configuration/RemoteBikeConfigurationService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bikeComponentToComponentId",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$ComponentId;",
            "component",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "componentIdToBikeComponent",
            "componentId",
            "createMapper",
            "Lcom/fasterxml/jackson/databind/ObjectMapper;",
            "createRecoveringMapper",
            "productCodeToComponentId",
            "productCode",
            "",
            "eds-domain-obc"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final ObjectMapper createMapper() {
         ObjectMapper mapper = new ObjectMapper();
         mapper.registerModule(new Builder().build());
         SimpleModule deSerializersModule = new SimpleModule();
         deSerializersModule.addSerializer(Semver.class, DeSerializers.semverSerializer());
         deSerializersModule.addDeserializer(Semver.class, DeSerializers.semverDeserializer());
         DeSerializers.configureDeSerializerForProtobufClasses(mapper, SetsKt.setOf(DateDDMMYYYY.class));
         mapper.registerModule(deSerializersModule);
         mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
         return mapper;
      }

      private final ObjectMapper createRecoveringMapper() {
         ObjectMapper baseMapper = this.createMapper();
         SimpleModule recoveringModule = new SimpleModule();
         recoveringModule.addDeserializer(ConfigurationData.class, DeSerializers.recoveringDeserializer(ConfigurationData.class, baseMapper));
         return baseMapper;
      }

      @JvmStatic
      @Nullable
      public final Component componentIdToBikeComponent(@NotNull ComponentId componentId) {
         Intrinsics.checkNotNullParameter(componentId, "componentId");

         return switch (WhenMappings.$EnumSwitchMapping$0[componentId.ordinal()]) {
            case 1 -> (Component)RemoteControl.INSTANCE;
            case 2 -> (Component)DriveUnit.INSTANCE;
            case 3 -> (Component)Components.INSTANCE.Battery(0);
            case 4 -> (Component)Components.INSTANCE.Battery(1);
            case 5 -> (Component)HeadUnit.INSTANCE;
            case 6 -> (Component)AntiLockBrakeSystem.INSTANCE;
            case 7 -> (Component)ConnectModule.INSTANCE;
            default -> null;
         };
      }

      @JvmStatic
      @NotNull
      public final ComponentId bikeComponentToComponentId(@NotNull Component component) {
         Intrinsics.checkNotNullParameter(component, "component");
         Component var2 = component;
         return Intrinsics.areEqual(var2, RemoteControl.INSTANCE)
            ? ComponentId.BRC
            : (
               Intrinsics.areEqual(var2, DriveUnit.INSTANCE)
                  ? ComponentId.BDU
                  : (
                     Intrinsics.areEqual(var2, AntiLockBrakeSystem.INSTANCE)
                        ? ComponentId.BAS
                        : (
                           Intrinsics.areEqual(var2, ConnectModule.INSTANCE)
                              ? ComponentId.BCM
                              : (
                                 Intrinsics.areEqual(var2, HeadUnit.INSTANCE)
                                    ? ComponentId.BHU
                                    : (
                                       Intrinsics.areEqual(var2, Components.INSTANCE.Battery(0))
                                          ? ComponentId.BBP1
                                          : (Intrinsics.areEqual(var2, Components.INSTANCE.Battery(1)) ? ComponentId.BBP2 : ComponentId.UNKNOWN)
                                    )
                              )
                        )
                  )
            );
      }

      @JvmStatic
      @NotNull
      public final ComponentId productCodeToComponentId(@NotNull String productCode) {
         Intrinsics.checkNotNullParameter(productCode, "productCode");
         return KotlinBruecke.StringsKt_startsWith$default(productCode, "BRC", false, 2, null)
            ? ComponentId.BRC
            : (
               KotlinBruecke.StringsKt_startsWith$default(productCode, "BDU", false, 2, null)
                  ? ComponentId.BDU
                  : (
                     KotlinBruecke.StringsKt_startsWith$default(productCode, "BBP", false, 2, null)
                        ? ComponentId.BBP1
                        : (
                           KotlinBruecke.StringsKt_startsWith$default(productCode, "BHU", false, 2, null)
                              ? ComponentId.BHU
                              : (
                                 KotlinBruecke.StringsKt_startsWith$default(productCode, "BAS", false, 2, null)
                                    ? ComponentId.BAS
                                    : (KotlinBruecke.StringsKt_startsWith$default(productCode, "BCM", false, 2, null) ? ComponentId.BCM : ComponentId.UNKNOWN)
                              )
                        )
                  )
            );
      }

      public static final ObjectMapper access$createMapper(RemoteBikeConfigurationService.Companion $this) {
         return $this.createMapper();
      }

      public static final ObjectMapper access$createRecoveringMapper(RemoteBikeConfigurationService.Companion $this) {
         return $this.createRecoveringMapper();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.values().length];
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BRC.ordinal()] = 1;
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BDU.ordinal()] = 2;
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BBP1.ordinal()] = 3;
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BBP2.ordinal()] = 4;
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BHU.ordinal()] = 5;
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BAS.ordinal()] = 6;
            var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId.BCM.ordinal()] = 7;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdUploadConfigurationArgs;",
            "invoke"
      }
   )
   static final class doInit$1 extends Lambda<Either<ErrorResult, String>> implements Function1<IbdUploadConfigurationArgs, Either<ErrorResult, String>> {
      final RemoteBikeConfigurationService this$0;

      doInit$1(RemoteBikeConfigurationService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull IbdUploadConfigurationArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.ibdUploadConfiguration(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemDownloadConfigurationResult;",
            "it",
            "",
            "invoke"
      }
   )
   static final class doInit$2
      extends Lambda<Either<ErrorResult, OemDownloadConfigurationResult>>
      implements Function1<String, Either<ErrorResult, OemDownloadConfigurationResult>> {
      final RemoteBikeConfigurationService this$0;

      doInit$2(RemoteBikeConfigurationService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, OemDownloadConfigurationResult> invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Either var10000 = this.this$0.oemDownloadConfiguration(it).andThen(this.this$0::validateIbdToOem);
         Intrinsics.checkNotNullExpressionValue(var10000, "oemDownloadConfiguration\u2026dThen(::validateIbdToOem)");
         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemUploadConfigurationArgs;",
            "invoke"
      }
   )
   static final class doInit$3 extends Lambda<Either<ErrorResult, Unit>> implements Function1<OemUploadConfigurationArgs, Either<ErrorResult, Unit>> {
      final RemoteBikeConfigurationService this$0;

      doInit$3(RemoteBikeConfigurationService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull OemUploadConfigurationArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.oemUploadConfiguration(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$OemRejectRequestArgs;",
            "invoke"
      }
   )
   static final class doInit$4 extends Lambda<Either<ErrorResult, Unit>> implements Function1<OemRejectRequestArgs, Either<ErrorResult, Unit>> {
      final RemoteBikeConfigurationService this$0;

      doInit$4(RemoteBikeConfigurationService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull OemRejectRequestArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.oemRejectRequest(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/remotebike/RemoteBikeConfiguration$IbdDownloadConfigurationResult;",
            "it",
            "",
            "invoke"
      }
   )
   static final class doInit$5
      extends Lambda<Either<ErrorResult, IbdDownloadConfigurationResult>>
      implements Function1<String, Either<ErrorResult, IbdDownloadConfigurationResult>> {
      final RemoteBikeConfigurationService this$0;

      doInit$5(RemoteBikeConfigurationService $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, IbdDownloadConfigurationResult> invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Either var10000 = this.this$0.ibdDownloadConfiguration(it).andThen(this.this$0::validateOemToIbd);
         Intrinsics.checkNotNullExpressionValue(var10000, "ibdDownloadConfiguration\u2026dThen(::validateOemToIbd)");
         return var10000;
      }
   }

   // REKONSTRUIERT aus Bytecode: RemoteBikeConfigurationService$mapper$2 (gebundene Funktionsreferenz
   // Companion::createMapper als Lazy-Initialisierer) - von Vineflower ausgelassen.
   static final class mapper$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0 {
      mapper$2(Object receiver) {
         super(0, receiver, RemoteBikeConfigurationService.Companion.class, "createMapper", "createMapper()Lcom/fasterxml/jackson/databind/ObjectMapper;", 0);
      }

      public final ObjectMapper invoke() {
         return RemoteBikeConfigurationService.Companion.access$createMapper((RemoteBikeConfigurationService.Companion)this.receiver);
      }
   }

   // REKONSTRUIERT aus Bytecode: RemoteBikeConfigurationService$recoveringMapper$2 (gebundene
   // Funktionsreferenz Companion::createRecoveringMapper als Lazy-Initialisierer) - von Vineflower ausgelassen.
   static final class recoveringMapper$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0 {
      recoveringMapper$2(Object receiver) {
         super(0, receiver, RemoteBikeConfigurationService.Companion.class, "createRecoveringMapper", "createRecoveringMapper()Lcom/fasterxml/jackson/databind/ObjectMapper;", 0);
      }

      public final ObjectMapper invoke() {
         return RemoteBikeConfigurationService.Companion.access$createRecoveringMapper((RemoteBikeConfigurationService.Companion)this.receiver);
      }
   }
}
