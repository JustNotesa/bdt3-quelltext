/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator

import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ReportGeneratorBase
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.BikeIdChangeReportData
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.google.inject.Inject
import org.slf4j.LoggerFactory
import java.nio.file.Files
import java.time.ZonedDateTime

class BikeIdChangeReportGenerator @Inject constructor(uiParticipantMixin: UiParticipantMixin, files: BdFiles,
  imageFactory: ImageFactory): ReportGeneratorBase(uiParticipantMixin, files, imageFactory) {
  @Inject
  private lateinit var jsonGenerator: JsonReportGenerator

  @Inject
  private lateinit var settings: Settings

  @Inject
  private lateinit var pdfReportUtils: PdfReportUtils

  @Inject
  private lateinit var commonPdfReportUtils: CommonPdfReportUtils

  /**
   * creates a pdf report json
   *
   * @param reportData report data from the ui
   * @return json string for pdf report generator
   */
  fun createPdfReport(reportData: BikeIdChangeReportData): String? {
    val pdfReportData = createPdfReportData(reportData)
    return mapReportDataToJson(pdfReportData)
  }

  fun mapReportDataToJson(reportData: BikeIdChangeReportData): String? {
    val report = jsonGenerator.generateBikeIdChangeReport(reportData)
    writeJsonToTempFile(report)
    return report
  }

  private fun writeJsonToTempFile(jsonReport: String) {
    if (settings[Setting.DebugSaveJsonToDisk]) {
      try {
        val file = Files.createTempFile("report", ".json")
        Files.write(file, jsonReport.toByteArray())
        LOGGER.info("Wrote report json file: {}", file)
      } catch (e: Exception) {
        LOGGER.warn("Error saving report json file", e)
      }
    }
  }

  fun createPdfReportData(reportData: BikeIdChangeReportData): BikeIdChangeReportData {
    reportData.fontFamily = commonPdfReportUtils.getReportFontFamily()
    reportData.reportHeaderTexts = pdfReportUtils.reportHeaderTexts
    reportData.title = commonPdfReportUtils.reportsViewTexts.bikeIdChangeTitle().get()
    return reportData
  }

  fun addHeaderData(data: BikeIdChangeReportData, createDate: ZonedDateTime?, toolVersion: String?) {
    data.title = commonPdfReportUtils.reportsViewTexts.bikeIdChangeTitle().get()
    data.reportHeaderTexts = commonPdfReportUtils.getServiceBookReportHeaderTexts(createDate, toolVersion)
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(BikeIdChangeReportGenerator::class.java)
  }
}