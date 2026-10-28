package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.AlarmFeatureEnabledConfiguration;
import com.bosch.ebike.bes3.messagebus.BatteryStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.BcmAlarmFeatureSettings;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.ModemFirmwareVersionNullable;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.ProductionLine;
import com.bosch.ebike.bes3.messagebus.ProductionPlantCode;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.TimestampNullable;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.ConnectModule;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00d4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u000bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0&0%X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R \u00102\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00101R \u00106\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002090\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\u001dR\u001a\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u001dR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\"0\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0015R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\"0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\u001dR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0015R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\u001dR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\u001dR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\u001dR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020M0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\u001dR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u001dR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u001dR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u0010\u001dR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u001dR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\"0\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0015R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\u001dR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ConnectModuleMessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "delegate",
         "Lcom/bosch/ebike/messagebus/MessageBus$ConnectModule;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/MessageBus$ConnectModule;)V",
         "alarmFeatureEnabledConfiguration",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/AlarmFeatureEnabledConfiguration;",
         "getAlarmFeatureEnabledConfiguration",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "alarmFeatureSettings",
         "Lcom/bosch/ebike/bes3/messagebus/BcmAlarmFeatureSettings;",
         "getAlarmFeatureSettings",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "batteryStatus",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/BatteryStatusEnumMessage;",
         "getBatteryStatus",
         "()Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "batteryVoltage",
         "Lkotlin/UShort;",
         "getBatteryVoltage",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "componentLockConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
         "getComponentLockConfiguration",
         "componentLocked",
         "",
         "getComponentLocked",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "getDelegate",
         "()Lcom/bosch/ebike/messagebus/MessageBus$ConnectModule;",
         "executeInformationManagerCommandBosch",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
         "getExecuteInformationManagerCommandBosch",
         "()Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "executeInformationManagerCommandIbd",
         "getExecuteInformationManagerCommandIbd",
         "executeInformationManagerCommandOem",
         "getExecuteInformationManagerCommandOem",
         "executeInformationManagerCommandSp",
         "getExecuteInformationManagerCommandSp",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "inSoftwareInstallationState",
         "getInSoftwareInstallationState",
         "isSampleSoftware",
         "latestGnssTimestamp",
         "Lcom/bosch/ebike/bes3/messagebus/TimestampNullable;",
         "getLatestGnssTimestamp",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "modemFirmwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ModemFirmwareVersionNullable;",
         "getModemFirmwareVersion",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "productionLine",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionLine;",
         "getProductionLine",
         "productionPlantCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionPlantCode;",
         "getProductionPlantCode",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "shippingMode",
         "getShippingMode",
         "softwareVersion",
         "getSoftwareVersion",
         "transportationModeConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
         "getTransportationModeConfiguration",
         "domain-framework"
   }
)
@FlowPreview
@ExperimentalCoroutinesApi
@ExperimentalUnsignedTypes
public class ConnectModuleMessageBusWrapper extends ComponentMessageBusWrapper {
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final ConnectModule delegate;
   @NotNull
   private final List<DataPoint<Object>> dataPoints;
   @NotNull
   private final ReadableDataPoint<SerialNumber> serialNumber;
   @NotNull
   private final ReadableDataPoint<Boolean> isSampleSoftware;
   @NotNull
   private final ReadableDataPoint<PartNumber> partNumber;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> bootloaderSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> softwareVersion;
   @NotNull
   private final ReadableDataPoint<ProductCode> productCode;
   @NotNull
   private final ReadableDataPoint<DateDDMMYYYY> manufacturingDate;
   @NotNull
   private final ReadableDataPoint<ProductionPlantCode> productionPlantCode;
   @NotNull
   private final ReadableDataPoint<ProductionLine> productionLine;
   @NotNull
   private final ReadableDataPoint<ProductName> productName;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> componentLocked;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> componentLockConfiguration;
   @NotNull
   private final ReadableSubscribableDataPoint<UShort> batteryVoltage;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> inSoftwareInstallationState;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<TransportationModeConfiguration> transportationModeConfiguration;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> shippingMode;
   @NotNull
   private final ReadableSubscribableDataPoint<BatteryStatusEnumMessage> batteryStatus;
   @NotNull
   private final ReadableSubscribableDataPoint<TimestampNullable> latestGnssTimestamp;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<AlarmFeatureEnabledConfiguration> alarmFeatureEnabledConfiguration;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<BcmAlarmFeatureSettings> alarmFeatureSettings;
   @NotNull
   private final ReadableDataPoint<ModemFirmwareVersionNullable> modemFirmwareVersion;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandBosch;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandIbd;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandOem;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandSp;

