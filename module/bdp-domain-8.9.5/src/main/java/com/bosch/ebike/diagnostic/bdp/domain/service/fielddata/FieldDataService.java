package com.bosch.ebike.diagnostic.bdp.domain.service.fielddata;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.fielddata.FieldData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.fielddata.FieldData.Methods.Send;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.FieldDataConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.bdp.domain.service.fielddata.jsondata.FieldDataState;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.apiPackage.FieldDataApi;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ApiInfrastructureResponse;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.invokerPackage.infrastructure.ResponseType;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.InlineObject;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.InlineObject1;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.TelemetryPlatformsAuiPlatformReportsPlatformData;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.TelemetryPlatformsAuiSessionsSessionIdSessionData;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class FieldDataService extends HttpServiceLegacy {
   public static final String FILE_NAME_STATE_JSON = "state.json";
   public static final String FILE_NAME_DATA_NOT_SENT_JSON = "data_not_sent.json";
   public static final String ERROR_MESSAGE_PATH_RESOLVING_FAILED = "Could not resolve data path!";
   private static final Logger LOGGER = LoggerFactory.getLogger(FieldDataService.class);
   private final PlatformDataCollector platformDataCollector;
   private final FieldDataJsonPersistence fieldDataPersistence;
   private final ParticipantMixin participantMixin;
   private final SessionDataCollector sessionDataCollector;
   private FieldDataApi fieldDataApi;
   @Inject
   private FieldDataConfiguration fieldDataConfiguration;

   @Inject
   public FieldDataService(ParticipantMixin participantMixin, PlatformDataCollector platformDataCollector) {
      super(FieldData.INSTANCE, List.of(), ExternalSystemUrl.FIELD_DATA);
      this.participantMixin = participantMixin;
      this.platformDataCollector = platformDataCollector;
      this.sessionDataCollector = new SessionDataCollector(this.participantMixin);
      this.fieldDataPersistence = new FieldDataJsonPersistence();
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethods();
      LOGGER.debug("FieldDataService initialized!");
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.fieldDataApi = this.fieldDataConfiguration.getFieldDataApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.fieldDataConfiguration);
   }

   private void registerMethods() {
      this.registerMethod(Send.INSTANCE, u -> this.send());
   }

   protected Either<ErrorResult, Unit> send() {
      boolean isIbd = this.isIbd();
      if (!isIbd) {
         LOGGER.info("Skip 'send' because isIbd:{}", isIbd);
         return Either.right(Unit.INSTANCE);
      }

      Path fieldDataPath = this.participantMixin
         .getBus()
         .rpcSync(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.FieldData.INSTANCE)
         .orElse(null);
      if (fieldDataPath == null) {
         LOGGER.warn("Could not resolve field data path,will not work without!");
         return Either.left(new ErrorMessage("Could not resolve data path!"));
      }

      Path dataNotSentJsonPath = fieldDataPath.resolve("data_not_sent.json");
      Path stateFilePath = fieldDataPath.resolve("state.json");
      FieldDataState previousState = this.fieldDataPersistence.readJson(stateFilePath, FieldDataState.class);
      TelemetryPlatformsAuiPlatformReportsPlatformData dataNotSent = this.fieldDataPersistence
         .readJson(dataNotSentJsonPath, TelemetryPlatformsAuiPlatformReportsPlatformData.class);
      FileTools.delete(dataNotSentJsonPath);
      TelemetryPlatformsAuiPlatformReportsPlatformData data = this.platformDataCollector.getData(previousState);
      FieldDataState state = this.platformDataCollector.getFieldDataState();
      if (state != null && this.platformDataCollector.hasStateChanged()) {
         this.fieldDataPersistence.writeJson(stateFilePath, state);
         dataNotSent = data;
      }

      if (dataNotSent != null && (!this.isLoggedIn() || !this.sendPlatformData(dataNotSent))) {
         this.fieldDataPersistence.writeJson(dataNotSentJsonPath, dataNotSent);
      }

      if (this.isLoggedIn() && state != null) {
         this.sendSessionData(state.getAui());
      }

      return Either.right(Unit.INSTANCE);
   }

   boolean isIbd() {
      return Optional.ofNullable(this.participantMixin.getBus().read(CurrentRole.INSTANCE)).map(RoleType::isIbd).orElse(Boolean.FALSE);
   }

   boolean isLoggedIn() {
      return Optional.ofNullable(this.participantMixin.getBus().read(IsLoggedIn.INSTANCE)).orElse(Boolean.FALSE);
   }

   boolean sendPlatformData(TelemetryPlatformsAuiPlatformReportsPlatformData data) {
      if (data != null) {
         try {
            ApiInfrastructureResponse<Unit> response = this.fieldDataApi
               .telemetryPlatformsAuiPlatformReportsPostWithHttpInfo(this.getUserAgent(), Objects.requireNonNull(data.getAui()), new InlineObject(data));
            if (ResponseType.Success.equals(response.getResponseType())) {
               LOGGER.trace("Successfully sent platform field data! {}", data);
               return true;
            }
         } catch (Exception exception) {
            LOGGER.error("Exception trying to send platform field data! {}\n", data, exception);
         }

         LOGGER.warn("Could not send platform field data, will be stored for next time! {}", data);
      }

      return false;
   }

   void sendSessionData(String aui) {
      TelemetryPlatformsAuiSessionsSessionIdSessionData sessionData = this.sessionDataCollector.getData(aui);

      try {
         ApiInfrastructureResponse<Unit> response = this.fieldDataApi
            .telemetryPlatformsAuiSessionsSessionIdPutWithHttpInfo(aui, UUID.randomUUID(), this.getUserAgent(), new InlineObject1(sessionData));
         if (ResponseType.Success.equals(response.getResponseType())) {
            LOGGER.trace("Successfully sent session field data! {}", sessionData);
         } else {
            LOGGER.warn("Could not send session field data! {}", sessionData);
         }
      } catch (Exception exception) {
         LOGGER.error("Exception trying to send session field data! {}\n", sessionData, exception);
      }
   }
}
