package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

public class WalkAssistConfiguration {
   private Boolean isEnabled;
   private Integer speed;

   public WalkAssistConfiguration(boolean isEnabled, int speed) {
      this.isEnabled = isEnabled;
      this.speed = speed;
   }

   public Boolean isEnabled() {
      return this.isEnabled;
   }

   public Integer getSpeed() {
      return this.speed;
   }
}
