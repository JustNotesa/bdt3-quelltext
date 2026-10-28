package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.GuaranteeAssessmentResultToTextMapper;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0017\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0000\u00a2\u0006\u0002\b\u001dJ\u0016\u0010\u001e\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0010\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0013J\b\u0010%\u001a\u00020 H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0018H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportGenerator;",
         "jsonGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportJsonGenerator;",
         "pdfUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;",
         "reportsPostalFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "guaranteeAssessmentResultToTextMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeAssessmentResultToTextMapper;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportJsonGenerator;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PdfReportUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeAssessmentResultToTextMapper;)V",
         "generateBbpInfoData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "bbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "generateBctInfoData",
         "extendedCapacityReportCumulatedData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportCumulatedData;",
         "generateCapacityTestIssueData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ErrorCodeReportData;",
         "bctIssues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "generateGuaranteeResultReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportUiData;",
         "guaranteeReportCumulatedData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportCumulatedData;",
         "generateGuaranteeResultReportData$eds_bdp_ui_bct",
         "generateIssueData",
         "generateJson",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportUiData;",
         "generateReportUiData",
         "cumulatedData",
         "getReportTitle",
         "toErrorCodeData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ErrorCodeData;",
         "issue",
         "eds-bdp-ui-bct"
   }
)
public final class ExtendedCapacityReportGenerator extends AbstractCapacityReportGenerator {
   @NotNull
   private final ExtendedCapacityReportJsonGenerator jsonGenerator;
   @NotNull
   private final GuaranteeAssessmentResultToTextMapper guaranteeAssessmentResultToTextMapper;

   @Inject
   public ExtendedCapacityReportGenerator(
      @NotNull ExtendedCapacityReportJsonGenerator jsonGenerator,
      @NotNull PdfReportUtils pdfUtils,
      @NotNull ReportsPostalFormatter reportsPostalFormatter,
      @NotNull SystemStateService systemStateService,
      @NotNull GuaranteeAssessmentResultToTextMapper guaranteeAssessmentResultToTextMapper
   ) {
      super(pdfUtils, reportsPostalFormatter, systemStateService);
      Intrinsics.checkNotNullParameter(jsonGenerator, "jsonGenerator");
      Intrinsics.checkNotNullParameter(pdfUtils, "pdfUtils");
      Intrinsics.checkNotNullParameter(reportsPostalFormatter, "reportsPostalFormatter");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(guaranteeAssessmentResultToTextMapper, "guaranteeAssessmentResultToTextMapper");
      this.jsonGenerator = jsonGenerator;
      this.guaranteeAssessmentResultToTextMapper = guaranteeAssessmentResultToTextMapper;
   }

   @Nullable
   public final String generateJson(@NotNull ExtendedCapacityReportUiData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return this.jsonGenerator.generateJson(data);
   }

   @NotNull
   public final ExtendedCapacityReportUiData generateReportUiData(@Nullable ExtendedCapacityReportCumulatedData cumulatedData) {
      ExtendedCapacityReportUiData uiData = new ExtendedCapacityReportUiData();
      super.addBaseData(uiData, cumulatedData);
      if (cumulatedData != null) {
         uiData.setBctInformationData(this.generateBctInfoData(cumulatedData));
         uiData.setCapacityTestErrorData(this.generateCapacityTestIssueData(cumulatedData.getCapacityTestIssues()));
         GuaranteeResultReportCumulatedData var10000 = cumulatedData.getGuaranteeReportCumulatedData();
         if (StringUtils.isNotEmpty(var10000 != null ? var10000.getPurchaseDate() : null)) {
            var10000 = cumulatedData.getGuaranteeReportCumulatedData();
            if ((var10000 != null ? var10000.getBatteryUsage() : null) != null) {
               uiData.setGuaranteeResultReportData(this.generateGuaranteeResultReportData$eds_bdp_ui_bct(cumulatedData.getGuaranteeReportCumulatedData()));
            }
         }
      }

      return uiData;
   }

