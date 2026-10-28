package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.ArrayOf8Uint32;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationData;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleCentralScanFilters;
import com.bosch.ebike.bes3.messagebus.DeviceInformation;
import com.bosch.ebike.bes3.messagebus.DeviceInformationNullable;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.EShiftAvailable;
import com.bosch.ebike.bes3.messagebus.InstallConfigurationContainersReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.Language;
import com.bosch.ebike.bes3.messagebus.LcdTestModeEnumMessage;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumMessage;
import com.bosch.ebike.bes3.messagebus.String35Message;
import com.bosch.ebike.bes3.messagebus.String36Message;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumMessage;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor1000Message;
import com.bosch.ebike.bes3.messagebus.Uint32NormFactor1000Message;
import com.bosch.ebike.bes3.messagebus.UnitEnumMessage;
import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ble.BleDeviceParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ble.BoschBleDeviceParticipant;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.RemoteControlProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyDeviceInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.MiniRemote;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlEvents;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.MessageBusConversionsKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.RemoteControlMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService.MessageBusError;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.Brc.DataPoints.BrcBootloaders;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.Brc.DataPoints.BrcCount;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.Brc.DataPoints.BrcCountApplication;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.google.inject.Inject;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import kotlin.ExperimentalUnsignedTypes;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ExperimentalUnsignedTypes
public class RemoteControlParticipant extends ComponentParticipant<RemoteControl> {
   private static final Logger LOGGER = LoggerFactory.getLogger(RemoteControlParticipant.class);
   private static final long DELAY_UPDATE_DELAYED_DATAPOINTS = 5000L;
   private static final int MAX_TRY_DELAYED_UPDATE = 5;
   private static final DataPoint<Map<Integer, BleDeviceParticipant>> BLE_DEVICE_PARTICIPANTS = new DataPoint<Map<Integer, BleDeviceParticipant>>() {
      @NotNull
      @Override
      public URI getBaseAddress() {
         return RemoteControl.INSTANCE.getBase().resolve("BleDeviceParticipants/");
      }
   };
   private static final DataPoint<Boolean> CAN_E_SHIFT_AVAILABLE = new DataPoint<Boolean>() {
      @NotNull
      @Override
      public URI getBaseAddress() {
         return RemoteControl.INSTANCE.getBase().resolve("EShiftAvailable/");
      }
   };
   private static final BikeDataPoint<DeviceInformationNullable> CAN_E_SHIFT_DEVICE_INFORMATION = new BikeDataPoint<DeviceInformationNullable>() {
      @NotNull
      @Override
      public URI getBaseAddress() {
         return RemoteControl.INSTANCE.getBase().resolve("CanEShiftDeviceInformation/");
      }
   };
   @Inject
   private RemoteControlMessageBusWrapper messageBusWrapper;
   @Inject
   private BleDeviceParticipant.Provider bleDeviceParticipantProvider;
   @Inject
   private BoschBleDeviceParticipant.Provider boschBleDeviceParticipantProvider;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private Bes3BrcAdapter brcAdapter;

   @Inject
   public RemoteControlParticipant(ComponentAddresses componentAddresses) {
      super(RemoteControl.INSTANCE, List.of(), RemoteControlProductCodeTypeVariantMapper.INSTANCE, componentAddresses);
   }

