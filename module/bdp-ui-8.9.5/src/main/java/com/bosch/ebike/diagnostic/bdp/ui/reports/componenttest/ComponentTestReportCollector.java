package com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress.DataPoints.ComponentTestResults;
import com.bosch.ebike.diagnostic.bdp.ui.reports.ActuatorTestReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.reports.BikeDataCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview.ActuatorTestResultCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;

public class ComponentTestReportCollector {
   @Inject
   Bus bus;
   @Inject
   ActuatorTestResultCollector resultsCollector;
   @Inject
   BikeDataCollector bikeDataCollector;
   @Inject
   ComponentTestTextsProvider componentTestTextsProvider;
   @Inject
   ActuatorTestReportGenerator actuatorTestReportGenerator;
   @Inject
   EBikeInformationReportCollector eBikeInformationReportCollector;

   public ComponentTestReportData getReportData() {
      ComponentTestReportData reportData = new ComponentTestReportData();
      this.addHeaderData(reportData);
      reportData.setTitle(this.componentTestTextsProvider.componentTestTitle());
      this.addPostalInformation(reportData);
      reportData.setEBikeInformationReportData(this.eBikeInformationReportCollector.getEBikeInformationFromBikeDataCollector());
      this.addComponentTestData(reportData);
      reportData.setSubtitleLabel(this.actuatorTestReportGenerator.getExecutedOnLabel());
      reportData.setSubtitleValue(
         this.actuatorTestReportGenerator.getExecutedOnValue(ZonedDateTime.now(), this.eBikeInformationReportCollector.getOdometerValue())
      );
      return reportData;
   }

   protected void addHeaderData(ComponentTestReportData data) {
      ZonedDateTime creationDate = this.getCreateDate();
      String toolVersion = this.getToolVersion();
      this.actuatorTestReportGenerator.addHeaderData(data, creationDate, toolVersion);
      data.setLabelSecondColumn(this.componentTestTextsProvider.testTableSecondColumn());
      data.setNoteLabel(this.componentTestTextsProvider.noteLabel());
      data.setTitle(this.componentTestTextsProvider.componentTestTitle());
   }

   private String getToolVersion() {
      Semver currentVersion = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0"));
      return currentVersion.toString();
   }

   private ZonedDateTime getCreateDate() {
      return OffsetDateTime.now().toZonedDateTime();
   }

   protected void addPostalInformation(ComponentTestReportData reportData) {
      this.actuatorTestReportGenerator.addPostalInformation(reportData);
   }

   protected void addComponentTestData(ComponentTestReportData reportData) {
      ComponentTestResultList testResults = this.bus.read(ComponentTestResults.INSTANCE);
      this.resultsCollector.addActuatorTestResults(reportData, testResults);
   }
}
