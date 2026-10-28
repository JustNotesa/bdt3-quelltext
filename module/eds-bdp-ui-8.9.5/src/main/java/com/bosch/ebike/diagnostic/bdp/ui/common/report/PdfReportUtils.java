package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.BasicReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportFooterTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportHeaderTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement.ServiceintervalViewElementViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.reports.NextServiceData;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.time.ZoneId;
import java.time.format.FormatStyle;
import java.util.Date;
import org.apache.commons.lang3.StringUtils;
import org.jose4j.lang.Maths;

@Singleton
public class PdfReportUtils {
   @Inject
   private Bus bus;
   @Inject
   private ServiceintervalViewElementViewModel serviceintervalViewElementViewModel;
   @Inject
   private CommonPdfReportUtils commonPdfReportUtils;
   @Inject
   private KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper;
   @Inject
   private BdFormatter formatter;

   public ReportHeaderTexts getReportHeaderTexts() {
      Semver currentVersion = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(null);
      return this.commonPdfReportUtils.getReportHeaderTexts(currentVersion);
   }

   public ReportFooterTexts getReportFooterTexts() {
      return this.commonPdfReportUtils.getReportFooterTexts();
   }

   public FontFamily getReportFontFamily() {
      return this.commonPdfReportUtils.getReportFontFamily();
   }

   public NextServiceData getActualNextServiceData() {
      return new NextServiceData(
         this.serviceintervalViewElementViewModel.daysNextServiceDeltaProperty().get(),
         this.serviceintervalViewElementViewModel.meterDistanceNextServiceDeltaProperty().get(),
         this.serviceintervalViewElementViewModel.meterCurrentProperty().get()
      );
   }

   public void addNextServiceInformation(BasicReportData reportData, NextServiceData serviceData) {
      String nextServiceValues = this.createNextServiceText(serviceData.getDaysNextService(), serviceData.getMeterCurrent(), serviceData.getMetersNextService());
      if (StringUtils.isNotBlank(nextServiceValues)) {
         reportData.setSubtitleLabel(this.commonPdfReportUtils.getReportsViewTexts().nextServiceSubtitle().get());
         reportData.setSubtitleValue(nextServiceValues);
      }
   }

   private String createNextServiceText(Long daysNext, Long metersNext, Long metersCurrent) {
      StringBuilder nextServiceTextBuilder = new StringBuilder();
      if (daysNext != null) {
         nextServiceTextBuilder.append(
            String.format(
               "%s", this.formatter.formatDate(new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().plusDays(daysNext), FormatStyle.SHORT)
            )
         );
      }

      if (daysNext != null && metersNext != null && metersCurrent != null) {
         nextServiceTextBuilder.append(" / ");
      }

      if (metersNext != null && metersCurrent != null) {
         nextServiceTextBuilder.append(this.kilometerMilesUnitSystemWrapper.getFormattedLongWithoutDecimals(Maths.add(metersNext, metersCurrent), 1000.0, ""));
      }

      return nextServiceTextBuilder.toString();
   }
}
