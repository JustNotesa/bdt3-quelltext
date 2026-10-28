package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReportData extends ReportWithHeaderAndSubtitle {
   private String fontFamily;
   private PostalInformationReportData dealerInformation = new PostalInformationReportData();
   private final PostalInformationReportData customerInformation = new PostalInformationReportData();
   protected EBikeReportData eBikeReportData = new EBikeReportData();
   private List<ComponentReportData> componentReportDataList = new ArrayList<>();

   public PostalInformationReportData getDealerInformation() {
      return this.dealerInformation;
   }

   public void setDealerInformation(PostalInformationReportData dealerInformation) {
      this.dealerInformation = dealerInformation;
   }

   public PostalInformationReportData getCustomerInformation() {
      return this.customerInformation;
   }

   public String getEbikeInformationHeader() {
      return this.eBikeReportData.geteBikeInformationReportData().getHeader();
   }

   public void setEbikeInformationHeader(String eBikeInformationHeader) {
      this.eBikeReportData.geteBikeInformationReportData().setEBikeInformationHeader(eBikeInformationHeader);
   }

   public String getStatisticsTitle() {
      return this.eBikeReportData.getRideStatisticsReportData().getHeader();
   }

   public void setStatisticsTitle(String statisticsTitle) {
      this.eBikeReportData.getRideStatisticsReportData().setHeader(statisticsTitle);
   }

   public String getLastResetDateText() {
      return this.eBikeReportData.getRideStatisticsReportData().getLastResetDateText();
   }

   public void setLastResetDateText(String lastResetDate) {
      this.eBikeReportData.getRideStatisticsReportData().setLastResetDateText(lastResetDate);
   }

   public String getStatisticsTotalKmLabel() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsTotalKmLabel();
   }

   public void setStatisticsTotalKmLabel(String statisticsTotalKmLabel) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsTotalKmLabel(statisticsTotalKmLabel);
   }

   public String getStatisticsTotalKm() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsTotalKm();
   }

   public void setStatisticsTotalKm(String statisticsTotalKm) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsTotalKm(statisticsTotalKm);
   }

   public String getStatisticsTotalEnergyLabel() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsTotalEnergyLabel();
   }

   public void setStatisticsTotalEnergyLabel(String statisticsTotalEnergyLabel) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsTotalEnergyLabel(statisticsTotalEnergyLabel);
   }

   public String getStatisticsTotalEnergy() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsTotalEnergy();
   }

   public void setStatisticsTotalEnergy(String statisticsTotalEnergy) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsTotalEnergy(statisticsTotalEnergy);
   }

   public String getStatisticsEnergyWithoutMotorLabel() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsEnergyWithoutMotorLabel();
   }

   public void setStatisticsEnergyWithoutMotorLabel(String statisticsEnergyWithoutMotorLabel) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsEnergyWithoutMotorLabel(statisticsEnergyWithoutMotorLabel);
   }

   public String getStatisticsEnergyWithoutMotor() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsEnergyWithoutMotor();
   }

   public void setStatisticsEnergyWithoutMotor(String statisticsEnergyWithoutMotor) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsEnergyWithoutMotor(statisticsEnergyWithoutMotor);
   }

   public String getStatisticsAverageRiderCadenceLabel() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsAverageRiderCadenceLabel();
   }

   public void setStatisticsAverageRiderCadenceLabel(String statisticsAverageRiderCadenceLabel) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsAverageRiderCadenceLabel(statisticsAverageRiderCadenceLabel);
   }

   public String getStatisticsAverageRiderCadence() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsAverageRiderCadence();
   }

   public void setStatisticsAverageRiderCadence(String statisticsAverageRiderCadence) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsAverageRiderCadence(statisticsAverageRiderCadence);
   }

   public String getStatisticsEnergyWithMotorLabel() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsEnergyWithMotorLabel();
   }

   public void setStatisticsEnergyWithMotorLabel(String statisticsEnergyWithMotorLabel) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsEnergyWithMotorLabel(statisticsEnergyWithMotorLabel);
   }

   public String getStatisticsEnergyWithMotor() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsEnergyWithMotor();
   }

   public void setStatisticsEnergyWithMotor(String value) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsEnergyWithMotor(value);
   }

   public void setEBikeInformationsMap(Map<String, String> eBikeInformationsMap) {
      this.eBikeReportData.geteBikeInformationReportData().setEBikeInformationsMap(eBikeInformationsMap);
   }

   public Map<String, String> getEBikeInformationsMap() {
      return this.eBikeReportData.geteBikeInformationReportData().getEBikeInformationsMap();
   }

   public List<ComponentReportData> getComponentReportDataList() {
      return this.componentReportDataList;
   }

   public void setComponentReportDataList(List<ComponentReportData> componentReportDataList) {
      this.componentReportDataList = componentReportDataList;
   }

   public HtmlChartData getSupportModeChartData() {
      return this.eBikeReportData.getRideStatisticsReportData().getRideStatisticsChart();
   }

   public void setSupportModeChartData(HtmlChartData htmlChartData) {
      this.eBikeReportData.getRideStatisticsReportData().setRideStatisticsChart(htmlChartData);
   }

   public String getFontFamily() {
      return this.fontFamily;
   }

   public void setFontFamily(String fontFamily) {
      this.fontFamily = fontFamily;
   }

   public SupportModeReportData getSupportModeReportData() {
      return this.eBikeReportData.getSupportModeReportData();
   }

   public String getSupportModeHeader() {
      return this.eBikeReportData.getSupportModeReportData().getHeader();
   }

   public void setSupportModeHeader(String supportModeHeader) {
      this.eBikeReportData.getSupportModeReportData().setHeader(supportModeHeader);
   }

   public List<SupportModeData> getSupportModesList() {
      return this.eBikeReportData.getSupportModeReportData().getSupportModesDataList();
   }

   public void setSupportModesList(List<SupportModeData> supportModesList) {
      this.eBikeReportData.getSupportModeReportData().setSupportModesDataList(supportModesList);
   }

   public String getSupportModesSettingHeader() {
      return this.eBikeReportData.getSupportModeReportData().getSupportModesSettingHeader();
   }

   public void setSupportModesSettingHeader(String supportModesSettingHeader) {
      this.eBikeReportData.getSupportModeReportData().setSupportModesSettingHeader(supportModesSettingHeader);
   }

   public String getSupportModesShortNameHeader() {
      return this.eBikeReportData.getSupportModeReportData().getSupportModesShortNameHeader();
   }

   public void setSupportModesShortNameHeader(String supportModesShortNameHeader) {
      this.eBikeReportData.getSupportModeReportData().setSupportModesShortNameHeader(supportModesShortNameHeader);
   }

   public String getSupportModesLongNameHeader() {
      return this.eBikeReportData.getSupportModeReportData().getSupportModesLongNameHeader();
   }

   public void setSupportModesLongNameHeader(String supportModesLongNameHeader) {
      this.eBikeReportData.getSupportModeReportData().setSupportModesLongNameHeader(supportModesLongNameHeader);
   }

   public String getSupportModesApplicationHeader() {
      return this.eBikeReportData.getSupportModeReportData().getSupportModesApplicationHeader();
   }

   public void setSupportModesApplicationHeader(String supportModesApplicationHeader) {
      this.eBikeReportData.getSupportModeReportData().setSupportModesApplicationHeader(supportModesApplicationHeader);
   }
}
