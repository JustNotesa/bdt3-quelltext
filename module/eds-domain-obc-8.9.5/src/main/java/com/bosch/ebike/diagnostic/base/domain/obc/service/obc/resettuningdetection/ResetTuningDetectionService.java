package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection;

import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ResetTuningDetectionAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ResetTuningDetectionAddress.Methods.GetContainer;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.file.Resource.Direct;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import java.util.UUID;
import org.apache.commons.codec.digest.DigestUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ResetTuningDetectionService extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ResetTuningDetectionService.class);
   @Inject
   private PermissionsService permissionsService;
   @Inject
   private ObcResetTuningDetectionFacade tuningDetectionFacade;

   public ResetTuningDetectionService() {
      super(ResetTuningDetectionAddress.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      this.registerMethod(GetContainer.INSTANCE, unit -> this.getResetTuningDetectionContainer());
   }

   private Either<ErrorResult, TuningDetectionData> createTuningData() {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      String duSerialNumber = this.bus.read(duDps.getSerialNumber());
      String duPartNumber = this.bus.read(duDps.getPartNumber());
      String duProductCode = this.bus.read(duDps.getProductCode());
      Semver duSoftwareVersion = this.bus.read(duDps.getSoftwareVersion());
      Semver duHardwareSoftwareVersion = this.bus.read(duDps.getHardwareSoftwareVersion());
      SpeedManipulationStatus duTuningDetection = this.bus.read(duDps.getSpeedManipulationStatus());
      UUID duSystemId = this.bus.read(duDps.getBikeId());
      if (duSoftwareVersion == null) {
         LOGGER.error("Error reading BDU software version");
         return Either.left(InvalidArgument.INSTANCE);
      } else if (duHardwareSoftwareVersion == null) {
         LOGGER.error("Error reading BDU hardware software version");
         return Either.left(InvalidArgument.INSTANCE);
      } else if (duTuningDetection == null) {
         LOGGER.error("Error reading BDU tuning detection info");
         return Either.left(InvalidArgument.INSTANCE);
      } else if (duSystemId == null) {
         LOGGER.error("Error reading BDU system id");
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         TuningDetectionData data = new TuningDetectionData(
            duSerialNumber, duPartNumber, duProductCode, duSoftwareVersion, duHardwareSoftwareVersion, duTuningDetection.getNonce(), duSystemId
         );
         LOGGER.info("Reset tuning detection data: '{}'", data);
         return Either.right(data);
      }
   }

   public Either<ErrorResult, Resource> getResetTuningDetectionContainer() {
      boolean mayResetTuningFlag = this.permissionsService.hasPermissionNow(Permission.SERVICE_RESET_MANIPULATION);
      if (!mayResetTuningFlag) {
         return Either.left(new Forbidden("Missing permission to reset tuning flag"));
      }

      LOGGER.info("Create bike containers ...");
      return this.createTuningData().andThen(this::getContainerFromObc).andThen(container -> {
         String id = DigestUtils.sha256Hex(container).substring(0, 32) + ".ccf";
         return this.bus.rpcSync(RegisterResource.INSTANCE, new Direct(id, container));
      });
   }

   @NotNull
   protected Either<ErrorResult, byte[]> getContainerFromObc(TuningDetectionData data) {
      return this.tuningDetectionFacade.getContainerFromObc(data);
   }
}
