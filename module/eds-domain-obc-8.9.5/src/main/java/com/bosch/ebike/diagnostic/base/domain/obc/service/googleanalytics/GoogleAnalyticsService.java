package com.bosch.ebike.diagnostic.base.domain.obc.service.googleanalytics;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.googleanalytics.GoogleAnalyticsAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.googleanalytics.GoogleAnalyticsEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.googleanalytics.GoogleAnalyticsAddress.Methods.SendEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.GoogleAnalyticsConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.ga.client.apiPackage.GoogleAnalyticsApi;
import com.bosch.ebike.diagnostic.communication.ga.client.modelPackage.MeasurementDTO;
import com.bosch.ebike.diagnostic.communication.ga.client.modelPackage.MeasurementDTOEvents;
import com.bosch.ebike.diagnostic.communication.ga.client.modelPackage.MeasurementDTOParams;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

@Singleton
public class GoogleAnalyticsService extends HttpServiceLegacy {
   public static final String SESSION_ID = UUID.randomUUID().toString();
   public static final String API_SECRET = "F6IW-OWDSVePJ6GiUFSP9A";
   public static final String MEASUREMENT_ID = "G-BR50E0PKJ9";
   private String clientId;
   private GoogleAnalyticsApi googleAnalyticsApi;
   private final GoogleAnalyticsConfiguration googleAnalyticsConfiguration;
   private final Settings settings;

   @Inject
   public GoogleAnalyticsService(Bus bus, Settings settings, GoogleAnalyticsConfiguration googleAnalyticsConfiguration) {
      super(GoogleAnalyticsAddress.INSTANCE, List.of(), ExternalSystemUrl.GOOGLE_ANALYTICS_URLS);
      this.bus = bus;
      this.googleAnalyticsConfiguration = googleAnalyticsConfiguration;
      this.settings = settings;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.initializeClientId();
      this.setBasePathGetParameters(ExternalSystemUrl.GOOGLE_ANALYTICS_URLS, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS, this::setBasePath);
      this.registerMethod(SendEvent.INSTANCE, this::sendEvent);
   }

   protected Either<ErrorResult, Unit> sendEvent(GoogleAnalyticsEvent googleAnalyticsEvent) {
      if (!this.settings.get(Setting.EnableGoogleAnalyticsFeature)) {
         return null;
      }

      MeasurementDTO measurementDTO = this.createMeasurementDTO(googleAnalyticsEvent);
      this.googleAnalyticsApi
         .sendEvent(
            "application/json",
            "*/*",
            "gzip, deflate, br",
            "https://ga-dev-tools.web.app",
            "https://ga-dev-tools.web.app",
            measurementDTO,
            "F6IW-OWDSVePJ6GiUFSP9A",
            "G-BR50E0PKJ9"
         );
      return Either.right(Unit.INSTANCE);
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.googleAnalyticsApi = this.googleAnalyticsConfiguration.getGoogleAnalyticsApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.googleAnalyticsConfiguration);
   }

   private void initializeClientId() {
      if (!this.settings.get(Setting.EnableGoogleAnalyticsFeature)) {
         this.settings.put(Setting.GoogleAnalyticsClientId, null);
      } else {
         if (this.clientId == null) {
            this.clientId = this.settings.get(Setting.GoogleAnalyticsClientId);
            if (this.clientId.isBlank()) {
               this.clientId = UUID.randomUUID().toString();
               this.settings.put(Setting.GoogleAnalyticsClientId, this.clientId);
            }
         }
      }
   }

   private MeasurementDTO createMeasurementDTO(GoogleAnalyticsEvent googleAnalyticsEvent) {
      String timeStampMicroSeconds = String.valueOf(Instant.now().truncatedTo(ChronoUnit.MICROS).toEpochMilli() * 1000L);
      MeasurementDTOParams myParams = new MeasurementDTOParams(googleAnalyticsEvent.getPath());
      MeasurementDTOEvents myEvent = new MeasurementDTOEvents(googleAnalyticsEvent.getNodeId(), myParams);
      return new MeasurementDTO(this.clientId, SESSION_ID, timeStampMicroSeconds, false, List.of(myEvent));
   }
}
