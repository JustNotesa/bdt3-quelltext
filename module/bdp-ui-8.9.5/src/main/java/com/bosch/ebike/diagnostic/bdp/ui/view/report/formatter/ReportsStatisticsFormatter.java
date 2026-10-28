package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentReportDataGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TuningFlag;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes3;
import com.google.inject.Inject;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020!H\u0002J\u001a\u0010'\u001a\u00020(2\u0010\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030+0*H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsStatisticsFormatter;",
         "",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "componentTestTextsProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;",
         "bdFormatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "kmMiUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "generalStatisticsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/generalstatistics/GeneralStatisticsTexts;",
         "kotlin.jvm.PlatformType",
         "rideStatisticsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/control/ridestatistics/RideStatisticsTableTexts;",
         "unitTranslations",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/UnitTranslations;",
         "addEBikeGeneralStatistics",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "report",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;",
         "addEBikeStatistics",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/DealerReportData;",
         "convertToKiloAndFormat",
         "",
         "value",
         "",
         "createLastResetDateText",
         "lastResetDate",
         "Ljava/time/Instant;",
         "getDistanceText",
         "totalDistanceMeter",
         "getTuningFlagFromDependencyList",
         "",
         "dependencyList",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsStatisticsFormatter {
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final ComponentTestTextsProvider componentTestTextsProvider;
   @NotNull
   private final BdFormatter bdFormatter;
   @NotNull
   private final KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper;
   @NotNull
   private final UiParticipantMixin mixin;
   private final GeneralStatisticsTexts generalStatisticsTexts;
   private final UnitTranslations unitTranslations;
   private final RideStatisticsTableTexts rideStatisticsTexts;

   @Inject
   private ReportsStatisticsFormatter(
      SharedProperties sharedProperties,
      ComponentTestTextsProvider componentTestTextsProvider,
      BdFormatter bdFormatter,
      KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper,
      UiParticipantMixin mixin,
      BdPropertiesFactory propertiesFactory
   ) {
      this.sharedProperties = sharedProperties;
      this.componentTestTextsProvider = componentTestTextsProvider;
      this.bdFormatter = bdFormatter;
      this.kmMiUnitSystemWrapper = kmMiUnitSystemWrapper;
      this.mixin = mixin;
      this.generalStatisticsTexts = propertiesFactory.createTextProperties(GeneralStatisticsTexts.class);
      this.unitTranslations = propertiesFactory.createTextProperties(UnitTranslations.class);
      this.rideStatisticsTexts = propertiesFactory.createTextProperties(RideStatisticsTableTexts.class);
   }

   public final void addEBikeGeneralStatistics(@NotNull ReportData data, @NotNull com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      report.setStatisticsTotalKmLabel(this.rideStatisticsTexts.distance().get());
      report.setStatisticsTotalEnergyLabel(this.rideStatisticsTexts.energy().get());
      report.setStatisticsEnergyWithoutMotorLabel(this.rideStatisticsTexts.energyWithoutDriveUnit().get());
      report.setStatisticsEnergyWithMotorLabel(this.rideStatisticsTexts.energyWithDriveUnit().get());
      report.setStatisticsAverageRiderCadenceLabel(this.rideStatisticsTexts.averageRiderCadence().get());
      TxtProperties sharedTexts = this.sharedProperties.getTextProperty();
      if (data.getRideStatistics() != null && data.getRideStatistics() instanceof RideStatisticsDataBes2) {
         RideStatisticsData var9 = data.getRideStatistics();
         Intrinsics.checkNotNull(var9);
         RideStatisticsDataBes2 bes2 = (RideStatisticsDataBes2)var9;
         report.setLastResetDateText(null);
         report.setStatisticsTotalKm("");
         report.setStatisticsTotalEnergy(this.convertToKiloAndFormat(bes2.getConsumedEnergyTotal()) + " " + sharedTexts.kwh().get());
         report.setStatisticsEnergyWithoutMotor("");
         report.setStatisticsEnergyWithMotor("");
         report.setStatisticsAverageRiderCadence(null);
      } else if (data.getRideStatistics() != null && data.getRideStatistics() instanceof RideStatisticsDataBes3) {
         RideStatisticsData var10000 = data.getRideStatistics();
         Intrinsics.checkNotNull(var10000);
         RideStatisticsDataBes3 bes3 = (RideStatisticsDataBes3)var10000;
         report.setLastResetDateText(this.createLastResetDateText(bes3.getLastReset()));
         report.setStatisticsTotalKm(this.getDistanceText(bes3.getTotalDistanceMeter()));
         int energyMotor = bes3.getConsumedEnergyMotorSupportWh();
         int energyOther = bes3.getConsumedEnergyOthersWh();
         Short riderCadence = bes3.getAverageRiderCadence();
         report.setStatisticsTotalEnergy(this.convertToKiloAndFormat(energyMotor + energyOther) + " " + sharedTexts.kwh().get());
         report.setStatisticsEnergyWithoutMotor(this.convertToKiloAndFormat(energyOther) + " " + sharedTexts.kwh().get());
         report.setStatisticsEnergyWithMotor(this.convertToKiloAndFormat(energyMotor) + " " + sharedTexts.kwh().get());
         report.setStatisticsAverageRiderCadence(riderCadence != null ? riderCadence + " " + this.unitTranslations.rpm().get() : null);
      } else {
         report.setLastResetDateText(null);
         report.setStatisticsTotalKm(sharedTexts.notAvailable().get());
         report.setStatisticsTotalEnergy(sharedTexts.notAvailable().get());
         report.setStatisticsEnergyWithoutMotor(sharedTexts.notAvailable().get());
         report.setStatisticsEnergyWithMotor(sharedTexts.notAvailable().get());
         report.setStatisticsAverageRiderCadence(null);
      }
   }

   private final String convertToKiloAndFormat(int value) {
      String formattedValue = "0";
      if (value >= 1000000) {
         String var10000 = this.bdFormatter.localizeNumber(value / 1000.0, "#0", RoundingMode.FLOOR).getValue();
         Intrinsics.checkNotNullExpressionValue(var10000, "bdFormatter.localizeNumb\u2026RoundingMode.FLOOR).value");
         formattedValue = var10000;
      } else if (value >= 100000) {
         String var3 = this.bdFormatter.localizeNumber(value / 1000.0, "#0.0", RoundingMode.FLOOR).getValue();
         Intrinsics.checkNotNullExpressionValue(var3, "bdFormatter.localizeNumb\u2026RoundingMode.FLOOR).value");
         formattedValue = var3;
      } else if (value >= 10) {
         String var4 = this.bdFormatter.localizeNumber(value / 1000.0, "#0.00", RoundingMode.FLOOR).getValue();
         Intrinsics.checkNotNullExpressionValue(var4, "bdFormatter.localizeNumb\u2026RoundingMode.FLOOR).value");
         formattedValue = var4;
      }

      return formattedValue;
   }

   private final String getDistanceText(int totalDistanceMeter) {
      int adaptedDistance = this.kmMiUnitSystemWrapper.convertToUser(totalDistanceMeter);
      String formattedDistance = this.convertToKiloAndFormat(adaptedDistance);
      String var10000 = this.kmMiUnitSystemWrapper.getUnitString();
      Intrinsics.checkNotNullExpressionValue(var10000, "kmMiUnitSystemWrapper.unitString");
      String unitString = var10000;
      return formattedDistance + " " + unitString;
   }

   public final void addEBikeStatistics(@NotNull ReportData data, @NotNull DealerReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      DealerReportData var10000 = this.sharedProperties.getTextProperty().notAvailable().get();
      Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.textProperty.notAvailable().get()");
      String notAvailable = var10000;
      report.setNotAvailableText(notAvailable);
      report.setEbikeStatisticsMapTitle(this.componentTestTextsProvider.eBikeStatisticTitle());
      RoleType role = this.mixin.getBus().read(CurrentRole.INSTANCE);
      boolean isRoleNullOrIbd = role == null || role.isIbd();
      boolean tuningFlag = this.getTuningFlagFromDependencyList(data.getDependencyList());
      GeneralStatisticsData var15 = data.getGeneralStatistics();
      if ((var15 != null ? var15.getManipulationDetectionCount() : null) == null) {
         report.setManipulationDetectionVisible(!isRoleNullOrIbd);
         report.setManipulationDetection(notAvailable);
      } else {
         report.setManipulationDetectionVisible(!isRoleNullOrIbd || tuningFlag);
         GeneralStatisticsData var10001 = data.getGeneralStatistics();
         report.setManipulationDetection(String.valueOf(var10001 != null ? var10001.getManipulationDetectionCount() : null));
      }

      String hoursUnit;
      String var22;
      label52: {
         report.setManipulationDetectionLabel(this.generalStatisticsTexts.manipulationDetectionCounter().get());
         report.setTotalDistanceLabel(this.generalStatisticsTexts.totalDistance().get());
         KilometerMilesUnitSystemWrapper var16 = this.kmMiUnitSystemWrapper;
         GeneralStatisticsData var10003 = data.getGeneralStatistics();
         StringBinding var17 = var16.getFormattedLongBinding(
            new SimpleObjectProperty<>(var10003 != null ? var10003.getTotalDistanceDriven() : null),
            1000.0,
            this.sharedProperties.getTextProperty().notAvailable().get()
         );
         Intrinsics.checkNotNullExpressionValue(var17, "kmMiUnitSystemWrapper.ge\u2026rty.notAvailable().get())");
         StringBinding odometerValue = var17;
         report.setTotalDistance(odometerValue.get());
         report.setPowerOnTimeLabel(this.generalStatisticsTexts.powerOnTime().get());
         hoursUnit = this.unitTranslations.hours().get();
         var10000 = report;
         GeneralStatisticsData var20 = data.getGeneralStatistics();
         if (var20 != null) {
            Integer var21 = var20.getPowerOnTime();
            if (var21 != null) {
               int it = var21.intValue();
               DealerReportData var11 = report;
               int $i$a$$let$ReportsStatisticsFormatter$addEBikeStatistics$1 = 0;
               var22 = it + " " + hoursUnit;
               var10000 = var11;
               if (var22 != null) {
                  break label52;
               }
            }
         }

         var22 = notAvailable;
      }

      label46: {
         var10000.setPowerOnTime(var22);
         report.setPowerOnTimeWithDriveUnitLabel(this.generalStatisticsTexts.powerOnTimeWithDriveUnit().get());
         var10000 = report;
         GeneralStatisticsData var23 = data.getGeneralStatistics();
         if (var23 != null) {
            Integer var24 = var23.getPowerOnTimeWithMotorSupport();
            if (var24 != null) {
               int var12 = var24.intValue();
               DealerReportData var14 = report;
               int $i$a$$let$ReportsStatisticsFormatter$addEBikeStatistics$2 = 0;
               var22 = var12 + " " + hoursUnit;
               var10000 = var14;
               if (var22 != null) {
                  break label46;
               }
            }
         }

         var22 = notAvailable;
      }

      var10000.setPowerOnTimeWithDriveUnit(var22);
   }

   private final String createLastResetDateText(Instant lastResetDate) {
      String var2 = " " + this.rideStatisticsTexts.headerHintSince().get();
      Object[] var3 = new Object[]{
         !lastResetDate.isBefore(ComponentReportDataGenerator.YEAR_2000)
            ? this.bdFormatter.formatDateTime(lastResetDate.atZone(ZoneId.systemDefault()), FormatStyle.SHORT)
            : "--"
      };
      var3 = var3;
      String var10000 = String.format(var2, Arrays.copyOf(var3, var3.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(format, *args)");
      return var10000;
   }

   private final boolean getTuningFlagFromDependencyList(List<? extends DiagnosticDetail<?>> dependencyList) {
      Iterable var4 = dependencyList;
      Iterator var5 = var4.iterator();

      Object var10000;
      while (true) {
         if (var5.hasNext()) {
            Object var6 = var5.next();
            DiagnosticDetail it = (DiagnosticDetail)var6;
            int $i$a$$find$ReportsStatisticsFormatter$getTuningFlagFromDependencyList$tuningFlag$1 = 0;
            if (!Intrinsics.areEqual(it.getDetail(), TuningFlag.INSTANCE)) {
               continue;
            }

            var10000 = var6;
            break;
         }

         var10000 = null;
         break;
      }

      Object var3 = (DiagnosticDetail)var10000 != null ? ((DiagnosticDetail)var10000).getValue() : null;
      Boolean tuningFlag = var3 instanceof Boolean ? (Boolean)var3 : null;
      return tuningFlag != null ? tuningFlag : false;
   }
}
