package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ble;

import com.bosch.ebike.bes3.messagebus.BleBatteryService;
import com.bosch.ebike.bes3.messagebus.BleBatteryServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralBatteryServiceChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationData;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionData;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralRssiChanged;
import com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint;
import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint.Builder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 C2\u00020\u0001:\u0002CDB\u001b\b\u0005\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0004J\b\u0010\u001b\u001a\u00020\u0019H\u0014J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0014J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%H\u0014J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020&J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020'J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*H\u0002J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020+J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020,J\u0010\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0019H\u0016J\u000e\u00101\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u000202J\u0010\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u000205H\u0002J\u000e\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u000206J\u000e\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u000207J\u0010\u00108\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0004J\u0012\u00109\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010:\u001a\u00020\u0019H\u0016J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002J\u0014\u0010?\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u00190@H\u0002J\u0012\u0010B\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0084\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006E",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BleDeviceParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "base",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "executorService",
         "Ljava/util/concurrent/ExecutorService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;Ljava/util/concurrent/ExecutorService;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "bleIdentifier",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
         "getBleIdentifier",
         "()Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
         "bleIdentifier$delegate",
         "Lkotlin/Lazy;",
         "dataPointsInBulkReadQueue",
         "",
         "",
         "getExecutorService",
         "()Ljava/util/concurrent/ExecutorService;",
         "<set-?>",
         "",
         "isActive",
         "()Z",
         "addDataPointToBulkReadQueue",
         "",
         "it",
         "clearBleDeviceRuntimeInfo",
         "clearDeviceInformation",
         "clearRssiInformation",
         "clearSocInformation",
         "doInit",
         "isPartNumberOfSampleHw",
         "modelNumber",
         "",
         "readConfiguration",
         "configuration",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationData;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataChanged;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataNullable;",
         "readConnectionInfo",
         "connectionInfo",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionData;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataChanged;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataNullable;",
         "readDeviceInformation",
         "deviceInfo",
         "Lcom/bosch/ebike/bes3/messagebus/BleDeviceInformationServiceNullable;",
         "readInfoForConnectedBleDevice",
         "readRssiChanged",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralRssiChanged;",
         "readSocInformation",
         "socInfo",
         "Lcom/bosch/ebike/bes3/messagebus/BleBatteryService;",
         "Lcom/bosch/ebike/bes3/messagebus/BleBatteryServiceNullable;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralBatteryServiceChanged;",
         "removeDataPointFromBulkReadQueue",
         "setSampleHwRuntimeState",
         "shutdown",
         "typeVariantFromDeviceId",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "deviceId",
         "",
         "unbookmark",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "updateModelNumber",
         "Companion",
         "Provider",
         "eds-domain-bes3"
   }
)
@ExperimentalUnsignedTypes
public class BleDeviceParticipant extends AbstractParticipant {
   @NotNull
   public static final BleDeviceParticipant.Companion Companion = new BleDeviceParticipant.Companion(null);
   @NotNull
   private final BleDevice base;
   @NotNull
   private final ExecutorService executorService;
   private boolean isActive;
   @NotNull
   private final Set<Object> dataPointsInBulkReadQueue;
   @NotNull
   private final Lazy bleIdentifier$delegate;
   private static final Logger LOGGER = LoggerFactory.getLogger(BleDeviceParticipant.class);
   public static final int COMPONENT_ID_DISPLAY = 0;
   public static final int COMPONENT_ID_MINI_REMOTE = 1;
   public static final int COMPONENT_ID_E_SHIFT = 2;
   @NotNull
   public static final String COMPONENT_NAME_MINI_REMOTE = "Mini Remote";
   @NotNull
   public static final String COMPONENT_NAME_MINI_REMOTE_DROP = "Mini Remote Drop";
   @NotNull
   public static final String COMPONENT_NAME_INTUVIA_100 = "INTUVIA 100";

