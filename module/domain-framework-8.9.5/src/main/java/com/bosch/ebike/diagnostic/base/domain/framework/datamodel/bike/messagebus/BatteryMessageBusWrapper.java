package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.BatteryFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.Int16NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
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

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 @2\u00020\u0001:\u0001@B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0007R\u0018\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0018\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010\u0012R\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0007R\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u0007R\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020)0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u0007R\u0018\u0010/\u001a\b\u0012\u0004\u0012\u00020$0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u0007R\u0018\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u001b\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0004X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b6\u0010\u0007R\u0018\u00107\u001a\b\u0012\u0004\u0012\u00020$0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b8\u0010\u0007R\u001b\u00109\u001a\b\u0012\u0004\u0012\u00020:0\tX\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b;\u0010\fR\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\tX\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b=\u0010\fR\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020:0\u0004X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b?\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006A",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/BatteryMessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "()V",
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
         "deactivate",
         "Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "getDeactivate",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "deactivationIndication",
         "getDeactivationIndication",
         "deliveredWhOverLifetime",
         "Lkotlin/UInt;",
         "getDeliveredWhOverLifetime",
         "durationInThermalProtection",
         "getDurationInThermalProtection",
         "enableButtonTestMode",
         "getEnableButtonTestMode",
         "enableLedTestMode",
         "getEnableLedTestMode",
         "featurePropertiesRelease1",
         "Lcom/bosch/ebike/bes3/messagebus/BatteryFeaturePropertiesRelease1;",
         "getFeaturePropertiesRelease1",
         "inSoftwareInstallationState",
         "getInSoftwareInstallationState",
         "lastEndOfChargeVoltage",
         "Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor10Message;",
         "getLastEndOfChargeVoltage",
         "ledTestPatternOn",
         "getLedTestPatternOn",
         "maximumChargingCurrent",
         "Lcom/bosch/ebike/bes3/messagebus/Int16NormFactor10Message;",
         "getMaximumChargingCurrent",
         "maximumPackTemperature",
         "getMaximumPackTemperature",
         "minimumPackTemperature",
         "getMinimumPackTemperature",
         "numberOfFullChargeCycles",
         "getNumberOfFullChargeCycles",
         "presentCellTemperature",
         "",
         "getPresentCellTemperature",
         "presentCellVoltage",
         "Lkotlin/UShort;",
         "getPresentCellVoltage",
         "remainingEnergy",
         "getRemainingEnergy",
         "soCLowerLimit",
         "Lkotlin/UByte;",
         "getSoCLowerLimit",
         "soCUpperLimit",
         "getSoCUpperLimit",
         "stateOfCharge",
         "getStateOfCharge",
         "Companion",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public abstract class BatteryMessageBusWrapper extends ComponentMessageBusWrapper {
   @NotNull
   public static final BatteryMessageBusWrapper.Companion Companion = new BatteryMessageBusWrapper.Companion(null);
   @NotNull
   private static final Logger LOGGER;

   @NotNull
   public abstract ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> getComponentLockConfiguration();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Boolean> getComponentLocked();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Boolean> getDeactivationIndication();

   @NotNull
   public abstract ReadableWritableDataPoint<Boolean> getDeactivate();

   @NotNull
   public abstract ReadableSubscribableDataPoint<UByte> getStateOfCharge();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Short> getPresentCellTemperature();

   @NotNull
   public abstract ReadableSubscribableDataPoint<UShort> getPresentCellVoltage();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Uint16NormFactor10Message> getRemainingEnergy();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Boolean> getInSoftwareInstallationState();

   @NotNull
   public abstract ReadableWritableDataPoint<Boolean> getEnableLedTestMode();

   @NotNull
   public abstract ReadableWritableDataPoint<Boolean> getLedTestPatternOn();

   @NotNull
   public abstract ReadableWritableDataPoint<Boolean> getEnableButtonTestMode();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Boolean> getButtonPressed();

   @NotNull
   public abstract ReadableSubscribableDataPoint<UInt> getDeliveredWhOverLifetime();

   @NotNull
   public abstract ReadableSubscribableDataPoint<UInt> getDurationInThermalProtection();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Uint16NormFactor10Message> getLastEndOfChargeVoltage();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Int16NormFactor10Message> getMaximumChargingCurrent();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Uint16NormFactor10Message> getNumberOfFullChargeCycles();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Int16NormFactor10Message> getMaximumPackTemperature();

   @NotNull
   public abstract ReadableSubscribableDataPoint<Int16NormFactor10Message> getMinimumPackTemperature();

   @NotNull
   public abstract ReadableWritableSubscribableDataPoint<UByte> getSoCLowerLimit();

   @NotNull
   public abstract ReadableWritableSubscribableDataPoint<UByte> getSoCUpperLimit();

   @NotNull
   public abstract ReadableSubscribableDataPoint<BatteryFeaturePropertiesRelease1> getFeaturePropertiesRelease1();

   // final entfernt: Java verbietet das Verdecken finaler statischer Methoden (JVM erlaubt es)
   public static Logger access$getLOGGER$cp() {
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/BatteryMessageBusWrapper$Companion;",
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
         return BatteryMessageBusWrapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
