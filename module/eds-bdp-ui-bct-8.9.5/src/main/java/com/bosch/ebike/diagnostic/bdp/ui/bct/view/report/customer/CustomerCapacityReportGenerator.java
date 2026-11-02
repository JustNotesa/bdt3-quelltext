package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer;

import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BbpTypeVariantProvider;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.EncodedComponentImageProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.google.inject.Inject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\b\u0010\u001a\u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportGenerator;",
         "jsonGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportJsonGenerator;",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "encodedImageProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/EncodedComponentImageProvider;",
         "pdfUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;",
         "reportsPostalFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportJsonGenerator;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/EncodedComponentImageProvider;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "generateBbpInfoData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "bbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "generateJson",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportUiData;",
         "generateReportUiData",
         "cumulatedData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/customer/CustomerCapacityReportCumulatedData;",
         "getReportTitle",
         "eds-bdp-ui-bct"
   }
)
public final class CustomerCapacityReportGenerator extends AbstractCapacityReportGenerator {
   @NotNull
   private final CustomerCapacityReportJsonGenerator jsonGenerator;
   @NotNull
   private final PostalInformationReportCollector postalInformationReportCollector;
   @NotNull
   private final EncodedComponentImageProvider encodedImageProvider;

   @Inject
   public CustomerCapacityReportGenerator(
      @NotNull CustomerCapacityReportJsonGenerator jsonGenerator,
      @NotNull PostalInformationReportCollector postalInformationReportCollector,
      @NotNull EncodedComponentImageProvider encodedImageProvider,
      @NotNull PdfReportUtils pdfUtils,
      @NotNull ReportsPostalFormatter reportsPostalFormatter,
      @NotNull SystemStateService systemStateService
   ) {
      super(pdfUtils, reportsPostalFormatter, systemStateService);
      Intrinsics.checkNotNullParameter(jsonGenerator, "jsonGenerator");
      Intrinsics.checkNotNullParameter(postalInformationReportCollector, "postalInformationReportCollector");
      Intrinsics.checkNotNullParameter(encodedImageProvider, "encodedImageProvider");
      Intrinsics.checkNotNullParameter(pdfUtils, "pdfUtils");
      Intrinsics.checkNotNullParameter(reportsPostalFormatter, "reportsPostalFormatter");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.jsonGenerator = jsonGenerator;
      this.postalInformationReportCollector = postalInformationReportCollector;
      this.encodedImageProvider = encodedImageProvider;
   }

   @Nullable
   public final String generateJson(@NotNull CustomerCapacityReportUiData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return this.jsonGenerator.generateJson(data);
   }

   @NotNull
   public final CustomerCapacityReportUiData generateReportUiData(@Nullable CustomerCapacityReportCumulatedData cumulatedData) {
      CustomerCapacityReportUiData uiData = new CustomerCapacityReportUiData();
      super.addBaseData(uiData, cumulatedData);
      this.postalInformationReportCollector.addCustomerData(uiData.getCustomerInformation());
      return uiData;
   }

   @NotNull
   @Override
   public ComponentReportData generateBbpInfoData(@Nullable BbpDetails bbpDetails) {
      ComponentReportData bbpReportData = this.generateBasicBbpInfoData(bbpDetails);
      Map componentDataMapRaw = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(componentDataMapRaw, "bbpReportData.componentDataMap");
      Map typeVariant = componentDataMapRaw;
      String swVersionKey = this.getCapacityReportTexts().swVersion().get();
      String swVersion = bbpDetails != null ? bbpDetails.getSwVersion() : null;
      typeVariant.put(swVersionKey, swVersion);
      TYPE_VARIANT typeVariantx = new BbpTypeVariantProvider().getBbpTypeVariant(bbpDetails != null ? bbpDetails.getProductCode() : null);
      if (typeVariantx != null) {
         bbpReportData.setEncodedComponentImage(this.encodedImageProvider.typeVariantToEncodedImage(typeVariantx));
      }

      return bbpReportData;
   }

   @NotNull
   @Override
   public String getReportTitle() {
      String reportTitle = this.getCapacityReportTexts().customerReport().get();
      Intrinsics.checkNotNullExpressionValue(reportTitle, "capacityReportTexts.customerReport().get()");
      return reportTitle;
   }
}
