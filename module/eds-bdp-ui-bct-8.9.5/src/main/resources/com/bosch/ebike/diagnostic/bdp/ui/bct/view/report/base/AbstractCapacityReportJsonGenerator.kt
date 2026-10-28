/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase
import com.bosch.ebike.diagnostic.bdp.ui.common.report.AbstractReportJsonGenerator
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.Header
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryCharge
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryChargeTable
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.ColoredTextIcon
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.TextIconLevel
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.StringWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTable
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTableRow
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.title.TitleContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData
import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.ObjectMapper
import com.google.inject.Inject
import org.apache.commons.lang3.StringUtils
import org.apache.commons.text.StringEscapeUtils
import org.slf4j.Logger
import org.slf4j.LoggerFactory

abstract class AbstractCapacityReportJsonGenerator<DATA: AbstractCapacityReportUiData>: AbstractReportJsonGenerator() {
  @Inject
  private lateinit var reportUtils: CommonPdfReportUtils

  abstract fun generateReport(reportData: DATA): Report

  fun generateJson(reportData: DATA): String? {
    LOGGER.debug("Generate JSON with report data {}", reportData)
    val report = generateReport(reportData)

    return try {
      val json = ObjectMapper().writeValueAsString(report)
      LOGGER.debug("Customer capacity test report json: {}", json)
      json
    } catch (e: JsonProcessingException) {
      LOGGER.error(COULD_NOT_GENERATE_JSON_FROM_REPORT_POJO, e)
      null
    }
  }

  fun generateBaseReport(reportData: AbstractCapacityReportUiData): Report {
    val header = generateHeader(reportData)
    val report = Report(header)
    val fontFamily = reportUtils.getReportFontFamily().name

    report.setFontFamily(fontFamily)
    report.addContent(
      generateTitleContent(reportData, reportData.subtitleLabel ?: " ", reportData.subtitleValue ?: " "))

    return report
  }

  private fun generateHeader(reportData: AbstractCapacityReportUiData): Header {
    return Header(LOGO,
      createHeaderString(reportData.reportHeaderTexts.creationDateLabel, reportData.reportHeaderTexts.creationDate,
        reportData.reportHeaderTexts.toolVersionLabel, reportData.reportHeaderTexts.toolVersion))
  }

  private fun generateTitleContent(reportData: AbstractCapacityReportUiData, executedOnLabel: String,
    executedOnValue: String): TitleContent {
    val titleContent = TitleContent(getNonNullValue(reportData.title))
    titleContent.setSubtitle1(executedOnLabel)
    titleContent.setSubtitle2(executedOnValue)
    return titleContent
  }

  fun generateCapacityTestContent(capacityData: CapacityTestResultReportUiData): ComponentContent {
    val component = ComponentContent()
    component.addProperty(SubheadlineComponentBlock(capacityData.labelCapacityTest, CONTINUOUS))

    val table = TableComponentBlock()


    table.addRow(createTableRowWithTwoColumns(capacityData.labelFullChargeCycles, capacityData.fullChargeCycles))
    table.addRow(
      createTableRowWithTwoColumns(capacityData.labelNominalEnergyCapacity, capacityData.nominalEnergyCapacity))

    val row = TableComponentBlockRow()
    row.addColumn(StringWrapper(capacityData.labelAvailableCapacity))
    if (capacityData.errorText != null) {
      row.addColumn(ColoredTextIcon(capacityData.errorText, TextIconLevel.ERROR))
    } else {
      val nominalCharge = BatteryCharge(capacityData.labelNominalValue, 100, capacityData.nominalEnergyCapacity, true)
      val measuredCharge = BatteryCharge(capacityData.labelTestResult, capacityData.measuredCapacityPercentage ?: 0,
        capacityData.measuredEnergyCapacity, false)

      val chargeTable = BatteryChargeTable(listOf(nominalCharge, measuredCharge))
      row.addColumn(chargeTable)
    }
    row.setMoreWidth(true)
    table.addRow(row)

    component.addProperty(table)
    return component
  }