   @NotNull
   public RemoteControlMessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerGeneralDataPoints();
      this.registerBootloaderAndManifestDataPoints();
      this.registerRootCertificateDataPoints();
      this.registerSwUpdateDataPoints();
      this.registerDriveUnitDataPoints();
      this.registerBatteryDataPoints();
      this.registerHeadUnitDataPoints();
      this.registerConnectModuleDataPoints();
      this.registerAntiLockDataPoints();
      this.registerConfigurationDataPoints();
      this.registerGeneralSettingsDataPoints();
      this.registerTimeDataPoints();
      this.registerBleDataPoints();
      this.registerSystemDiagnosisDataPoints();
      this.registerServiceDataPoints();
      this.registerMiniRemoteDataPoints();
      this.registerMethodDeviceIdentifier();
      this.registerCanEShiftDataPoints();
      this.subscribeToUsbConnectionChanges();
   }

   private void registerCanEShiftDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerDataPoint(
         this.getBaseAddressBook().getDataPoints().getCanEShiftDeviceInfo(), new ThirdPartyDeviceInfo(false, false, null, null, null, null, null)
      );
      this.registerBikeDataPoint(true, true, CAN_E_SHIFT_AVAILABLE, mb.getEShiftAvailable(), EShiftAvailable::getCan);
      this.registerBikeDataPoint(true, true, dps.getEShiftAvailableAtSomePoint(), mb.getEShiftAvailableAtSomePoint());
      this.registerBikeDataPoint(false, false, CAN_E_SHIFT_DEVICE_INFORMATION, mb.getCanEShiftDeviceInformation());
      this.subscribeToDataPointAndRead(
         dps.getEShiftAvailableAtSomePoint(),
         (java.util.function.Consumer<com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint>) isEShiftAvailableAtSomePoint -> this.modify(
            dps.getCanEShiftDeviceInfo(),
            canEShiftDeviceInfo -> canEShiftDeviceInfo.setIsAvailableAtSomePoint(isEShiftAvailableAtSomePoint != null && isEShiftAvailableAtSomePoint.getCan())
         )
      );
      this.subscribeToDataPointAndRead(
         CAN_E_SHIFT_AVAILABLE,
         isEShiftAvailable -> {
            this.modify(dps.getCanEShiftDeviceInfo(), canEShiftDeviceInfo -> canEShiftDeviceInfo.setIsConnected(Boolean.TRUE.equals(isEShiftAvailable)));
            if (Boolean.TRUE.equals(isEShiftAvailable)) {
               CompletableFuture<Either<ErrorResult, DeviceInformationNullable>> readDeviceInfoFuture = this.readOwnBikeDataPoint(
                  false, CAN_E_SHIFT_DEVICE_INFORMATION
               );
               readDeviceInfoFuture.whenComplete(
                  (deviceInfoEither, throwable) -> deviceInfoEither.guard(
                        DeviceInformationNullable::hasValue, deviceInformationNullable -> InvalidArgument.INSTANCE
                     )
                     .handle(
                        e -> {
                           EitherUtils.log(LOGGER, e, "No information from device received.");
                           this.modify(dps.getCanEShiftDeviceInfo(), newDeviceInfo -> newDeviceInfo.updateDeviceInfo(null, null, null, null, null));
                        },
                        deviceInformationNullable -> {
                           DeviceInformation deviceInfo = deviceInformationNullable.getValue();
                           this.modify(
                              dps.getCanEShiftDeviceInfo(),
                              newDeviceInfo -> newDeviceInfo.updateDeviceInfo(
                                 deviceInfo.getManufacturerName(),
                                 deviceInfo.getProductName(),
                                 SemverUtils.tryParseVersion(deviceInfo.getSoftwareVersion()),
                                 SemverUtils.tryParseVersion(deviceInfo.getHardwareVersion()),
                                 deviceInfo.getSerialNumber()
                              )
                           );
                        }
                     )
               );
            }
         }
      );
   }

   private void registerMethodDeviceIdentifier() {
      this.registerMethod(RemoteControl.INSTANCE.getMethods().getBleIdentifierForDevice(), this::getBleIdentifierForDevice);
   }

   private void registerMiniRemoteDataPoints() {
      this.registerDataPoint(this.getBaseAddressBook().getDataPoints().getConfiguredMiniRemotes(), List.of());
   }

   private void registerServiceDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(dps.getServiceDue(), mb.getServiceDue());
   }

   private void registerBootloaderAndManifestDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      RemoteControlMethods methods = this.getBaseAddressBook().getMethods();
      this.registerBikeRpc(methods.getEnterBootloader(), mb.getEnterBootloader());
      this.registerBikeDataPoint(true, true, dps.getBootloaderErrorStates(), mb.getBootloaderErrorStates());
   }

   private void registerRootCertificateDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(true, true, dps.getRootCertificate(), mb.getRootCertificate());
   }

   private void registerGeneralDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      Set<MainUseCase> everywhereButProduction = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE, MainUseCase.START_CENTER);
      this.registerBikeDataPoint(everywhereButProduction, dps.getBikeId(), mb.getBikeId(), MessageBusConversionsKt::toUuid);
      this.registerBikeDataPoint(true, true, dps.getKeyExchangePending(), mb.getKeyExchangePending());
   }

   private void registerGeneralSettingsDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      Set<MainUseCase> diagnosisAndConfig = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getLanguage(), mb.getLanguage(), Language::getValue, s -> Language.newBuilder().setValue(s).build());
      this.registerBikeDataPoint(
         diagnosisAndConfig, dps.getUnits(), mb.getUnits(), UnitEnumMessage::getValue, e -> UnitEnumMessage.newBuilder().setValue(e).build()
      );
      this.registerBikeDataPoint(diagnosis, dps.getLedBrightnessConfiguration(), mb.getLedBrightnessConfiguration());
      this.registerBikeDataPoint(diagnosis, dps.getAmbientBrightness(), mb.getAmbientBrightness(), Uint32NormFactor1000Message::getValue);
   }

   private void registerTimeDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      Set<MainUseCase> startCenterAndDiagnosis = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.START_CENTER);
      Set<MainUseCase> diagnosisAndConfig = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE);
      Set<MainUseCase> everywhereButProduction = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.START_CENTER, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE);
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getTimeFormat(),
         mb.getTimeFormat(),
         TimeFormatEnumMessage::getValue,
         e -> TimeFormatEnumMessage.newBuilder().setValue(e).build()
      );
      this.registerBikeDataPoint(everywhereButProduction, true, dps.getTimeZone(), mb.getTimeZone());
      this.registerBikeDataPoint(startCenterAndDiagnosis, true, true, dps.getTime(), mb.getTime());
      this.registerBikeDataPoint(startCenterAndDiagnosis, dps.getLastStoredTimeResetNonce(), mb.getLastStoredTimeResetNonce(), ConversionsKt.uintToLong());
   }

   private void registerConfigurationDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      RemoteControlMethods methods = this.getBaseAddressBook().getMethods();
      Set<MainUseCase> forBikeFlashing = Set.of(MainUseCase.PRODUCTION, MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE);
      this.registerBikeDataPoint(
         true, true, dps.getConfigurationContainerDownloadsFinished(), mb.getConfigurationContainerDownloadsFinished(), DownloadStatusEnumMessage::getValue
      );
      this.registerBikeRpc(
         methods.getDownloadConfigurationContainer(),
         mb.getDownloadConfigurationContainer(),
         it -> String36Message.newBuilder().setValue(it).build(),
         DownloadRequestReturnEnumMessage::getValue
      );
      this.registerBikeRpc(methods.getCancelConfigurationContainerDownloads(), mb.getCancelConfigurationContainerDownloads());
      this.registerBikeRpc(
         methods.getInstallConfigurationContainers(),
         mb.getInstallConfigurationContainers(),
         identity(),
         InstallConfigurationContainersReturnEnumMessage::getValue
      );
      this.registerBikeDataPoint(
         forBikeFlashing, dps.getAvailableConfigurationBackupSlots(), mb.getAvailableConfigurationBackupSlots(), ConversionsKt.ubyteToShort()
      );
      this.registerBikeRpc(methods.getStoreConfigurationBackupRecord(), mb.getStoreConfigurationBackupRecord());
      this.registerBikeRpc(methods.getLoadConfigurationBackupRecord(), mb.getLoadConfigurationBackupRecord(), ConversionsKt.shortToUByte(), identity());
      this.registerBikeDataPoint(dps.getRemoteControlStaticFeatureProperties(), mb.getRemoteControlStaticFeatureProperties());
   }

   private void registerAntiLockDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(true, dps.getAntiLockBrakeSystemAvailable(), mb.getAntiLockBrakeSystemAvailable());
      this.registerBikeDataPoint(true, dps.getAntiLockBrakeSystemInBootloaderAvailable(), mb.getAntiLockBrakeSystemInBootloaderAvailable());
      this.registerBikeDataPoint(false, false, dps.getAntiLockBrakeSystemUdsIdentificationData(), mb.getAntiLockBrakeSystemUdsIdentificationData());
   }

   private void registerConnectModuleDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(true, dps.getConnectModuleAvailable(), mb.getConnectModuleAvailable());
      this.registerBikeDataPoint(true, dps.getConnectModuleInBootloaderAvailable(), mb.getConnectModuleInBootloaderAvailable());
      this.registerBikeDataPoint(true, dps.getConnectModuleAvailableAtSomePoint(), mb.getConnectModuleAvailableAtSomePoint());
      this.registerBikeDataPoint(false, false, dps.getConnectModuleUdsIdentificationData(), mb.getConnectModuleUdsIdentificationData());
   }

   private void registerHeadUnitDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(true, dps.getHeadUnitAvailable(), mb.getHeadUnitAvailable());
      this.registerBikeDataPoint(true, dps.getHeadUnitInBootloaderAvailable(), mb.getHeadUnitInBootloaderAvailable());
      this.registerBikeDataPoint(false, false, dps.getHeadUnitUdsIdentificationData(), mb.getHeadUnitUdsIdentificationData());
   }

   private void registerBatteryDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(true, dps.getBattery1Available(), mb.getBattery1Available());
      this.registerBikeDataPoint(true, dps.getBattery1InBootloaderAvailable(), mb.getBattery1InBootloaderAvailable());
      this.registerBikeDataPoint(
         false, this.getBaseAddressBook().getDataPoints().getBattery1UdsIdentificationData(), this.getMessageBusWrapper().getBattery1UdsIdentificationData()
      );
      this.registerBikeDataPoint(true, dps.getBattery2Available(), mb.getBattery2Available());
      this.registerBikeDataPoint(true, dps.getBattery2InBootloaderAvailable(), mb.getBattery2InBootloaderAvailable());
      this.registerBikeDataPoint(
         false, this.getBaseAddressBook().getDataPoints().getBattery2UdsIdentificationData(), this.getMessageBusWrapper().getBattery2UdsIdentificationData()
      );
   }

   private void registerDriveUnitDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(true, dps.getDriveUnitAvailable(), mb.getDriveUnitAvailable());
      this.registerBikeDataPoint(true, dps.getDriveUnitInBootloaderAvailable(), mb.getDriveUnitInBootloaderAvailable());
      this.registerBikeDataPoint(false, false, dps.getDriveUnitUdsIdentificationData(), mb.getDriveUnitUdsIdentificationData());
   }

   private void registerSystemDiagnosisDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      RemoteControlMethods methods = this.getBaseAddressBook().getMethods();
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      Set<MainUseCase> startCenterAndDiagnosis = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.START_CENTER);
      this.registerBikeDataPoint(diagnosis, dps.getInternalBatteryVoltage(), mb.getInternalBatteryVoltage(), Uint16NormFactor1000Message::getValue);
      this.registerBikeDataPoint(
         diagnosis, true, true, dps.getHeadUnitAvailableAtSomePoint(), mb.getHeadUnitAvailableAtSomePoint(), Boolean.TRUE::equals, identity()
      );
      this.registerBikeDataPoint(
         Set.of(),
         true,
         true,
         dps.getMaximumBatteriesAvailableAtSomePoint(),
         mb.getMaximumBatteriesAvailableAtSomePoint(),
         ConversionsKt.ubyteToInt(),
         ConversionsKt.intToUbyte()
      );
      this.registerBikeDataPoint(diagnosis, true, true, dps.getSystemLocked(), mb.getSystemLocked());
      this.registerBikeDataPoint(diagnosis, dps.getSystemLockFeatureEnabled(), mb.getSystemLockFeatureEnabled());
      this.registerBikeRpc(methods.getSimulateButtonEvent(), mb.getSimulateButtonEvent());
      this.registerBikeEvent(this.getBaseAddressBook().getEvents().getButtonEvent(), this.getMessageBusWrapper().getButtonEvent());
      this.registerBikeDataPoint(diagnosis, dps.getButtonEventsEnabled(), mb.getButtonEventsEnabled(), identity(), identity());
      this.registerBikeDataPoint(
         diagnosis,
         dps.getLedColors(),
         mb.getLedColors(),
         ArrayOf8Uint32::getValueList,
         integers -> ArrayOf8Uint32.newBuilder().addAllValue((Iterable<? extends Integer>)integers).build()
      );
      this.registerBikeDataPoint(diagnosis, dps.getLedTestModeEnabled(), mb.getLedTestModeEnabled(), identity(), identity());
      this.registerBikeDataPoint(
         diagnosis,
         dps.getLcdTestMode(),
         mb.getLcdTestMode(),
         LcdTestModeEnumMessage::getValue,
         value -> LcdTestModeEnumMessage.newBuilder().setValue(value).build()
      );
      this.registerBikeDataPoint(diagnosis, true, true, dps.getAmbientBrightness(), mb.getAmbientBrightness(), Uint32NormFactor1000Message::getValue);
      this.registerBikeDataPoint(diagnosis, dps.getPressedButtons(), mb.getPressedButtons());
      this.registerBikeDataPoint(startCenterAndDiagnosis, true, true, dps.getSiLaLedEnabled(), mb.getSiLaLedEnabled());
      this.registerBikeDataPoint(diagnosis, dps.getFeaturePropertiesRelease1(), mb.getRemoteControlFeaturePropertiesRelease1());
      this.registerBikeDataPoint(diagnosis, dps.getFeaturePropertiesRelease2(), mb.getRemoteControlFeaturePropertiesRelease2());
   }

   private void registerSwUpdateDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      RemoteControlMethods methods = this.getBaseAddressBook().getMethods();
      this.registerBikeDataPoint(
         true, true, dps.getSoftwareUpdateDownloadsFinished(), mb.getSoftwareUpdateDownloadsFinished(), DownloadStatusEnumMessage::getValue
      );
      this.registerBikeDataPoint(
         true,
         true,
         dps.getSoftwareUpdateAvailableForInstallation(),
         mb.getSoftwareUpdateAvailableForInstallation(),
         SoftwareUpdateAvailableForInstallationEnumMessage::getValue
      );
      this.registerBikeDataPoint(true, dps.getSoftwareUpdateStatus(), mb.getSoftwareUpdateStatus());
      this.registerBikeRpc(
         methods.getDownloadSoftwareUpdateManifest(),
         mb.getDownloadSoftwareUpdateManifest(),
         it -> String35Message.newBuilder().setValue(it).build(),
         DownloadRequestReturnEnumMessage::getValue
      );
      this.registerBikeRpc(methods.getCancelSoftwareUpdateDownloads(), mb.getCancelSoftwareUpdateDownloads());
      this.registerBikeRpc(methods.getInstallSoftwareUpdate(), mb.getInstallSoftwareUpdate(), identity(), InstallSoftwareUpdateReturnEnumMessage::getValue);
      this.registerBikeRpc(methods.getOverwriteSoftwareUpdateFinalizeBehaviour(), mb.getOverwriteSoftwareUpdateFinalizeBehaviour());
   }

   private void registerBleDataPoints() {
      RemoteControlMessageBusWrapper mb = this.getMessageBusWrapper();
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      RemoteControlEvents events = this.getBaseAddressBook().getEvents();
      RemoteControlMethods methods = this.getBaseAddressBook().getMethods();
      Set<MainUseCase> disabled = Set.of(MainUseCase.DISABLED);
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      this.registerDataPoint(BLE_DEVICE_PARTICIPANTS, new HashMap<>());
      this.registerDataPoint(dps.getBleDevices(), List.of());
      this.registerBikeDataPoint(
         true,
         true,
         dps.getBleCentralDatabase(),
         mb.getBleCentralDatabase(),
         db -> db.getValueList().stream().map(BleCentralPeripheralIdentifier::getValue).collect(Collectors.toList())
      );
      this.registerBikeEvent(events.getBleCentralConnectionDataChanged(), mb.getBleCentralConnectionDataChanged());
      this.registerBikeEvent(events.getBleCentralConfigurationDataChanged(), mb.getBleCentralConfigurationDataChanged());
      this.registerBikeEvent(events.getBleCentralBatteryServiceChanged(), mb.getBleCentralBatteryServiceChanged());
      this.registerBikeEvent(events.getBleCentralRssiChanged(), mb.getBleCentralRssiChanged());
      this.registerBikeEvent(events.getBleCentralScanResults(), mb.getBleCentralScanResults());
      this.registerBikeEvent(events.getBlePeripheralDatabaseEntryUpdated(), mb.getBlePeripheralDatabaseEntryUpdated());
      this.setupBleInternalSubscriptions();
      this.registerBikeDataPoint(disabled, dps.getBleCentralScanFilter(), mb.getBleCentralScanFilter());
      this.registerBikeDataPoint(diagnosis, true, true, dps.getBleCentralScanningEnabled(), mb.getBleCentralScanningEnabled());
      this.registerBikeDataPoint(disabled, dps.getBleCentralRssiPollingEnabled(), mb.getBleCentralRssiPollingEnabled());
      this.registerBikeDataPoint(
         diagnosis, dps.getBleCentralGetAvailableDatabaseSlots(), mb.getBleCentralGetAvailableDatabaseSlots(), ConversionsKt.ubyteToShort()
      );
      this.registerBikeDataPoint(diagnosis, dps.getRemoteControlFeaturePropertiesRelease4(), mb.getRemoteControlFeaturePropertiesRelease4());
      this.registerBikeRpc(methods.getBleCentralBookmark(), mb.getBleCentralBookmark());
      this.registerBikeRpc(methods.getBleCentralClearDatabase(), mb.getBleCentralClearDatabase());
      this.registerBikeRpc(methods.getBleCentralConnect(), mb.getBleCentralConnect());
      this.registerBikeRpc(methods.getBleCentralDisableAutoReconnect(), mb.getBleCentralDisableAutoReconnect());
      this.registerBikeRpc(methods.getBleCentralDisconnect(), mb.getBleCentralDisconnect());
      this.registerBikeRpc(methods.getBleCentralEnableAutoReconnect(), mb.getBleCentralEnableAutoReconnect());
      this.registerBikeRpc(methods.getBleCentralGetBatteryService(), mb.getBleCentralGetBatteryService());
      this.registerBikeRpc(methods.getBleCentralGetBoschDeviceInformationService(), mb.getBleCentralGetBoschDeviceInformationService());
      this.registerBikeRpc(methods.getBleCentralGetConfigurationData(), mb.getBleCentralGetConfigurationData());
      this.registerBikeRpc(methods.getBleCentralGetConnectionData(), mb.getBleCentralGetConnectionData());
      this.registerBikeRpc(methods.getBleCentralGetDeviceInformationService(), mb.getBleCentralGetDeviceInformationService());
      this.registerBikeRpc(methods.getBleCentralUnbookmark(), mb.getBleCentralUnbookmark());
   }

   private void startUpdateOfBleDevicesList(List<Integer> newEntries) {
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      AtomicReference<List<Integer>> addedEntriesRef = new AtomicReference<>();
      this.modify(BLE_DEVICE_PARTICIPANTS, oldParticipants -> {
         HashMap<Integer, BleDeviceParticipant> participants = new HashMap<>((Map<? extends Integer, ? extends BleDeviceParticipant>)oldParticipants);
         List<Integer> removedEntries = participants.keySet().stream().filter(e -> !newEntries.contains(e)).toList();
         List<Integer> addedEntriesx = newEntries.stream().filter(e -> !participants.containsKey(e)).collect(Collectors.toList());
         addedEntriesRef.set(addedEntriesx);
         List<BleDeviceParticipant> removedParticipants = removedEntries.stream().map(participants::remove).filter(Objects::nonNull).toList();
         removedParticipants.forEach(this::retireBleParticipant);
         this.modify(dps.getBleDevices(), oldList -> {
            ArrayList<BleDevice> newList = new ArrayList<>((Collection<? extends BleDevice>)oldList);
            newList.removeIf(device -> removedEntries.contains(device.getId()));
            return newList;
         });
         this.modify(dps.getConfiguredMiniRemotes(), oldList -> {
            ArrayList<MiniRemote> newList = new ArrayList<>((Collection<? extends MiniRemote>)Objects.requireNonNullElse(oldList, List.of()));
            newList.removeIf(miniRemote -> removedEntries.contains(miniRemote.getDiagnosable().getId()));
            return newList;
         });
         return participants;
      });
      List<Integer> addedEntries = addedEntriesRef.get();
      if (addedEntries == null) {
         LOGGER.error("This should never happen!", new Exception());
      } else {
         addedEntries.forEach(this::scheduleReadNewBleDevice);
      }
   }

   private void scheduleReadNewBleDevice(int entryId) {
      RemoteControlDataPoints dps = this.getBaseAddressBook().getDataPoints();
      RemoteControlMethods methods = this.getBaseAddressBook().getMethods();
      BleCentralPeripheralIdentifier bleId = BleCentralPeripheralIdentifier.newBuilder().setValue(entryId).build();
      CompletableFuture<Either<ErrorResult, BleCentralPeripheralConnectionDataNullable>> connectionDataFuture = this.bus
         .rpcAsyncNative(methods.getBleCentralGetConnectionData().getNativeAsync(), bleId);
      CompletableFuture<Either<ErrorResult, BleCentralPeripheralConfigurationDataNullable>> configurationDataFuture = this.bus
         .rpcAsyncNative(methods.getBleCentralGetConfigurationData().getNativeAsync(), bleId);
      CompletableFuture.allOf(connectionDataFuture, configurationDataFuture)
         .whenCompleteAsync(
            (a, b) -> {
               if (this.readOwn(dps.getConnectedState()) != EConnectedState.APPLICATION) {
                  LOGGER.warn("discarding update during disconnected BRC");
               } else {
                  Either<ErrorResult, BleCentralPeripheralConnectionDataNullable> connectionData = connectionDataFuture.join();
                  Either<ErrorResult, BleCentralPeripheralConfigurationDataNullable> configurationData = configurationDataFuture.join();
                  connectionData.and(configurationData)
                     .handle(
                        EitherUtils.log(LOGGER, "error getting ble info"),
                        d1d2 -> {
                           BleCentralPeripheralConnectionDataNullable connectionInfo = d1d2.getFirst();
                           BleCentralPeripheralConfigurationDataNullable configuration = d1d2.getSecond();
                           this.modify(
                              BLE_DEVICE_PARTICIPANTS,
                              it -> {
                                 if (it.get(entryId) != null) {
                                    LOGGER.error("Adding a new participant, even though one exists!");
                                    return it;
                                 } else {
                                    HashMap<Integer, BleDeviceParticipant> participants = new HashMap<>(
                                       (Map<? extends Integer, ? extends BleDeviceParticipant>)it
                                    );
                                    BleDeviceParticipant participant = this.getBleParticipant(entryId, configuration);
                                    participant.init();
                                    participants.put(entryId, participant);
                                    this.subscribeToDataPoint(
                                       participant.getBase().getDataPoints().getReadingDataFromDevice(),
                                       (java.util.function.Consumer) readingData -> this.triggerCalculateConnectedAndReadOut()
                                    );
                                    this.modify(dps.getBleDevices(), oldList -> {
                                       ArrayList<BleDevice> newList = new ArrayList<>((Collection<? extends BleDevice>)oldList);
                                       newList.add(participant.getBase());
                                       return newList;
                                    });
                                    participant.readConnectionInfo(connectionInfo);
                                    participant.readConfiguration(configuration);
                                    return participants;
                                 }
                              }
                           );
                        }
                     );
               }
            },
            this.executorService
         );
   }

   private void triggerCalculateConnectedAndReadOut() {
      synchronized (this.getDataPointsInBulkReadQueueMutex()) {
         this.update(this.getBaseAddressBook().getDataPoints().getComponentConnectedAndFullyReadOut(), this.calculateComponentConnectedAndReadOut());
      }
   }

   @Override
   protected boolean calculateComponentConnectedAndReadOut() {
      boolean result = super.calculateComponentConnectedAndReadOut();
      boolean anyBleDeviceCommunicating = this.readOwn(this.getBaseAddressBook().getDataPoints().getBleDevices())
         .stream()
         .map(bleDevice -> this.bus.read(bleDevice.getDataPoints().getReadingDataFromDevice()))
         .anyMatch(Boolean.TRUE::equals);
      return result && !anyBleDeviceCommunicating;
   }

   @NotNull
   private BleDeviceParticipant getBleParticipant(int entryId, BleCentralPeripheralConfigurationDataNullable configuration) {
      return this.isBoschDevice(configuration)
         ? this.boschBleDeviceParticipantProvider.get(new BoschBleDevice(entryId), this.executorService, this)
         : this.bleDeviceParticipantProvider.get(new BleDevice(entryId), this.executorService);
   }

   private boolean isBoschDevice(BleCentralPeripheralConfigurationDataNullable configuration) {
      if (!configuration.hasValue()) {
         return false;
      }

      BleCentralPeripheralConfigurationData value = configuration.getValue();
      return this.isBoschDevice(value);
   }

   private boolean isBoschDevice(BleCentralPeripheralConfigurationData configuration) {
      return !configuration.getBookmarkParameter().hasDeviceId() ? false : configuration.getBookmarkParameter().getDeviceId().getVendorId() == 0;
   }

   private void setupBleInternalSubscriptions() {
      RemoteControlEvents events = this.getBaseAddressBook().getEvents();
      this.subscribeToDataPointAndRead(
         this.getBaseAddressBook().getDataPoints().getBleCentralDatabase(), (java.util.function.Consumer<List<Integer>>) it -> this.startUpdateOfBleDevicesList(Objects.requireNonNullElseGet(it, List::of))
      );
      this.subscribe(
         events.getBleCentralConnectionDataChanged(),
         it -> {
            BleDeviceParticipant participant = (BleDeviceParticipant)Objects.requireNonNull(this.readOwn(BLE_DEVICE_PARTICIPANTS))
               .get(it.getBlePeripheralIdentifier().getValue());
            if (participant != null) {
               participant.readConnectionInfo(it);
            }
         }
      );
      this.subscribeToBleCentralConfigurationDataChanged(events);
      this.subscribe(
         events.getBleCentralBatteryServiceChanged(),
         it -> {
            BleDeviceParticipant participant = (BleDeviceParticipant)Objects.requireNonNull(this.readOwn(BLE_DEVICE_PARTICIPANTS))
               .get(it.getBlePeripheralIdentifier().getValue());
            if (participant != null) {
               participant.readSocInformation(it);
            }
         }
      );
      this.subscribe(
         events.getBleCentralRssiChanged(),
         it -> {
            BleDeviceParticipant participant = (BleDeviceParticipant)Objects.requireNonNull(this.readOwn(BLE_DEVICE_PARTICIPANTS))
               .get(it.getBlePeripheralIdentifier().getValue());
            if (participant != null) {
               participant.readRssiChanged(it);
            }
         }
      );
   }

   private void subscribeToBleCentralConfigurationDataChanged(RemoteControlEvents events) {
      this.subscribe(events.getBleCentralConfigurationDataChanged(), it -> {
         int id = it.getBlePeripheralIdentifier().getValue();
         BleDeviceParticipant participant = this.readOwn(BLE_DEVICE_PARTICIPANTS).get(id);
         if (participant != null) {
            if (this.isBoschDevice(it.getBlePeripheralConfigurationData()) && !(participant instanceof BoschBleDeviceParticipant)) {
               this.removeAndAddBleDeviceParticipant(id);
            } else {
               participant.readConfiguration(it);
            }
         }
      });
   }

   private void removeAndAddBleDeviceParticipant(int id) {
      Map<Integer, BleDeviceParticipant> previousEntries = this.<Map<Integer, BleDeviceParticipant>>modify(BLE_DEVICE_PARTICIPANTS, participants -> {
         participants = new HashMap<>((Map<? extends Integer, ? extends BleDeviceParticipant>)participants);
         BleDeviceParticipant participant = (BleDeviceParticipant)participants.remove(id);
         if (participant != null) {
            this.retireBleParticipant(participant);
            this.modify(this.getBaseAddressBook().getDataPoints().getBleDevices(), devices -> {
               devices = new ArrayList<>((Collection<? extends BleDevice>)devices);
               devices.remove(participant.getBase());
               return devices;
            });
         }

         return participants;
      }).getFirst();
      if (previousEntries.containsKey(id)) {
         this.scheduleReadNewBleDevice(id);
      }
   }

   private void retireBleParticipant(BleDeviceParticipant participant) {
      this.unsubscribeAllFromDataPoint(participant.getBase().getDataPoints().getReadingDataFromDevice());
      this.bus.removeParticipant(participant);
      participant.shutdown();
   }

   @Override
   protected void onMainUseCasesChanged(@Nullable Set<? extends MainUseCase> useCases) {
      super.onMainUseCasesChanged(useCases);
      this.bus
         .rpcAsyncNative(
            this.getBaseAddressBook().getDataPoints().getBleCentralScanFilter().getSetInBackground(),
            BleCentralScanFilters.newBuilder().setBoschPairingFlag(true).build()
         )
         .whenComplete(
            (r, e) -> r.handle(EitherUtils.log(LOGGER, "error setting Bosch Pairing Flag"), it -> LOGGER.info("Setting Bosch Pairing Flag successful"))
         );
      boolean enablePolling = useCases != null && useCases.contains(MainUseCase.DIAGNOSIS);
      String enableDisable = enablePolling ? "enable" : "disable";
      this.bus
         .rpcAsyncNative(this.getBaseAddressBook().getDataPoints().getBleCentralRssiPollingEnabled().getSetInBackground(), enablePolling)
         .whenComplete(
            (r, e) -> r.handle(
               EitherUtils.log(LOGGER, "polling RSSI " + enableDisable + " error"), it -> LOGGER.info("RSSI polling " + enableDisable + " success/done")
            )
         );
   }

   @Override
   protected Flow<EConnectedState> getDelegateConnectedDataPoint() {
      return this.brcAdapter.getConnectedState();
   }

   protected void subscribeToUsbConnectionChanges() {
      this.subscribeToDataPointAndRead(BrcCountApplication.INSTANCE, connectedCount -> {
         boolean connected = connectedCount != null && connectedCount == 1;
         if (connected) {
            this.triggerDelayedDataPointsUpdate(1);
         }
      });
      this.subscribeToDataPointAndRead(BrcBootloaders.INSTANCE, connectedPids -> {
         Integer connectedCount = connectedPids == null ? null : connectedPids.size();
         boolean connectedInBootloader = connectedCount != null && connectedCount == 1;
         if (connectedInBootloader) {
            String productCode = this.getProductCodeFromPids(connectedPids.get(0));
            this.update(this.getBaseAddressBook().getDataPoints().getProductCode(), productCode);
         }
      });
   }

   private void triggerDelayedDataPointsUpdate(int tryNumber) {
      this.taskFactory.create(() -> this.updateDelayedDataPoints(tryNumber)).executeWithDelay(5000L);
   }

   private void updateDelayedDataPoints(int tryNumber) {
      this.bus
         .rpcAsyncNative(this.getBaseAddressBook().getDataPoints().getInternalBatteryVoltage().getForceUpdate().getNativeAsync(), true)
         .whenComplete((r, t) -> r.handleLeft(e -> {
            EitherUtils.log(LOGGER, e);
            if (e instanceof MessageBusError e1 && e1.getStatusCode() == ResponseMessageStatusCode.NOT_READY && tryNumber <= 5) {
               this.triggerDelayedDataPointsUpdate(tryNumber + 1);
            }
         }));
   }

   private String getProductCodeFromPids(Integer pidOrNull) {
      return UsbIdentifier.getBrcBootloaderPidToProductCode().getOrDefault(pidOrNull, "BRC3600");
   }

   @Override
   public boolean componentIsMissing() {
      Integer brcCount = this.bus.read(BrcCount.INSTANCE);
      return brcCount == null || brcCount != 1;
   }

   @Override
   public boolean componentIsNotConfigured() {
      UUID id = this.readOwn(this.getBaseAddressBook().getDataPoints().getBikeId());
      return id == null || id.getLeastSignificantBits() == 0L && id.getMostSignificantBits() == 0L;
   }

   @Override
   protected void subscribeComponentRuntimeState() {
      super.subscribeComponentRuntimeState();
      this.subscribeToDataPoint(IsIdConflictPresent.INSTANCE, (java.util.function.Consumer) discard -> this.updateComponentRuntimeState());
   }

   @Override
   public Set<ComponentRuntimeState> recomputeComponentSpecialStates() {
      Set<ComponentRuntimeState> result = super.recomputeComponentSpecialStates();
      if (Boolean.TRUE.equals(this.bus.read(IsIdConflictPresent.INSTANCE))) {
         result.add(ComponentRuntimeState.ID_CONFLICT);
      }

      return result;
   }

   @Override
   protected <T1> T1 getDataPointDefaultValue(DataPoint<T1> dp) {
      return (T1)(dp != RemoteControl.INSTANCE.getDataPoints().getBleCentralDatabase() && dp != RemoteControl.INSTANCE.getDataPoints().getBleDevices()
         ? super.getDataPointDefaultValue(dp)
         : new ArrayList());
   }

   public void updateConfiguredMiniRemotes() {
      List<BleDevice> devices = Objects.requireNonNullElse(this.bus.read(this.getBaseAddressBook().getDataPoints().getBleDevices()), List.of());
      List<MiniRemote> miniRemotes = devices.stream()
         .filter(BoschBleDevice.class::isInstance)
         .map(BoschBleDevice.class::cast)
         .filter(
            device -> List.of(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300, TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310)
               .contains(this.bus.read(device.getDataPoints().getTypeVariant()))
         )
         .map(this::createMiniRemote)
         .collect(Collectors.toList());
      this.update(this.getBaseAddressBook().getDataPoints().getConfiguredMiniRemotes(), miniRemotes);
   }

   private MiniRemote createMiniRemote(@NotNull BoschBleDevice device) {
      boolean isConnected = this.bus.read(device.getDataPoints().getConnectionState()) == BleConnectionStateEnum.BLE_CONNECTED;
      int deviceId = device.getId();
      String serialNumber = this.bus.read(device.getDataPoints().getSerialNumber());
      String productCode = this.bus.read(device.getDataPoints().getProductCode());
      byte[] macAddress = this.bus.read(device.getDataPoints().getBleAddress());
      byte[] macAddressNotNull = Objects.requireNonNullElse(macAddress, new byte[0]);
      return new MiniRemote(isConnected, deviceId, device, macAddressNotNull, serialNumber, productCode);
   }

   protected Either<ErrorResult, Integer> getBleIdentifierForDevice(BleDeviceIdentifier deviceIdentifier) {
      if (deviceIdentifier == null) {
         return Either.left(new ErrorMessage("Missing device identifier."));
      }

      List<BleDevice> bleDevices = Objects.requireNonNullElse(this.bus.read(this.getBaseAddressBook().getDataPoints().getBleDevices()), List.of());
      List<BleDevice> matchingBleDevices = bleDevices.stream().filter(device -> {
         byte[] macAddress = this.bus.read(device.getDataPoints().getBleAddress());
         return Arrays.equals(deviceIdentifier.getMacAddress(), macAddress);
      }).toList();
      if (matchingBleDevices.isEmpty()) {
         return Either.left(new ErrorMessage("No matching device found."));
      }

      if (matchingBleDevices.size() > 1) {
         return Either.left(new ErrorMessage("Ambiguous matching devices found."));
      }

      BleDevice deviceId = matchingBleDevices.get(0);
      return Either.right(deviceId.getId());
   }
}
