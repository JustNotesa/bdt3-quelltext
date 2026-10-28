package com.bosch.ebike.diagnostic.base.domain.bike.service.bike;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.RearWheelCircumferenceUserLimits;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.AdditionalBatteryParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.BatteryParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.PrimaryBatteryParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistModeMut;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.Battery1MessageBusWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.BatteryMessageBusWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp2Adapter;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.Instant;
import java.time.InstantSource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class BikeDataParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeDataParticipant.class);
   public static final long KEY_EXCHANGE_DONE_DELAY_MS = 200L;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected Settings settings;
   @Inject
   private PrimaryBatteryParticipant primaryBatteryParticipant;
   @Inject
   private Battery1MessageBusWrapper battery1MessageBusWrapper;
   @Inject
   private AdditionalBatteryParticipant.Provider batteryParticipantProvider;
   @Inject
   InstantSource clock;
   @Inject
   private IbdConfigurationApplier ibdConfigurationApplier;
   @Inject
   private Bes3Bbp2Adapter bbp2Adapter;
   protected final List<BatteryParticipant<? extends Battery>> batteryParticipants = new ArrayList<>();
   @Nullable
   private volatile Instant keyExchangeDoneTimestamp = null;

   public BikeDataParticipant() {
      super(
         Bike.INSTANCE,
         List.of(
            Bike.INSTANCE.getDataPoints().getID(),
            Bike.INSTANCE.getDataPoints().getMainUseCase(),
            Bike.INSTANCE.getDataPoints().getCurrentUseCases(),
            Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()
         )
      );
   }

   @Override
   protected void doInit() {
      this.registerBatteriesMethods();
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getGetBikeComponents(), this::getBikeComponents);
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication(), this::getConnectedBikeComponentsInApplication);
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInBootloader(), this::getConnectedBikeComponentsInBootloader);
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsAll(), this::getConnectedBikeComponentsAll);
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getReadOemConfiguration(), this::readOemConfiguration);
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getReadOemConfigurationToExisting(), this::readOemConfigurationToExisting);
      this.registerMethod(Bike.INSTANCE.getMethods().getReadIbdConfiguration(), this::readIbdConfiguration);
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getConfigureBike(), this::configureBike);
      this.registerThrowingMethodWrapped(Bike.INSTANCE.getMethods().getSetMainUseCaseAndWait(), this::setMainUseCaseAndWait);
      this.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getBikeId(), (java.util.function.Consumer<java.util.UUID>) it -> this.update(Bike.INSTANCE.getDataPoints().getID(), it));
      this.update(Bike.INSTANCE.getDataPoints().getMainUseCase(), MainUseCase.START_CENTER);
      this.subscribeToDataPointAndRead(Bike.INSTANCE.getDataPoints().getMainUseCase(), (java.util.function.Consumer) discard -> this.updateCurrentUseCases());
      this.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getKeyExchangePending(), this::updateKeyExchangePending);
      this.subscribeToComponentReadOut(RemoteControl.INSTANCE);
      this.subscribeToComponentReadOut(DriveUnit.INSTANCE);
      this.subscribeToComponentReadOut(HeadUnit.INSTANCE);
      this.subscribeToComponentReadOut(AntiLockBrakeSystem.INSTANCE);
      this.subscribeToComponentReadOut(ConnectModule.INSTANCE);
      this.subscribeToIssuesReadOut(RemoteControl.INSTANCE);
      this.subscribeToIssuesReadOut(DriveUnit.INSTANCE);
      this.subscribeToIssuesReadOut(HeadUnit.INSTANCE);
      this.subscribeToIssuesReadOut(AntiLockBrakeSystem.INSTANCE);
      this.subscribeToIssuesReadOut(ConnectModule.INSTANCE);
      this.addBattery(this.primaryBatteryParticipant);
      this.addBattery2(this.battery1MessageBusWrapper);
   }

   @Override
   public void shutdown() {
      super.shutdown();
      this.batteryParticipants.forEach(Initializable::shutdown);
   }

   private void updateCurrentUseCases() {
      HashSet<MainUseCase> useCases = new HashSet<>();
      MainUseCase explicitUseCase = this.readOwn(Bike.INSTANCE.getDataPoints().getMainUseCase());
      if (explicitUseCase != null) {
         useCases.add(explicitUseCase);
      }

      Set<MainUseCase> oldUseCases = this.readOwn(Bike.INSTANCE.getDataPoints().getCurrentUseCases());
      if (!useCases.equals(oldUseCases)) {
         LOGGER.info("Switched use cases: {}", useCases);
         this.update(Bike.INSTANCE.getDataPoints().getCurrentUseCases(), useCases);
      }
   }

   protected final List<Component> getBikeComponents(@NotNull Unit unit) {
      ArrayList<Component> components = new ArrayList<>();
      components.add(RemoteControl.INSTANCE);
      components.add(DriveUnit.INSTANCE);
      this.addBatteryToComponents(components);
      RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
      boolean bhuSeenAtLeastOnce = Boolean.TRUE.equals(this.bus.read(brcDps.getHeadUnitAvailableAtSomePoint()))
         || Boolean.TRUE.equals(this.bus.read(brcDps.getHeadUnitAvailable()))
         || Boolean.TRUE.equals(this.bus.read(brcDps.getHeadUnitInBootloaderAvailable()));
      boolean basAssembledOrConnected = Boolean.TRUE.equals(this.bus.read(brcDps.getAntiLockBrakeSystemAvailable()))
         || Boolean.TRUE.equals(this.bus.read(brcDps.getAntiLockBrakeSystemInBootloaderAvailable()))
         || Boolean.TRUE.equals(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getFrontAntiLockBrakeSystemAssembled()));
      boolean bcmAvailableAtLeastOnce = Boolean.TRUE.equals(this.bus.read(brcDps.getConnectModuleAvailableAtSomePoint()))
         || Boolean.TRUE.equals(this.bus.read(brcDps.getConnectModuleAvailable()))
         || Boolean.TRUE.equals(this.bus.read(brcDps.getConnectModuleInBootloaderAvailable()));
      if (bhuSeenAtLeastOnce) {
         components.add(HeadUnit.INSTANCE);
      }

      if (basAssembledOrConnected) {
         components.add(AntiLockBrakeSystem.INSTANCE);
      }

      if (bcmAvailableAtLeastOnce) {
         components.add(ConnectModule.INSTANCE);
      }

      return components;
   }

   private void addBatteryToComponents(ArrayList<Component> components) {
      int batteryCount = 1;
      if (Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBattery2Available()))
         || Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBattery2InBootloaderAvailable()))) {
         batteryCount = 2;
      }

      Integer maximumBatteries = Objects.requireNonNullElse(
         this.bus.read(RemoteControl.INSTANCE.getDataPoints().getMaximumBatteriesAvailableAtSomePoint()), batteryCount
      );
      this.batteryParticipants.stream().map(ProductParticipant::getBaseAddressBook).limit(Math.max(1, maximumBatteries)).forEach(components::add);
   }

   protected final List<Component> getConnectedBikeComponentsInApplication(@NotNull Unit unit) {
      return this.getBikeComponents(unit)
         .stream()
         .filter(it -> this.bus.read(it.getDataPoints().getConnectedState()) == EConnectedState.APPLICATION)
         .collect(Collectors.toList());
   }

   protected final List<Component> getConnectedBikeComponentsInBootloader(@NotNull Unit unit) {
      return this.getBikeComponents(unit)
         .stream()
         .filter(it -> this.bus.read(it.getDataPoints().getConnectedState()) == EConnectedState.BOOTLOADER)
         .collect(Collectors.toList());
   }

   protected final List<Component> getConnectedBikeComponentsAll(@NotNull Unit unit) {
      return this.getBikeComponents(unit)
         .stream()
         .filter(it -> EConnectedState.isConnected(this.bus.read(it.getDataPoints().getConnectedState())))
         .collect(Collectors.toList());
   }

   protected final void registerBatteriesMethods() {
      this.registerMethodWrapped(Bike.INSTANCE.getMethods().getGetBatteries(), this::getBatteries);
   }

   protected final List<Battery> getBatteries(@NotNull Unit unit) {
      return this.batteryParticipants.stream().sequential().map(ProductParticipant::getBaseAddressBook).collect(Collectors.toList());
   }

   private void addBattery2(BatteryMessageBusWrapper messageBusWrapper) {
      AdditionalBatteryParticipant batteryParticipant = this.batteryParticipantProvider
         .get(Components.INSTANCE.Battery(1), messageBusWrapper, this.bbp2Adapter);
      this.addBattery(batteryParticipant);
   }

   private void addBattery(BatteryParticipant<? extends Battery> batteryParticipant) {
      this.batteryParticipants.add(batteryParticipant);
      batteryParticipant.init();
      this.subscribeToComponentReadOut(batteryParticipant.getBaseAddressBook());
      this.subscribeToIssuesReadOut(batteryParticipant.getBaseAddressBook());
   }

   @Deprecated
   protected ConfigurationData readOemConfiguration(Unit unit) {
      ConfigurationData data = new ConfigurationData();
      return this.readOemConfigurationToExisting(data);
   }

   protected ConfigurationData readOemConfigurationToExisting(ConfigurationData data) {
      data.setDisplayLanguage(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getLanguage()));
      data.setTimeFormat(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getTimeFormat()));
      data.setLengthUnit(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getUnits()));
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      data.setConnectModuleReadiness(this.getConnectModuleReadiness());
      Double maximumGearRatioInt = this.bus.read(bduDps.getMaximumGearRatio());
      if (maximumGearRatioInt != null) {
         data.setMaxGearTransmissionRatio(maximumGearRatioInt);
      }

      OemSpeedSourceConfiguration speedSources = this.bus.read(bduDps.getOemSpeedSourceConfiguration());
      if (speedSources != null) {
         data.setSpeedSource(speedSources.getOemSpeedSource());
         data.setSecondSpeedSource(speedSources.getOemSecondSpeedSource());
      }

      data.setBikeCategory(this.bus.read(bduDps.getBikeCategory()));
      if (Objects.nonNull(data.getBikeCategory())) {
         data.setBikeCategoryChecksum(Bike.INSTANCE.calculateBikeCategoryChecksum(data.getBikeCategory()));
      }

      IdentifierAvailableApplication regioSpeedApplication = this.bus.read(bduDps.getRegioSpeedApplicationAvailable());
      if (regioSpeedApplication != null) {
         data.setRegioSpeedId(regioSpeedApplication.getConfigId().getValue());
      }

      IdentifierAvailableApplication gearshiftApplication = this.bus.read(bduDps.getGearshiftApplicationAvailable());
      if (gearshiftApplication != null) {
         data.setGearshiftTypeId(gearshiftApplication.getConfigId().getValue());
      }

      this.readLightConfigurationValues(data, bduDps);
      data.setProductionSite(this.bus.read(bduDps.getOemManufacturingLocation()));
      data.setRearWheelCircumferenceOem(this.bus.read(bduDps.getRearWheelCircumferenceOem()));
      if (Objects.nonNull(data.getRearWheelCircumferenceOem())) {
         data.setRearWheelCircumferenceChecksum(Bike.INSTANCE.calculateRearWheelCircumferenceChecksum(data.getRearWheelCircumferenceOem()));
      }

      IdentifierAvailableApplication productApplication = this.bus.read(bduDps.getProductApplicationAvailable());
      if (productApplication != null) {
         data.setProductApplicationId(productApplication.getConfigId().getValue());
      }

      Set<IbdAssistMode> allAssistModes = Objects.requireNonNullElseGet(
         this.bus.read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation()), HashSet::new
      );
      data.setAssistModes(allAssistModes.stream().map(bikeAssistMode -> {
         AssistModeData result = new AssistModeData();
         result.setName(bikeAssistMode.getLongName());
         result.setIdInProductionContainer(bikeAssistMode.getId());
         result.setShortName(bikeAssistMode.getShortName());
         result.setStrength(bikeAssistMode.getStrength());
         result.setVersion(bikeAssistMode.getVersion());
         result.setAvailableOnBike(true);
         result.setAvailableOnBrc(bikeAssistMode.getActive());
         return result;
      }).collect(Collectors.toSet()));
      data.setAssistModesConfigurableIbd(Boolean.FALSE.equals(this.bus.read(bduDps.getAddingAssistModesLocked())));
      this.readPortConfigurationValues(data, bduDps);
      AntiLockBrakeSystem absDps = AntiLockBrakeSystem.INSTANCE;
      data.setAbsCalibration(this.bus.read(absDps.getDataPoints().getAbsCalibrationType()));
      if (Objects.nonNull(data.getAbsCalibration())) {
         data.setAbsCalibrationChecksum(Bike.INSTANCE.getChecksum(data.getAbsCalibration()));
      }

      data.setFrontBrakeDiscCalliper(this.bus.read(absDps.getDataPoints().getFrontBrakeFoundation()));
      if (Objects.nonNull(data.getFrontBrakeDiscCalliper())) {
         data.setFrontBrakeDiscCalliperChecksum(Bike.INSTANCE.getChecksum(data.getFrontBrakeDiscCalliper()));
      }

      data.setFrontBrakeDiscDiameter(this.bus.read(absDps.getDataPoints().getFrontBrakeDiscSize()));
      if (Objects.nonNull(data.getFrontBrakeDiscDiameter())) {
         data.setFrontBrakeDiscDiameterChecksum(Bike.INSTANCE.getChecksum(data.getFrontBrakeDiscDiameter().shortValue()));
      }

      data.setFrontWheelCircumference(this.bus.read(absDps.getDataPoints().getFrontWheelCircumference()));
      if (Objects.nonNull(data.getFrontWheelCircumference())) {
         data.setFrontWheelCircumferenceChecksum(Bike.INSTANCE.calculateFrontWheelCircumferenceChecksum(data.getFrontWheelCircumference()));
      }

      data.setAbsBuiltIn(this.bus.read(bduDps.getFrontAntiLockBrakeSystemAssembled()));
      data.setBrakeHoseLengthFromCaliper(this.bus.read(absDps.getDataPoints().getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper()));
      if (data.getBrakeHoseLengthFromCaliper() != null) {
         data.setBrakeHoseLengthFromCaliperChecksum(Bike.INSTANCE.getChecksum(data.getBrakeHoseLengthFromCaliper().shortValue()));
      }

      data.setBrakeHoseLengthFromMasterCylinder(this.bus.read(absDps.getDataPoints().getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem()));
      if (data.getBrakeHoseLengthFromMasterCylinder() != null) {
         data.setBrakeHoseLengthFromMasterCylinderChecksum(Bike.INSTANCE.getChecksum(data.getBrakeHoseLengthFromMasterCylinder().shortValue()));
      }

      data.setRangeExtenderReadiness(Boolean.TRUE.equals(this.bus.read(bduDps.getRangeExtenderReady())));
      Optional.ofNullable(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBleDevices())).ifPresent(bleDevices -> {
         data.setNumberOfBleDevices((short)bleDevices.size());
         data.setConnectBleDevices(!bleDevices.isEmpty());
      });
      return data;
   }

   private void readPortConfigurationValues(ConfigurationData data, DriveUnitDataPoints bduDps) {
      if (Bike.hasMultiPurposePort(this.bus.read(bduDps.getProductCode()))) {
         OemMultiPurposePortConfiguration oemMppConfig = this.bus.read(bduDps.getOemMultiPurposePortConfiguration());
         MultiPurposePortConfigurationEnum multiPurposePortStatus = this.bus.read(bduDps.getMultiPurposePortStatus());
         data.setMultiPurposePortConfigurableIbd(oemMppConfig == null || oemMppConfig.getMultiPurposePortConfigurableByIbd());
         data.setMultiPurposePortStatus(MultiPurposePortStatus.of(multiPurposePortStatus));
      } else {
         OemPortConfiguration oemPortConfig = this.bus.read(bduDps.getOemPortConfiguration());
         Boolean highPowerPortActive = this.bus.read(bduDps.getHighPowerPortActive());
         Boolean lowPowerPortActive = this.bus.read(bduDps.getLowPowerPortActive());
         data.setHighPowerPortStatus(PowerPortStatus.of(highPowerPortActive));
         data.setLowPowerPortStatus(PowerPortStatus.of(lowPowerPortActive));
         if (oemPortConfig != null) {
            data.setHighPowerPortConfigurableIbd(oemPortConfig.getHighPowerPortConfigurableByIbd());
            data.setLowPowerPortConfigurableIbd(oemPortConfig.getLowPowerPortConfigurableByIbd());
         }
      }
   }

   private void readLightConfigurationValues(ConfigurationData data, DriveUnitDataPoints bduDps) {
      BikeLightConfigurationOem bikeLightConfigurationOem = this.bus.read(bduDps.getBikeLightConfigurationOem());
      if (bikeLightConfigurationOem != null) {
         data.setLightStatus(bikeLightConfigurationOem.getBikeLightConfiguration());
         data.setLightConfigurableIbd(bikeLightConfigurationOem.getBikeLightConfigurable());
      }

      BikeLightConfigurationEnum bikeLightConfiguration = this.bus.read(bduDps.getBikeLightConfiguration());
      if (bikeLightConfiguration != null) {
         data.setLightStatus(bikeLightConfiguration);
      }

      if (bikeLightConfigurationOem != null && bikeLightConfigurationOem.getBikeLightConfigurable()) {
         Boolean bikeLightAvailable = this.bus.read(bduDps.getBikeLightAvailable());
         if (bikeLightAvailable != null) {
            data.setLightAttached(bikeLightAvailable);
         } else {
            data.setLightAttached(false);
            data.setLightStatus(null);
         }
      } else {
         data.setLightAttached(data.getLightStatus() != BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF);
      }

      Double bikeLightPower = this.bus.read(bduDps.getBikeLightPower());
      if (bikeLightPower != null) {
         data.setLightPower(bikeLightPower);
      }
   }

   @NotNull
   private EConnectModuleReadiness getConnectModuleReadiness() {
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      boolean cmReady = Boolean.TRUE.equals(this.bus.read(bduDps.getConnectModuleReady()));
      EConnectedState cmConnectedState = this.bus.read(ConnectModule.INSTANCE.getDataPoints().getConnectedState());
      boolean cmConnected = EConnectedState.APPLICATION == cmConnectedState || EConnectedState.BOOTLOADER == cmConnectedState;
      return EConnectModuleReadiness.fromBooleans(cmReady, cmConnected);
   }

   protected Either<ErrorResult, BikeConfigurationData> readIbdConfiguration(Unit unit) {
      BikeConfigurationData data = new BikeConfigurationData();
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
      this.readIbdPowerPortConfiguration(data);
      this.readIbdLightConfiguration(data);
      data.setDisplayLanguage(this.bus.read(brcDps.getLanguage()));
      data.setTimeFormat(this.bus.read(brcDps.getTimeFormat()));
      data.setLengthUnit(this.bus.read(brcDps.getUnits()));
      data.setConnectModuleReadiness(this.getConnectModuleReadiness());
      data.setBikeId(this.bus.read(brcDps.getBikeId()));
      data.setOemBikeId(this.bus.read(duDps.getOemBikeId()));
      IdentifierAvailableApplication productApplication = this.bus.read(duDps.getProductApplicationAvailable());
      if (productApplication != null) {
         data.setProductLine(productApplication.getName());
         data.setProductApplicationId(productApplication.getConfigId().getValue());
      } else {
         data.setProductLine(null);
         data.setProductApplicationId(null);
      }

      data.setBikeCategory(this.bus.read(duDps.getBikeCategory()));
      data.setGearshiftType(this.bus.read(duDps.getGearshiftApplicationAvailable()));
      data.setMaxGearRatio(this.bus.read(duDps.getMaximumGearRatio()));
      data.setRearWheelCircumferenceOem(this.bus.read(duDps.getRearWheelCircumferenceOem()));
      data.setMaxSpeed(this.bus.read(duDps.getRegioSpeedApplicationAvailable()));
      data.setSpeedSource(this.bus.read(duDps.getSpeedSource()));
      OemSpeedSourceConfiguration oemSpeedSourceConfiguration = this.bus.read(duDps.getOemSpeedSourceConfiguration());
      if (oemSpeedSourceConfiguration != null) {
         data.setSecondSpeedSource(oemSpeedSourceConfiguration.getOemSecondSpeedSource());
      }

      data.setBatteryKeyLockNumber(this.bus.read(duDps.getBatteryKeyLockNumber()));
      WalkAssistConfigurationOem walkAssistConfigurationOem = this.bus.read(duDps.getWalkAssistConfigurationOem());
      if (walkAssistConfigurationOem != null && walkAssistConfigurationOem.hasWalkAssistConfiguration()) {
         WalkAssistConfiguration walkAssistConfiguration = walkAssistConfigurationOem.getWalkAssistConfiguration();
         data.setWalkAssistanceAllowed(walkAssistConfigurationOem.getWalkAssistConfigurable());
         data.setWalkAssistanceMaximumSpeed(walkAssistConfiguration.getMaximumSpeed() * 0.01);
         data.setWalkAssistanceEnabled(walkAssistConfiguration.getEnabled());
      } else {
         data.setWalkAssistanceAllowed(null);
         data.setWalkAssistanceMaximumSpeed(null);
         data.setWalkAssistanceEnabled(null);
      }

      WalkAssistConfiguration walkAssistConfigurationIbd = this.bus.read(duDps.getWalkAssistConfiguration());
      if (walkAssistConfigurationIbd != null) {
         data.setWalkAssistanceEnabled(walkAssistConfigurationIbd.getEnabled());
         data.setWalkAssistanceSpeed(walkAssistConfigurationIbd.getMaximumSpeed() * 0.01);
      } else {
         data.setWalkAssistanceAllowed(null);
      }

      data.setCurAdjustedWheelCircumference(this.bus.read(duDps.getRearWheelCircumferenceUser()));
      RearWheelCircumferenceUserLimits limits = this.bus.read(duDps.getRearWheelCircumferenceUserLimits());
      if (limits != null) {
         data.setMinAdjustedWheelCircumference(limits.getMinimumCircumference() * 0.1);
         data.setMaxAdjustedWheelCircumference(limits.getMaximumCircumference() * 0.1);
      } else {
         data.setMinAdjustedWheelCircumference(null);
         data.setMaxAdjustedWheelCircumference(null);
      }

      data.setStartupAssistMode(this.bus.read(duDps.getStartAssistModeConfiguration()));
      StartAssistModeConfigurationOem startAssistModeConfigurationOem = this.bus.read(duDps.getStartAssistModeConfigurationOem());
      if (startAssistModeConfigurationOem != null) {
         data.setStartupAssistModeConfigurable(startAssistModeConfigurationOem.getStartAssistModePositionConfigurable());
      } else {
         data.setStartupAssistModeConfigurable(null);
      }

      Set<IbdAssistMode> assistModes = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation());
      if (assistModes != null) {
         data.getAssistModes().addAll(assistModes.stream().map(IbdAssistModeMut::new).collect(Collectors.toSet()));
      }

      return Either.right(data);
   }

   private void readIbdPowerPortConfiguration(BikeConfigurationData data) {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      String bduProductCode = this.bus.read(duDps.getProductCode());
      data.setBduProductCode(bduProductCode);
      if (Bike.hasMultiPurposePort(bduProductCode)) {
         data.setMultiPurposePortStatus(MultiPurposePortStatus.of(this.bus.read(duDps.getMultiPurposePortStatus())));
         OemMultiPurposePortConfiguration portConfiguration = this.bus.read(duDps.getOemMultiPurposePortConfiguration());
         if (portConfiguration != null) {
            data.setMultiPurposePortConfigurableIbd(portConfiguration.getMultiPurposePortConfigurableByIbd());
         } else {
            data.setMultiPurposePortConfigurableIbd(null);
         }
      } else {
         Boolean lowerPowerPortActive = this.bus.read(duDps.getLowPowerPortActive());
         Boolean highPowerPortActive = this.bus.read(duDps.getHighPowerPortActive());
         data.setLowPowerPortStatus(lowerPowerPortActive != null ? PowerPortStatus.of(lowerPowerPortActive) : null);
         data.setHighPowerPortStatus(highPowerPortActive != null ? PowerPortStatus.of(highPowerPortActive) : null);
         OemPortConfiguration portConfiguration = this.bus.read(duDps.getOemPortConfiguration());
         if (portConfiguration != null) {
            data.setLowPowerPortConfigurableIbd(portConfiguration.getLowPowerPortConfigurableByIbd());
            data.setHighPowerPortConfigurableIbd(portConfiguration.getHighPowerPortConfigurableByIbd());
         } else {
            data.setLowPowerPortConfigurableIbd(null);
            data.setHighPowerPortConfigurableIbd(null);
         }
      }
   }

   private void readIbdLightConfiguration(BikeConfigurationData data) {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      data.setLightAttached(this.bus.read(duDps.getBikeLightAvailable()));
      data.setLightStatus(this.bus.read(duDps.getBikeLightConfiguration()));
      data.setLightPower(this.bus.read(duDps.getBikeLightPower()));
      BikeLightConfigurationOem lightConfiguration = this.bus.read(duDps.getBikeLightConfigurationOem());
      if (lightConfiguration != null) {
         data.setLightConfigurableIbd(lightConfiguration.getBikeLightConfigurable());
      } else {
         data.setLightConfigurableIbd(null);
      }
   }

   protected SubscribableProgress configureBike(BikeConfigurationData config) {
      return this.ibdConfigurationApplier.configureBike(config);
   }

   private void subscribeToComponentReadOut(Component c) {
      this.subscribeToDataPoint(c.getDataPoints().getComponentConnectedAndFullyReadOut(), (java.util.function.Consumer) specificComponentIsDone -> this.updateBikeConnectedAndReadOut());
   }

   private void updateKeyExchangePending(Boolean keyExchangePending) {
      synchronized (RemoteControl.INSTANCE.getDataPoints().getKeyExchangePending()) {
         boolean keyExchangeDone = !Boolean.TRUE.equals(keyExchangePending);
         if (keyExchangeDone) {
            this.keyExchangeDoneTimestamp = this.clock.instant();
            this.taskFactory.create(this::updateBikeConnectedAndReadOut).executeWithDelay(200L);
         } else {
            this.keyExchangeDoneTimestamp = null;
            this.updateBikeConnectedAndReadOut();
         }
      }
   }

   private void updateBikeConnectedAndReadOut() {
      boolean allComponentsDone = EConnectedState.isConnected(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectedState()))
         && this.getConnectedBikeComponentsInApplication(Unit.INSTANCE)
            .stream()
            .map(c1 -> this.bus.read(c1.getDataPoints().getComponentConnectedAndFullyReadOut()))
            .allMatch(Boolean.TRUE::equals);
      boolean keyExchangeDone;
      synchronized (RemoteControl.INSTANCE.getDataPoints().getKeyExchangePending()) {
         Instant keyExchangeDoneTimestampCopy = this.keyExchangeDoneTimestamp;
         keyExchangeDone = keyExchangeDoneTimestampCopy != null && !this.clock.instant().isBefore(keyExchangeDoneTimestampCopy.plusMillis(200L));
      }

      synchronized (Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()) {
         LOGGER.debug(">>>> {} | {}", allComponentsDone, keyExchangeDone);
         this.update(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), allComponentsDone && keyExchangeDone);
      }
   }

   private void subscribeToIssuesReadOut(Component c) {
      this.subscribeToDataPoint(
         c.getDataPoints().getIssuesReadOut(),
         (java.util.function.Consumer) issuesReadOut -> this.update(
            Bike.INSTANCE.getDataPoints().getAllIssuesReadOut(),
            EConnectedState.isConnected(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectedState()))
               && this.getConnectedBikeComponentsInApplication(Unit.INSTANCE)
                  .stream()
                  .map(c1 -> this.bus.read(c1.getDataPoints().getIssuesReadOut()))
                  .allMatch(Boolean.TRUE::equals)
         )
      );
   }

   private Unit setMainUseCaseAndWait(MainUseCase useCase) throws InterruptedException, ExecutionException, TimeoutException {
      int timeout = 50;
      this.update(Bike.INSTANCE.getDataPoints().getMainUseCase(), useCase);
      ParticipantMixin mixin = new ParticipantMixin(this.bus);
      mixin.init();
      CompletableFuture<Unit> future = new CompletableFuture<>();
      mixin.subscribeToDataPointAndRead(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), finished -> {
         if (Boolean.TRUE.equals(finished)) {
            mixin.unsubscribeAllFromDataPoint(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut());
            this.bus.removeParticipant(mixin);
            future.complete(Unit.INSTANCE);
         }
      });
      return future.get(timeout, TimeUnit.SECONDS);
   }
}
