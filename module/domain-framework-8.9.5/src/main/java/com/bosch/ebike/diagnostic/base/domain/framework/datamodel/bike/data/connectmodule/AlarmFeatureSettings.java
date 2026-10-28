package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule;

public class AlarmFeatureSettings {
   private final AlarmFeatureSetting alarmOnSignificantMovement;
   private final AlarmFeatureSetting alarmOnMovement;

   public AlarmFeatureSettings(AlarmFeatureSetting alarmOnMovement, AlarmFeatureSetting alarmOnSignificantMovement) {
      this.alarmOnSignificantMovement = alarmOnSignificantMovement;
      this.alarmOnMovement = alarmOnMovement;
   }

   public AlarmFeatureSetting getAlarmOnSignificantMovement() {
      return this.alarmOnSignificantMovement;
   }

   public AlarmFeatureSetting getAlarmOnMovement() {
      return this.alarmOnMovement;
   }
}
