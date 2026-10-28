package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.BrightnessConfiguration;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SignalLampHashWithAliveCounter;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.HeadUnit;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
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
   d1 = "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 T2\u00020\u0001:\u0001TB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010(R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u0002000\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\rR\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\rR\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0017R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0017R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0017R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00150\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\rR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\rR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\rR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\rR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\rR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\rR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020M0\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0017R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010\rR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006U",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/HeadUnitMessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "delegate",
         "Lcom/bosch/ebike/messagebus/MessageBus$HeadUnit;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/MessageBus$HeadUnit;)V",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "compnentLockConfiguration",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
         "getCompnentLockConfiguration",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "componentLocked",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "",
         "getComponentLocked",
         "()Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "getDelegate",
         "()Lcom/bosch/ebike/messagebus/MessageBus$HeadUnit;",
         "displayBrightnessConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/BrightnessConfiguration;",
         "getDisplayBrightnessConfiguration",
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
         "headUnitFeaturePropertiesRelease1",
         "Lcom/bosch/ebike/bes3/messagebus/HeadUnitFeaturePropertiesRelease1;",
         "getHeadUnitFeaturePropertiesRelease1",
         "headUnitFeaturePropertiesRelease2",
         "Lcom/bosch/ebike/bes3/messagebus/HeadUnitFeaturePropertiesRelease2;",
         "getHeadUnitFeaturePropertiesRelease2",
         "inSoftwareInstallationState",
         "getInSoftwareInstallationState",
         "isSampleSoftware",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "signalLampHashWithAliveCounter",
         "Lcom/bosch/ebike/bes3/messagebus/SignalLampHashWithAliveCounter;",
         "getSignalLampHashWithAliveCounter",
         "softwareVersion",
         "getSoftwareVersion",
         "uiPriority",
         "Lkotlin/UByte;",
         "getUiPriority",
         "Companion",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public class HeadUnitMessageBusWrapper extends ComponentMessageBusWrapper {
   @NotNull
   public static final HeadUnitMessageBusWrapper.Companion Companion = new HeadUnitMessageBusWrapper.Companion(null);
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final HeadUnit delegate;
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
   private final ReadableSubscribableDataPoint<Boolean> componentLocked;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> compnentLockConfiguration;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> inSoftwareInstallationState;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<BrightnessConfiguration> displayBrightnessConfiguration;
   @NotNull
   private final ReadableSubscribableDataPoint<UByte> uiPriority;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandBosch;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandIbd;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandOem;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandSp;
   @NotNull
   private final ReadableSubscribableDataPoint<HeadUnitFeaturePropertiesRelease1> headUnitFeaturePropertiesRelease1;
   @NotNull
   private final ReadableSubscribableDataPoint<HeadUnitFeaturePropertiesRelease2> headUnitFeaturePropertiesRelease2;
   @NotNull
   private final ReadableSubscribableDataPoint<SignalLampHashWithAliveCounter> signalLampHashWithAliveCounter;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public HeadUnitMessageBusWrapper(@NotNull AppGateway appGateway, @NotNull HeadUnit delegate) {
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
      this.componentLocked = this.delegate.getComponentLocked();
      this.compnentLockConfiguration = this.delegate.getComponentLockConfiguration();
      this.inSoftwareInstallationState = this.delegate.getInSoftwareInstallationState();
      this.displayBrightnessConfiguration = this.delegate.getDisplayBrightnessConfiguration();
      this.uiPriority = this.delegate.getUiPriority();
      this.executeInformationManagerCommandBosch = this.delegate.getExecuteInformationManagerCommandBosch();
      this.executeInformationManagerCommandIbd = this.delegate.getExecuteInformationManagerCommandIbd();
      this.executeInformationManagerCommandOem = this.delegate.getExecuteInformationManagerCommandOem();
      this.executeInformationManagerCommandSp = this.delegate.getExecuteInformationManagerCommandSp();
      this.headUnitFeaturePropertiesRelease1 = this.delegate.getHeadUnitFeaturePropertiesRelease1();
      this.headUnitFeaturePropertiesRelease2 = this.delegate.getHeadUnitFeaturePropertiesRelease2();
      this.signalLampHashWithAliveCounter = this.delegate.getSignalLampHashWithAliveCounter();
   }

   @NotNull
   protected final AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   protected final HeadUnit getDelegate() {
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
   public ReadableSubscribableDataPoint<Boolean> getComponentLocked() {
      return this.componentLocked;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> getCompnentLockConfiguration() {
      return this.compnentLockConfiguration;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getInSoftwareInstallationState() {
      return this.inSoftwareInstallationState;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<BrightnessConfiguration> getDisplayBrightnessConfiguration() {
      return this.displayBrightnessConfiguration;
   }

   @NotNull
   public ReadableSubscribableDataPoint<UByte> getUiPriority() {
      return this.uiPriority;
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
   public ReadableSubscribableDataPoint<HeadUnitFeaturePropertiesRelease1> getHeadUnitFeaturePropertiesRelease1() {
      return this.headUnitFeaturePropertiesRelease1;
   }

   @NotNull
   public ReadableSubscribableDataPoint<HeadUnitFeaturePropertiesRelease2> getHeadUnitFeaturePropertiesRelease2() {
      return this.headUnitFeaturePropertiesRelease2;
   }

   @NotNull
   public ReadableSubscribableDataPoint<SignalLampHashWithAliveCounter> getSignalLampHashWithAliveCounter() {
      return this.signalLampHashWithAliveCounter;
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/HeadUnitMessageBusWrapper$Companion;",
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
         return HeadUnitMessageBusWrapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
