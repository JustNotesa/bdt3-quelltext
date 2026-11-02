package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetLatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.DeviceName;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings.DealerSettingsTexts;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u0012H\u0002R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00190\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsDealerFormatter;",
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
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsStatisticsFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsSupportModesFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ComponentTestTextsProvider;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "cachedUpdateAvailableState",
         "Lkotlin/Pair;",
         "",
         "",
         "dealerSettingsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/settings/dealersettings/DealerSettingsTexts;",
         "kotlin.jvm.PlatformType",
         "reportsViewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsViewTexts;",
         "rideStatisticsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/control/ridestatistics/RideStatisticsTableTexts;",
         "addDealerSpecificData",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "report",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/DealerReportData;",
         "addDiagnosticToolInfoDealer",
         "isUpdateAvailable",
         "Companion",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsDealerFormatter {
   @NotNull
   public static final ReportsDealerFormatter.Companion Companion = new ReportsDealerFormatter.Companion(null);
   @NotNull
   private final ReportsStatisticsFormatter statisticsFormatter;
   @NotNull
   private final ReportsSupportModesFormatter supportModesFormatter;
   @NotNull
   private final ComponentTestTextsProvider componentTestTextsProvider;
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final UiParticipantMixin mixin;
   private final DealerSettingsTexts dealerSettingsTexts;
   private final RideStatisticsTableTexts rideStatisticsTexts;
   private final ReportsViewTexts reportsViewTexts;
   @Nullable
   private Pair<Long, Boolean> cachedUpdateAvailableState;
   private static final long UPDATE_AVAILABLE_CACHE_MS = TimeUnit.HOURS.toMillis(1L);

   @Inject
   public ReportsDealerFormatter(
      @NotNull ReportsStatisticsFormatter statisticsFormatter,
      @NotNull ReportsSupportModesFormatter supportModesFormatter,
      @NotNull ComponentTestTextsProvider componentTestTextsProvider,
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull SharedProperties sharedProperties,
      @NotNull UiParticipantMixin mixin
   ) {
      super();
      Intrinsics.checkNotNullParameter(statisticsFormatter, "statisticsFormatter");
      Intrinsics.checkNotNullParameter(supportModesFormatter, "supportModesFormatter");
      Intrinsics.checkNotNullParameter(componentTestTextsProvider, "componentTestTextsProvider");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(sharedProperties, "sharedProperties");
      Intrinsics.checkNotNullParameter(mixin, "mixin");
      this.statisticsFormatter = statisticsFormatter;
      this.supportModesFormatter = supportModesFormatter;
      this.componentTestTextsProvider = componentTestTextsProvider;
      this.sharedProperties = sharedProperties;
      this.mixin = mixin;
      this.dealerSettingsTexts = propertiesFactory.createTextProperties(DealerSettingsTexts.class);
      this.rideStatisticsTexts = propertiesFactory.createTextProperties(RideStatisticsTableTexts.class);
      this.reportsViewTexts = propertiesFactory.createTextProperties(ReportsViewTexts.class);
   }

   public final void addDealerSpecificData(@NotNull ReportData data, @NotNull DealerReportData report) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(report, "report");
      report.setTitle(this.componentTestTextsProvider.dealerReportTitle());
      report.setSubtitleLabel(" ");
      report.setSubtitleValue(" ");
      report.setStatisticsTitle(this.rideStatisticsTexts.header().get());
      this.statisticsFormatter.addEBikeStatistics(data, report);
      this.addDiagnosticToolInfoDealer(report);
      this.supportModesFormatter.setAssistModeValues(data, report);
   }

   private final void addDiagnosticToolInfoDealer(DealerReportData report) {
      report.setToolUpdateAvailableLabel(this.reportsViewTexts.updateAvailableLabel().get());
      report.setDiagnosticToolInfoHeader(this.componentTestTextsProvider.applicationInformationTitle());
      TxtProperties textProperties = this.sharedProperties.getTextProperty();
      report.setToolUpdateAvailable(this.isUpdateAvailable() ? textProperties.yes().get() : textProperties.no().get());
      String pcName = this.mixin.getBus().read(DeviceName.INSTANCE);
      report.setLicenseNumberLabel(this.dealerSettingsTexts.deviceName().get());
      String licenseNumber = pcName;
      if (pcName == null) {
         licenseNumber = textProperties.notAvailable().get();
      }

      report.setLicenseNumber(licenseNumber);
   }

   private final boolean isUpdateAvailable() {
      label11: {
         if (this.cachedUpdateAvailableState != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Pair cachedState = this.cachedUpdateAvailableState;
            Intrinsics.checkNotNull(this.cachedUpdateAvailableState);
            if (currentTimeMillis <= ((Number)cachedState.getFirst()).longValue()) {
               break label11;
            }
         }

         Object updateAvailableValue = this.mixin
            .getBus()
            .rpcSync(GetLatestBdpVersionInfo.INSTANCE, Unit.INSTANCE)
            .mapRight(p -> isUpdateAvailable$lambda$0(isUpdateAvailable$updateAvailable$1.INSTANCE, p))
            .orElse(false);
         Intrinsics.checkNotNullExpressionValue(updateAvailableValue, "mixin.bus\n        .rpcSy\u2026e)\n        .orElse(false)");
         boolean updateAvailable = (Boolean)updateAvailableValue;
         long timestamp = System.currentTimeMillis() + UPDATE_AVAILABLE_CACHE_MS;
         this.cachedUpdateAvailableState = new Pair<>(timestamp, updateAvailable);
      }

      Pair currentState = this.cachedUpdateAvailableState;
      Intrinsics.checkNotNull(this.cachedUpdateAvailableState);
      return (Boolean)currentState.getSecond();
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz BdpVersion.LatestBdpVersionInfo::updateAvailable
   // (PropertyReference1Impl-Ableitung mit INSTANCE); der Lambda-Rumpf ruft die Referenz als Function1 auf.
   private static final Boolean isUpdateAvailable$lambda$0(KProperty1 $tmp0, LatestBdpVersionInfo p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (Boolean)((Function1)$tmp0).invoke(p0);
   }

   static final class isUpdateAvailable$updateAvailable$1 extends PropertyReference1Impl {
      public static final ReportsDealerFormatter.isUpdateAvailable$updateAvailable$1 INSTANCE = new ReportsDealerFormatter.isUpdateAvailable$updateAvailable$1();

      isUpdateAvailable$updateAvailable$1() {
         super(LatestBdpVersionInfo.class, "updateAvailable", "getUpdateAvailable()Z", 0);
      }

      @Override
      public Object get(Object p0) {
         return ((LatestBdpVersionInfo)p0).getUpdateAvailable();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsDealerFormatter$Companion;", "", "()V", "UPDATE_AVAILABLE_CACHE_MS", "", "bdp-ui"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
