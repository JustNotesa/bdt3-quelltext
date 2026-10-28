package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

public class ConfigurationServicePartnerData {
   private String bikeId;
   private Integer walkAssistSpeed;
   private double correctedWheelSize;
   private String batteryLocKKeyNumber;

   public String getBikeId() {
      return this.bikeId;
   }

   public void setBikeId(String bikeId) {
      this.bikeId = bikeId;
   }

   public Integer getWalkAssistSpeed() {
      return this.walkAssistSpeed;
   }

   public void setWalkAssistSpeed(Integer walkAssistSpeed) {
      this.walkAssistSpeed = walkAssistSpeed;
   }

   public double getCorrectedWheelSize() {
      return this.correctedWheelSize;
   }

   public void setCorrectedWheelSize(double correctedWheelSize) {
      this.correctedWheelSize = correctedWheelSize;
   }

   public String getBatteryLocKKeyNumber() {
      return this.batteryLocKKeyNumber;
   }

   public void setBatteryLocKKeyNumber(String batteryLocKKeyNumber) {
      this.batteryLocKKeyNumber = batteryLocKKeyNumber;
   }
}
