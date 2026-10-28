package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ReportGeneratorBase;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionCategoryModel;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.google.inject.Inject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceInspectionReportGenerator extends ReportGeneratorBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceInspectionReportGenerator.class);
   @Inject
   private JsonReportGenerator jsonGenerator;
   @Inject
   private Settings settings;
   @Inject
   private PdfReportUtils pdfReportUtils;
   @Inject
   private CommonPdfReportUtils commonPdfReportUtils;
   @Inject
   private EBikeInformationReportCollector eBikeInformationReportCollector;

   @Inject
   public ServiceInspectionReportGenerator(UiParticipantMixin uiParticipantMixin, BdFiles files, ImageFactory imageFactory) {
      super(uiParticipantMixin, files, imageFactory);
   }

   public String createPdfReport(String note, Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> reportData) {
      InspectionReportData<InspectionCategoryModel, InspectionAction> inspectionReportData = this.createPdfReportData(note, reportData, null, null);
      return this.mapReportDataToJson(inspectionReportData);
   }

   @Nullable
   public String mapReportDataToJson(InspectionReportData<InspectionCategoryModel, InspectionAction> inspectionReportData) {
      String report = this.jsonGenerator.generateInspectionReport(inspectionReportData);
      this.writeJsonToTempFile(report);
      return report;
   }

   private void writeJsonToTempFile(String jsonReport) {
      if (this.settings.get(Setting.DebugSaveJsonToDisk)) {
         try {
            Path file = Files.createTempFile("report", ".json");
            Files.write(file, jsonReport.getBytes());
            LOGGER.info("Wrote report json file: {}", file);
         } catch (Exception e) {
            LOGGER.warn("Error saving report json file", e);
         }
      }
   }

   @NotNull
   public InspectionReportData<InspectionCategoryModel, InspectionAction> createPdfReportData(
      String note, Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> reportData, ZonedDateTime zonedDateTime, Long odometerValue
   ) {
      Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> reportDataSortedMap = this.getSortedInspectionReportData(reportData);
      InspectionReportData<InspectionCategoryModel, InspectionAction> inspectionReportData = new InspectionReportData<>();
      inspectionReportData.setFontFamily(this.commonPdfReportUtils.getReportFontFamily());
      inspectionReportData.setReportHeaderTexts(this.pdfReportUtils.getReportHeaderTexts());
      zonedDateTime = zonedDateTime == null ? ZonedDateTime.now() : zonedDateTime;
      odometerValue = odometerValue == null ? this.eBikeInformationReportCollector.getOdometerValue() : odometerValue;
      this.commonPdfReportUtils
         .addTitleWithExecutedOnInSubtitle(
            inspectionReportData, this.commonPdfReportUtils.getReportsViewTexts().inspectionReportTitle().get(), zonedDateTime, odometerValue
         );
      this.addDealerData(inspectionReportData.getDealerInformation());
      inspectionReportData.setEBikeInformationReportData(this.eBikeInformationReportCollector.getEBikeInformationFromBikeDataCollector());
      this.configureCategoryTableSubtitles(reportDataSortedMap);
      inspectionReportData.setCategories(reportDataSortedMap);
      inspectionReportData.setNoteTitle(this.commonPdfReportUtils.getInspectionViewTexts().note().get());
      inspectionReportData.setNote(note);
      return inspectionReportData;
   }

   public void addHeaderData(InspectionReportData<InspectionCategoryModel, InspectionAction> data, ZonedDateTime createDate, String toolVersion) {
      data.setReportHeaderTexts(this.commonPdfReportUtils.getServiceBookReportHeaderTexts(createDate, toolVersion));
   }

   @NotNull
   public Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> getSortedInspectionReportData(
      Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> reportData
   ) {
      LinkedHashMap<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> partiallySortedReportData = new LinkedHashMap<>();
      reportData.forEach(
         (key, value) -> {
            LinkedHashMap<ServiceAction, InspectionAction> sortedInnerMap = new LinkedHashMap<>();
            value.entrySet()
               .stream()
               .sorted(Entry.comparingByKey())
               .forEachOrdered(innerMapEntry -> sortedInnerMap.put(innerMapEntry.getKey(), innerMapEntry.getValue()));
            partiallySortedReportData.put(key, sortedInnerMap);
         }
      );
      LinkedHashMap<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> reportDataSortedMap = new LinkedHashMap<>();
      partiallySortedReportData.entrySet()
         .stream()
         .sorted(Comparator.comparing(entry -> entry.getKey().getType()))
         .forEachOrdered(entry -> reportDataSortedMap.put(entry.getKey(), entry.getValue()));
      return reportDataSortedMap;
   }

   private void configureCategoryTableSubtitles(Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> reportData) {
      reportData.keySet()
         .forEach(
            inspectionCategory -> inspectionCategory.setTableSubtitle(this.commonPdfReportUtils.getReportsViewTexts().inspectionReportTableSubtitle().get())
         );
   }
}
