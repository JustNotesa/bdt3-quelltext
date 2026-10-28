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
      Map var10000 = report.getEBikeInformationsMap();
      Intrinsics.checkNotNullExpressionValue(var10000, "report.eBikeInformationsMap");
      Map var3 = var10000;
      String var4 = this.generalStatisticsTexts.totalDistance().get();
      KilometerMilesUnitSystemWrapper var6 = this.kmMiUnitSystemWrapper;
      GeneralStatisticsData var10003 = data.getGeneralStatistics();
      String var5 = var6.getFormattedLongBinding(
            new SimpleObjectProperty<>(var10003 != null ? var10003.getTotalDistanceDriven() : null),
            1000.0,
            this.sharedProperties.getTextProperty().notAvailable().get()
         )
         .get();
      var3.put(var4, var5);
      report.setStatisticsTitle(this.componentTestTextsProvider.eBikeStatisticTitle());
   }

   public final void addDeactivatedServiceBookEntriesCallout(
      @Nullable DeactivatedServiceBookEntries deactivatedServiceBookEntries, @NotNull CustomerReportData report
   ) {
      Intrinsics.checkNotNullParameter(report, "report");
      if ((deactivatedServiceBookEntries != null ? deactivatedServiceBookEntries.getNumber() : null) != null) {
         Integer var10000 = deactivatedServiceBookEntries.getNumber();
         Intrinsics.checkNotNull(var10000);
         if (var10000 > 0) {
            StringBinding var8;
            if (deactivatedServiceBookEntries.getNextDeletionTime() != null) {
               BdFormatter var7 = this.formatter;
               OffsetDateTime var10001 = deactivatedServiceBookEntries.getNextDeletionTime();
               Intrinsics.checkNotNull(var10001);
               var8 = var7.localizeDate(var10001.toZonedDateTime(), FormatStyle.MEDIUM);
            } else {
               var8 = Bindings.createStringBinding(ReportsCustomerFormatter::addDeactivatedServiceBookEntriesCallout$lambda$0);
            }

            StringBinding nextDeletionTime = var8;
            String var9 = this.customerReportsTexts.deactivatedServiceBookItems().get();
            Intrinsics.checkNotNullExpressionValue(var9, "customerReportsTexts\n   \u2026ookItems()\n        .get()");
            String var4 = var9;
            Object[] var5 = new Object[]{nextDeletionTime.get()};
            var5 = var5;
            var9 = String.format(var4, Arrays.copyOf(var5, var5.length));
            Intrinsics.checkNotNullExpressionValue(var9, "format(this, *args)");
            report.setErrorDeactivatedServiceEntries(var9);
         }
      }
   }

   private static final String addDeactivatedServiceBookEntriesCallout$lambda$0() {
      return "?";
   }
}
