package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportJsonGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.CapacityTestResultReportUiData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.ColoredTextIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.TextIconLevel;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.StringWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\b\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportJsonGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportJsonGenerator;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/ExtendedCapacityReportUiData;",
         "()V",
         "generateGuaranteeResultContent",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/component/ComponentContent;",
         "guaranteeResultData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/extended/GuaranteeResultReportUiData;",
         "generateGuaranteeResultContent$eds_bdp_ui_bct",
         "generateReport",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/json/Report;",
         "reportData",
         "eds-bdp-ui-bct"
   }
)
public final class ExtendedCapacityReportJsonGenerator extends AbstractCapacityReportJsonGenerator<ExtendedCapacityReportUiData> {
   @NotNull
   public Report generateReport(@NotNull ExtendedCapacityReportUiData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      AbstractCapacityReportJsonGenerator.LOGGER.debug("Generate JSON with report data {}", reportData);
      Report report = this.generateBaseReport(reportData);
      report.addContent(this.generateDealerAddressTableContent(reportData.getDealerInformation(), true, true));
      ComponentReportData var10000 = reportData.getBctInformationData();
      if (var10000 != null) {
         ComponentReportData it = var10000;
         int $i$a$$let$ExtendedCapacityReportJsonGenerator$generateReport$1 = 0;
         report.addContent(this.generateComponentContent(it));
      }

      var10000 = reportData.getBbpComponentReportData();
      if (var10000 != null) {
         ComponentReportData it = var10000;
         int $i$a$$let$ExtendedCapacityReportJsonGenerator$generateReport$2 = 0;
         report.addContent(this.generateComponentContent(it));
      }

      CapacityTestResultReportUiData var15 = reportData.getCapacityTestResultReportData();
      if (var15 != null) {
         CapacityTestResultReportUiData it = var15;
         int $i$a$$let$ExtendedCapacityReportJsonGenerator$generateReport$3 = 0;
         ComponentContent capacityTestContent = this.generateCapacityTestContent(it);
         ErrorCodeReportData var16 = reportData.getCapacityTestErrorData();
         if (var16 != null) {
            ErrorCodeReportData errorData = var16;
            int $i$a$$let$ExtendedCapacityReportJsonGenerator$generateReport$3$1 = 0;
            this.generateErrorContent(capacityTestContent, errorData);
         }

         report.addContent(capacityTestContent);
      }

      GuaranteeResultReportUiData var17 = reportData.getGuaranteeResultReportData();
      if (var17 != null) {
         GuaranteeResultReportUiData it = var17;
         int $i$a$$let$ExtendedCapacityReportJsonGenerator$generateReport$4 = 0;
         report.addContent(this.generateGuaranteeResultContent$eds_bdp_ui_bct(it));
      }

      return report;
   }

   @NotNull
   public final ComponentContent generateGuaranteeResultContent$eds_bdp_ui_bct(@NotNull GuaranteeResultReportUiData guaranteeResultData) {
      Intrinsics.checkNotNullParameter(guaranteeResultData, "guaranteeResultData");
      ComponentContent component = new ComponentContent();
      component.addProperty(new SubheadlineComponentBlock(guaranteeResultData.getLabelGuaranteeAssessmentTitle(), "continuous"));
      component.setPageBreakBeforeComponent(true);
      TableComponentBlock table = new TableComponentBlock();
      table.addRow(this.createTableRowWithTwoColumns(guaranteeResultData.getLabelPurchaseDate(), guaranteeResultData.getPurchaseDate()));
      table.addRow(this.createTableRowWithTwoColumns(guaranteeResultData.getLabelManufacturingDate(), guaranteeResultData.getManufacturingDate()));
      table.addRow(this.createTableRowWithTwoColumns(guaranteeResultData.getLabelBatteryUsage(), guaranteeResultData.getBatteryUsage()));
      TableComponentBlockRow row = new TableComponentBlockRow();
      row.addColumn(new StringWrapper(guaranteeResultData.getLabelGuaranteeAssessment()));
      TextIconLevel guaranteeResultTextIconLevel = this.getTextIconLevel(guaranteeResultData.getGuaranteeAssessment().getSecond());
      if (guaranteeResultTextIconLevel != null) {
         row.addColumn(new ColoredTextIcon(guaranteeResultData.getGuaranteeAssessment().getFirst().get(), guaranteeResultTextIconLevel));
      } else {
         row.addColumn(new StringWrapper(guaranteeResultData.getGuaranteeAssessment().getFirst().get()));
      }

      row.setMoreWidth(true);
      table.addRow(row);
      row = new TableComponentBlockRow();
      row.addColumn(new StringWrapper(guaranteeResultData.getLabelCapacityTestAssessment()));
      TextIconLevel capacityTextIconLevel = this.getTextIconLevel(guaranteeResultData.getCapacityTestAssessment().getSecond());
      if (capacityTextIconLevel != null) {
         row.addColumn(new ColoredTextIcon(guaranteeResultData.getCapacityTestAssessment().getFirst().get(), capacityTextIconLevel));
      } else {
         row.addColumn(new StringWrapper(guaranteeResultData.getCapacityTestAssessment().getFirst().get()));
      }

      row.setMoreWidth(true);
      table.addRow(row);
      component.addProperty(table);
      return component;
   }
}
