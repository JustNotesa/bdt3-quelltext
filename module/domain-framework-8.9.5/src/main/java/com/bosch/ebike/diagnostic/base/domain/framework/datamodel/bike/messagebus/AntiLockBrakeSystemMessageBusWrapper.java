package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.AntiLockBrakeSystemFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SafeShortString;
import com.bosch.ebike.bes3.messagebus.SafeUint16;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SignalLampControl;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.String15Message;
import com.bosch.ebike.bes3.messagebus.TestResultEnumMessage;
import com.bosch.ebike.bes3.messagebus.VectorOf5StringsWithLength15;
import com.bosch.ebike.messagebus.ArgumentLessCallableDataPoint;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.AntiLockBrakeSystem;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00d8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u000bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000bR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000bR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\"\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0*0)X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R \u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R \u00106\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00105R \u00108\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u00105R \u0010:\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010\u000bR\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\u000bR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\u000bR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0018R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\u000bR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u000bR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0018R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\u000bR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00120\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\u000bR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u000bR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\bX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000bR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u0010\u000bR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u000bR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010\u000bR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020D0\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0018R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020b0aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010\u000bR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020i0\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010\u0018R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001f0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010\u000bR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020b0aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bn\u0010dR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020b0aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u0010d\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006q",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/AntiLockBrakeSystemMessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "delegate",
         "Lcom/bosch/ebike/messagebus/MessageBus$AntiLockBrakeSystem;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/MessageBus$AntiLockBrakeSystem;)V",
         "absCalibrationType",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/SafeShortString;",
         "getAbsCalibrationType",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "absMode",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/String15Message;",
         "getAbsMode",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "absReleasedAfterAssembly",
         "",
         "getAbsReleasedAfterAssembly",
         "antiLockBrakeSystemFeaturePropertiesRelease3",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/AntiLockBrakeSystemFeaturePropertiesRelease3;",
         "getAntiLockBrakeSystemFeaturePropertiesRelease3",
         "()Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "availableAbsModes",
         "Lcom/bosch/ebike/bes3/messagebus/VectorOf5StringsWithLength15;",
         "getAvailableAbsModes",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper",
         "Lcom/bosch/ebike/bes3/messagebus/SafeUint16;",
         "getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper",
         "brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem",
         "getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem",
         "componentLocked",
         "getComponentLocked",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "getDelegate",
         "()Lcom/bosch/ebike/messagebus/MessageBus$AntiLockBrakeSystem;",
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
         "frontBrakeDiscSize",
         "getFrontBrakeDiscSize",
         "frontBrakeFoundation",
         "getFrontBrakeFoundation",
         "frontWheelCircumference",
         "Lcom/bosch/ebike/bes3/messagebus/SafeUint16NormFactor10;",
         "getFrontWheelCircumference",
         "frontWheelSpeedSensorAssemblyTest",
         "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumMessage;",
         "getFrontWheelSpeedSensorAssemblyTest",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "inSoftwareInstallationState",
         "getInSoftwareInstallationState",
         "isSampleSoftware",
         "isTwoChannelSystem",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "numberOfSoftwareUpdates",
         "Lkotlin/UShort;",
         "getNumberOfSoftwareUpdates",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "rearWheelSpeedSensorAssemblyTest",
         "getRearWheelSpeedSensorAssemblyTest",
         "resetWheelSpeedSensorAssemblyTestResult",
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "",
         "getResetWheelSpeedSensorAssemblyTestResult",
         "()Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "signalLampControl",
         "Lcom/bosch/ebike/bes3/messagebus/SignalLampControl;",
         "getSignalLampControl",
         "softwareVersion",
         "getSoftwareVersion",
         "triggerFrontWheelSpeedSensorAssemblyTest",
         "getTriggerFrontWheelSpeedSensorAssemblyTest",
         "triggerRearWheelSpeedSensorAssemblyTest",
         "getTriggerRearWheelSpeedSensorAssemblyTest",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
