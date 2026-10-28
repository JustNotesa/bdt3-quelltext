package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule;

import java.util.Arrays;
import java.util.Optional;

public enum AlarmFeatureSetting {
   IMPLEMENTATION_DEFAULT(0),
   ENABLED(1),
   DISABLED(2);

   private final int id;

   AlarmFeatureSetting(int id) {
      this.id = id;
   }

   public static AlarmFeatureSetting fromId(int id) {
      Optional<AlarmFeatureSetting> alarmSetting = Arrays.stream(values()).filter(status -> status.id == id).findFirst();
      if (alarmSetting.isPresent()) {
         return alarmSetting.get();
      } else {
         throw new IllegalArgumentException("Invalid Id");
      }
   }
}
