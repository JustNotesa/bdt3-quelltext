package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DealerInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EBikeInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileShopDto;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH&\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/AbstractServiceBookEntryDataCollector;",
         "T",
         "",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "eBikeInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/EBikeInformationReportCollector;)V",
         "generateJson",
         "",
         "reportData",
         "(Ljava/lang/Object;)Ljava/lang/String;",
         "serviceBookEntry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "getEBikeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/EBikeInformationReportData;",
         "getPostalInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "getReportData",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;)Ljava/lang/Object;",
         "bdp-ui"
   }
)
public abstract class AbstractServiceBookEntryDataCollector<T> {
   @NotNull
   private final PostalInformationReportCollector postalInformationReportCollector;
   @NotNull
   private final EBikeInformationReportCollector eBikeInformationReportCollector;

   @Inject
   public AbstractServiceBookEntryDataCollector(
      @NotNull PostalInformationReportCollector postalInformationReportCollector, @NotNull EBikeInformationReportCollector eBikeInformationReportCollector
   ) {
      super();
      Intrinsics.checkNotNullParameter(postalInformationReportCollector, "postalInformationReportCollector");
      Intrinsics.checkNotNullParameter(eBikeInformationReportCollector, "eBikeInformationReportCollector");
      this.postalInformationReportCollector = postalInformationReportCollector;
      this.eBikeInformationReportCollector = eBikeInformationReportCollector;
   }

   @Nullable
   public abstract String generateJson(T reportData);

   public abstract T getReportData(@NotNull ServiceBookEntry serviceBookEntry);

   @Nullable
   public final String generateJson(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      Object reportData = this.getReportData(serviceBookEntry);
      return this.generateJson((T)reportData);
   }

   @NotNull
   public final PostalInformationReportData getPostalInformation(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      DealerInformation dealerInformation = serviceBookEntry.getDealerInformation();
      String name = dealerInformation.component1();
      String street = dealerInformation.component2();
      String city = dealerInformation.component3();
      IbdUserProfileShopDto ibdUserProfile = new IbdUserProfileShopDto("", name, "", street, "", city, "", "");
      PostalInformationReportData postalInformationReportData = this.postalInformationReportCollector.getPostalInformation(ibdUserProfile);
      Intrinsics.checkNotNullExpressionValue(postalInformationReportData, "postalInformationReportC\u2026formation(ibdUserProfile)");
      return postalInformationReportData;
   }

   @NotNull
   public final EBikeInformationReportData getEBikeInformation(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      EBikeInformation ebikeInformation = serviceBookEntry.getEbikeInformation();
      String oemBikeId = ebikeInformation.component1();
      String brandName = ebikeInformation.component2();
      String systemId = ebikeInformation.component3();
      EBikeInformationReportData eBikeInformationReportData = this.eBikeInformationReportCollector.getEBikeInformation(oemBikeId, brandName, systemId);
      Intrinsics.checkNotNullExpressionValue(eBikeInformationReportData, "eBikeInformationReportCo\u2026eId, brandName, systemId)");
      return eBikeInformationReportData;
   }
}
