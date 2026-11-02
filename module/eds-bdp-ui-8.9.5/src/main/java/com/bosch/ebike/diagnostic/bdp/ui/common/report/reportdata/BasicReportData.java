package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

public interface BasicReportData {
   ReportHeaderTexts getReportHeaderTexts();

   void setReportHeaderTexts(ReportHeaderTexts reportHeaderTexts);

   ReportFooterTexts getReportFooterTexts();

   void setReportFooterTexts(ReportFooterTexts reportFooterTexts);

   String getTitle();

   void setTitle(String title);

   String getSubtitleLabel();

   void setSubtitleLabel(String subtitleLabel);

   String getSubtitleValue();

   void setSubtitleValue(String subtitleValue);
}
