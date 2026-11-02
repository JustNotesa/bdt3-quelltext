package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportCumulatedData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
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
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u0010\"\b\b\u0000\u0010\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u0002H\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0018\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\"H&R\u001e\u0010\t\u001a\u00020\n8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportGenerator;",
         "",
         "pdfUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;",
         "reportsPostalFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "capacityReportTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityReportTexts;",
         "getCapacityReportTexts",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityReportTexts;",
         "setCapacityReportTexts",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityReportTexts;)V",
         "addBaseData",
         "",
         "T",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;",
         "data",
         "cumulatedData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportUiData;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;)V",
         "generateBasicBbpInfoData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "bbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "generateBbpInfoData",
         "generateCapacityTestResultData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportUiData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
         "extended",
         "",
         "getReportTitle",
         "",
         "eds-bdp-ui-bct"
   }
)
public abstract class AbstractCapacityReportGenerator {
   @NotNull
   private final PdfReportUtils pdfUtils;
   @NotNull
   private final ReportsPostalFormatter reportsPostalFormatter;
   @NotNull
   private final SystemStateService systemStateService;
   @InjectTexts
   protected CapacityReportTexts capacityReportTexts;

   @Inject
   public AbstractCapacityReportGenerator(
      @NotNull PdfReportUtils pdfUtils, @NotNull ReportsPostalFormatter reportsPostalFormatter, @NotNull SystemStateService systemStateService
   ) {
      super();
      Intrinsics.checkNotNullParameter(pdfUtils, "pdfUtils");
      Intrinsics.checkNotNullParameter(reportsPostalFormatter, "reportsPostalFormatter");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.pdfUtils = pdfUtils;
      this.reportsPostalFormatter = reportsPostalFormatter;
      this.systemStateService = systemStateService;
   }

   @NotNull
   protected final CapacityReportTexts getCapacityReportTexts() {
      if (this.capacityReportTexts != null) {
         return this.capacityReportTexts;
      }

      Intrinsics.throwUninitializedPropertyAccessException("capacityReportTexts");
      return null;
   }

   protected final void setCapacityReportTexts(@NotNull CapacityReportTexts $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.capacityReportTexts = $set$$$;
   }

   public final <T extends AbstractCapacityReportUiData> void addBaseData(@NotNull T data, @Nullable AbstractCapacityReportCumulatedData cumulatedData) {
      Intrinsics.checkNotNullParameter(data, "data");
      data.setFontFamily(this.pdfUtils.getReportFontFamily().name());
      data.setReportHeaderTexts(this.pdfUtils.getReportHeaderTexts());
      data.setTitle(this.getReportTitle());
      this.reportsPostalFormatter.addDealerInformation(data.getDealerInformation(), this.systemStateService.getCurrentContextNow() == Context.IBD);
      data.setCapacityTestResultReportData(
         this.generateCapacityTestResultData(
            cumulatedData != null ? cumulatedData.getCapacityTestResultReportData() : null, cumulatedData instanceof ExtendedCapacityReportCumulatedData
         )
      );
      data.setBbpComponentReportData(this.generateBbpInfoData(cumulatedData != null ? cumulatedData.getBbpDetails() : null));
   }

   @NotNull
   public abstract String getReportTitle();