   @Inject
   protected BleDeviceParticipant(@Assisted @NotNull BleDevice base, @Assisted @NotNull ExecutorService executorService) {
      super(base, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(executorService, "executorService");
      this.base = base;
      this.executorService = executorService;
      this.isActive = true;
      this.dataPointsInBulkReadQueue = new LinkedHashSet<>();
      this.bleIdentifier$delegate = LazyKt.lazy(new BleDeviceParticipant.bleIdentifier$2(this));
   }

   @NotNull
   public BleDevice getBase() {
      return this.base;
   }

   @NotNull
   public final ExecutorService getExecutorService() {
      return this.executorService;
   }

   protected final boolean isActive() {
      return this.isActive;
   }

   @NotNull
   protected final BleCentralPeripheralIdentifier getBleIdentifier() {
      Lazy bleIdentifierDelegate = this.bleIdentifier$delegate;
      Object bleIdentifierValue = bleIdentifierDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(bleIdentifierValue, "<get-bleIdentifier>(...)");
      return (BleCentralPeripheralIdentifier)bleIdentifierValue;
   }

   @Override
   protected void doInit() {
      LOGGER.info("New BLE device participant ({})", this.getBase().getId());
      this.registerDataPoint(this.getBase().getDataPoints().getConnectionState());
      this.registerDataPoint(this.getBase().getDataPoints().getProductName());
      this.registerDataPoint(this.getBase().getDataPoints().getBleAddress());
      this.registerDataPoint(this.getBase().getDataPoints().getModelNumber());
      this.registerDataPoint(this.getBase().getDataPoints().getSerialNumber());
      this.registerDataPoint(this.getBase().getDataPoints().getSoftwareRevision());
      this.registerDataPoint(this.getBase().getDataPoints().getHardwareRevision());
      this.registerDataPoint(this.getBase().getDataPoints().getBatteryLevel());
      this.registerDataPoint(this.getBase().getDataPoints().getRssi());
      this.registerDataPoint(this.getBase().getDataPoints().getTypeVariant(), TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN);
      DataPoint runtimeStatesDp = this.getBase().getDataPoints().getRuntimeStates();
      ComponentRuntimeState[] missingStates = new ComponentRuntimeState[]{ComponentRuntimeState.MISSING};
      this.registerDataPoint(runtimeStatesDp, SetsKt.mutableSetOf(missingStates));
      this.registerMethod(this.getBase().getMethods().getUnbookmark(), new BleDeviceParticipant.doInit$1(this));
   }

   @Override
   public void shutdown() {
      super.shutdown();
      LOGGER.debug("Retired BLE device participant ({})", this.getBase().getId());
      this.isActive = false;
   }

   public final void readConnectionInfo(@NotNull BleCentralPeripheralConnectionDataNullable connectionInfo) {
      Intrinsics.checkNotNullParameter(connectionInfo, "connectionInfo");
      if (!this.isActive) {
         LOGGER.warn("Got connection data for retired participant, ignoring ({})", this.getBase().getId());
      } else {
         BleCentralPeripheralConnectionData connectionInfoValue = connectionInfo.getValue();
         Intrinsics.checkNotNullExpressionValue(connectionInfoValue, "connectionInfo.value");
         this.readConnectionInfo(connectionInfoValue);
      }
   }

   public final void readConnectionInfo(@NotNull BleCentralPeripheralConnectionDataChanged connectionInfo) {
      Intrinsics.checkNotNullParameter(connectionInfo, "connectionInfo");
      if (!this.isActive) {
         LOGGER.warn("Got connection data for retired participant, ignoring ({})", this.getBase().getId());
      } else {
         BleCentralPeripheralConnectionData blePeripheralConnectionData = connectionInfo.getBlePeripheralConnectionData();
         Intrinsics.checkNotNullExpressionValue(blePeripheralConnectionData, "connectionInfo.blePeripheralConnectionData");
         this.readConnectionInfo(blePeripheralConnectionData);
      }
   }

   private final void readConnectionInfo(BleCentralPeripheralConnectionData connectionInfo) {
      LOGGER.debug("Connection data changed: {} ({})", connectionInfo.getConnectionState(), this.getBase().getId());
      if (connectionInfo.getConnectionState() == BleConnectionStateEnum.BLE_CONNECTED) {
         this.readInfoForConnectedBleDevice();
         DataPoint runtimeStatesDp = this.getBase().getDataPoints().getRuntimeStates();
         ComponentRuntimeState[] noneStates = new ComponentRuntimeState[]{ComponentRuntimeState.NONE};
         this.update(runtimeStatesDp, SetsKt.mutableSetOf(noneStates));
      } else {
         this.clearBleDeviceRuntimeInfo();
         DataPoint runtimeStatesDp = this.getBase().getDataPoints().getRuntimeStates();
         ComponentRuntimeState[] missingStates = new ComponentRuntimeState[]{ComponentRuntimeState.MISSING};
         this.update(runtimeStatesDp, SetsKt.mutableSetOf(missingStates));
      }

      this.update(this.getBase().getDataPoints().getConnectionState(), connectionInfo.getConnectionState());
   }

   public final void readConfiguration(@NotNull BleCentralPeripheralConfigurationDataNullable configuration) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      if (configuration.hasValue()) {
         BleCentralPeripheralConfigurationData configurationValue = configuration.getValue();
         Intrinsics.checkNotNullExpressionValue(configurationValue, "configuration.value");
         this.readConfiguration(configurationValue);
      }
   }

