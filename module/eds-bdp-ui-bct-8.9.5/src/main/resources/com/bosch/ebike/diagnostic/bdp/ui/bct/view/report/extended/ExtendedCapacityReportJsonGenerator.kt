/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportJsonGenerator
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.ColoredTextIcon
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.StringWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow

class ExtendedCapacityReportJsonGenerator: AbstractCapacityReportJsonGenerator<ExtendedCapacityReportUiData>() {
  override fun generateReport(reportData: ExtendedCapacityReportUiData): Report {
    LOGGER.debug("Generate JSON with report data {}", reportData)
    val report = generateBaseReport(reportData)

    report.addContent(generateDealerAddressTableContent(reportData.dealerInformation, true, true))

    reportData.bctInformationData?.let {
      report.addContent(generateComponentContent(it))
    }

    reportData.bbpComponentReportData?.let {
      report.addContent(generateComponentContent(it))
    }

    reportData.capacityTestResultReportData?.let {
      val capacityTestContent = generateCapacityTestContent(it)

      reportData.capacityTestErrorData?.let { errorData ->
        generateErrorContent(capacityTestContent, errorData)
      }

      report.addContent(capacityTestContent)
    }

    reportData.guaranteeResultReportData?.let {
      report.addContent(generateGuaranteeResultContent(it))
    }

    return report
  }

  internal fun generateGuaranteeResultContent(guaranteeResultData: GuaranteeResultReportUiData): ComponentContent {
    val component = ComponentContent()
    component.addProperty(SubheadlineComponentBlock(guaranteeResultData.labelGuaranteeAssessmentTitle, CONTINUOUS))
    component.pageBreakBeforeComponent = true
    val table = TableComponentBlock()

    table.addRow(createTableRowWithTwoColumns(guaranteeResultData.labelPurchaseDate, guaranteeResultData.purchaseDate))
    table.addRow(
      createTableRowWithTwoColumns(guaranteeResultData.labelManufacturingDate, guaranteeResultData.manufacturingDate))
    table.addRow(createTableRowWithTwoColumns(guaranteeResultData.labelBatteryUsage, guaranteeResultData.batteryUsage))

    var row = TableComponentBlockRow()
    row.addColumn(StringWrapper(guaranteeResultData.labelGuaranteeAssessment))
    val guaranteeResultTextIconLevel = getTextIconLevel(guaranteeResultData.guaranteeAssessment.second)
    if (guaranteeResultTextIconLevel != null) row.addColumn(
      ColoredTextIcon(guaranteeResultData.guaranteeAssessment.first.get(), guaranteeResultTextIconLevel))
    else row.addColumn(StringWrapper(guaranteeResultData.guaranteeAssessment.first.get()))
    row.setMoreWidth(true)
    table.addRow(row)

    row = TableComponentBlockRow()
    row.addColumn(StringWrapper(guaranteeResultData.labelCapacityTestAssessment))
    val capacityTextIconLevel = getTextIconLevel(guaranteeResultData.capacityTestAssessment.second)
    if (capacityTextIconLevel != null) row.addColumn(
      ColoredTextIcon(guaranteeResultData.capacityTestAssessment.first.get(), capacityTextIconLevel))
    else row.addColumn(StringWrapper(guaranteeResultData.capacityTestAssessment.first.get()))
    row.setMoreWidth(true)
    table.addRow(row)

    component.addProperty(table)
    return component
  }
}