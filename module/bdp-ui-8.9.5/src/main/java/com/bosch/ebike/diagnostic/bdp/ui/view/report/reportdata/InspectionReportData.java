package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.FontFamily;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import java.util.LinkedHashMap;
import java.util.Map;

public class InspectionReportData<CAT extends InspectionReportDataCategory, CHECK extends InspectionReportDataChecks> extends ReportWithHeaderAndSubtitle {
   private FontFamily fontFamily = FontFamily.DEFAULT;
   private String noteTitle;
   private String note;
   private Map<CAT, Map<ServiceAction, CHECK>> categories = new LinkedHashMap<>();
   private PostalInformationReportData dealerInformation = new PostalInformationReportData();
   private EBikeInformationReportData eBikeInformationReportData = new EBikeInformationReportData();

   public FontFamily getFontFamily() {
      return this.fontFamily;
   }

   public void setFontFamily(FontFamily fontFamily) {
      this.fontFamily = fontFamily;
   }

   public String getNoteTitle() {
      return this.noteTitle;
   }

   public void setNoteTitle(String noteTitle) {
      this.noteTitle = noteTitle;
   }

   public String getNote() {
      return this.note;
   }

   public void setNote(String note) {
      this.note = note;
   }

   public void setCategories(Map<CAT, Map<ServiceAction, CHECK>> categories) {
      this.categories = categories;
   }

   public Map<CAT, Map<ServiceAction, CHECK>> getCategories() {
      return this.categories;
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
}