   public final void readConfiguration(@NotNull BleCentralPeripheralConfigurationDataChanged configuration) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      BleCentralPeripheralConfigurationData blePeripheralConfigurationData = configuration.getBlePeripheralConfigurationData();
      Intrinsics.checkNotNullExpressionValue(blePeripheralConfigurationData, "configuration.blePeripheralConfigurationData");
      this.readConfiguration(blePeripheralConfigurationData);
   }

   protected void readConfiguration(@NotNull BleCentralPeripheralConfigurationData configuration) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      if (!this.isActive) {
         LOGGER.warn("Got configuration data for retired participant, ignoring ({})", this.getBase().getId());
      } else {
         if (configuration.hasName()) {
            this.update(this.getBase().getDataPoints().getProductName(), configuration.getName().getName());
         } else {
            this.update(this.getBase().getDataPoints().getProductName(), null);
         }

         this.update(this.getBase().getDataPoints().getBleAddress(), configuration.getBookmarkParameter().getBleAddress().getValue().toByteArray());
         if (configuration.getBookmarkParameter().hasBleAddressType()) {
            this.update(this.getBase().getDataPoints().getAddressType(), configuration.getBookmarkParameter().getBleAddressType());
         } else {
            this.update(this.getBase().getDataPoints().getAddressType(), null);
         }

         if (configuration.getBookmarkParameter().hasDeviceId()) {
            this.update(this.getBase().getDataPoints().getVendorId(), configuration.getBookmarkParameter().getDeviceId().getVendorId());
            this.update(this.getBase().getDataPoints().getComponentId(), configuration.getBookmarkParameter().getDeviceId().getComponentId());
            this.update(
               this.getBase().getDataPoints().getTypeVariant(),
               this.typeVariantFromDeviceId(configuration.getBookmarkParameter().getDeviceId().getComponentId())
            );
         } else {
            this.update(this.getBase().getDataPoints().getVendorId(), null);
            this.update(this.getBase().getDataPoints().getComponentId(), null);
            this.update(this.getBase().getDataPoints().getTypeVariant(), TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN);
         }
      }
   }

   private final TYPE_VARIANT typeVariantFromDeviceId(int deviceId) {
      return switch (deviceId) {
         case 0 -> Intrinsics.areEqual(this.readOwn(this.getBase().getDataPoints().getProductName()), "INTUVIA 100")
            ? TYPE_VARIANT.BOSCH_BLE_DEVICE_BHU3200
            : TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN;
         case 1 -> {
            String productName = this.readOwn(this.getBase().getDataPoints().getProductName());
            yield Intrinsics.areEqual(productName, "Mini Remote")
               ? TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300
               : (Intrinsics.areEqual(productName, "Mini Remote Drop") ? TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310 : TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN);
         }
         case 2 -> TYPE_VARIANT.BLE_E_SHIFT_DEVICE;
         default -> TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN;
      };
   }

   public void readDeviceInformation(@NotNull BleDeviceInformationServiceNullable deviceInfo) {
      Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
      if (this.isActive && deviceInfo.hasValue() && this.readOwn(this.getBase().getDataPoints().getConnectionState()) == BleConnectionStateEnum.BLE_CONNECTED) {
         LOGGER.debug("Updating device info: {} ({})", deviceInfo, this.getBase().getId());
         if (deviceInfo.getValue().hasModelNumber()) {
            this.updateModelNumber(deviceInfo.getValue().getModelNumber().getValue());
         } else {
            this.update(this.getBase().getDataPoints().getModelNumber(), null);
         }

         if (deviceInfo.getValue().hasSerialNumber()) {
            this.update(this.getBase().getDataPoints().getSerialNumber(), deviceInfo.getValue().getSerialNumber().getValue());
         } else {
            this.update(this.getBase().getDataPoints().getSerialNumber(), null);
         }

         if (deviceInfo.getValue().hasSoftwareRevision()) {
            this.update(this.getBase().getDataPoints().getSoftwareRevision(), deviceInfo.getValue().getSoftwareRevision().getValue());
         } else {
            this.update(this.getBase().getDataPoints().getSoftwareRevision(), null);
         }

         if (deviceInfo.getValue().hasHardwareRevision()) {
            this.update(this.getBase().getDataPoints().getHardwareRevision(), deviceInfo.getValue().getHardwareRevision().getValue());
         } else {
            this.update(this.getBase().getDataPoints().getHardwareRevision(), null);
         }
      } else {
         Logger logger = LOGGER;
         Object[] logValues = new Object[]{
            !this.isActive, !deviceInfo.hasValue(), this.readOwn(this.getBase().getDataPoints().getConnectionState()) != BleConnectionStateEnum.BLE_CONNECTED
         };
         logger.warn("Discarding update of device info, since: {} | {} | {}", logValues);
      }
   }

   private final void updateModelNumber(String modelNumber) {
      this.update(this.getBase().getDataPoints().getModelNumber(), modelNumber);
      this.setSampleHwRuntimeState(modelNumber);
   }

   private final void setSampleHwRuntimeState(String modelNumber) {
      if (modelNumber != null) {
         if (this.isPartNumberOfSampleHw(modelNumber)) {
            Set runtimeStatesRaw = this.readOwn(this.getBase().getDataPoints().getRuntimeStates());
            if (runtimeStatesRaw == null) {
               runtimeStatesRaw = new LinkedHashSet();
            }

            Set runtimeStates = runtimeStatesRaw;
            runtimeStates.add(ComponentRuntimeState.SAMPLE_HW);
            this.update(this.getBase().getDataPoints().getRuntimeStates(), runtimeStates);
         }
      }
   }

   private final boolean isPartNumberOfSampleHw(String modelNumber) {
      return modelNumber.length() == 13;
   }

   private final void clearDeviceInformation() {
      this.update(this.getBase().getDataPoints().getModelNumber(), null);
      this.update(this.getBase().getDataPoints().getSerialNumber(), null);
      this.update(this.getBase().getDataPoints().getSoftwareRevision(), null);
      this.update(this.getBase().getDataPoints().getHardwareRevision(), null);
   }

   public final void readSocInformation(@NotNull BleBatteryServiceNullable socInfo) {
      Intrinsics.checkNotNullParameter(socInfo, "socInfo");
      if (socInfo.hasValue()) {
         BleBatteryService socInfoValue = socInfo.getValue();
         Intrinsics.checkNotNullExpressionValue(socInfoValue, "socInfo.value");
         this.readSocInformation(socInfoValue);
      }
   }

   public final void readSocInformation(@NotNull BleCentralPeripheralBatteryServiceChanged socInfo) {
      Intrinsics.checkNotNullParameter(socInfo, "socInfo");
      BleBatteryService bleBatteryService = socInfo.getBleBatteryService();
      Intrinsics.checkNotNullExpressionValue(bleBatteryService, "socInfo.bleBatteryService");
      this.readSocInformation(bleBatteryService);
   }

   private final void readSocInformation(BleBatteryService socInfo) {
      if (this.isActive && this.readOwn(this.getBase().getDataPoints().getConnectionState()) == BleConnectionStateEnum.BLE_CONNECTED) {
         this.update(this.getBase().getDataPoints().getBatteryLevel(), socInfo.getBatteryLevel());
      } else {
         LOGGER.warn(
            "Discarding update of soc info, since: {} | {}",
            !this.isActive,
            this.readOwn(this.getBase().getDataPoints().getConnectionState()) != BleConnectionStateEnum.BLE_CONNECTED
         );
      }
   }

   private final void clearSocInformation() {
      this.update(this.getBase().getDataPoints().getBatteryLevel(), null);
   }

   public final void readRssiChanged(@NotNull BleCentralPeripheralRssiChanged it) {
      Intrinsics.checkNotNullParameter(it, "it");
      if (this.isActive && this.readOwn(this.getBase().getDataPoints().getConnectionState()) == BleConnectionStateEnum.BLE_CONNECTED) {
         this.update(this.getBase().getDataPoints().getRssi(), it.getRssi().getValue());
      }
   }

   private final void clearRssiInformation() {
      this.update(this.getBase().getDataPoints().getRssi(), null);
   }

   public void readInfoForConnectedBleDevice() {
      RemoteControlMethods methods = RemoteControl.INSTANCE.getMethods();
      this.addDataPointToBulkReadQueue(methods.getBleCentralGetDeviceInformationService());
      this.addDataPointToBulkReadQueue(methods.getBleCentralGetBatteryService());
      this.getBus()
         .rpcAsyncNative(methods.getBleCentralGetDeviceInformationService().getNativeAsync(), this.getBleIdentifier())
         .whenCompleteAsync((lp$0, lp$1) -> BleDeviceParticipant.readInfoForConnectedBleDevice$lambda$2(this, methods, lp$0, lp$1), this.executorService);
      this.getBus()
         .rpcAsyncNative(methods.getBleCentralGetBatteryService().getNativeAsync(), this.getBleIdentifier())
         .whenCompleteAsync((lp$0, lp$1) -> BleDeviceParticipant.readInfoForConnectedBleDevice$lambda$4(this, methods, lp$0, lp$1), this.executorService);
   }

   // $VF: Extended synchronized range to monitorexit
   protected final void addDataPointToBulkReadQueue(@NotNull Object it) {
      Intrinsics.checkNotNullParameter(it, "it");
      synchronized (this.dataPointsInBulkReadQueue) {
         this.dataPointsInBulkReadQueue.add(it);
         this.update(this.getBase().getDataPoints().getReadingDataFromDevice(), true);
         Unit unitResult = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   protected final void removeDataPointFromBulkReadQueue(@NotNull Object it) {
      Intrinsics.checkNotNullParameter(it, "it");
      synchronized (this.dataPointsInBulkReadQueue) {
         this.dataPointsInBulkReadQueue.remove(it);
         if (this.dataPointsInBulkReadQueue.isEmpty()) {
            this.update(this.getBase().getDataPoints().getReadingDataFromDevice(), false);
         }

         Unit unitResult = Unit.INSTANCE;
      }
   }

   protected void clearBleDeviceRuntimeInfo() {
      LOGGER.debug("clearing device information... ({})", this.getBase().getId());
      this.clearDeviceInformation();
      this.clearSocInformation();
      this.clearRssiInformation();
      LOGGER.debug("clearing device information done. ({})", this.getBase().getId());
   }

   private final Either<ErrorResult, Unit> unbookmark() {
      TYPE_VARIANT type = this.getBus().read(this.getBase().getDataPoints().getTypeVariant());
      Either result = this.getBus()
         .rpcSync(RemoteControl.INSTANCE.getMethods().getBleCentralUnbookmark(), this.getBleIdentifier())
         .andThen(lp$0 -> BleDeviceParticipant.unbookmark$lambda$7(type, this, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "bus.rpcSync(Components.R\u2026 Either.right(Unit)\n    }");
      return result;
   }

   private static final void readInfoForConnectedBleDevice$lambda$2$lambda$1(BleDeviceParticipant this$0, BleDeviceInformationServiceNullable deviceInfo) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(deviceInfo, "deviceInfo");
      this$0.readDeviceInformation(deviceInfo);
   }

   private static final void readInfoForConnectedBleDevice$lambda$2(BleDeviceParticipant this$0, RemoteControlMethods $methods, Either r, Throwable throwable) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($methods, "$methods");
      LOGGER.debug("getDeviceInformationService done: {} ({})", r, this$0.getBase().getId());
      r.handle(EitherUtils.log(LOGGER, ""), lp$0 -> BleDeviceParticipant.readInfoForConnectedBleDevice$lambda$2$lambda$1(this$0, (com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable)lp$0));
      this$0.removeDataPointFromBulkReadQueue($methods.getBleCentralGetDeviceInformationService());
   }

   private static final void readInfoForConnectedBleDevice$lambda$4$lambda$3(BleDeviceParticipant this$0, BleBatteryServiceNullable socInfo) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(socInfo, "socInfo");
      this$0.readSocInformation(socInfo);
   }

   private static final void readInfoForConnectedBleDevice$lambda$4(BleDeviceParticipant this$0, RemoteControlMethods $methods, Either r, Throwable throwable) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($methods, "$methods");
      LOGGER.debug("getBatteryService done: {} ({})", r, this$0.getBase().getId());
      r.handle(EitherUtils.log(LOGGER, ""), lp$0 -> BleDeviceParticipant.readInfoForConnectedBleDevice$lambda$4$lambda$3(this$0, (com.bosch.ebike.bes3.messagebus.BleBatteryServiceNullable)lp$0));
      this$0.removeDataPointFromBulkReadQueue($methods.getBleCentralGetBatteryService());
   }

   private static final Either unbookmark$lambda$7(TYPE_VARIANT $type, BleDeviceParticipant this$0, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if ($type == TYPE_VARIANT.BLE_E_SHIFT_DEVICE) {
         Builder builder;
         label13: {
            EShiftAvailableAtSomePoint eShiftAvailableAtSomePoint = this$0.getBus().read(RemoteControl.INSTANCE.getDataPoints().getEShiftAvailableAtSomePoint());
            if (eShiftAvailableAtSomePoint != null) {
               builder = eShiftAvailableAtSomePoint.toBuilder();
               if (builder != null) {
                  break label13;
               }
            }

            builder = EShiftAvailableAtSomePoint.newBuilder();
         }

         Builder oldValue = builder;
         Bus bus = this$0.getBus();
         Method setMethod = RemoteControl.INSTANCE.getDataPoints().getEShiftAvailableAtSomePoint().getSet();
         EShiftAvailableAtSomePoint updatedEShiftAvailableAtSomePoint = oldValue.setBle(false).build();
         Intrinsics.checkNotNullExpressionValue(updatedEShiftAvailableAtSomePoint, "oldValue.setBle(false).build()");
         bus.rpcSync(setMethod, updatedEShiftAvailableAtSomePoint);
      }

      return Either.right(Unit.INSTANCE);
   }

   public static final Either access$unbookmark(BleDeviceParticipant $this) {
      return $this.unbookmark();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BleDeviceParticipant$Companion;",
            "",
            "()V",
            "COMPONENT_ID_DISPLAY",
            "",
            "COMPONENT_ID_E_SHIFT",
            "COMPONENT_ID_MINI_REMOTE",
            "COMPONENT_NAME_INTUVIA_100",
            "",
            "COMPONENT_NAME_MINI_REMOTE",
            "COMPONENT_NAME_MINI_REMOTE_DROP",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BleDeviceParticipant$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BleDeviceParticipant;",
            "addressBook",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
            "executorService",
            "Ljava/util/concurrent/ExecutorService;",
            "eds-domain-bes3"
      }
   )
   public interface Provider {
      @NotNull
      BleDeviceParticipant get(@NotNull BleDevice addressBook, @NotNull ExecutorService executorService);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;", "kotlin.jvm.PlatformType", "invoke"}
   )
   static final class bleIdentifier$2 extends Lambda<BleCentralPeripheralIdentifier> implements Function0<BleCentralPeripheralIdentifier> {
      final BleDeviceParticipant this$0;

      bleIdentifier$2(BleDeviceParticipant $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final BleCentralPeripheralIdentifier invoke() {
         return BleCentralPeripheralIdentifier.newBuilder().setValue(this.this$0.getBase().getId()).build();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1 extends Lambda<Either<ErrorResult, Unit>> implements Function1<Unit, Either<ErrorResult, Unit>> {
      final BleDeviceParticipant this$0;

      doInit$1(BleDeviceParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return BleDeviceParticipant.access$unbookmark(this.this$0);
      }
   }
}
