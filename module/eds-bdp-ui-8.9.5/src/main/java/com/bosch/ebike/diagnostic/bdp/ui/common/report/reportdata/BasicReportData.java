package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

public interface BasicReportData {
   ReportHeaderTexts getReportHeaderTexts();

   void setReportHeaderTexts(ReportHeaderTexts var1);

   ReportFooterTexts getReportFooterTexts();

   void setReportFooterTexts(ReportFooterTexts var1);

   String getTitle();

   void setTitle(String var1);

   String getSubtitleLabel();

   void setSubtitleLabel(String var1);

   String getSubtitleValue();

   void setSubtitleValue(String var1);
}
