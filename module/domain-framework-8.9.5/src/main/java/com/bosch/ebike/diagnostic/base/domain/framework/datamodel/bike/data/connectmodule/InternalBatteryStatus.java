package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule;

import java.util.Arrays;
import java.util.Optional;

public enum InternalBatteryStatus {
   CHARGE_GOOD(0),
   NEED_CHARGE(1),
   CRITICAL(2),
   DEFECTIVE(3);

   private final int id;

   InternalBatteryStatus(int id) {
      this.id = id;
   }

   public static InternalBatteryStatus fromId(int id) {
      Optional<InternalBatteryStatus> batteryStatus = Arrays.stream(values()).filter(status -> status.id == id).findFirst();
      if (batteryStatus.isPresent()) {
         return batteryStatus.get();
      } else {
         throw new IllegalArgumentException("Invalid Id");
      }
   }
}
