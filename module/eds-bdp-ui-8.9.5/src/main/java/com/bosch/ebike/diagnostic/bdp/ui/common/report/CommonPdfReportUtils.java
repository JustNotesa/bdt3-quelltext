package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.BasicReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportFooterTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportHeaderTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.util.Arrays;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ1\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0002\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020\u0018J\u000e\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u001aJ\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+J\u001a\u0010,\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010\u001a2\b\u0010.\u001a\u0004\u0018\u00010\u0018R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;",
         "",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "kilometerMilesUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;)V",
         "inspectionViewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/InspectionViewTexts;",
         "getInspectionViewTexts",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/InspectionViewTexts;",
         "reportsViewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsViewTexts;",
         "getReportsViewTexts",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsViewTexts;",
         "addTitleWithExecutedOnInSubtitle",
         "",
         "reportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/BasicReportData;",
         "title",
         "",
         "dateTime",
         "Ljava/time/ZonedDateTime;",
         "odometer",
         "",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/BasicReportData;Ljava/lang/String;Ljava/time/ZonedDateTime;Ljava/lang/Long;)V",
         "createExecutedOnText",
         "executedOnDate",
         "executedOnOdometer",
         "(Ljava/time/ZonedDateTime;Ljava/lang/Long;)Ljava/lang/String;",
         "getFormattedDate",
         "zonedDateTime",
         "getReportFontFamily",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/FontFamily;",
         "getReportFooterTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportFooterTexts;",
         "getReportHeaderTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ReportHeaderTexts;",
         "currentVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getServiceBookReportHeaderTexts",
         "date",
         "toolVersion",
         "Companion",
         "eds-bdp-ui"
   }
)
public final class CommonPdfReportUtils {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.common.common.language.BdLanguage.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.language.BdLanguage.JAPANESE.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.language.BdLanguage.CHINESE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.common.common.language.BdLanguage.TAIWANESE.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.common.common.language.BdLanguage.KOREAN.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   public static final CommonPdfReportUtils.Companion Companion = new CommonPdfReportUtils.Companion(null);
   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   @NotNull
   private final LanguageWrapper languageWrapper;
   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper;
   @NotNull
   private final ReportsViewTexts reportsViewTexts;
   @NotNull
   private final InspectionViewTexts inspectionViewTexts;
   @NotNull
   public static final String NOT_AVAILABLE_PLACEHOLDER = "-";

