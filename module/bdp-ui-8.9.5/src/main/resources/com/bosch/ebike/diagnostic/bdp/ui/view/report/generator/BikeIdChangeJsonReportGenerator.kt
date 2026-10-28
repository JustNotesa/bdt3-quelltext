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
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeResult
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.Report
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.Header
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlockRow
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTable
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.title.TitleContent
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.BikeIdChangeReportData
import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.ObjectMapper
import com.google.inject.Inject
import javafx.beans.binding.StringBinding
import org.slf4j.LoggerFactory
import java.time.ZonedDateTime

class BikeIdChangeJsonReportGenerator @Inject constructor(factory: BdPropertiesFactory): JsonBikeReportGenerator() {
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

  /**
   * Texts for the Bike Id (a.k.a System-ID) change report.
   */
  @Bundle(tag = "diagnostic", prefix = "BikeIdChangeReport")
  interface BikeIdChangeReportTexts: TextProperties {
    fun oldBrcBikeIdLabel(): StringBinding
    fun newBrcBikeIdLabel(): StringBinding
  }

  /**
   * Texts for the reports.
   */
  @Bundle(tag = "diagnostic", prefix = "ReportsView")
  interface ReportsViewTexts: TextProperties {
    fun bikeIdChangeTitle(): StringBinding
    fun executedOnLabel(): StringBinding
  }

  private val bikeIdChangeReportTexts: BikeIdChangeReportTexts
  private val reportsViewTexts: ReportsViewTexts

  init {
    bikeIdChangeReportTexts = factory.createTextProperties(BikeIdChangeReportTexts::class.java)
    reportsViewTexts = factory.createTextProperties(ReportsViewTexts::class.java)
  }

  fun generateBikeIdChangeReport(reportData: BikeIdChangeReportData): String {
    val updateDetails = reportData.details as EntryDetail.BikeIdChangeDetails
    val bikeIdChangeResult = updateDetails.bikeIdChangeResult
    val report = createReportWithHeader(reportData)
    report.addContent(generateDealerAddressTableContent(reportData.dealerInformationReportData, false, false))
    report.addContent(generateMinimalEBikeInfo(reportData.eBikeInformationReportData))
    report.addContent(generateTableForBrc(bikeIdChangeResult))
    try {
      return ObjectMapper().writeValueAsString(report)
    } catch (e: JsonProcessingException) {
      LOGGER.error(COULD_NOT_GENERATE_JSON_FROM_REPORT_POJO, e)
    }
    return ""
  }

  private fun createReportWithHeader(reportData: BikeIdChangeReportData): Report {
    val headerTexts = pdfReportUtils.reportHeaderTexts
    val formattedDate = commonPdfReportUtils.getFormattedDate(reportData.entry.date ?: ZonedDateTime.now())
    val header = Header(LOGO,
      createHeaderString(headerTexts.creationDateLabel, formattedDate, headerTexts.toolVersionLabel,
        reportData.entry.toolVersion))
    val report = Report(header)
    report.setFontFamily(commonPdfReportUtils.getReportFontFamily().name)

    val titleContent = TitleContent(reportsViewTexts.bikeIdChangeTitle().get())
    titleContent.setSubtitle1(reportsViewTexts.executedOnLabel().get())
    titleContent.setSubtitle2(
      commonPdfReportUtils.createExecutedOnText(reportData.entry.date, reportData.entry.odometer))

    report.addContent(titleContent)
    return report
  }

  private fun generateTableForBrc(bikeIdChangeResult: BikeIdChangeResult): ReportContent {
    val brcTableContent = ComponentContent()

    val typeVariant = bikeIdChangeResult.typeVariantBrc
    val productName = sharedProperties.typeToProperty(typeVariant).get()
    val subheadline = SubheadlineComponentBlock(productName, CONTINUOUS).setImageLeft(getImageForComponent(typeVariant))
    brcTableContent.addProperty(subheadline)

    // table component
    val innerTableComponent = InnerTable()
      .addRow(
        keyValueToRow(bikeIdChangeReportTexts.oldBrcBikeIdLabel().get(), bikeIdChangeResult.oldBrcBikeId.toString()))
      .addRow(
        keyValueToRow(bikeIdChangeReportTexts.newBrcBikeIdLabel().get(), bikeIdChangeResult.newBrcBikeId.toString()))

    val rowComponent = TableComponentBlockRow().addColumn(innerTableComponent)
      // we have to add an empty column here as this will break the schema otherwise /o\
      .addColumn(InnerTable().addRow(keyValueToRow(" ", " ")))

    val tableComponent = TableComponentBlock().addRow(rowComponent)

    brcTableContent.addProperty(tableComponent)

    return brcTableContent
  }

  protected fun getImageForComponent(typeVariant: TypeVariant.TYPE_VARIANT?) =
    converter.createBase64String(bdSwingFXUtils.fromFXImage(sharedProperties.typeVariantToIcon(typeVariant), null))

  companion object {
    private val LOGGER = LoggerFactory.getLogger(BikeIdChangeJsonReportGenerator::class.java)
  }
}