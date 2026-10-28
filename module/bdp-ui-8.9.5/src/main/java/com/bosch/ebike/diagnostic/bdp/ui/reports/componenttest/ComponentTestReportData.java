package com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle;
import java.util.ArrayList;
import java.util.List;

public class ComponentTestReportData extends ReportWithHeaderAndSubtitle {
   private String fontFamily;
   private String labelSecondColumn;
   private String noteLabel;
   private PostalInformationReportData dealerInformation = new PostalInformationReportData();
   private EBikeInformationReportData eBikeInformationReportData = new EBikeInformationReportData();
   private final List<ActuatorTestResultsReportData> actuatorTestResultsReportData = new ArrayList<>();

   public String getFontFamily() {
      return this.fontFamily;
   }

   public void setFontFamily(String fontFamily) {
      this.fontFamily = fontFamily;
   }

   public PostalInformationReportData getDealerInformation() {
      return this.dealerInformation;
   }

   public void setDealerInformation(PostalInformationReportData dealerInformation) {
      this.dealerInformation = dealerInformation;
   }

   public EBikeInformationReportData getEBikeInformationReportData() {
      return this.eBikeInformationReportData;
   }

   public void setEBikeInformationReportData(EBikeInformationReportData eBikeInformationReportData) {
      this.eBikeInformationReportData = eBikeInformationReportData;
   }

   public List<ActuatorTestResultsReportData> getActuatorTestResultsReportData() {
      return this.actuatorTestResultsReportData;
   }

   public String getLabelSecondColumn() {
      return this.labelSecondColumn;
   }

   public void setLabelSecondColumn(String labelSecondColumn) {
      this.labelSecondColumn = labelSecondColumn;
   }

   public String getNoteLabel() {
      return this.noteLabel;
   }

   public void setNoteLabel(String noteLabel) {
      this.noteLabel = noteLabel;
   }
}
