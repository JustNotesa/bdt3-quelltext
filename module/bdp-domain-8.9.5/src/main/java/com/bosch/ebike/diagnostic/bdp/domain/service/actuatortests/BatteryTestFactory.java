package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/BatteryTestFactory;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DiagnosableTestFactory;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "deviceIdentifierFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;)V",
         "createComponentTest",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
         "id",
         "",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class BatteryTestFactory extends DiagnosableTestFactory {
   @NotNull
   private final Bus bus;

   @Inject
   public BatteryTestFactory(@NotNull Bus bus, @NotNull DeviceIdentifierFactory deviceIdentifierFactory) {
      super(deviceIdentifierFactory);
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(deviceIdentifierFactory, "deviceIdentifierFactory");
      this.bus = bus;
   }

   @NotNull
   public final ComponentTest createComponentTest(int id) {
      Battery diagnosable = Components.INSTANCE.Battery(id);
      TYPE_VARIANT typeVariantValue = this.bus.read(diagnosable.getDataPoints().getTypeVariant());
      if (typeVariantValue == null) {
         typeVariantValue = TYPE_VARIANT.BATTERY_UNKNOWN;
      }

      TYPE_VARIANT typeVariant = typeVariantValue;
      DeviceIdentifier deviceId = this.createDeviceIdentifier(diagnosable);
      ActuatorTest[] batteryActuatorTests = new ActuatorTest[]{
         new ActuatorTest(ActuatorTestId.BBP_BUTTON_TEST, CollectionsKt.listOf(ActuatorTestStepId.BBP_BUTTON_POWER), typeVariant, deviceId),
         new ActuatorTest(ActuatorTestId.BBP_LED_TEST, CollectionsKt.listOf(ActuatorTestStepId.BBP_LED_BLUE), typeVariant, deviceId)
      };
      List actuatorTests = CollectionsKt.listOf(batteryActuatorTests);
      return new ComponentTest(Components.INSTANCE.Battery(id), actuatorTests);
   }
}