   @Inject
   public ConnectModuleMessageBusWrapper(@NotNull AppGateway appGateway, @NotNull ConnectModule delegate) {
      super();
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.appGateway = appGateway;
      this.delegate = delegate;
      this.dataPoints = this.delegate.getDataPoints();
      this.serialNumber = this.delegate.getSerialNumber();
      this.isSampleSoftware = this.delegate.isSampleSoftware();
      this.partNumber = this.delegate.getPartNumber();
      this.hardwareVersion = this.delegate.getHardwareVersion();
      this.hardwareSoftwareVersion = this.delegate.getHardwareSoftwareVersion();
      this.bootloaderSoftwareVersion = this.delegate.getBootloaderSoftwareVersion();
      this.softwareVersion = this.delegate.getSoftwareVersion();
      this.productCode = this.delegate.getProductCode();
      this.manufacturingDate = this.delegate.getManufacturingDate();
      this.productionPlantCode = this.delegate.getProductionPlantCode();
      this.productionLine = this.delegate.getProductionLine();
      this.productName = this.delegate.getProductName();
      this.componentLocked = this.delegate.getComponentLocked();
      this.componentLockConfiguration = this.delegate.getComponentLockConfiguration();
      this.batteryVoltage = this.delegate.getBatteryVoltage();
      this.inSoftwareInstallationState = this.delegate.getInSoftwareInstallationState();
      this.transportationModeConfiguration = this.delegate.getTransportationModeConfiguration();
      this.shippingMode = this.delegate.getShippingMode();
      this.batteryStatus = this.delegate.getBatteryStatus();
      this.latestGnssTimestamp = this.delegate.getLatestGnssTimestamp();
      this.alarmFeatureEnabledConfiguration = this.delegate.getAlarmFeatureEnabledConfiguration();
      this.alarmFeatureSettings = this.delegate.getAlarmFeatureSettings();
      this.modemFirmwareVersion = this.delegate.getModemFirmwareVersion();
      this.executeInformationManagerCommandBosch = this.delegate.getExecuteInformationManagerCommandBosch();
      this.executeInformationManagerCommandIbd = this.delegate.getExecuteInformationManagerCommandIbd();
      this.executeInformationManagerCommandOem = this.delegate.getExecuteInformationManagerCommandOem();
      this.executeInformationManagerCommandSp = this.delegate.getExecuteInformationManagerCommandSp();
   }

   @NotNull
   protected final AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   protected final ConnectModule getDelegate() {
      return this.delegate;
   }

   @NotNull
   @Override
   public List<DataPoint<Object>> getDataPoints() {
      return this.dataPoints;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SerialNumber> getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   @Override
   public ReadableDataPoint<Boolean> isSampleSoftware() {
      return this.isSampleSoftware;
   }

   @NotNull
   @Override
   public ReadableDataPoint<PartNumber> getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ShortVersion> getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ShortVersion> getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getBootloaderSoftwareVersion() {
      return this.bootloaderSoftwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductCode> getProductCode() {
      return this.productCode;
   }

   @NotNull
   @Override
   public ReadableDataPoint<DateDDMMYYYY> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   public ReadableDataPoint<ProductionPlantCode> getProductionPlantCode() {
      return this.productionPlantCode;
   }

   @NotNull
   public ReadableDataPoint<ProductionLine> getProductionLine() {
      return this.productionLine;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductName> getProductName() {
      return this.productName;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getComponentLocked() {
      return this.componentLocked;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> getComponentLockConfiguration() {
      return this.componentLockConfiguration;
   }

   @NotNull
   public ReadableSubscribableDataPoint<UShort> getBatteryVoltage() {
      return this.batteryVoltage;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getInSoftwareInstallationState() {
      return this.inSoftwareInstallationState;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<TransportationModeConfiguration> getTransportationModeConfiguration() {
      return this.transportationModeConfiguration;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getShippingMode() {
      return this.shippingMode;
   }

   @NotNull
   public ReadableSubscribableDataPoint<BatteryStatusEnumMessage> getBatteryStatus() {
      return this.batteryStatus;
   }

   @NotNull
   public ReadableSubscribableDataPoint<TimestampNullable> getLatestGnssTimestamp() {
      return this.latestGnssTimestamp;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<AlarmFeatureEnabledConfiguration> getAlarmFeatureEnabledConfiguration() {
      return this.alarmFeatureEnabledConfiguration;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<BcmAlarmFeatureSettings> getAlarmFeatureSettings() {
      return this.alarmFeatureSettings;
   }

   @NotNull
   public ReadableDataPoint<ModemFirmwareVersionNullable> getModemFirmwareVersion() {
      return this.modemFirmwareVersion;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandBosch() {
      return this.executeInformationManagerCommandBosch;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandIbd() {
      return this.executeInformationManagerCommandIbd;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandOem() {
      return this.executeInformationManagerCommandOem;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandSp() {
      return this.executeInformationManagerCommandSp;
   }
}