   @NotNull
   public final GuaranteeResultReportUiData generateGuaranteeResultReportData$eds_bdp_ui_bct(
      @Nullable GuaranteeResultReportCumulatedData guaranteeReportCumulatedData
   ) {
      GuaranteeResultReportUiData var10000;
      String var10002;
      String var10003;
      String var10004;
      label34: {

         var10002 = this.getCapacityReportTexts().guaranteeAssessment().get();
         Intrinsics.checkNotNullExpressionValue(var10002, "capacityReportTexts.guaranteeAssessment().get()");
         var10003 = this.getCapacityReportTexts().dateOfManufacture().get();
         Intrinsics.checkNotNullExpressionValue(var10003, "capacityReportTexts.dateOfManufacture().get()");
         if (guaranteeReportCumulatedData != null) {
            var10004 = guaranteeReportCumulatedData.getManufacturingDate();
            if (var10004 != null) {
               break label34;
            }
         }

         var10004 = "";
      }

      String var10005;
      String var10006;
      label29: {
         var10005 = this.getCapacityReportTexts().purchaseDate().get();
         Intrinsics.checkNotNullExpressionValue(var10005, "capacityReportTexts.purchaseDate().get()");
         if (guaranteeReportCumulatedData != null) {
            var10006 = guaranteeReportCumulatedData.getPurchaseDate();
            if (var10006 != null) {
               break label29;
            }
         }

         var10006 = "";
      }

      String var10007 = this.getCapacityReportTexts().usage().get();
      Intrinsics.checkNotNullExpressionValue(var10007, "capacityReportTexts.usage().get()");
      BatteryUsage var10008 = guaranteeReportCumulatedData != null ? guaranteeReportCumulatedData.getBatteryUsage() : null;
      Intrinsics.checkNotNull(var10008);
      String var2 = var10008 == BatteryUsage.PRIVATE
         ? this.getCapacityReportTexts().privateUsage().get()
         : this.getCapacityReportTexts().commercialUsage().get();
      String var10009 = this.getCapacityReportTexts().guaranteeAssessment().get();
      Intrinsics.checkNotNullExpressionValue(var10009, "capacityReportTexts.guaranteeAssessment().get()");
      Pair var10010 = this.guaranteeAssessmentResultToTextMapper.getGuaranteeResultMapper().invoke(guaranteeReportCumulatedData.getGuaranteeAssessment());
      String var10011 = this.getCapacityReportTexts().assessmentResult().get();
      Intrinsics.checkNotNullExpressionValue(var10011, "capacityReportTexts.assessmentResult().get()");
      var10000 = new GuaranteeResultReportUiData(
         var10002,
         var10003,
         var10004,
         var10005,
         var10006,
         var10007,
         var2,
         var10009,
         var10010,
         var10011,
         guaranteeReportCumulatedData.getCapacityAssessment() == TestResultAssessment.WITHIN_GUARANTEE_OUTSIDE_SPEC
            ? TuplesKt.to(this.getCapacityReportTexts().withinGuaranteeOutsideSpecNoServiceCase(), CalloutType.ERROR)
            : this.guaranteeAssessmentResultToTextMapper.getCapacityTestMapper().invoke(guaranteeReportCumulatedData.getCapacityAssessment())
      );
      return var10000;
   }

   @NotNull
   @Override
   public String getReportTitle() {
      String var10000 = this.getCapacityReportTexts().extendedReport().get();
      Intrinsics.checkNotNullExpressionValue(var10000, "capacityReportTexts.extendedReport().get()");
      return var10000;
   }

   @NotNull
   @Override
   public ComponentReportData generateBbpInfoData(@Nullable BbpDetails bbpDetails) {
      ComponentReportData bbpReportData = this.generateBasicBbpInfoData(bbpDetails);
      Map var10000 = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(var10000, "bbpReportData.componentDataMap");
      Map var3 = var10000;
      String var4 = this.getCapacityReportTexts().productCode().get();
      String var5 = bbpDetails != null ? bbpDetails.getProductCode() : null;
      var3.put(var4, var5);
      var10000 = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(var10000, "bbpReportData.componentDataMap");
      var3 = var10000;
      var4 = this.getCapacityReportTexts().dateOfManufacture().get();
      var5 = bbpDetails != null ? bbpDetails.getManufacturingDate() : null;
      var3.put(var4, var5);
      var10000 = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(var10000, "bbpReportData.componentDataMap");
      var3 = var10000;
      var4 = this.getCapacityReportTexts().hwVersion().get();
      var5 = bbpDetails != null ? bbpDetails.getHwVersion() : null;
      var3.put(var4, var5);
      var10000 = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(var10000, "bbpReportData.componentDataMap");
      var3 = var10000;
      var4 = this.getCapacityReportTexts().blSwVersion().get();
      var5 = bbpDetails != null ? bbpDetails.getBootloaderVersion() : null;
      var3.put(var4, var5);
      var10000 = bbpReportData.getComponentDataMap();
      Intrinsics.checkNotNullExpressionValue(var10000, "bbpReportData.componentDataMap");
      var3 = var10000;
      var4 = this.getCapacityReportTexts().swVersion().get();
      var5 = bbpDetails != null ? bbpDetails.getSwVersion() : null;
      var3.put(var4, var5);
      return bbpReportData;
   }

