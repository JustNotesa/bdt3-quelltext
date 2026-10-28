package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.bikeid;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.id.BikeId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.id.BikeId.Methods.CreateBrcContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.BikeConfigConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.file.Resource.Direct;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.apiPackage.BikeServiceApi;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdContainerRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdContainerRequestBodyBdu;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdContainerRequestBodyBrc;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdResponseContainers;
import com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage.UpdateBikeIdContainerRequestBody.KeepBikeId;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import java.util.UUID;
import org.apache.commons.codec.digest.DigestUtils;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class BikeIdService extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeIdService.class);
   @Inject
   protected BikeConfigConfiguration config;
   private BikeServiceApi api;

   @Inject
   public BikeIdService() {
      super(BikeId.INSTANCE, List.of(), ExternalSystemUrl.OBC_CONTAINER_BASEPATH);
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethod(CreateBrcContainer.INSTANCE, unit -> this.createBrcContainer());
   }

   protected Either<ErrorResult, UpdateBikeIdContainerRequestBodyBdu> readBdu() {
      UUID duPreviousBikeId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      String duSerialNumber = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getSerialNumber());
      String duPartNumber = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getPartNumber());
      String duProductCode = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductCode());
      Semver duSoftwareVersion = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getSoftwareVersion());
      Semver duHardwareSoftwareVersion = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getHardwareSoftwareVersion());
      LOGGER.debug(
         "duPreviousBikeId='{}', duSerialNumber='{}', duPartNumber='{}', duProductCode='{}', duSoftwareVersion='{}', duHardwareSoftwareVersion='{}'",
         duPreviousBikeId,
         duSerialNumber,
         duPartNumber,
         duProductCode,
         duSoftwareVersion,
         duHardwareSoftwareVersion
      );
      if (duSoftwareVersion == null) {
         LOGGER.error("Error reading BDU software version");
         return Either.left(InvalidArgument.INSTANCE);
      } else if (duHardwareSoftwareVersion == null) {
         LOGGER.error("Error reading BDU hardware software version");
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         UpdateBikeIdContainerRequestBodyBdu bdu = new UpdateBikeIdContainerRequestBodyBdu(
            duSerialNumber, duPartNumber, duProductCode, duSoftwareVersion.toString(), duHardwareSoftwareVersion.toString(), duPreviousBikeId
         );
         return Either.right(bdu);
      }
   }

   protected Either<ErrorResult, UpdateBikeIdContainerRequestBodyBrc> readBrc() {
      UUID brcPreviousBikeId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      String brcSerialNumber = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getSerialNumber());
      String brcPartNumber = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getPartNumber());
      String brcProductCode = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getProductCode());
      Semver brcSoftwareVersion = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getSoftwareVersion());
      Semver brcHardwareSoftwareVersion = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getHardwareSoftwareVersion());
      LOGGER.debug(
         "brcPreviousBikeId='{}', brcSerialNumber='{}', brcPartNumber='{}', brcProductCode='{}', brcSoftwareVersion='{}', brcHardwareSoftwareVersion='{}'",
         brcPreviousBikeId,
         brcSerialNumber,
         brcPartNumber,
         brcProductCode,
         brcSoftwareVersion,
         brcHardwareSoftwareVersion
      );
      if (brcSoftwareVersion == null) {
         LOGGER.error("Error reading BRC software version");
         return Either.left(InvalidArgument.INSTANCE);
      } else if (brcHardwareSoftwareVersion == null) {
         LOGGER.error("Error reading BRC hardware software version");
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         UpdateBikeIdContainerRequestBodyBrc brc = new UpdateBikeIdContainerRequestBodyBrc(
            brcSerialNumber, brcPartNumber, brcProductCode, brcSoftwareVersion.toString(), brcHardwareSoftwareVersion.toString(), brcPreviousBikeId
         );
         return Either.right(brc);
      }
   }

   public Either<ErrorResult, Resource> createBrcContainer() {
      LOGGER.info("Create bike containers ...");
      return this.readBrc().and(this.readBdu()).andThen(brcBdu -> {
         UpdateBikeIdContainerRequestBody body = new UpdateBikeIdContainerRequestBody(KeepBikeId.bdu, brcBdu.getSecond(), brcBdu.getFirst());
         return this.getContainerFromObc(body);
      }).andThen(container -> {
         String id = DigestUtils.sha256Hex(container).substring(0, 32) + ".ccf";
         return this.bus.rpcSync(RegisterResource.INSTANCE, new Direct(id, container));
      });
   }

   @NotNull
   protected Either<ErrorResult, byte[]> getContainerFromObc(UpdateBikeIdContainerRequestBody body) {
      try {
         UpdateBikeIdResponseContainers response = this.api.updateBikeIdPost(this.getUserAgent(), body);
         String containerBase64 = response.getConfigurationContainers().getBrc();
         byte[] container = Base64.decode(containerBase64);
         return Either.right(container);
      } catch (ServerException | ClientException e) {
         LOGGER.error("Error getting conflict resolution container", e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   @Override
   public void setBasePath(String basePath) {
      this.api = this.config.getBikeServiceApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.config);
   }
}
