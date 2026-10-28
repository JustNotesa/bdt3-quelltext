package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.datetime;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.TimeDateContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.TimeDateContainer.Methods.GetDateTimeContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.TimeDateContainerInfo;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.BikeConfigConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.apiPackage.SelfServiceApi;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.DateTimeContainerRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.DateTimeContainerRequestBodyBrc;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.GenericContainerResponse;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Base64;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class DateTimeContainerService extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(DateTimeContainerService.class);
   @Inject
   protected BikeConfigConfiguration config;
   private SelfServiceApi api;

   @Inject
   public DateTimeContainerService() {
      super(TimeDateContainer.INSTANCE, List.of(), ExternalSystemUrl.OBC_BASEPATH);
   }

   @Override
   public void doInit() {
      super.doInit();
      this.setBasePathGetParameters(ExternalSystemUrl.OBC_CONTAINER_BASEPATH, UrlFileLookupMode.USE_RESOURCES_DEFINED_IN_SETTINGS, this::setBasePath);
      this.registerMethod(GetDateTimeContainer.INSTANCE, this::getDateTimeContainer);
   }

   protected Either<ErrorResult, byte[]> getDateTimeContainer(TimeDateContainerInfo info) {
      try {
         DateTimeContainerRequestBodyBrc brcData = new DateTimeContainerRequestBodyBrc(
            (int)info.getNonce(),
            info.getProductCode(),
            info.getSerialNumber(),
            info.getPartNumber(),
            info.getSoftwareVersion().toString(),
            info.getHardwareSoftwareVersion().toString(),
            info.getCurrentDateTime()
         );
         DateTimeContainerRequestBody request = new DateTimeContainerRequestBody(brcData);
         GenericContainerResponse response = this.api.datetimePost(this.getUserAgent(), request);
         return Either.right(Base64.getDecoder().decode(response.getConfigurationContainer()));
      } catch (ServerException | ClientException e) {
         LOGGER.error(e.getMessage());
         return Either.left(new ExceptionThrown(e));
      }
   }

   @Override
   public void setBasePath(String basePath) {
      this.api = this.config.getSelfServiceApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.config);
   }
}
