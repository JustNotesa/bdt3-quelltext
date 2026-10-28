package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IdentityDeviceIdentifier;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "()V",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "domain-framework"
   }
)
public final class IdentityDeviceIdentifier implements DeviceIdentifier {
   @Override
   public boolean equals(@Nullable Object other) {
      return this == other;
   }

   @Override
   public int hashCode() {
      return this.getClass().hashCode();
   }
}