   @Inject
   public CommonPdfReportUtils(
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull LanguageWrapper languageWrapper,
      @NotNull BdFormatter formatter,
      @NotNull KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper
   ) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(formatter, "formatter");
      Intrinsics.checkNotNullParameter(kilometerMilesUnitSystemWrapper, "kilometerMilesUnitSystemWrapper");
      this.propertiesFactory = propertiesFactory;
      this.languageWrapper = languageWrapper;
      this.formatter = formatter;
      this.kilometerMilesUnitSystemWrapper = kilometerMilesUnitSystemWrapper;
      TextProperties var10001 = this.propertiesFactory.createTextProperties(ReportsViewTexts.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "this.propertiesFactory.c\u2026rtsViewTexts::class.java)");
      this.reportsViewTexts = (ReportsViewTexts)var10001;
      var10001 = this.propertiesFactory.createTextProperties(InspectionViewTexts.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "this.propertiesFactory.c\u2026ionViewTexts::class.java)");
      this.inspectionViewTexts = (InspectionViewTexts)var10001;
   }

   @NotNull
   public final ReportsViewTexts getReportsViewTexts() {
      return this.reportsViewTexts;
   }

   @NotNull
   public final InspectionViewTexts getInspectionViewTexts() {
      return this.inspectionViewTexts;
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NotNull
   public final FontFamily getReportFontFamily() {
      BdLanguage var10000 = (BdLanguage)this.languageWrapper.selectedLanguageProperty().get();
      return switch (var10000 == null ? -1 : CommonPdfReportUtils.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
         case 1 -> FontFamily.JAPANESE;
         case 2 -> FontFamily.CHINESE;
         case 3 -> FontFamily.TAIWANESE;
         case 4 -> FontFamily.KOREAN;
         default -> FontFamily.DEFAULT;
      };
   }

   @NotNull
   public final String getFormattedDate() {
      ZonedDateTime var10001 = OffsetDateTime.now().toZonedDateTime();
      Intrinsics.checkNotNullExpressionValue(var10001, "now().toZonedDateTime()");
      return this.getFormattedDate(var10001);
   }

   @NotNull
   public final String getFormattedDate(@NotNull ZonedDateTime zonedDateTime) {
      Intrinsics.checkNotNullParameter(zonedDateTime, "zonedDateTime");
      String var10000 = this.formatter.formatDate(zonedDateTime, FormatStyle.SHORT);
      Intrinsics.checkNotNullExpressionValue(var10000, "formatter.formatDate(zon\u2026eTime, FormatStyle.SHORT)");
      return var10000;
   }

   @NotNull
   public final ReportHeaderTexts getReportHeaderTexts(@Nullable Semver currentVersion) {
      return this.getServiceBookReportHeaderTexts(OffsetDateTime.now().toZonedDateTime(), currentVersion != null ? currentVersion.toString() : null);
   }

   @NotNull
   public final ReportHeaderTexts getServiceBookReportHeaderTexts(@Nullable ZonedDateTime date, @Nullable String toolVersion) {
      String var10000;
      if (StringUtils.isBlank(toolVersion)) {
         var10000 = "-";
      } else {
         var10000 = toolVersion;
         Intrinsics.checkNotNull(toolVersion);
      }

      String versionString = var10000;
      String formattedDate = date == null ? "-" : this.getFormattedDate(date);
      String var10002 = this.reportsViewTexts.headerTextCreated().get();
      Intrinsics.checkNotNullExpressionValue(var10002, "reportsViewTexts.headerTextCreated().get()");
      String var10004 = this.reportsViewTexts.headerTextToolVersion().get();
      Intrinsics.checkNotNullExpressionValue(var10004, "reportsViewTexts.headerTextToolVersion().get()");
      return new ReportHeaderTexts(var10002, formattedDate, var10004, versionString);
   }

   @NotNull
   public final ReportFooterTexts getReportFooterTexts() {
      String var10002 = this.reportsViewTexts.footerHeading().get();
      Intrinsics.checkNotNullExpressionValue(var10002, "reportsViewTexts.footerHeading().get()");
      String var10003 = this.reportsViewTexts.footerText().get();
      Intrinsics.checkNotNullExpressionValue(var10003, "reportsViewTexts.footerText().get()");
      return new ReportFooterTexts(var10002, var10003);
   }

   public final void addTitleWithExecutedOnInSubtitle(
      @NotNull BasicReportData reportData, @Nullable String title, @Nullable ZonedDateTime dateTime, @Nullable Long odometer
   ) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      reportData.setTitle(title);
      String executedOn = this.createExecutedOnText(dateTime, odometer);
      if (StringUtils.isNotBlank(executedOn)) {
         reportData.setSubtitleLabel(this.reportsViewTexts.executedOnLabel().get());
         reportData.setSubtitleValue(executedOn);
      }
   }

   @NotNull
   public final String createExecutedOnText(@Nullable ZonedDateTime executedOnDate, @Nullable Long executedOnOdometer) {
      StringBuilder executedOnTextBuilder = new StringBuilder();
      if (executedOnDate != null) {
         String executedOnDateFormatted = this.getFormattedDate(executedOnDate);
         String var6 = "%s";
         Object[] var7 = new Object[]{executedOnDateFormatted};
         var7 = var7;
         String var10001 = String.format(var6, Arrays.copyOf(var7, var7.length));
         Intrinsics.checkNotNullExpressionValue(var10001, "format(format, *args)");
         executedOnTextBuilder.append(var10001);
      }

      if (executedOnDate != null && executedOnOdometer != null) {
         executedOnTextBuilder.append(" ");
      }

      if (executedOnOdometer != null) {
         executedOnTextBuilder.append("(");
         ObjectProperty executedOnOdometerProperty = new SimpleObjectProperty<>(executedOnOdometer);
         String var10000 = this.kilometerMilesUnitSystemWrapper.getFormattedLongBinding(executedOnOdometerProperty, 1000.0, "").get();
         Intrinsics.checkNotNullExpressionValue(var10000, "kilometerMilesUnitSystem\u2026000.0, \"\")\n        .get()");
         String executedOnOdometerFormatted = var10000;
         executedOnTextBuilder.append(executedOnOdometerFormatted);
         executedOnTextBuilder.append(")");
      }

      String var10 = executedOnTextBuilder.toString();
      Intrinsics.checkNotNullExpressionValue(var10, "executedOnTextBuilder.toString()");
      return var10;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils$Companion;", "", "()V", "NOT_AVAILABLE_PLACEHOLDER", "", "eds-bdp-ui"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
