package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData;

public class EBikeReportData {
   private EBikeInformationReportData eBikeInformationReportData = new EBikeInformationReportData();
   private SupportModeReportData supportModeReportData = new SupportModeReportData();
   private RideStatisticsReportData rideStatisticsReportData = new RideStatisticsReportData();
   private EBikeStatisticsReportData eBikeStatisticsReportData = new EBikeStatisticsReportData();

   public EBikeInformationReportData geteBikeInformationReportData() {
      return this.eBikeInformationReportData;
   }

   public void seteBikeInformationReportData(EBikeInformationReportData eBikeInformationReportData) {
      this.eBikeInformationReportData = eBikeInformationReportData;
   }

   public SupportModeReportData getSupportModeReportData() {
      return this.supportModeReportData;
   }

   public void setSupportModeReportData(SupportModeReportData supportModeReportData) {
      this.supportModeReportData = supportModeReportData;
   }

   public RideStatisticsReportData getRideStatisticsReportData() {
      return this.rideStatisticsReportData;
   }

   public void setRideStatisticsReportData(RideStatisticsReportData rideStatisticsReportData) {
      this.rideStatisticsReportData = rideStatisticsReportData;
   }

   public EBikeStatisticsReportData geteBikeStatisticsReportData() {
      return this.eBikeStatisticsReportData;
   }

   public void seteBikeStatisticsReportData(EBikeStatisticsReportData eBikeStatisticsReportData) {
      this.eBikeStatisticsReportData = eBikeStatisticsReportData;
   }
}
