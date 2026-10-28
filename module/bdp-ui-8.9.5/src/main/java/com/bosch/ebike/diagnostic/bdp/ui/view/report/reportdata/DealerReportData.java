package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import org.apache.commons.lang3.StringUtils;

public class DealerReportData extends ReportData {
   private String notAvailableText;
   private DiagnosticToolReportData diagnosticToolReportData = new DiagnosticToolReportData();
   private EBikeStatisticsReportData eBikeStatisticsReportData = new EBikeStatisticsReportData();

   public String getDiagnosticToolInfoHeader() {
      return this.diagnosticToolReportData.getHeader();
   }

   public void setDiagnosticToolInfoHeader(String diagnosticToolInfoHeader) {
      this.diagnosticToolReportData.setHeader(diagnosticToolInfoHeader);
   }

   public String getLicenseNumberLabel() {
      return this.diagnosticToolReportData.getLicenseNumberLabel();
   }

   public void setLicenseNumberLabel(String licenseNumberLabel) {
      this.diagnosticToolReportData.setLicenseNumberLabel(licenseNumberLabel);
   }

   public String getLicenseNumber() {
      return this.diagnosticToolReportData.getLicenseNumber();
   }

   public void setLicenseNumber(String licenseNumber) {
      this.diagnosticToolReportData.setLicenseNumber(licenseNumber);
   }

   public String getDongleIdLabel() {
      return this.diagnosticToolReportData.getDongleIdLabel();
   }

   public void setDongleIdLabel(String dongleIdLabel) {
      this.diagnosticToolReportData.setDongleIdLabel(dongleIdLabel);
   }

   public String getDongleId() {
      return this.diagnosticToolReportData.getDongleId();
   }

   public void setDongleId(String dongleId) {
      this.diagnosticToolReportData.setDongleId(dongleId);
   }

   public String getDateOfExpiryLabel() {
      return this.diagnosticToolReportData.getDateOfExpiryLabel();
   }

   public void setDateOfExpiryLabel(String dateOfExpiryLabel) {
      this.diagnosticToolReportData.setDateOfExpiryLabel(dateOfExpiryLabel);
   }

   public String getDateOfExpiry() {
      return this.diagnosticToolReportData.getDateOfExpiry();
   }

   public void setDateOfExpiry(String dateOfExpiry) {
      this.diagnosticToolReportData.setDateOfExpiry(dateOfExpiry);
   }

   public String getToolUpdateAvailableLabel() {
      return this.diagnosticToolReportData.getToolUpdateAvailableLabel();
   }

   public void setToolUpdateAvailableLabel(String toolUpdateAvailableLabel) {
      this.diagnosticToolReportData.setToolUpdateAvailableLabel(toolUpdateAvailableLabel);
   }

   public String getToolUpdateAvailable() {
      return this.diagnosticToolReportData.getToolUpdateAvailable();
   }

   public void setToolUpdateAvailable(String toolUpdateAvailable) {
      this.diagnosticToolReportData.setToolUpdateAvailable(toolUpdateAvailable);
   }

   public boolean isManipulationDetectionVisible() {
      return this.eBikeStatisticsReportData.isManipulationDetectionVisible();
   }

   public void setManipulationDetectionVisible(boolean manipulationDetectionVisible) {
      this.eBikeStatisticsReportData.setManipulationDetectionVisible(manipulationDetectionVisible);
   }

   public String getManipulationDetectionLabel() {
      return this.eBikeStatisticsReportData.getManipulationDetectionLabel();
   }

   public void setManipulationDetectionLabel(String manipulationDetectionLabel) {
      this.eBikeStatisticsReportData.setManipulationDetectionLabel(manipulationDetectionLabel);
   }

   public String getManipulationDetection() {
      return StringUtils.isNotEmpty(this.eBikeStatisticsReportData.getManipulationDetection())
         ? this.eBikeStatisticsReportData.getManipulationDetection()
         : this.notAvailableText;
   }

   public void setManipulationDetection(String manipulationDetection) {
      this.eBikeStatisticsReportData.setManipulationDetection(manipulationDetection);
   }

   public String getTotalDistanceLabel() {
      return this.eBikeStatisticsReportData.getTotalDistanceLabel();
   }

   public void setTotalDistanceLabel(String totalDistanceLabel) {
      this.eBikeStatisticsReportData.setTotalDistanceLabel(totalDistanceLabel);
   }

