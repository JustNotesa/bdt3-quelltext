package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DriveUnitTestFactory;",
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
         "getDefaultTests",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class DriveUnitTestFactory extends DiagnosableTestFactory {
   @NotNull
   private final Bus bus;
   @NotNull
   private final TestAvailability testAvailability;

   @Inject
   public DriveUnitTestFactory(@NotNull Bus bus, @NotNull TestAvailability testAvailability, @NotNull DeviceIdentifierFactory deviceIdentifierFactory) {
      super(deviceIdentifierFactory);
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(testAvailability, "testAvailability");
      Intrinsics.checkNotNullParameter(deviceIdentifierFactory, "deviceIdentifierFactory");
      this.bus = bus;
      this.testAvailability = testAvailability;
   }

   @Nullable
   public final ComponentTest createComponentTest() {
      List actuatorTests = this.getDefaultTests();
      return !actuatorTests.isEmpty() ? new ComponentTest(DriveUnit.INSTANCE, actuatorTests) : (ComponentTest)null;
   }

   private final List<ActuatorTest> getDefaultTests() {
      TYPE_VARIANT typeVariantValue = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getTypeVariant());
      if (typeVariantValue == null) {
         typeVariantValue = TYPE_VARIANT.DRIVE_UNIT_UNKNOWN;
      }

      TYPE_VARIANT typeVariant = typeVariantValue;
      DeviceIdentifier deviceId = this.createDeviceIdentifier(DriveUnit.INSTANCE);
      List actuatorTests = new ArrayList();
      if (this.testAvailability.isLightPowerPortAvailable$bdp_domain()) {
         actuatorTests.add(
            new ActuatorTest(ActuatorTestId.LIGHT_POWER_PORT_TEST, CollectionsKt.listOf(ActuatorTestStepId.LIGHT_POWER_PORT_STEP), typeVariant, deviceId)
         );
      }

      if (this.testAvailability.isSpeedSensorAvailable$bdp_domain(SpeedSourceConfigurationEnum.REED)) {
         actuatorTests.add(new ActuatorTest(ActuatorTestId.REED_SPEED_SENSOR_TEST, CollectionsKt.listOf(ActuatorTestStepId.REED_SENSOR), typeVariant, deviceId));
      }

      if (this.testAvailability.isSpeedSensorAvailable$bdp_domain(SpeedSourceConfigurationEnum.RIM_MAGNET)) {
         actuatorTests.add(new ActuatorTest(ActuatorTestId.RIM_SPEED_SENSOR_TEST, CollectionsKt.listOf(ActuatorTestStepId.RIM_SENSOR), typeVariant, deviceId));
      }

      return CollectionsKt.toList(actuatorTests);
   }
}
