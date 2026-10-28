/*
 * Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.SoftwareUpdateDetails
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.Header
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.StringWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTable
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTableRow
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.TextblockContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.subheadline.SubheadlineTextblockContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.text.TextTextblockContent
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.view.diagnosticoverview.details.ComponentDetailsViewTexts
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.SoftwareUpdateReportTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName
import com.bosch.ebike.diagnostic.data.softwareupdate.AssistModeUpdateDetails
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.ComponentSoftwareUpdateDetails
import com.bosch.ebike.diagnostic.data.softwareupdate.IApplicationUpdateDetails
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateSource
import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.ObjectMapper
import com.google.inject.Inject
import javafx.scene.image.Image
import org.slf4j.LoggerFactory
import java.text.MessageFormat

class SoftwareUpdateJsonReportGenerator @Inject constructor(factory: BdPropertiesFactory): JsonBikeReportGenerator() {
  @Inject
  private lateinit var pdfReportUtils: PdfReportUtils

  @Inject
  private lateinit var commonPdfReportUtils: CommonPdfReportUtils

  @Inject
  private lateinit var bdSwingFXUtils: BdSwingFXUtils

  @Inject
  private lateinit var converter: PngChartConverter

  @Inject
  private lateinit var sharedProperties: SharedProperties
  private val componentDetailsViewTexts: ComponentDetailsViewTexts
  private val supportModeTableTexts: SupportModeTableTexts
  private val softwareUpdateReportTexts: SoftwareUpdateReportTexts

  init {
    componentDetailsViewTexts = factory.createTextProperties(ComponentDetailsViewTexts::class.java)
    supportModeTableTexts = factory.createTextProperties(SupportModeTableTexts::class.java)
    softwareUpdateReportTexts = factory.createTextProperties(SoftwareUpdateReportTexts::class.java)
  }

  fun generateSoftwareUpdateReport(reportData: SoftwareUpdateReportData): String? {
    val updateDetails = reportData.details as SoftwareUpdateDetails
    val updateResult = updateDetails.softwareUpdateResult
    val headerTexts = pdfReportUtils.reportHeaderTexts
    val formattedDate = if (reportData.entry.date == null) commonPdfReportUtils.getFormattedDate() else commonPdfReportUtils.getFormattedDate(
      reportData.entry.date!!)
    val header = Header(LOGO,
      createHeaderString(headerTexts.creationDateLabel, formattedDate, headerTexts.toolVersionLabel,
        reportData.entry.toolVersion))
    val report = Report(header)
    report.setFontFamily(commonPdfReportUtils.getReportFontFamily().name)

    commonPdfReportUtils.addTitleWithExecutedOnInSubtitle(reportData,
      commonPdfReportUtils.reportsViewTexts.softwareUpdateReportTitle().get(), reportData.entry.date,
      reportData.entry.odometer)

    val titleContent = generateTitleContent(reportData)
    report.addContent(titleContent)

    val updateSource = updateResult.softwareUpdateGeneralInfo.updateSource
    if (updateSource === SoftwareUpdateSource.BDP) {
      // show dealer information only, when available
      if (reportData.dealerInformationReportData.isAvailable) {
        // For Dealer info no contact data is needed because report is only shown in Service book
        report.addContent(generateDealerAddressTableContent(reportData.dealerInformationReportData, false, false))
      }
    } else {
      report.addContent(TextblockContent(
        SubheadlineTextblockContent(softwareUpdateReportTexts.softwareUpdateDoneWithFlowApp().get(), NONE).setImageLeft(
          getSmartSystemImage()), TextTextblockContent(" ")))
    }
    report.addContent(generateMinimalEBikeInfo(reportData.eBikeInformationReportData))
    report.addContent(generateUpdateTablesForComponents(updateResult))
    try {
      return ObjectMapper().writeValueAsString(report)
    } catch (e: JsonProcessingException) {
      LOGGER.error(COULD_NOT_GENERATE_JSON_FROM_REPORT_POJO, e)
    }
    return null
  }

  private fun generateUpdateTablesForComponents(updateResult: SoftwareUpdateResult): ReportContent {
    val componentUpdateContent = ComponentContent()
    updateResult.componentUpdateDetails.forEach { component ->
      val productCode = component.productCode
      val typeVariant = ProductCodeUtils.getTypeVariantFromProductCode(productCode)
      val subheadline = SubheadlineComponentBlock(getComponentName(component), CONTINUOUS).setImageLeft(
        getImageForComponent(typeVariant))

      // table component
      val innerTableComponentLeft = InnerTable()
      val innerTableComponentRight = InnerTable()
      var innerTableRowLeft = InnerTableRow()
      innerTableRowLeft.addColumn(getNonNullValue(softwareUpdateReportTexts.oldSoftwareVersion().get()))
      innerTableRowLeft.addColumn(getFirmwareVersionBefore(component))
      innerTableComponentLeft.addRow(innerTableRowLeft)
      innerTableRowLeft = InnerTableRow()
      innerTableRowLeft.addColumn(getNonNullValue(softwareUpdateReportTexts.newSoftwareVersion().get()))
      innerTableRowLeft.addColumn(component.firmwareVersions.after?.value)
      innerTableComponentLeft.addRow(innerTableRowLeft)
      innerTableRowLeft = InnerTableRow()
      innerTableRowLeft.addColumn(getNonNullValue(softwareUpdateReportTexts.oldBootloaderVersion().get()))
      innerTableRowLeft.addColumn(component.bootloaderVersions.before?.value)
      innerTableComponentLeft.addRow(innerTableRowLeft)
      innerTableRowLeft = InnerTableRow()
      innerTableRowLeft.addColumn(getNonNullValue(softwareUpdateReportTexts.newBootloaderVersion().get()))
      innerTableRowLeft.addColumn(component.bootloaderVersions.after?.value)
      innerTableComponentLeft.addRow(innerTableRowLeft)
      var innerTableRowRight = InnerTableRow()
      innerTableRowRight.addColumn(getNonNullValue(componentDetailsViewTexts.productCode().get()))
      innerTableRowRight.addColumn(getNonNullValue(productCode))
      innerTableComponentRight.addRow(innerTableRowRight)
      innerTableRowRight = InnerTableRow()
      innerTableRowRight.addColumn(getNonNullValue(componentDetailsViewTexts.serialNumber().get()))
      innerTableRowRight.addColumn(getNonNullValue(component.serialNumber))
      innerTableComponentRight.addRow(innerTableRowRight)
      innerTableRowRight = InnerTableRow()
      innerTableRowRight.addColumn(getNonNullValue(" "))
      innerTableRowRight.addColumn(getNonNullValue(" "))
      innerTableComponentRight.addRow(innerTableRowRight)
      innerTableComponentRight.addRow(innerTableRowRight)
      val rowComponent = TableComponentBlockRow()
      rowComponent.addColumn(innerTableComponentLeft)
      rowComponent.addColumn(innerTableComponentRight)
      val tableComponent = TableComponentBlock()
      tableComponent.addRow(rowComponent)
      componentUpdateContent.addProperty(subheadline)
      componentUpdateContent.addProperty(tableComponent)
      if (typeVariant.type == TypeVariant.TYPE.DRIVE_UNIT) {
        // we want to show the assist modes' updates directly after the drive unit details
        val appTable = generateAssistModesAndApplicationsTableContent(updateResult)
        val appSubheadline = SubheadlineComponentBlock(getNonNullValue(supportModeTableTexts.header().get()),
          CONTINUOUS)
        componentUpdateContent.addProperty(appSubheadline)
        componentUpdateContent.addProperty(appTable)
      }
    }
    return componentUpdateContent
  }

  fun getFirmwareVersionBefore(component: ComponentSoftwareUpdateDetails) = if (component.hardwareVersion == null) {
    // this component was in FBL mode, we want to show it in the report
    MessageFormat.format(softwareUpdateReportTexts.componentVersionWithFbl().get(),
      component.firmwareVersions.before?.value)
  } else {
    component.firmwareVersions.before?.value
  }

  fun getComponentName(component: ComponentSoftwareUpdateDetails): String {
    val pseudoName = sharedProperties.productCodeToComponentPseudoName(component.productCode).get()
    return when (val p = component.productName) {
      is ProductName.Given -> pseudoName + " " + p.name
      ProductName.NotAvailable, ProductName.UnknownName, null -> pseudoName
    }
  }

  private fun getImageForComponent(typeVariant: TYPE_VARIANT?) =
    converter.createBase64String(bdSwingFXUtils.fromFXImage(sharedProperties.typeVariantToIcon(typeVariant), null))

  private fun getSmartSystemImage(): String? = converter.createBase64String(
    bdSwingFXUtils.fromFXImage(Image(sharedProperties.productImages().smartSystem()), null))

  private fun generateAssistModesAndApplicationsTableContent(updateResult: SoftwareUpdateResult): TableComponentBlock {
    val table = TableComponentBlock()
    table.setHeader(listOf(supportModeTableTexts.displayName().get(), softwareUpdateReportTexts.applicationId().get(),
      softwareUpdateReportTexts.oldVersionNumber().get(), softwareUpdateReportTexts.newVersionNumber().get()))
    updateResult.assistModeUpdateDetails.forEach { assistMode: AssistModeUpdateDetails? ->
      addAppRowToTable(table, assistMode)
    }
    addAppRowToTable(table, updateResult.gearShift)
    addAppRowToTable(table, updateResult.product)
    addAppRowToTable(table, updateResult.speedRegion)
    return table
  }

  /**
   * Extracts the values for an application (assist modes, product, gear shift and speed region) into a table row.
   */
  private fun addAppRowToTable(table: TableComponentBlock, applicationUpdateDetails: IApplicationUpdateDetails?) {
    if (applicationUpdateDetails != null) {
      table.addRow(TableComponentBlockRow()
        .addColumn(StringWrapper(applicationUpdateDetails.longName))
        .addColumn(StringWrapper(applicationUpdateDetails.appId))
        .addColumn(StringWrapper(applicationUpdateDetails.versions.before?.value))
        .addColumn(StringWrapper(applicationUpdateDetails.versions.after?.value)))
    }
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(SoftwareUpdateJsonReportGenerator::class.java)
  }
}