  fun createTableRowWithTwoColumns(title: String, value: String?): TableComponentBlockRow {
    val row = TableComponentBlockRow()
    row.addColumn(StringWrapper(title))
    row.addColumn(StringWrapper(value))
    row.setMoreWidth(true)
    return row
  }

  fun getTextIconLevel(calloutType: BdCalloutBase.CalloutType?): TextIconLevel? {
    return if (BdCalloutBase.CalloutType.SUCCESS == calloutType) TextIconLevel.SUCCESS
    else if (BdCalloutBase.CalloutType.ERROR == calloutType) TextIconLevel.ERROR
    else null
  }

  fun generateComponentContent(componentReportData: ComponentReportData): ComponentContent {
    val componentContent = ComponentContent()

    val subHeadlineComponent = SubheadlineComponentBlock(getNonNullValue(componentReportData.componentName), CONTINUOUS)
    subHeadlineComponent.setImageLeft(componentReportData.encodedComponentImage)

    val componentData = componentReportData.componentDataMap

    // table component property 1
    val innerTableComponentLeft = InnerTable()
    val innerTableComponentRight = InnerTable()

    componentData.forEach { (key: String?, value: String?) ->
      val innerTableRow = InnerTableRow()
      innerTableRow.addColumn(getNonNullValue(key))
      innerTableRow.addColumn(getNonNullValue(value))
      innerTableComponentLeft.addRow(innerTableRow)
    }

    // empty lines must be inserted. otherwise the generated JSON will not be valid for the PDF lib.
    addEmptyLinesToTables(innerTableComponentLeft, innerTableComponentRight)

    val rowComponent = TableComponentBlockRow()
    rowComponent.addColumn(innerTableComponentLeft)
    rowComponent.addColumn(innerTableComponentRight)

    val tableComponent = TableComponentBlock()
    tableComponent.addRow(rowComponent)

    componentContent.addProperty(subHeadlineComponent)
    componentContent.addProperty(tableComponent)

    componentReportData.errorCodeReportData?.let {
      generateErrorContent(componentContent, it)
    }

    return componentContent
  }

  fun generateErrorContent(componentContent: ComponentContent, errorCodeReportData: ErrorCodeReportData) {
    if (errorCodeReportData.errorCodeDataList.isNotEmpty()) {

      val errorCodeDataList = errorCodeReportData.errorCodeDataList
      val tableErrorCodeSubHeadline = SubheadlineComponentBlock(errorCodeReportData.header, CONTINUOUS)
      val tableErrorCode = TableComponentBlock().setHeader(
        listOf(errorCodeReportData.errorCodeHeader, errorCodeReportData.errorCodeTitleHeader,
          errorCodeReportData.errorCodeDescriptionHeader))

      errorCodeDataList.forEach {
        val tableComponentErrorRow = TableComponentBlockRow()
        tableComponentErrorRow.addColumn(StringWrapper(getNonNullValue(it.code)))
        tableComponentErrorRow.addColumn(StringWrapper(getNonNullValue(it.title)))
        tableComponentErrorRow.addColumn(StringWrapper(getDescription(it.description)))
        tableErrorCode.addRow(tableComponentErrorRow)
      }

      componentContent.addProperty(tableErrorCodeSubHeadline)
      componentContent.addProperty(tableErrorCode)
    }
  }

  fun getDescription(value: String): String {
    var returnValue = " "
    if (StringUtils.isNotEmpty(value)) {
      val valueWithoutHtmlTags = value.replace("\\</?\\w+\\s*/?\\>".toRegex(), " ")
      returnValue = StringEscapeUtils.unescapeHtml4(valueWithoutHtmlTags).replace("\n", " ").trim { it <= ' ' }
    }
    return returnValue
  }

  private fun addEmptyLinesToTables(innerTableLeft: InnerTable, innerTableRight: InnerTable) {
    val emptyLines = InnerTableRow()
    emptyLines.addColumn(getNonNullValue("  "))
    emptyLines.addColumn(getNonNullValue("  "))
    innerTableLeft.addRow(emptyLines)
    innerTableRight.addRow(emptyLines)
  }

  companion object {
    @JvmField
    val LOGGER: Logger = LoggerFactory.getLogger(AbstractCapacityReportJsonGenerator::class.java)
  }
}