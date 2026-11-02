package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0006H\u0000\u00a2\u0006\u0002\b\u0007J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0000\u00a2\u0006\u0002\b\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/TestAvailability;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "isLightPowerPortAvailable",
         "",
         "isLightPowerPortAvailable$bdp_domain",
         "isSpeedSensorAvailable",
         "speedSourceConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
         "isSpeedSensorAvailable$bdp_domain",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class TestAvailability {
   @NotNull
   private final Bus bus;

   @Inject
   public TestAvailability(@NotNull Bus bus) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
   }

   public final boolean isSpeedSensorAvailable$bdp_domain(@NotNull SpeedSourceConfigurationEnum speedSourceConfiguration) {
      Intrinsics.checkNotNullParameter(speedSourceConfiguration, "speedSourceConfiguration");
      OemSpeedSourceConfiguration oemSpeedSourceConfigurationValue = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemSpeedSourceConfiguration());
      if (oemSpeedSourceConfigurationValue == null) {
         return false;
      }

      OemSpeedSourceConfiguration oemSpeedSourceConfiguration = oemSpeedSourceConfigurationValue;
      SpeedSourceConfigurationEnum oemSpeedSource = oemSpeedSourceConfiguration.getOemSpeedSource();
      SpeedSourceConfigurationEnum oemSecondSpeedSource = oemSpeedSourceConfiguration.getOemSecondSpeedSource();
      return speedSourceConfiguration == oemSpeedSource || speedSourceConfiguration == oemSecondSpeedSource;
   }

   public final boolean isLightPowerPortAvailable$bdp_domain() {
      return Intrinsics.areEqual(true, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeLightAvailable()));
   }
}
