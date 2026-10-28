package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BleDeviceIdentifier;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/CanDeviceIdentifier;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IdentityDeviceIdentifier;",
         "domain-framework"
   }
)
public sealed interface DeviceIdentifier permits BleDeviceIdentifier, CanDeviceIdentifier, IdentityDeviceIdentifier {
}
