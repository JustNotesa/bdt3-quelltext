package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/BasTestFactory;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DiagnosableTestFactory;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "testAvailability",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/TestAvailability;",
         "deviceIdentifierFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/TestAvailability;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;)V",
         "createComponentTest",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTest;",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class BasTestFactory extends DiagnosableTestFactory {
   @NotNull
   private final Bus bus;
   @NotNull
   private final TestAvailability testAvailability;

   @Inject
   private BasTestFactory(Bus bus, TestAvailability testAvailability, DeviceIdentifierFactory deviceIdentifierFactory) {
      super(deviceIdentifierFactory);
      this.bus = bus;
      this.testAvailability = testAvailability;
   }

   @NotNull
   public final ComponentTest createComponentTest() {
      TYPE_VARIANT typeVariantValue = this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getTypeVariant());
      if (typeVariantValue == null) {
         typeVariantValue = TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN;
      }

      TYPE_VARIANT typeVariant = typeVariantValue;
      DeviceIdentifier deviceId = this.createDeviceIdentifier(AntiLockBrakeSystem.INSTANCE);
      List actuatorTests = new ArrayList();
      if (this.testAvailability.isSpeedSensorAvailable$bdp_domain(SpeedSourceConfigurationEnum.ABS_REAR)) {
         actuatorTests.add(
            new ActuatorTest(ActuatorTestId.ABS_REAR_SENSOR_TEST, CollectionsKt.listOf(ActuatorTestStepId.ABS_REAR_SENSOR_STEP), typeVariant, deviceId)
         );
      }

      ActuatorTestId absWssTestId = ActuatorTestId.ABS_WSS_TEST;
      ActuatorTestStepId[] absWssStepIds = new ActuatorTestStepId[]{ActuatorTestStepId.ABS_WSS_FRONT_WHEEL, ActuatorTestStepId.ABS_WSS_REAR_WHEEL};
      actuatorTests.add(new ActuatorTest(absWssTestId, CollectionsKt.listOf(absWssStepIds), typeVariant, deviceId));
      return new ComponentTest(AntiLockBrakeSystem.INSTANCE, actuatorTests);
   }
}