@ExperimentalCoroutinesApi
public class AntiLockBrakeSystemMessageBusWrapper extends ComponentMessageBusWrapper {
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final AntiLockBrakeSystem delegate;
   @NotNull
   private final List<DataPoint<Object>> dataPoints;
   @NotNull
   private final ReadableDataPoint<ProductCode> productCode;
   @NotNull
   private final ReadableDataPoint<ProductName> productName;
   @NotNull
   private final ReadableDataPoint<DateDDMMYYYY> manufacturingDate;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> softwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareVersion;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> bootloaderSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<SerialNumber> serialNumber;
   @NotNull
   private final ReadableDataPoint<PartNumber> partNumber;
   @NotNull
   private final ReadableDataPoint<Boolean> isSampleSoftware;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<String15Message> absMode;
   @NotNull
   private final ReadableSubscribableDataPoint<VectorOf5StringsWithLength15> availableAbsModes;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> componentLocked;
   @NotNull
   private final ReadableDataPoint<UShort> numberOfSoftwareUpdates;
   @NotNull
   private final ReadableDataPoint<Boolean> absReleasedAfterAssembly;
   @NotNull
   private final ReadableSubscribableDataPoint<TestResultEnumMessage> rearWheelSpeedSensorAssemblyTest;
   @NotNull
   private final ReadableSubscribableDataPoint<TestResultEnumMessage> frontWheelSpeedSensorAssemblyTest;
   @NotNull
   private final ReadableSubscribableDataPoint<SignalLampControl> signalLampControl;
   @NotNull
   private final ReadableDataPoint<SafeShortString> absCalibrationType;
   @NotNull
   private final ReadableDataPoint<SafeShortString> frontBrakeFoundation;
   @NotNull
   private final ReadableDataPoint<SafeUint16> frontBrakeDiscSize;
   @NotNull
   private final ReadableDataPoint<SafeUint16NormFactor10> frontWheelCircumference;
   @NotNull
   private final ReadableDataPoint<Boolean> isTwoChannelSystem;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> inSoftwareInstallationState;
   @NotNull
   private final ReadableDataPoint<SafeUint16> brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem;
   @NotNull
   private final ReadableDataPoint<SafeUint16> brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper;
   @NotNull
   private final ArgumentLessCallableDataPoint<Unit> triggerFrontWheelSpeedSensorAssemblyTest;
   @NotNull
   private final ArgumentLessCallableDataPoint<Unit> triggerRearWheelSpeedSensorAssemblyTest;
   @NotNull
   private final ArgumentLessCallableDataPoint<Unit> resetWheelSpeedSensorAssemblyTestResult;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandBosch;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandIbd;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandOem;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandSp;
   @NotNull
   private final ReadableSubscribableDataPoint<AntiLockBrakeSystemFeaturePropertiesRelease3> antiLockBrakeSystemFeaturePropertiesRelease3;

   @Inject
   public AntiLockBrakeSystemMessageBusWrapper(@NotNull AppGateway appGateway, @NotNull AntiLockBrakeSystem delegate) {
      super();
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.appGateway = appGateway;
      this.delegate = delegate;
      this.dataPoints = this.delegate.getDataPoints();
      this.productCode = this.delegate.getProductCode();
      this.productName = this.delegate.getProductName();
      this.manufacturingDate = this.delegate.getManufacturingDate();
      this.softwareVersion = this.delegate.getSoftwareVersion();
      this.hardwareSoftwareVersion = this.delegate.getHardwareSoftwareVersion();
      this.hardwareVersion = this.delegate.getHardwareVersion();
      this.bootloaderSoftwareVersion = this.delegate.getBootloaderSoftwareVersion();
      this.serialNumber = this.delegate.getSerialNumber();
      this.partNumber = this.delegate.getPartNumber();
      this.isSampleSoftware = this.delegate.isSampleSoftware();
      this.absMode = this.delegate.getAbsMode();
      this.availableAbsModes = this.delegate.getAvailableAbsModes();
      this.componentLocked = this.delegate.getComponentLocked();
      this.numberOfSoftwareUpdates = this.delegate.getNumberOfSoftwareUpdates();
      this.absReleasedAfterAssembly = this.delegate.getAbsReleasedAfterAssembly();
      this.rearWheelSpeedSensorAssemblyTest = this.delegate.getRearWheelSpeedSensorAssemblyTestResult();
      this.frontWheelSpeedSensorAssemblyTest = this.delegate.getFrontWheelSpeedSensorAssemblyTestResult();
      this.signalLampControl = this.delegate.getSignalLampControl();
      this.absCalibrationType = this.delegate.getAbsCalibrationType();
      this.frontBrakeFoundation = this.delegate.getFrontBrakeFoundation();
      this.frontBrakeDiscSize = this.delegate.getFrontBrakeDiscSize();
      this.frontWheelCircumference = this.delegate.getFrontWheelCircumference();
      this.isTwoChannelSystem = this.delegate.isTwoChannelSystem();
      this.inSoftwareInstallationState = this.delegate.getInSoftwareInstallationState();
      this.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem = this.delegate.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem();
      this.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper = this.delegate.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper();
      this.triggerFrontWheelSpeedSensorAssemblyTest = this.delegate.getTriggerFrontWheelSpeedSensorAssemblyTest();
      this.triggerRearWheelSpeedSensorAssemblyTest = this.delegate.getTriggerRearWheelSpeedSensorAssemblyTest();
      this.resetWheelSpeedSensorAssemblyTestResult = this.delegate.getResetWheelSpeedSensorAssemblyTestResult();
      this.executeInformationManagerCommandBosch = this.delegate.getExecuteInformationManagerCommandBosch();
      this.executeInformationManagerCommandIbd = this.delegate.getExecuteInformationManagerCommandIbd();
      this.executeInformationManagerCommandOem = this.delegate.getExecuteInformationManagerCommandOem();
      this.executeInformationManagerCommandSp = this.delegate.getExecuteInformationManagerCommandSp();
      this.antiLockBrakeSystemFeaturePropertiesRelease3 = this.delegate.getAntiLockBrakeSystemFeaturePropertiesRelease3();
   }

