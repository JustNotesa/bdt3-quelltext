package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetails;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ActuatorTestDetails;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.ActuatorTestReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ComponentTestReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview.ActuatorTestResultCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ComponentTestJsonReportGenerator;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/ComponentTestReportDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/AbstractServiceBookEntryDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/componenttest/ComponentTestReportData;",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "eBikeInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;",
         "resultsCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/pdfpreview/ActuatorTestResultCollector;",
         "actuatorTestReportGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/ActuatorTestReportGenerator;",
         "componentTestReportGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/ComponentTestJsonReportGenerator;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/view/componenttest/pdfpreview/ActuatorTestResultCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/ActuatorTestReportGenerator;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/ComponentTestJsonReportGenerator;)V",
         "generateJson",
         "",
         "reportData",
         "getReportData",
         "serviceBookEntry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "bdp-ui"
   }
)
public final class ComponentTestReportDataCollector extends AbstractServiceBookEntryDataCollector<ComponentTestReportData> {
   @NotNull
   private final ActuatorTestResultCollector resultsCollector;
   @NotNull
   private final ActuatorTestReportGenerator actuatorTestReportGenerator;
   @NotNull
   private final ComponentTestJsonReportGenerator componentTestReportGenerator;

   @Inject
   public ComponentTestReportDataCollector(
      @NotNull PostalInformationReportCollector postalInformationReportCollector,
      @NotNull EBikeInformationReportCollector eBikeInformationReportCollector,
      @NotNull ActuatorTestResultCollector resultsCollector,
      @NotNull ActuatorTestReportGenerator actuatorTestReportGenerator,
      @NotNull ComponentTestJsonReportGenerator componentTestReportGenerator
   ) {
      super(postalInformationReportCollector, eBikeInformationReportCollector);
      Intrinsics.checkNotNullParameter(postalInformationReportCollector, "postalInformationReportCollector");
      Intrinsics.checkNotNullParameter(eBikeInformationReportCollector, "eBikeInformationReportCollector");
      Intrinsics.checkNotNullParameter(resultsCollector, "resultsCollector");
      Intrinsics.checkNotNullParameter(actuatorTestReportGenerator, "actuatorTestReportGenerator");
      Intrinsics.checkNotNullParameter(componentTestReportGenerator, "componentTestReportGenerator");
      this.resultsCollector = resultsCollector;
      this.actuatorTestReportGenerator = actuatorTestReportGenerator;
      this.componentTestReportGenerator = componentTestReportGenerator;
   }

   @Nullable
   public String generateJson(@NotNull ComponentTestReportData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      return this.componentTestReportGenerator.generateJson(reportData);
   }

   @NotNull
   public ComponentTestReportData getReportData(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      ComponentTestReportData reportData = new ComponentTestReportData();
      this.actuatorTestReportGenerator.addHeaderData(reportData, serviceBookEntry.getDate(), serviceBookEntry.getToolVersion());
      reportData.setDealerInformation(this.getPostalInformation(serviceBookEntry));
      reportData.setEBikeInformationReportData(this.getEBikeInformation(serviceBookEntry));
      reportData.setSubtitleLabel(this.actuatorTestReportGenerator.getExecutedOnLabel());
      reportData.setSubtitleValue(this.actuatorTestReportGenerator.getExecutedOnValue(serviceBookEntry.getDate(), serviceBookEntry.getOdometer()));
      if (serviceBookEntry.getEntryType() == EntryType.COMPONENT_TEST) {
         EntryDetails entryDetailsRaw = serviceBookEntry.getEntryDetails();
         Intrinsics.checkNotNull(
            entryDetailsRaw, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ActuatorTestDetails"
         );
         ActuatorTestDetails testResults = (ActuatorTestDetails)entryDetailsRaw;
         this.resultsCollector.addActuatorTestResults(reportData, testResults.getComponentTestResultList());
      }

      return reportData;
   }
}
