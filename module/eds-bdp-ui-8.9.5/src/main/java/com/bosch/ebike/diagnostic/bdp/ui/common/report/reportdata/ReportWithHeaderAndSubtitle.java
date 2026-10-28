package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

public class ReportWithHeaderAndSubtitle implements BasicReportData {
   protected ReportHeaderTexts headerTexts;
   protected ReportFooterTexts footerTexts;
   protected String title;
   protected String subtitleLabel;
   protected String subtitleValue;

   @Override
   public ReportHeaderTexts getReportHeaderTexts() {
      return this.headerTexts;
   }

   @Override
   public void setReportHeaderTexts(ReportHeaderTexts headerTexts) {
      this.headerTexts = headerTexts;
   }

   @Override
   public ReportFooterTexts getReportFooterTexts() {
      return this.footerTexts;
   }

   @Override
   public void setReportFooterTexts(ReportFooterTexts footerTexts) {
      this.footerTexts = footerTexts;
   }

   @Override
   public String getTitle() {
      return this.title;
   }

   @Override
   public void setTitle(String title) {
      this.title = title;
   }

   @Override
   public String getSubtitleLabel() {
      return this.subtitleLabel;
   }

   @Override
   public void setSubtitleLabel(String subtitleLabel) {
      this.subtitleLabel = subtitleLabel;
   }

   @Override
   public String getSubtitleValue() {
      return this.subtitleValue;
   }

   @Override
   public void setSubtitleValue(String subtitleValue) {
      this.subtitleValue = subtitleValue;
   }
}