   @NotNull
   public final ComponentReportData generateBctInfoData(@NotNull ExtendedCapacityReportCumulatedData extendedCapacityReportCumulatedData) {
      ComponentReportData bctInfoData;
      Pair[] var4;
      String var11;
      Pair var10003;
      String var10005;
      label35: {
         Intrinsics.checkNotNullParameter(extendedCapacityReportCumulatedData, "extendedCapacityReportCumulatedData");
         String name = this.getCapacityReportTexts().bctInformationTitle().get();
         bctInfoData = new ComponentReportData(name);
         var4 = new Pair[4];

         var10005 = this.getCapacityReportTexts().partNumber().get();
         BctDetails var10006 = extendedCapacityReportCumulatedData.getBctDetails();
         if (var10006 != null) {
            var11 = var10006.getPartNumber();
            if (var11 != null) {
               break label35;
            }
         }

         var11 = " ";
      }

      label30: {
         var10003 = new Pair(var10005, var11);
         var4[0] = var10003;

         var10005 = this.getCapacityReportTexts().serialNumber().get();
         BctDetails var12 = extendedCapacityReportCumulatedData.getBctDetails();
         if (var12 != null) {
            var11 = var12.getSerialNumber();
            if (var11 != null) {
               break label30;
            }
         }

         var11 = " ";
      }

      label25: {
         var10003 = new Pair(var10005, var11);
         var4[1] = var10003;

         var10005 = this.getCapacityReportTexts().swVersion().get();
         BctDetails var14 = extendedCapacityReportCumulatedData.getBctDetails();
         if (var14 != null) {
            var11 = var14.getSwVersion();
            if (var11 != null) {
               break label25;
            }
         }

         var11 = " ";
      }

      label20: {
         var10003 = new Pair(var10005, var11);
         var4[2] = var10003;

         var10005 = this.getCapacityReportTexts().hwVersion().get();
         BctDetails var16 = extendedCapacityReportCumulatedData.getBctDetails();
         if (var16 != null) {
            var11 = var16.getHwVersion();
            if (var11 != null) {
               break label20;
            }
         }

         var11 = " ";
      }

      var10003 = new Pair(var10005, var11);
      var4[3] = var10003;
      bctInfoData.setComponentDataMap(MapsKt.mapOf(var4));
      bctInfoData.setErrorCodeReportData(this.generateIssueData(extendedCapacityReportCumulatedData.getBctIssues()));
      return bctInfoData;
   }

   @NotNull
   public final ErrorCodeReportData generateCapacityTestIssueData(@NotNull List<BctIssue> bctIssues) {
      Intrinsics.checkNotNullParameter(bctIssues, "bctIssues");
      ErrorCodeReportData result = this.generateIssueData(bctIssues);
      result.setHeader(this.getCapacityReportTexts().headerActionProblems().get());
      return result;
   }

   private final ErrorCodeReportData generateIssueData(List<BctIssue> bctIssues) {
      ErrorCodeReportData result = new ErrorCodeReportData();
      Iterable $this$map$iv = bctIssues;
      ErrorCodeReportData var12 = result;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         BctIssue it = (BctIssue)item$iv$iv;
         Collection var13 = destination$iv$iv;
         int $i$a$$map$ExtendedCapacityReportGenerator$generateIssueData$1 = 0;
         var13.add(this.toErrorCodeData(it));
      }

      var12.setErrorCodeDataList((List<ErrorCodeData>)destination$iv$iv);
      result.setHeader(this.getCapacityReportTexts().diagnostic().get());
      result.setErrorCodeHeader(this.getCapacityReportTexts().code().get());
      result.setErrorCodeDescriptionHeader(this.getCapacityReportTexts().description().get());
      result.setErrorCodeTitleHeader(this.getCapacityReportTexts().title().get());
      return result;
   }

   private final ErrorCodeData toErrorCodeData(BctIssue issue) {
      return new ErrorCodeData(issue.getIssueId(), issue.getName(), issue.getDescription(), null, 8, null);
   }
}
