package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

public class EBikeStatisticsReportData {
   private String header;
   private boolean manipulationDetectionVisible = true;
   private String manipulationDetectionLabel;
   private String manipulationDetection;
   private String totalDistanceLabel;
   private String totalDistance;
   private String powerOnTimeLabel;
   private String powerOnTime;
   private String powerOnTimeWithDriveUnitLabel;
   private String powerOnTimeWithDriveUnit;

   public String getHeader() {
      return this.header;
   }

   public void setHeader(String header) {
      this.header = header;
   }

   public boolean isManipulationDetectionVisible() {
      return this.manipulationDetectionVisible;
   }

   public void setManipulationDetectionVisible(boolean manipulationDetectionVisible) {
      this.manipulationDetectionVisible = manipulationDetectionVisible;
   }

   public String getManipulationDetectionLabel() {
      return this.manipulationDetectionLabel;
   }

   public void setManipulationDetectionLabel(String manipulationDetectionLabel) {
      this.manipulationDetectionLabel = manipulationDetectionLabel;
   }

   public String getManipulationDetection() {
      return this.manipulationDetection;
   }

   public void setManipulationDetection(String manipulationDetection) {
      this.manipulationDetection = manipulationDetection;
   }

   public String getTotalDistanceLabel() {
      return this.totalDistanceLabel;
   }

   public void setTotalDistanceLabel(String totalDistanceLabel) {
      this.totalDistanceLabel = totalDistanceLabel;
   }

   public String getTotalDistance() {
      return this.totalDistance;
   }

   public void setTotalDistance(String totalDistance) {
      this.totalDistance = totalDistance;
   }

   public String getPowerOnTimeLabel() {
      return this.powerOnTimeLabel;
   }

   public void setPowerOnTimeLabel(String powerOnTimeLabel) {
      this.powerOnTimeLabel = powerOnTimeLabel;
   }

   public String getPowerOnTime() {
      return this.powerOnTime;
   }

   public void setPowerOnTime(String powerOnTime) {
      this.powerOnTime = powerOnTime;
   }

   public String getPowerOnTimeWithDriveUnitLabel() {
      return this.powerOnTimeWithDriveUnitLabel;
   }

   public void setPowerOnTimeWithDriveUnitLabel(String powerOnTimeWithDriveUnitLabel) {
      this.powerOnTimeWithDriveUnitLabel = powerOnTimeWithDriveUnitLabel;
   }

   public String getPowerOnTimeWithDriveUnit() {
      return this.powerOnTimeWithDriveUnit;
   }

   public void setPowerOnTimeWithDriveUnit(String powerOnTimeWithDriveUnit) {
      this.powerOnTimeWithDriveUnit = powerOnTimeWithDriveUnit;
   }
}
