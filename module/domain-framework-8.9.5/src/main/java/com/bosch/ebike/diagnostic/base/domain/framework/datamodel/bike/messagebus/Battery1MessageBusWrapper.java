package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.BatteryFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.Int16NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.Battery2;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00cc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 v2\u00020\u0001:\u0001vB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c0\u001bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100!X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u000fX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0012R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u000fX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0012R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100!X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100!X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010#R \u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020402X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R \u00107\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020402X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00106R \u00109\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020402X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00106R \u0010;\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020402X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u00106R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0012R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\rR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010\rR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0012R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00100\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\rR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0012R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00100!X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u0010#R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010\rR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u0010\u0012R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u0012R\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020Q0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\u0012R\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020I0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010\u0012R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u0010\rR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0012R\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020`0\u000fX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0012R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\rR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010\rR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020I0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0012R\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020k0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010\rR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020n0\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0017R\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020n0\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0017R\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bs\u0010\rR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020n0\u000fX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006w",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/Battery1MessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/BatteryMessageBusWrapper;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "delegate",
         "Lcom/bosch/ebike/messagebus/MessageBus$Battery2;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/MessageBus$Battery2;)V",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "buttonPressed",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "",
         "getButtonPressed",
         "()Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "componentLockConfiguration",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
         "getComponentLockConfiguration",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "componentLocked",
         "getComponentLocked",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "deactivate",
         "Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "getDeactivate",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "deactivationIndication",
         "getDeactivationIndication",
         "getDelegate",
         "()Lcom/bosch/ebike/messagebus/MessageBus$Battery2;",
         "deliveredWhOverLifetime",
         "Lkotlin/UInt;",
         "getDeliveredWhOverLifetime",
         "durationInThermalProtection",
         "getDurationInThermalProtection",
         "enableButtonTestMode",
         "getEnableButtonTestMode",
         "enableLedTestMode",
         "getEnableLedTestMode",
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
         "featurePropertiesRelease1",
         "Lcom/bosch/ebike/bes3/messagebus/BatteryFeaturePropertiesRelease1;",
         "getFeaturePropertiesRelease1",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "inSoftwareInstallationState",
         "getInSoftwareInstallationState",
         "isSampleSoftware",
         "lastEndOfChargeVoltage",
         "Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor10Message;",
         "getLastEndOfChargeVoltage",
         "ledTestPatternOn",
         "getLedTestPatternOn",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "maximumChargingCurrent",
         "Lcom/bosch/ebike/bes3/messagebus/Int16NormFactor10Message;",
         "getMaximumChargingCurrent",
         "maximumPackTemperature",
         "getMaximumPackTemperature",
         "minimumPackTemperature",
         "getMinimumPackTemperature",
         "numberOfFullChargeCycles",
         "getNumberOfFullChargeCycles",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "presentCellTemperature",
         "",
         "getPresentCellTemperature",
         "presentCellVoltage",
         "Lkotlin/UShort;",
         "getPresentCellVoltage",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "remainingEnergy",
         "getRemainingEnergy",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "soCLowerLimit",
         "Lkotlin/UByte;",
         "getSoCLowerLimit",
         "soCUpperLimit",
         "getSoCUpperLimit",
         "softwareVersion",
         "getSoftwareVersion",
         "stateOfCharge",
         "getStateOfCharge",
         "Companion",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public class Battery1MessageBusWrapper extends BatteryMessageBusWrapper {
   @NotNull
   public static final Battery1MessageBusWrapper.Companion Companion = new Battery1MessageBusWrapper.Companion(null);
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final Battery2 delegate;
   @NotNull
   private final List<DataPoint<Object>> dataPoints;
   @NotNull
   private final ReadableDataPoint<ProductCode> productCode;
   @NotNull
   private final ReadableDataPoint<ProductName> productName;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> softwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareVersion;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> bootloaderSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<Boolean> isSampleSoftware;
   @NotNull
   private final ReadableDataPoint<SerialNumber> serialNumber;
   @NotNull
   private final ReadableDataPoint<PartNumber> partNumber;
   @NotNull
   private final ReadableDataPoint<DateDDMMYYYY> manufacturingDate;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> componentLockConfiguration;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> componentLocked;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> deactivationIndication;
   @NotNull
   private final ReadableWritableDataPoint<Boolean> deactivate;
   @NotNull
   private final ReadableSubscribableDataPoint<UByte> stateOfCharge;
   @NotNull
   private final ReadableSubscribableDataPoint<Short> presentCellTemperature;
   @NotNull
   private final ReadableSubscribableDataPoint<UShort> presentCellVoltage;
   @NotNull
   private final ReadableSubscribableDataPoint<Uint16NormFactor10Message> remainingEnergy;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> inSoftwareInstallationState;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandBosch;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandIbd;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandOem;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandSp;
   @NotNull
   private final ReadableWritableDataPoint<Boolean> enableLedTestMode;
   @NotNull
   private final ReadableWritableDataPoint<Boolean> ledTestPatternOn;
   @NotNull
   private final ReadableWritableDataPoint<Boolean> enableButtonTestMode;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> buttonPressed;
   @NotNull
   private final ReadableSubscribableDataPoint<UInt> deliveredWhOverLifetime;
   @NotNull
   private final ReadableSubscribableDataPoint<UInt> durationInThermalProtection;
   @NotNull
   private final ReadableSubscribableDataPoint<Uint16NormFactor10Message> lastEndOfChargeVoltage;
   @NotNull
   private final ReadableSubscribableDataPoint<Int16NormFactor10Message> maximumChargingCurrent;
   @NotNull
   private final ReadableSubscribableDataPoint<Uint16NormFactor10Message> numberOfFullChargeCycles;
   @NotNull
   private final ReadableSubscribableDataPoint<Int16NormFactor10Message> maximumPackTemperature;
   @NotNull
   private final ReadableSubscribableDataPoint<Int16NormFactor10Message> minimumPackTemperature;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<UByte> soCLowerLimit;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<UByte> soCUpperLimit;
   @NotNull
   private final ReadableSubscribableDataPoint<BatteryFeaturePropertiesRelease1> featurePropertiesRelease1;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public Battery1MessageBusWrapper(@NotNull AppGateway appGateway, @NotNull Battery2 delegate) {
      super();
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.appGateway = appGateway;
      this.delegate = delegate;
      this.dataPoints = this.delegate.getDataPoints();
      this.productCode = this.delegate.getProductCode();
      this.productName = this.delegate.getProductName();
      this.softwareVersion = this.delegate.getSoftwareVersion();
      this.hardwareSoftwareVersion = this.delegate.getHardwareSoftwareVersion();
      this.hardwareVersion = this.delegate.getHardwareVersion();
      this.bootloaderSoftwareVersion = this.delegate.getBootloaderSoftwareVersion();
      this.isSampleSoftware = this.delegate.isSampleSoftware();
      this.serialNumber = this.delegate.getSerialNumber();
      this.partNumber = this.delegate.getPartNumber();
      this.manufacturingDate = this.delegate.getManufacturingDate();
      this.componentLockConfiguration = this.delegate.getComponentLockConfiguration();
      this.componentLocked = this.delegate.getComponentLocked();
      this.deactivationIndication = this.delegate.getDeactivationIndication();
      this.deactivate = this.delegate.getDeactivate();
      this.stateOfCharge = this.delegate.getStateOfCharge();
      this.presentCellTemperature = this.delegate.getPresentCellTemperature();
      this.presentCellVoltage = this.delegate.getPresentCellVoltage();
      this.remainingEnergy = this.delegate.getRemainingEnergy();
      this.inSoftwareInstallationState = this.delegate.getInSoftwareInstallationState();
      this.executeInformationManagerCommandBosch = this.delegate.getExecuteInformationManagerCommandBosch();
      this.executeInformationManagerCommandIbd = this.delegate.getExecuteInformationManagerCommandIbd();
      this.executeInformationManagerCommandOem = this.delegate.getExecuteInformationManagerCommandOem();
      this.executeInformationManagerCommandSp = this.delegate.getExecuteInformationManagerCommandSp();
      this.enableLedTestMode = this.delegate.getEnableLedTestMode();
      this.ledTestPatternOn = this.delegate.getLedTestPatternOn();
      this.enableButtonTestMode = this.delegate.getEnableButtonTestMode();
      this.buttonPressed = this.delegate.getButtonPressed();
      this.deliveredWhOverLifetime = this.delegate.getDeliveredWhOverLifetime();
      this.durationInThermalProtection = this.delegate.getDurationInThermalProtection();
      this.lastEndOfChargeVoltage = this.delegate.getLastEndOfChargeVoltage();
      this.maximumChargingCurrent = this.delegate.getMaximumChargingCurrent();
      this.numberOfFullChargeCycles = this.delegate.getNumberOfFullChargeCycles();
      this.maximumPackTemperature = this.delegate.getMaximumPackTemperature();
      this.minimumPackTemperature = this.delegate.getMinimumPackTemperature();
      this.soCLowerLimit = this.delegate.getSoCLowerLimit();
      this.soCUpperLimit = this.delegate.getSoCUpperLimit();
      this.featurePropertiesRelease1 = this.delegate.getFeaturePropertiesRelease1();
   }

   @NotNull
   protected final AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   protected final Battery2 getDelegate() {
      return this.delegate;
   }

   @NotNull
   @Override
   public List<DataPoint<Object>> getDataPoints() {
      return this.dataPoints;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductCode> getProductCode() {
      return this.productCode;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductName> getProductName() {
      return this.productName;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ShortVersion> getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ShortVersion> getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getBootloaderSoftwareVersion() {
      return this.bootloaderSoftwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<Boolean> isSampleSoftware() {
      return this.isSampleSoftware;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SerialNumber> getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   @Override
   public ReadableDataPoint<PartNumber> getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   @Override
   public ReadableDataPoint<DateDDMMYYYY> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   @Override
   public ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> getComponentLockConfiguration() {
      return this.componentLockConfiguration;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Boolean> getComponentLocked() {
      return this.componentLocked;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Boolean> getDeactivationIndication() {
      return this.deactivationIndication;
   }

   @NotNull
   @Override
   public ReadableWritableDataPoint<Boolean> getDeactivate() {
      return this.deactivate;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<UByte> getStateOfCharge() {
      return this.stateOfCharge;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Short> getPresentCellTemperature() {
      return this.presentCellTemperature;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<UShort> getPresentCellVoltage() {
      return this.presentCellVoltage;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Uint16NormFactor10Message> getRemainingEnergy() {
      return this.remainingEnergy;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Boolean> getInSoftwareInstallationState() {
      return this.inSoftwareInstallationState;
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

   @NotNull
   @Override
   public ReadableWritableDataPoint<Boolean> getEnableLedTestMode() {
      return this.enableLedTestMode;
   }

   @NotNull
   @Override
   public ReadableWritableDataPoint<Boolean> getLedTestPatternOn() {
      return this.ledTestPatternOn;
   }

   @NotNull
   @Override
   public ReadableWritableDataPoint<Boolean> getEnableButtonTestMode() {
      return this.enableButtonTestMode;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Boolean> getButtonPressed() {
      return this.buttonPressed;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<UInt> getDeliveredWhOverLifetime() {
      return this.deliveredWhOverLifetime;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<UInt> getDurationInThermalProtection() {
      return this.durationInThermalProtection;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Uint16NormFactor10Message> getLastEndOfChargeVoltage() {
      return this.lastEndOfChargeVoltage;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Int16NormFactor10Message> getMaximumChargingCurrent() {
      return this.maximumChargingCurrent;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Uint16NormFactor10Message> getNumberOfFullChargeCycles() {
      return this.numberOfFullChargeCycles;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Int16NormFactor10Message> getMaximumPackTemperature() {
      return this.maximumPackTemperature;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<Int16NormFactor10Message> getMinimumPackTemperature() {
      return this.minimumPackTemperature;
   }

   @NotNull
   @Override
   public ReadableWritableSubscribableDataPoint<UByte> getSoCLowerLimit() {
      return this.soCLowerLimit;
   }

   @NotNull
   @Override
   public ReadableWritableSubscribableDataPoint<UByte> getSoCUpperLimit() {
      return this.soCUpperLimit;
   }

   @NotNull
   @Override
   public ReadableSubscribableDataPoint<BatteryFeaturePropertiesRelease1> getFeaturePropertiesRelease1() {
      return this.featurePropertiesRelease1;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(Companion.getClass());
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(this::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/Battery1MessageBusWrapper$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return Battery1MessageBusWrapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
