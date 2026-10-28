package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsSharedComponentDetailsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.ExpirationDate;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.IsSoftwareSecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.SerialNumber;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsManufacturerFormatter;",
         "",
         "statisticsFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsStatisticsFormatter;",
         "supportModesFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsSupportModesFormatter;",
         "componentTestTextsProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "bdFormatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsStatisticsFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsSupportModesFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;)V",
         "componentDetailsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsSharedComponentDetailsTexts;",
         "kotlin.jvm.PlatformType",
         "componentTileTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/componenttile/ComponentTileTexts;",
         "rideStatisticsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/control/ridestatistics/RideStatisticsTableTexts;",
         "addDiagnosticToolInfoManufacturer",
         "",
         "report",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/DealerReportData;",
         "addManufacturerSpecificData",
         "data",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsManufacturerFormatter {
   @NotNull
   private final ReportsStatisticsFormatter statisticsFormatter;
   @NotNull
   private final ReportsSupportModesFormatter supportModesFormatter;
   @NotNull
   private final ComponentTestTextsProvider componentTestTextsProvider;
   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final UiParticipantMixin mixin;
   @NotNull
   private final BdFormatter bdFormatter;
   private final ComponentTileTexts componentTileTexts;
   private final BdDetailsSharedComponentDetailsTexts componentDetailsTexts;
   private final RideStatisticsTableTexts rideStatisticsTexts;

   @Inject
   public ReportsManufacturerFormatter(
      @NotNull ReportsStatisticsFormatter statisticsFormatter,
      @NotNull ReportsSupportModesFormatter supportModesFormatter,
      @NotNull ComponentTestTextsProvider componentTestTextsProvider,
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull SharedProperties sharedProperties,
      @NotNull UiParticipantMixin mixin,
      @NotNull BdFormatter bdFormatter
   ) {
      super();
      Intrinsics.checkNotNullParameter(statisticsFormatter, "statisticsFormatter");
      Intrinsics.checkNotNullParameter(supportModesFormatter, "supportModesFormatter");
      Intrinsics.checkNotNullParameter(componentTestTextsProvider, "componentTestTextsProvider");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(sharedProperties, "sharedProperties");
      Intrinsics.checkNotNullParameter(mixin, "mixin");
      Intrinsics.checkNotNullParameter(bdFormatter, "bdFormatter");
      this.statisticsFormatter = statisticsFormatter;
      this.supportModesFormatter = supportModesFormatter;
      this.componentTestTextsProvider = componentTestTextsProvider;
      this.propertiesFactory = propertiesFactory;
      this.sharedProperties = sharedProperties;
      this.mixin = mixin;
      this.bdFormatter = bdFormatter;
      this.componentTileTexts = this.propertiesFactory.createTextProperties(ComponentTileTexts.class);
      this.componentDetailsTexts = this.propertiesFactory.createTextProperties(BdDetailsSharedComponentDetailsTexts.class);
      this.rideStatisticsTexts = this.propertiesFactory.createTextProperties(RideStatisticsTableTexts.class);
   }

   public final void addManufacturerSpecificData(@NotNull ReportData data, @NotNull DealerReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      report.setTitle(this.componentTestTextsProvider.dealerReportTitleManufacturer());
      report.setSubtitleLabel(" ");
      report.setSubtitleValue(" ");
      report.setStatisticsTitle(this.rideStatisticsTexts.header().get());
      this.statisticsFormatter.addEBikeStatistics(data, report);
      this.addDiagnosticToolInfoManufacturer(report);
      this.supportModesFormatter.setAssistModeValues(data, report);
   }

   private final void addDiagnosticToolInfoManufacturer(DealerReportData report) {
      report.setToolUpdateAvailableLabel(this.componentTileTexts.updates().get());
      report.setDiagnosticToolInfoHeader(this.componentTestTextsProvider.applicationInformationTitleManufacturer());
      report.setToolUpdateAvailable("");
      boolean swsm = Intrinsics.areEqual(this.mixin.getBus().read(IsSoftwareSecurityModule.INSTANCE), true);
      report.setDongleIdLabel(swsm ? this.componentDetailsTexts.swsmSerial().get() : this.componentDetailsTexts.hsmSerial().get());
      String serialNumber = this.mixin.getBus().read(SerialNumber.INSTANCE);
      String var10001 = serialNumber;
      if (serialNumber == null) {
         var10001 = this.sharedProperties.getTextProperty().notAvailable().get();
      }

      report.setDongleId(var10001);
      report.setDateOfExpiryLabel(swsm ? this.componentDetailsTexts.swsmValidUntil().get() : this.componentDetailsTexts.hsmValidUntil().get());
      ZonedDateTime expiration = this.mixin.getBus().read(ExpirationDate.INSTANCE);
      report.setDateOfExpiry(
         expiration != null ? this.bdFormatter.formatDate(expiration, FormatStyle.SHORT) : this.sharedProperties.getTextProperty().notAvailable().get()
      );
   }
}