   public String getTotalDistance() {
      return StringUtils.isNotEmpty(this.eBikeStatisticsReportData.getTotalDistance())
         ? this.eBikeStatisticsReportData.getTotalDistance()
         : this.notAvailableText;
   }

   public void setTotalDistance(String totalDistance) {
      this.eBikeStatisticsReportData.setTotalDistance(totalDistance);
   }

   public String getPowerOnTimeLabel() {
      return this.eBikeStatisticsReportData.getPowerOnTimeLabel();
   }

   public void setPowerOnTimeLabel(String powerOnTimeLabel) {
      this.eBikeStatisticsReportData.setPowerOnTimeLabel(powerOnTimeLabel);
   }

   public String getPowerOnTime() {
      return StringUtils.isNotEmpty(this.eBikeStatisticsReportData.getPowerOnTime()) ? this.eBikeStatisticsReportData.getPowerOnTime() : this.notAvailableText;
   }

   public void setPowerOnTime(String powerOnTime) {
      this.eBikeStatisticsReportData.setPowerOnTime(powerOnTime);
   }

   public String getPowerOnTimeWithDriveUnitLabel() {
      return this.eBikeStatisticsReportData.getPowerOnTimeWithDriveUnitLabel();
   }

   public void setPowerOnTimeWithDriveUnitLabel(String powerOnTimeWithDriveUnitLabel) {
      this.eBikeStatisticsReportData.setPowerOnTimeWithDriveUnitLabel(powerOnTimeWithDriveUnitLabel);
   }

   public String getPowerOnTimeWithDriveUnit() {
      return this.eBikeStatisticsReportData.getPowerOnTimeWithDriveUnit();
   }

   public void setPowerOnTimeWithDriveUnit(String powerOnTimeWithDriveUnit) {
      this.eBikeStatisticsReportData.setPowerOnTimeWithDriveUnit(powerOnTimeWithDriveUnit);
   }

   public String getEbikeStatisticsMapTitle() {
      return this.eBikeStatisticsReportData.getHeader();
   }

   public void setEbikeStatisticsMapTitle(String eBikeStatisticsMapTitle) {
      this.eBikeStatisticsReportData.setHeader(eBikeStatisticsMapTitle);
   }

   public String getStartAssistanceModeLabel() {
      return this.eBikeReportData.getSupportModeReportData().getStartAssistanceModeLabel();
   }

   public void setStartAssistanceModeLabel(String startAssistanceModeLabel) {
      this.eBikeReportData.getSupportModeReportData().setStartAssistanceModeLabel(startAssistanceModeLabel);
   }

   public String getStartAssistanceMode() {
      return this.eBikeReportData.getSupportModeReportData().getStartAssistanceMode();
   }

   public void setStartAssistanceMode(String startAssistanceMode) {
      this.eBikeReportData.getSupportModeReportData().setStartAssistanceMode(startAssistanceMode);
   }

   public String getAssistanceModeConfigLockedLabel() {
      return this.eBikeReportData.getSupportModeReportData().getAssistanceModeConfigLockedLabel();
   }

   public void setAssistanceModeConfigLockedLabel(String assistanceModeConfigLockedLabel) {
      this.eBikeReportData.getSupportModeReportData().setAssistanceModeConfigLockedLabel(assistanceModeConfigLockedLabel);
   }

   public String getAssistanceModeConfigLocked() {
      return this.eBikeReportData.getSupportModeReportData().getAssistanceModeConfigLocked();
   }

   public void setAssistanceModeConfigLocked(String assistanceModeConfigLocked) {
      this.eBikeReportData.getSupportModeReportData().setAssistanceModeConfigLocked(assistanceModeConfigLocked);
   }

   public String getAddingAssistModesLockedLabel() {
      return this.eBikeReportData.getSupportModeReportData().getAddingAssistModesLockedLabel();
   }

   public void setAddingAssistModesLockedLabel(String addingAssistModesLockedLabel) {
      this.eBikeReportData.getSupportModeReportData().setAddingAssistModesLockedLabel(addingAssistModesLockedLabel);
   }

   public String getAddingAssistModesLocked() {
      return this.eBikeReportData.getSupportModeReportData().getAddingAssistModesLocked();
   }

   public void setAddingAssistModesLocked(String addingAssistModesLocked) {
      this.eBikeReportData.getSupportModeReportData().setAddingAssistModesLocked(addingAssistModesLocked);
   }

   public void setNotAvailableText(String notAvailableText) {
      this.notAvailableText = notAvailableText;
   }
}
