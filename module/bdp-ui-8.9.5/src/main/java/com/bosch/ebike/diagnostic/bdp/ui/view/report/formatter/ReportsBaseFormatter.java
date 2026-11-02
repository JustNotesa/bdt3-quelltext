package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ReportGeneratorSharedSystemWithHeadingTexts;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ&\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsBaseFormatter;",
         "",
         "valuesFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsValuesFormatter;",
         "statisticsFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsStatisticsFormatter;",
         "supportModesFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsSupportModesFormatter;",
         "postalFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;",
         "pdfReportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;",
         "commonPdfReportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsValuesFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsStatisticsFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsSupportModesFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "reportGeneratorHeadingTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ReportGeneratorSharedSystemWithHeadingTexts;",
         "addBaseReportData",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "report",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;",
         "isCustomerReport",
         "",
         "context",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "addBaseServiceBookData",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsBaseFormatter {
   @NotNull
   private final ReportsValuesFormatter valuesFormatter;
   @NotNull
   private final ReportsStatisticsFormatter statisticsFormatter;
   @NotNull
   private final ReportsSupportModesFormatter supportModesFormatter;
   @NotNull
   private final ReportsPostalFormatter postalFormatter;
   @NotNull
   private final PdfReportUtils pdfReportUtils;
   @NotNull
   private final CommonPdfReportUtils commonPdfReportUtils;
   @NotNull
   private ReportGeneratorSharedSystemWithHeadingTexts reportGeneratorHeadingTexts;

   @Inject
   public ReportsBaseFormatter(
      @NotNull ReportsValuesFormatter valuesFormatter,
      @NotNull ReportsStatisticsFormatter statisticsFormatter,
      @NotNull ReportsSupportModesFormatter supportModesFormatter,
      @NotNull ReportsPostalFormatter postalFormatter,
      @NotNull PdfReportUtils pdfReportUtils,
      @NotNull CommonPdfReportUtils commonPdfReportUtils,
      @NotNull BdPropertiesFactory bdPropertiesFactory
   ) {
      super();
      Intrinsics.checkNotNullParameter(valuesFormatter, "valuesFormatter");
      Intrinsics.checkNotNullParameter(statisticsFormatter, "statisticsFormatter");
      Intrinsics.checkNotNullParameter(supportModesFormatter, "supportModesFormatter");
      Intrinsics.checkNotNullParameter(postalFormatter, "postalFormatter");
      Intrinsics.checkNotNullParameter(pdfReportUtils, "pdfReportUtils");
      Intrinsics.checkNotNullParameter(commonPdfReportUtils, "commonPdfReportUtils");
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      this.valuesFormatter = valuesFormatter;
      this.statisticsFormatter = statisticsFormatter;
      this.supportModesFormatter = supportModesFormatter;
      this.postalFormatter = postalFormatter;
      this.pdfReportUtils = pdfReportUtils;
      this.commonPdfReportUtils = commonPdfReportUtils;
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(ReportGeneratorSharedSystemWithHeadingTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026HeadingTexts::class.java)");
      this.reportGeneratorHeadingTexts = (ReportGeneratorSharedSystemWithHeadingTexts)textProperties;
   }

   public final void addBaseReportData(
      @NotNull ReportData data,
      @NotNull com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData report,
      boolean isCustomerReport,
      @NotNull Context context
   ) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      Intrinsics.checkNotNullParameter(context, "context");
      this.addBaseServiceBookData(data, report, isCustomerReport, context);
      report.setReportHeaderTexts(this.pdfReportUtils.getReportHeaderTexts());
      report.setReportFooterTexts(this.pdfReportUtils.getReportFooterTexts());
      ReportsPostalFormatter postalFormatterValue = this.postalFormatter;
      PostalInformationReportData postalInformation = report.getCustomerInformation();
      Intrinsics.checkNotNullExpressionValue(postalInformation, "report.customerInformation");
      postalFormatterValue.addCustomerData(postalInformation);
      postalFormatterValue = this.postalFormatter;
      postalInformation = report.getDealerInformation();
      Intrinsics.checkNotNullExpressionValue(postalInformation, "report.dealerInformation");
      postalFormatterValue.addDealerInformation(postalInformation, context == Context.IBD);
   }

   public final void addBaseServiceBookData(
      @NotNull ReportData data,
      @NotNull com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData report,
      boolean isCustomerReport,
      @NotNull Context context
   ) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      Intrinsics.checkNotNullParameter(context, "context");
      report.setFontFamily(this.commonPdfReportUtils.getReportFontFamily().name());
      report.setEbikeInformationHeader(this.reportGeneratorHeadingTexts.eBikeInformation().get());
      report.setEBikeInformationsMap(this.valuesFormatter.getEBikeInformationMap(data, isCustomerReport, context));
      report.setComponentReportDataList(this.valuesFormatter.getComponentReportData(data, isCustomerReport, context));
      this.statisticsFormatter.addEBikeGeneralStatistics(data, report);
      this.supportModesFormatter.setSupportModesData(data, report);
      report.setSupportModeChartData(this.supportModesFormatter.createSupportModeWrapperChartData(data));
   }
}
