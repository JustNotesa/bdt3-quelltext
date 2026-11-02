package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ReportGeneratorBase;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000  2\u00020\u0001:\u0001 B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0014J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u0014J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0018H\u0002R\u0012\u0010\t\u001a\u00020\n8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/SoftwareUpdateReportGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ReportGeneratorBase;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "files",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/BdFiles;",
         "imageFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/ImageFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/base/domain/framework/util/BdFiles;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/ImageFactory;)V",
         "commonPdfReportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/CommonPdfReportUtils;",
         "jsonGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/JsonReportGenerator;",
         "pdfReportUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "addHeaderData",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/SoftwareUpdateReportData;",
         "createDate",
         "Ljava/time/ZonedDateTime;",
         "toolVersion",
         "",
         "createPdfReport",
         "reportData",
         "createPdfReportData",
         "softwareUpdateReportData",
         "mapReportDataToJson",
         "writeJsonToTempFile",
         "jsonReport",
         "Companion",
         "bdp-ui"
   }
)
public final class SoftwareUpdateReportGenerator extends ReportGeneratorBase {
   @NotNull
   public static final SoftwareUpdateReportGenerator.Companion Companion = new SoftwareUpdateReportGenerator.Companion(null);
   @Inject
   private JsonReportGenerator jsonGenerator;
   @Inject
   private Settings settings;
   @Inject
   private PdfReportUtils pdfReportUtils;
   @Inject
   private CommonPdfReportUtils commonPdfReportUtils;
   private static final Logger LOGGER = LoggerFactory.getLogger(SoftwareUpdateReportGenerator.class);

   @Inject
   public SoftwareUpdateReportGenerator(@NotNull UiParticipantMixin uiParticipantMixin, @NotNull BdFiles files, @NotNull ImageFactory imageFactory) {
      super(uiParticipantMixin, files, imageFactory);
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(imageFactory, "imageFactory");
   }

   @Nullable
   public final String createPdfReport(@NotNull SoftwareUpdateReportData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      SoftwareUpdateReportData softwareUpdateReportData = this.createPdfReportData(reportData);
      return this.mapReportDataToJson(softwareUpdateReportData);
   }

   @Nullable
   public final String mapReportDataToJson(@NotNull SoftwareUpdateReportData softwareUpdateReportData) {
      Intrinsics.checkNotNullParameter(softwareUpdateReportData, "softwareUpdateReportData");
      JsonReportGenerator jsonGeneratorValue = this.jsonGenerator;
      if (this.jsonGenerator == null) {
         Intrinsics.throwUninitializedPropertyAccessException("jsonGenerator");
         jsonGeneratorValue = null;
      }

      String report = jsonGeneratorValue.generateSoftwareUpdateReport(softwareUpdateReportData);
      Intrinsics.checkNotNullExpressionValue(report, "report");
      this.writeJsonToTempFile(report);
      return report;
   }

   private final void writeJsonToTempFile(String jsonReport) {
      Settings settingsValue = this.settings;
      if (this.settings == null) {
         Intrinsics.throwUninitializedPropertyAccessException("settings");
         settingsValue = null;
      }

      if (settingsValue.get(Setting.DebugSaveJsonToDisk)) {
         try {
            Path file = Files.createTempFile("report", ".json");
            String reportText = jsonReport;
            byte[] jsonBytes = reportText.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(jsonBytes, "this as java.lang.String).getBytes(charset)");
            Files.write(file, jsonBytes);
            LOGGER.info("Wrote report json file: {}", file);
         } catch (Exception e) {
            LOGGER.warn("Error saving report json file", e);
         }
      }
   }

   @NotNull
   public final SoftwareUpdateReportData createPdfReportData(@NotNull SoftwareUpdateReportData softwareUpdateReportData) {
      Intrinsics.checkNotNullParameter(softwareUpdateReportData, "softwareUpdateReportData");
      CommonPdfReportUtils commonPdfReportUtilsValue = this.commonPdfReportUtils;
      if (this.commonPdfReportUtils == null) {
         Intrinsics.throwUninitializedPropertyAccessException("commonPdfReportUtils");
         commonPdfReportUtilsValue = null;
      }

      softwareUpdateReportData.setFontFamily(commonPdfReportUtilsValue.getReportFontFamily());
      PdfReportUtils pdfReportUtilsValue = this.pdfReportUtils;
      if (this.pdfReportUtils == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pdfReportUtils");
         pdfReportUtilsValue = null;
      }

      softwareUpdateReportData.setReportHeaderTexts(pdfReportUtilsValue.getReportHeaderTexts());
      commonPdfReportUtilsValue = this.commonPdfReportUtils;
      if (this.commonPdfReportUtils == null) {
         Intrinsics.throwUninitializedPropertyAccessException("commonPdfReportUtils");
         commonPdfReportUtilsValue = null;
      }

      softwareUpdateReportData.setTitle(commonPdfReportUtilsValue.getReportsViewTexts().softwareUpdateReportTitle().get());
      return softwareUpdateReportData;
   }

   public final void addHeaderData(@NotNull SoftwareUpdateReportData data, @Nullable ZonedDateTime createDate, @Nullable String toolVersion) {
      Intrinsics.checkNotNullParameter(data, "data");
      CommonPdfReportUtils commonPdfReportUtilsValue = this.commonPdfReportUtils;
      if (this.commonPdfReportUtils == null) {
         Intrinsics.throwUninitializedPropertyAccessException("commonPdfReportUtils");
         commonPdfReportUtilsValue = null;
      }

      data.setTitle(commonPdfReportUtilsValue.getReportsViewTexts().softwareUpdateReportTitle().get());
      commonPdfReportUtilsValue = this.commonPdfReportUtils;
      if (this.commonPdfReportUtils == null) {
         Intrinsics.throwUninitializedPropertyAccessException("commonPdfReportUtils");
         commonPdfReportUtilsValue = null;
      }

      data.setReportHeaderTexts(commonPdfReportUtilsValue.getServiceBookReportHeaderTexts(createDate, toolVersion));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/SoftwareUpdateReportGenerator$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
