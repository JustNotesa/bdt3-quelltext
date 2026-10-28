package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdToOemPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdUploadConfigurationArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.IbdUploadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.configuration.RemoteBikeConfigurationService;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.google.inject.Inject;
import java.io.File;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationChangeManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationChangeManager.class);
   private final Bus bus;
   private final Settings settings;
   private final Bes3BusBikeInformationService bikeInformationService;

   @Inject
   public ConfigurationChangeManager(Bus bus, Settings settings, Bes3BusBikeInformationService bikeInformationService) {
      this.bus = bus;
      this.settings = settings;
      this.bikeInformationService = bikeInformationService;
   }

   public CompletableFuture<Either<ErrorResult, String>> uploadConfigurationAndCreateTicket(
      String description,
      @Nullable String internalReference,
      String email,
      @Nullable String oemEmail,
      @Nullable String oemBikeId,
      IbdToOemPayload payload,
      File fileToPrintJson
   ) {
      return this.bus
         .rpcAsync(
            IbdUploadConfiguration.INSTANCE,
            new IbdUploadConfigurationArgs(fileToPrintJson, description, internalReference, email, oemEmail, oemBikeId, payload)
         );
   }

   public Either<ErrorResult, IbdToOemPayload> composeRequestData() {
      RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      UUID bduSystemId = this.bus.read(bduDps.getBikeId());
      UUID brcSystemId = this.bus.read(brcDps.getBikeId());
      return this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getReadOemConfiguration())
         .andLazy(this::getIdentificationDatas)
         .mapRight(
            configAndIdentification -> {
               ConfigurationData configuration = configAndIdentification.getFirst();
               DateDDMMYYYY manufactureDate = this.bus.read(bduDps.getOemManufacturingDate());
               BikeProductionData productionData = new BikeProductionData(
                  configuration,
                  manufactureDate,
                  this.bus.read(bduDps.getOemBikeModelId()),
                  this.bus.read(bduDps.getOemBikeId()),
                  this.bus.read(bduDps.getOemFreeTextField()),
                  this.bus.read(bduDps.getBatteryKeyLockNumber())
               );
               RemoteControlStaticFeatureProperties featureProperties = this.bus.read(brcDps.getRemoteControlStaticFeatureProperties());
               boolean isDualBatUpdateSupported = featureProperties != null && featureProperties.getDualBatterySoftwareUpdate();
               return new IbdToOemPayload(
                  this.settings.get(Setting.RemoteBikeConfigurationSchemaVersion),
                  productionData,
                  List.of(),
                  (Map<ComponentId, ? extends IdentificationData>)configAndIdentification.getSecond(),
                  brcSystemId,
                  bduSystemId,
                  this.bus.read(bduDps.getOemBrandIdentifier()),
                  this.bus.read(bduDps.getOemBrandName()),
                  isDualBatUpdateSupported
               );
            }
         )
         .guard(
            it -> Boolean.TRUE.equals(this.bus.read(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut())),
            it -> new ErrorMessage("Bike was disconnected during read out of data")
         );
   }

   protected Either<ErrorResult, Map<ComponentId, IdentificationData>> getIdentificationDatas() {
      Either<ErrorResult, List<Component>> componentsResult = this.bus.rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsAll());
      if (componentsResult.isLeft()) {
         return Either.left(componentsResult.getLeft());
      }

      EnumMap<ComponentId, IdentificationData> map = new EnumMap<>(ComponentId.class);

      for (Component component : componentsResult.getRight()) {
         Either<ErrorResult, IdentificationData> idResult = this.bikeInformationService.getComponentAdapter(component).getIdentificationData();
         if (idResult.isLeft()) {
            return Either.left(idResult.getLeft());
         }

         IdentificationData id = idResult.getRight();
         if (id.getInBootloader() || id.getPartNumber() == null) {
            LOGGER.error("Component {} is in bootloader or its part number could not be read ({})!", id.getProductCode(), id.getPartNumber());
            return Either.left(new ErrorMessage("Component is in bootloader or its part number could not be read"));
         }

         map.put(RemoteBikeConfigurationService.bikeComponentToComponentId(component), id);
      }

      return Either.right(map);
   }
}
