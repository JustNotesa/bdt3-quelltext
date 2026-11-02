package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.RideStatisticsChartItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartLegendTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartWithLegend;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UISupplierExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.HtmlChartData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SupportModeData;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OffAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OtherAssistModeChartData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002J\u000e\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020&J\u0016\u0010'\u001a\u00020(2\u0006\u0010!\u001a\u00020&2\u0006\u0010)\u001a\u00020*J\u0016\u0010+\u001a\u00020(2\u0006\u0010!\u001a\u00020&2\u0006\u0010)\u001a\u00020,J\u0012\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020#H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsSupportModesFormatter;",
         "",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "pngChartConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/PngChartConverter;",
         "kmMiUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;",
         "uiSupplierExecutor",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UISupplierExecutor;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/PngChartConverter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UISupplierExecutor;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "configurationDetailsI18nTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/BikeDataI18n$Translation;",
         "logger",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "supportModeChartLegendTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/supportmode/SupportModeChartLegendTexts;",
         "supportModeChartTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/supportmode/SupportModeChartTexts;",
         "supportModeTableTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/control/supportmodetable/SupportModeTableTexts;",
         "translationStartAssistModePositionEnum",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/BikeDataI18n$TranslationStartAssistModePositionEnum;",
         "concatIdAndVersion",
         "",
         "id",
         "version",
         "",
         "createRideStatisticsChartData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/supportmode/SupportModeChartProperty;",
         "data",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "createSupportModeWrapperChartData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/HtmlChartData;",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "setAssistModeValues",
         "",
         "report",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/DealerReportData;",
         "setSupportModesData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;",
         "toRideStatisticsChartItem",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/supportmode/RideStatisticsChartItem;",
         "chartData",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsSupportModesFormatter {
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final PngChartConverter pngChartConverter;
   @NotNull
   private final KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper;
   @NotNull
   private final UISupplierExecutor uiSupplierExecutor;
   private final Logger logger;
   @NotNull
   private SupportModeTableTexts supportModeTableTexts;
   @NotNull
   private SupportModeChartTexts supportModeChartTexts;
   @NotNull
   private SupportModeChartLegendTexts supportModeChartLegendTexts;
   @NotNull
   private BikeDataI18n.Translation configurationDetailsI18nTexts;
   @NotNull
   private BikeDataI18n.TranslationStartAssistModePositionEnum translationStartAssistModePositionEnum;

   @Inject
   private ReportsSupportModesFormatter(
      SharedProperties sharedProperties,
      PngChartConverter pngChartConverter,
      KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper,
      UISupplierExecutor uiSupplierExecutor,
      BdPropertiesFactory bdPropertiesFactory
   ) {
      this.sharedProperties = sharedProperties;
      this.pngChartConverter = pngChartConverter;
      this.kmMiUnitSystemWrapper = kmMiUnitSystemWrapper;
      this.uiSupplierExecutor = uiSupplierExecutor;
      this.logger = LoggerFactory.getLogger(ReportsFormatter.class);
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(SupportModeTableTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026deTableTexts::class.java)");
      this.supportModeTableTexts = (SupportModeTableTexts)textProperties;
      textProperties = bdPropertiesFactory.createTextProperties(SupportModeChartTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026deChartTexts::class.java)");
      this.supportModeChartTexts = (SupportModeChartTexts)textProperties;
      textProperties = bdPropertiesFactory.createTextProperties(SupportModeChartLegendTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026tLegendTexts::class.java)");
      this.supportModeChartLegendTexts = (SupportModeChartLegendTexts)textProperties;
      textProperties = bdPropertiesFactory.createTextProperties(BikeDataI18n.Translation.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026.Translation::class.java)");
      this.configurationDetailsI18nTexts = (BikeDataI18n.Translation)textProperties;
      BdProperties startAssistModePositionProperties = bdPropertiesFactory.create(BikeDataI18n.TranslationStartAssistModePositionEnum.class);
      Intrinsics.checkNotNullExpressionValue(startAssistModePositionProperties, "bdPropertiesFactory.crea\u2026PositionEnum::class.java)");
      this.translationStartAssistModePositionEnum = (BikeDataI18n.TranslationStartAssistModePositionEnum)startAssistModePositionProperties;
   }

   public final void setSupportModesData(@NotNull ReportData data, @NotNull com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      report.setSupportModeHeader(this.supportModeTableTexts.header().get());
      report.setSupportModesSettingHeader(this.supportModeTableTexts.setting().get());
      report.setSupportModesShortNameHeader(this.supportModeTableTexts.displayName().get());
      report.setSupportModesLongNameHeader(this.supportModeTableTexts.completeDescription().get());
      report.setSupportModesApplicationHeader(this.supportModeTableTexts.applicationNumber().get());
      List supportModeDataList = new ArrayList();
      Iterable $this$filter$iv = data.getAssistModes();
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         IbdAssistMode it = (IbdAssistMode)element$iv$iv;
         if (it.getActive()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = CollectionsKt.sortedWith(destination$iv$iv, IbdAssistMode.Companion.getMinToMaxStrengthThenNameComparer());

      for (Object element$iv : $this$filter$iv) {
         IbdAssistMode it = (IbdAssistMode)element$iv;
         supportModeDataList.add(
            new SupportModeData(
               this.supportModeTableTexts.active().get(),
               it.getUserAdjusted() ? it.getShortName() + "*" : it.getShortName(),
               it.getLongName(),
               this.concatIdAndVersion(it.getId(), it.getVersion())
            )
         );
      }

      $this$filter$iv = data.getAssistModes();
      $this$filterTo$iv$iv = $this$filter$iv;
      destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         IbdAssistMode it = (IbdAssistMode)element$iv$iv;
         if (!it.getActive()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filter$iv = (Iterable & List)destination$iv$iv;

      for (Object element$iv : $this$filter$iv) {
         IbdAssistMode it = (IbdAssistMode)element$iv;
         supportModeDataList.add(
            new SupportModeData(
               this.supportModeTableTexts.inactive().get(), it.getShortName(), it.getLongName(), this.concatIdAndVersion(it.getId(), it.getVersion())
            )
         );
      }

      report.setSupportModesList(supportModeDataList);
      $this$filter$iv = data.getAssistModes();
      boolean hasActiveUserAdjustedMode;
      if ($this$filter$iv instanceof Collection && ((Collection)$this$filter$iv).isEmpty()) {
         hasActiveUserAdjustedMode = false;
      } else {
         Iterator iterator = $this$filter$iv.iterator();

         while (true) {
            if (!iterator.hasNext()) {
               hasActiveUserAdjustedMode = false;
               break;
            }

            Object element$iv = iterator.next();
            IbdAssistMode it = (IbdAssistMode)element$iv;
            if (it.getActive() && it.getUserAdjusted()) {
               hasActiveUserAdjustedMode = true;
               break;
            }
         }
      }

      if (hasActiveUserAdjustedMode) {
         report.getSupportModeReportData().setSupportModeModifiedText(this.sharedProperties.getTextProperty().supportModeModified().get());
      }
   }

   private final String concatIdAndVersion(String id, int version) {
      return id + " (" + version + ")";
   }

   @NotNull
   public final HtmlChartData createSupportModeWrapperChartData(@NotNull ReportData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      Object chartDataRaw = this.uiSupplierExecutor.runSupplierAndWait(() -> ReportsSupportModesFormatter.createSupportModeWrapperChartData$lambda$5(this, data));
      Intrinsics.checkNotNullExpressionValue(chartDataRaw, "uiSupplierExecutor.runSu\u2026pportModeChart, 10)\n    }");
      return (HtmlChartData)chartDataRaw;
   }

   private final RideStatisticsChartItem toRideStatisticsChartItem(AssistModeChartData chartData) {
      int distance = this.kmMiUnitSystemWrapper.convertToUser(chartData.getDistanceValue());
      AssistModeChartData assistModeChartData = chartData;
      if (assistModeChartData instanceof ActualAssistModeChartData) {
         return new RideStatisticsChartItem(
            ((ActualAssistModeChartData)chartData).getDisplayName(),
            ((ActualAssistModeChartData)chartData).getTooltipName(),
            distance,
            chartData.getEnergyValue()
         );
      } else if (assistModeChartData instanceof OffAssistModeChartData) {
         String offText = this.supportModeChartTexts.off().get();
         return new RideStatisticsChartItem(offText, offText, distance, chartData.getEnergyValue());
      } else if (assistModeChartData instanceof OtherAssistModeChartData) {
         String otherDisplayText = this.supportModeChartTexts.other().get();
         String otherTooltipText = this.supportModeChartTexts.otherTooltip().get();
         return new RideStatisticsChartItem(otherDisplayText, otherTooltipText, distance, chartData.getEnergyValue());
      } else {
         this.logger.error("Unexpected class {}", chartData.getClass().getSimpleName(), new Exception());
         return null;
      }
   }

   private final SupportModeChartProperty createRideStatisticsChartData(List<? extends AssistModeChartData> data) {
      StringBinding distanceUnitText = this.kmMiUnitSystemWrapper.getUnitBinding();
      SupportModeChartProperty rideStatisticsChart = new SupportModeChartProperty();
      rideStatisticsChart.distanceUnitProperty().bind(distanceUnitText);
      rideStatisticsChart.energyUnitProperty().bind(this.sharedProperties.getTextProperty().kwh());
      rideStatisticsChart.getItems()
         .setAll(data.stream().map(this::toRideStatisticsChartItem).filter(ReportsSupportModesFormatter::createRideStatisticsChartData$lambda$6).toList());
      return rideStatisticsChart;
   }

   public final void setAssistModeValues(@NotNull ReportData data, @NotNull DealerReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      TxtProperties textProperties = this.sharedProperties.getTextProperty();
      AssistModeConfiguration assistModeConfiguration = data.getAssistModeConfiguration();
      StringBinding canBeChangedRaw;
      if (assistModeConfiguration != null ? Intrinsics.areEqual(assistModeConfiguration.getAddingAssistModesLocked(), true) : false) {
         canBeChangedRaw = textProperties.disabled();
         Intrinsics.checkNotNullExpressionValue(canBeChangedRaw, "textProperties.disabled()");
      } else {
         canBeChangedRaw = textProperties.enabled();
         Intrinsics.checkNotNullExpressionValue(canBeChangedRaw, "textProperties.enabled()");
      }

      DealerReportData dealerReportData = report;
      String startAssistanceMode;
      label32: {
         StringBinding canBeChanged = canBeChangedRaw;
         report.setAddingAssistModesLocked(canBeChanged.get());
         report.setAddingAssistModesLockedLabel(this.configurationDetailsI18nTexts.assistModesConfigurableIbd().get());
         report.setStartAssistanceModeLabel(this.configurationDetailsI18nTexts.startupAssistMode().get());
         dealerReportData = report;
         AssistModeConfiguration startupAssistModeConfiguration = data.getAssistModeConfiguration();
         if (startupAssistModeConfiguration != null) {
            StartAssistModePosition startAssistModePosition = startupAssistModeConfiguration.getStartupAssistModeConfiguration();
            if (startAssistModePosition != null) {
               StartAssistModePosition it = startAssistModePosition;
               DealerReportData dealerReportDataStartup = report;
               startAssistanceMode = this.translationStartAssistModePositionEnum.translate(it.toMessageBus()).get();
               dealerReportData = dealerReportDataStartup;
               if (startAssistanceMode != null) {
                  break label32;
               }
            }
         }

         startAssistanceMode = this.configurationDetailsI18nTexts.defaultValue().get();
      }

      dealerReportData.setStartAssistanceMode(startAssistanceMode);
      assistModeConfiguration = data.getAssistModeConfiguration();
      StringBinding startAssistModeConfigurableRaw;
      if (assistModeConfiguration != null ? Intrinsics.areEqual(assistModeConfiguration.getStartupAssistModeConfigurable(), true) : false) {
         startAssistModeConfigurableRaw = textProperties.enabled();
         Intrinsics.checkNotNullExpressionValue(startAssistModeConfigurableRaw, "textProperties.enabled()");
      } else {
         startAssistModeConfigurableRaw = textProperties.disabled();
         Intrinsics.checkNotNullExpressionValue(startAssistModeConfigurableRaw, "textProperties.disabled()");
      }

      StringBinding startAssistModeConfigurable = startAssistModeConfigurableRaw;
      report.setAssistanceModeConfigLocked(startAssistModeConfigurable.get());
      report.setAssistanceModeConfigLockedLabel(this.configurationDetailsI18nTexts.startupAssistModeConfigurableIbd().get());
   }

   private static final HtmlChartData createSupportModeWrapperChartData$lambda$5(ReportsSupportModesFormatter this$0, ReportData $data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($data, "$data");
      SupportModeChartWithLegend supportModeChart = new SupportModeChartWithLegend(
         this$0.createRideStatisticsChartData($data.getAssistModeChart()), this$0.supportModeChartLegendTexts
      );
      return this$0.pngChartConverter.getChartData(supportModeChart, 10);
   }

   private static final boolean createRideStatisticsChartData$lambda$6(RideStatisticsChartItem it) {
      return it != null;
   }
}
