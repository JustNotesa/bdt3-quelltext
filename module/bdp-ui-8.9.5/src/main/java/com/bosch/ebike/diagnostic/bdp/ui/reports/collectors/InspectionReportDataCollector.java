package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ServiceInspectionDetails;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ServiceInspectionReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionCategoryModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionListModelHelper;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016J=\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002\u00a2\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/InspectionReportDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/AbstractServiceBookEntryDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/InspectionReportData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionCategoryModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionAction;",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "eBikeInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;",
         "inspectionListModelHelper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionListModelHelper;",
         "inspectionReportGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/ServiceInspectionReportGenerator;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionListModelHelper;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/ServiceInspectionReportGenerator;)V",
         "generateJson",
         "",
         "reportData",
         "getInspectionReportData",
         "inspectionResults",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
         "note",
         "zonedDateTime",
         "Ljava/time/ZonedDateTime;",
         "odometerValue",
         "",
         "(Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;Ljava/lang/String;Ljava/time/ZonedDateTime;Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/InspectionReportData;",
         "getReportData",
         "serviceBookEntry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "bdp-ui"
   }
)
public final class InspectionReportDataCollector extends AbstractServiceBookEntryDataCollector<InspectionReportData<InspectionCategoryModel, InspectionAction>> {
   @NotNull
   private final InspectionListModelHelper inspectionListModelHelper;
   @NotNull
   private final ServiceInspectionReportGenerator inspectionReportGenerator;

   @Inject
   public InspectionReportDataCollector(
      @NotNull PostalInformationReportCollector postalInformationReportCollector,
      @NotNull EBikeInformationReportCollector eBikeInformationReportCollector,
      @NotNull InspectionListModelHelper inspectionListModelHelper,
      @NotNull ServiceInspectionReportGenerator inspectionReportGenerator
   ) {
      super(postalInformationReportCollector, eBikeInformationReportCollector);
      Intrinsics.checkNotNullParameter(postalInformationReportCollector, "postalInformationReportCollector");
      Intrinsics.checkNotNullParameter(eBikeInformationReportCollector, "eBikeInformationReportCollector");
      Intrinsics.checkNotNullParameter(inspectionListModelHelper, "inspectionListModelHelper");
      Intrinsics.checkNotNullParameter(inspectionReportGenerator, "inspectionReportGenerator");
      this.inspectionListModelHelper = inspectionListModelHelper;
      this.inspectionReportGenerator = inspectionReportGenerator;
   }

   @Nullable
   public String generateJson(@NotNull InspectionReportData<InspectionCategoryModel, InspectionAction> reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      return this.inspectionReportGenerator.mapReportDataToJson(reportData);
   }

   @NotNull
   public InspectionReportData<InspectionCategoryModel, InspectionAction> getReportData(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      InspectionReportData reportData = new InspectionReportData();
      if (serviceBookEntry.getEntryType() == EntryType.SERVICE_INSPECTION) {
         EntryDetails entryDetailsRaw = serviceBookEntry.getEntryDetails();
         Intrinsics.checkNotNull(
            entryDetailsRaw, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ServiceInspectionDetails"
         );
         ServiceInspectionDetails entryDetails = (ServiceInspectionDetails)entryDetailsRaw;
         ServiceInspectionResult inspectionResults = entryDetails.getInspectionResults();
         String note = inspectionResults.getNote();
         reportData = this.getInspectionReportData(inspectionResults, note, serviceBookEntry.getDate(), serviceBookEntry.getOdometer());
      }

      ZonedDateTime date = serviceBookEntry.getDate() != null ? serviceBookEntry.getDate() : ZonedDateTime.now();
      String toolVersion = serviceBookEntry.getToolVersion();
      this.inspectionReportGenerator.addHeaderData(reportData, date, toolVersion);
      reportData.setDealerInformation(this.getPostalInformation(serviceBookEntry));
      reportData.setEBikeInformationReportData(this.getEBikeInformation(serviceBookEntry));
      return reportData;
   }

   private final InspectionReportData<InspectionCategoryModel, InspectionAction> getInspectionReportData(
      ServiceInspectionResult inspectionResults, String note, ZonedDateTime zonedDateTime, Long odometerValue
   ) {
      Map inspectionResultModelRaw = this.inspectionListModelHelper.createListFromResult(inspectionResults);
      Intrinsics.checkNotNullExpressionValue(inspectionResultModelRaw, "inspectionListModelHelpe\u2026\n      inspectionResults)");
      Map inspectionResultModel = inspectionResultModelRaw;
      InspectionReportData reportData = this.inspectionReportGenerator.createPdfReportData(note, inspectionResultModel, zonedDateTime, odometerValue);
      Intrinsics.checkNotNullExpressionValue(reportData, "inspectionReportGenerato\u2026dDateTime, odometerValue)");
      return reportData;
   }
}