   @NotNull
   public final AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   public final AntiLockBrakeSystem getDelegate() {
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
   public ReadableDataPoint<DateDDMMYYYY> getManufacturingDate() {
      return this.manufacturingDate;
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
   public ReadableDataPoint<Boolean> isSampleSoftware() {
      return this.isSampleSoftware;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<String15Message> getAbsMode() {
      return this.absMode;
   }

   @NotNull
   public ReadableSubscribableDataPoint<VectorOf5StringsWithLength15> getAvailableAbsModes() {
      return this.availableAbsModes;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getComponentLocked() {
      return this.componentLocked;
   }

   @NotNull
   public ReadableDataPoint<UShort> getNumberOfSoftwareUpdates() {
      return this.numberOfSoftwareUpdates;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getAbsReleasedAfterAssembly() {
      return this.absReleasedAfterAssembly;
   }

   @NotNull
   public ReadableSubscribableDataPoint<TestResultEnumMessage> getRearWheelSpeedSensorAssemblyTest() {
      return this.rearWheelSpeedSensorAssemblyTest;
   }

   @NotNull
   public ReadableSubscribableDataPoint<TestResultEnumMessage> getFrontWheelSpeedSensorAssemblyTest() {
      return this.frontWheelSpeedSensorAssemblyTest;
   }

   @NotNull
   public ReadableSubscribableDataPoint<SignalLampControl> getSignalLampControl() {
      return this.signalLampControl;
   }

   @NotNull
   public ReadableDataPoint<SafeShortString> getAbsCalibrationType() {
      return this.absCalibrationType;
   }

   @NotNull
   public ReadableDataPoint<SafeShortString> getFrontBrakeFoundation() {
      return this.frontBrakeFoundation;
   }

   @NotNull
   public ReadableDataPoint<SafeUint16> getFrontBrakeDiscSize() {
      return this.frontBrakeDiscSize;
   }

   @NotNull
   public ReadableDataPoint<SafeUint16NormFactor10> getFrontWheelCircumference() {
      return this.frontWheelCircumference;
   }

   @NotNull
   public ReadableDataPoint<Boolean> isTwoChannelSystem() {
      return this.isTwoChannelSystem;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getInSoftwareInstallationState() {
      return this.inSoftwareInstallationState;
   }

   @NotNull
   public ReadableDataPoint<SafeUint16> getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem() {
      return this.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem;
   }

   @NotNull
   public ReadableDataPoint<SafeUint16> getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper() {
      return this.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Unit> getTriggerFrontWheelSpeedSensorAssemblyTest() {
      return this.triggerFrontWheelSpeedSensorAssemblyTest;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Unit> getTriggerRearWheelSpeedSensorAssemblyTest() {
      return this.triggerRearWheelSpeedSensorAssemblyTest;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Unit> getResetWheelSpeedSensorAssemblyTestResult() {
      return this.resetWheelSpeedSensorAssemblyTestResult;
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
   public ReadableSubscribableDataPoint<AntiLockBrakeSystemFeaturePropertiesRelease3> getAntiLockBrakeSystemFeaturePropertiesRelease3() {
      return this.antiLockBrakeSystemFeaturePropertiesRelease3;
   }
}
