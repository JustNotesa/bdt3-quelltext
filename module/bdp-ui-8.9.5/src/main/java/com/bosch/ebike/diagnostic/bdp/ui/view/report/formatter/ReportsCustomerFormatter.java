package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportTexts;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import java.time.OffsetDateTime;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Map;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsCustomerFormatter;",
         "",
         "componentTestTextsProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "kmMiUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;)V",
         "customerReportsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/CustomerReportTexts;",
         "kotlin.jvm.PlatformType",
         "generalStatisticsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/generalstatistics/GeneralStatisticsTexts;",
         "addCustomerSpecificData",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "report",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/CustomerReportData;",
         "addDeactivatedServiceBookEntriesCallout",
         "deactivatedServiceBookEntries",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsCustomerFormatter {
   @NotNull
   private final ComponentTestTextsProvider componentTestTextsProvider;
   @NotNull
   private final KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper;
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final BdFormatter formatter;
   private final GeneralStatisticsTexts generalStatisticsTexts;
   private final CustomerReportTexts customerReportsTexts;

   @Inject
   public ReportsCustomerFormatter(
      @NotNull ComponentTestTextsProvider componentTestTextsProvider,
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper,
      @NotNull SharedProperties sharedProperties,
      @NotNull BdFormatter formatter
   ) {
      super();
      Intrinsics.checkNotNullParameter(componentTestTextsProvider, "componentTestTextsProvider");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(kmMiUnitSystemWrapper, "kmMiUnitSystemWrapper");
      Intrinsics.checkNotNullParameter(sharedProperties, "sharedProperties");
      Intrinsics.checkNotNullParameter(formatter, "formatter");
      this.componentTestTextsProvider = componentTestTextsProvider;
      this.kmMiUnitSystemWrapper = kmMiUnitSystemWrapper;
      this.sharedProperties = sharedProperties;
      this.formatter = formatter;
      this.generalStatisticsTexts = propertiesFactory.createTextProperties(GeneralStatisticsTexts.class);
      this.customerReportsTexts = propertiesFactory.createTextProperties(CustomerReportTexts.class);
   }

   public final void addCustomerSpecificData(@NotNull ReportData data, @NotNull CustomerReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      report.setTitle(this.componentTestTextsProvider.customerReportTitle());
      Map eBikeInformationsMapRaw = report.getEBikeInformationsMap();
      Intrinsics.checkNotNullExpressionValue(eBikeInformationsMapRaw, "report.eBikeInformationsMap");
      Map eBikeInformationsMap = eBikeInformationsMapRaw;
      String totalDistanceText = this.generalStatisticsTexts.totalDistance().get();
      KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapperValue = this.kmMiUnitSystemWrapper;
      GeneralStatisticsData generalStatistics = data.getGeneralStatistics();
      String formattedTotalDistance = kmMiUnitSystemWrapperValue.getFormattedLongBinding(
            new SimpleObjectProperty<>(generalStatistics != null ? generalStatistics.getTotalDistanceDriven() : null),
            1000.0,
            this.sharedProperties.getTextProperty().notAvailable().get()
         )
         .get();
      eBikeInformationsMap.put(totalDistanceText, formattedTotalDistance);
      report.setStatisticsTitle(this.componentTestTextsProvider.eBikeStatisticTitle());
   }

   public final void addDeactivatedServiceBookEntriesCallout(
      @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries, @NotNull CustomerReportData report
   ) {
      Intrinsics.checkNotNullParameter(report, "report");
      if ((deactivatedServiceBookEntries != null ? deactivatedServiceBookEntries.getNumber() : null) != null) {
         Integer number = deactivatedServiceBookEntries.getNumber();
         Intrinsics.checkNotNull(number);
         if (number > 0) {
            StringBinding nextDeletionTimeRaw;
            if (deactivatedServiceBookEntries.getNextDeletionTime() != null) {
               BdFormatter formatterValue = this.formatter;
               OffsetDateTime nextDeletionDate = deactivatedServiceBookEntries.getNextDeletionTime();
               Intrinsics.checkNotNull(nextDeletionDate);
               nextDeletionTimeRaw = formatterValue.localizeDate(nextDeletionDate.toZonedDateTime(), FormatStyle.MEDIUM);
            } else {
               nextDeletionTimeRaw = Bindings.createStringBinding(ReportsCustomerFormatter::addDeactivatedServiceBookEntriesCallout$lambda$0);
            }

            StringBinding nextDeletionTime = nextDeletionTimeRaw;
            String deactivatedServiceBookItemsText = this.customerReportsTexts.deactivatedServiceBookItems().get();
            Intrinsics.checkNotNullExpressionValue(deactivatedServiceBookItemsText, "customerReportsTexts\n   \u2026ookItems()\n        .get()");
            String formatPattern = deactivatedServiceBookItemsText;
            Object[] formatArgs = new Object[]{nextDeletionTime.get()};
            formatArgs = formatArgs;
            deactivatedServiceBookItemsText = String.format(formatPattern, Arrays.copyOf(formatArgs, formatArgs.length));
            Intrinsics.checkNotNullExpressionValue(deactivatedServiceBookItemsText, "format(this, *args)");
            report.setErrorDeactivatedServiceEntries(deactivatedServiceBookItemsText);
         }
      }
   }

   private static final String addDeactivatedServiceBookEntriesCallout$lambda$0() {
      return "?";
   }
}
