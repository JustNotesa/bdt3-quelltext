package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.SoftwareUpdateReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/SoftwareUpdateReportDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/AbstractServiceBookEntryDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/SoftwareUpdateReportData;",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "eBikeInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;",
         "softwareUpdateReportGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/SoftwareUpdateReportGenerator;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/SoftwareUpdateReportGenerator;)V",
         "generateJson",
         "",
         "reportData",
         "getReportData",
         "serviceBookEntry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "bdp-ui"
   }
)
public final class SoftwareUpdateReportDataCollector extends AbstractServiceBookEntryDataCollector<SoftwareUpdateReportData> {
   @NotNull
   private final SoftwareUpdateReportGenerator softwareUpdateReportGenerator;

   @Inject
   public SoftwareUpdateReportDataCollector(
      @NotNull PostalInformationReportCollector postalInformationReportCollector,
      @NotNull EBikeInformationReportCollector eBikeInformationReportCollector,
      @NotNull SoftwareUpdateReportGenerator softwareUpdateReportGenerator
   ) {
      super(postalInformationReportCollector, eBikeInformationReportCollector);
      Intrinsics.checkNotNullParameter(postalInformationReportCollector, "postalInformationReportCollector");
      Intrinsics.checkNotNullParameter(eBikeInformationReportCollector, "eBikeInformationReportCollector");
      Intrinsics.checkNotNullParameter(softwareUpdateReportGenerator, "softwareUpdateReportGenerator");
      this.softwareUpdateReportGenerator = softwareUpdateReportGenerator;
   }

   @Nullable
   public String generateJson(@NotNull SoftwareUpdateReportData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      return this.softwareUpdateReportGenerator.mapReportDataToJson(reportData);
   }

   @NotNull
   public SoftwareUpdateReportData getReportData(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      SoftwareUpdateReportData reportData = new SoftwareUpdateReportData(serviceBookEntry);
      this.softwareUpdateReportGenerator.addHeaderData(reportData, serviceBookEntry.getDate(), serviceBookEntry.getToolVersion());
      reportData.setDealerInformationReportData(this.getPostalInformation(serviceBookEntry));
      reportData.setEBikeInformationReportData(this.getEBikeInformation(serviceBookEntry));
      return reportData;
   }
}