   @NotNull
   public final CapacityTestResultReportUiData generateCapacityTestResultData(@Nullable CapacityTestResultReportCumulatedData cumulatedData, boolean extended) {
      String errorText = null;
      if (cumulatedData == null || cumulatedData.getTestWasCanceled()) {
         errorText = extended
            ? this.getCapacityReportTexts().bctMeasurementErrorResult().get()
            : (
               (cumulatedData != null ? cumulatedData.getMeasuredCapacity() : null) != null
                  ? this.getCapacityReportTexts().testCanceledMeasuredCapacity().get()
                     + " "
                     + cumulatedData.getMeasuredCapacity()
                     + UnitHint.WATT_HOURS.getUnitString()
                  : this.getCapacityReportTexts().capacityTestCanceled().get()
            );
      }

      String fullChargeCyclesText;
      CapacityTestResultReportUiData result;
      String labelCapacityTest;
      String labelFullChargeCycles;
      label54: {

         labelCapacityTest = this.getCapacityReportTexts().capacityReportTitle().get();
         Intrinsics.checkNotNullExpressionValue(labelCapacityTest, "capacityReportTexts.capacityReportTitle().get()");
         labelFullChargeCycles = this.getCapacityReportTexts().numberOfChargeCycles().get();
         Intrinsics.checkNotNullExpressionValue(labelFullChargeCycles, "capacityReportTexts.numberOfChargeCycles().get()");
         if (cumulatedData != null) {
            Integer fullChargeCycles = cumulatedData.getFullChargeCycles();
            if (fullChargeCycles != null) {
               fullChargeCyclesText = fullChargeCycles.toString();
               if (fullChargeCyclesText != null) {
                  break label54;
               }
            }
         }

         fullChargeCyclesText = "";
      }

      String labelNominalEnergyCapacity = this.getCapacityReportTexts().nominalCapacity().get();
      Intrinsics.checkNotNullExpressionValue(labelNominalEnergyCapacity, "capacityReportTexts.nominalCapacity().get()");
      String nominalEnergyCapacity = (cumulatedData != null ? cumulatedData.getNominalCapacity() : null) != null
         ? cumulatedData.getNominalCapacity() + UnitHint.WATT_HOURS.getUnitString()
         : " ";
      String labelAvailableCapacity = this.getCapacityReportTexts().availableCapacity().get();
      Intrinsics.checkNotNullExpressionValue(labelAvailableCapacity, "capacityReportTexts.availableCapacity().get()");
      String labelNominalValue = this.getCapacityReportTexts().nominalValue().get();
      Intrinsics.checkNotNullExpressionValue(labelNominalValue, "capacityReportTexts.nominalValue().get()");
      String labelTestResult = this.getCapacityReportTexts().testResultTitle().get();
      Intrinsics.checkNotNullExpressionValue(labelTestResult, "capacityReportTexts.testResultTitle().get()");
      result = new CapacityTestResultReportUiData(
         labelCapacityTest,
         labelFullChargeCycles,
         fullChargeCyclesText,
         labelNominalEnergyCapacity,
         nominalEnergyCapacity,
         labelAvailableCapacity,
         labelNominalValue,
         labelTestResult,
         cumulatedData != null ? cumulatedData.getMeasuredCapacityPercentage() : null,
         (cumulatedData != null ? cumulatedData.getMeasuredCapacity() : null) != null
            ? cumulatedData.getMeasuredCapacity() + UnitHint.WATT_HOURS.getUnitString()
            : " ",
         errorText
      );
      return result;
   }

   @NotNull
   public abstract ComponentReportData generateBbpInfoData(@Nullable BbpDetails bbpDetails);

   @NotNull
   public final ComponentReportData generateBasicBbpInfoData(@Nullable BbpDetails bbpDetails) {
      String componentName = this.getCapacityReportTexts().battery().get() + " " + (bbpDetails != null ? bbpDetails.getProductName() : null);
      ComponentReportData bbpReportData = new ComponentReportData(componentName);
      Map componentDataMap = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(componentDataMap, "bbpReportData.componentDataMap");
      Map dataMap = componentDataMap;
      String key = this.getCapacityReportTexts().partNumber().get();
      String value = bbpDetails != null ? bbpDetails.getPartNumber() : null;
      dataMap.put(key, value);
      componentDataMap = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(componentDataMap, "bbpReportData.componentDataMap");
      dataMap = componentDataMap;
      key = this.getCapacityReportTexts().serialNumber().get();
      value = bbpDetails != null ? bbpDetails.getSerialNumber() : null;
      dataMap.put(key, value);
      return bbpReportData;
   }
}
