package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanDeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "createDeviceIdentifier",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "diagnosable",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "Companion",
         "bdp-domain"
   }
)
public final class DeviceIdentifierFactory {
   @NotNull
   public static final DeviceIdentifierFactory.Companion Companion = new DeviceIdentifierFactory.Companion(null);
   @NotNull
   private final Bus bus;
   private static final Logger LOGGER = LoggerFactory.getLogger(DeviceIdentifierFactory.class);

   @Inject
   private DeviceIdentifierFactory(Bus bus) {
      this.bus = bus;
   }

   @Nullable
   public final DeviceIdentifier createDeviceIdentifier(@NotNull Diagnosable diagnosable) {
      Intrinsics.checkNotNullParameter(diagnosable, "diagnosable");
      Diagnosable currentDiagnosable = diagnosable;
      DeviceIdentifier deviceIdentifier;
      if (currentDiagnosable instanceof Component) {
         String serialNumber = this.bus.read(((Component)diagnosable).getDataPoints().getSerialNumber());
         String productCode = this.bus.read(((Component)diagnosable).getDataPoints().getProductCode());
         if (serialNumber != null && productCode != null) {
            deviceIdentifier = new CanDeviceIdentifier(diagnosable, serialNumber, productCode);
         } else {
            LOGGER.error("Could not create DeviceIdentifier for diagnosable {}", diagnosable);
            deviceIdentifier = (CanDeviceIdentifier)null;
         }

         deviceIdentifier = deviceIdentifier;
      } else if (currentDiagnosable instanceof BleDevice) {
         byte[] macAddress = this.bus.read(((BleDevice)diagnosable).getDataPoints().getBleAddress());
         byte[] macAddressValue = macAddress;
         if (macAddress == null) {
            macAddressValue = new byte[0];
         }

         byte[] macAddressNotNull = macAddressValue;
         deviceIdentifier = new BleDeviceIdentifier(macAddressNotNull);
      } else {
         LOGGER.error("Could not create DeviceIdentifier for diagnosable {}", diagnosable);
         deviceIdentifier = (DeviceIdentifier)null;
      }

      return deviceIdentifier;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/DeviceIdentifierFactory$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
