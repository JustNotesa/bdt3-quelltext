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
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.google.inject.Inject
import org.slf4j.LoggerFactory
import java.nio.file.Files
import java.time.ZonedDateTime

class SoftwareUpdateReportGenerator @Inject constructor(uiParticipantMixin: UiParticipantMixin, files: BdFiles,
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
  fun createPdfReport(reportData: SoftwareUpdateReportData): String? {
    val softwareUpdateReportData = createPdfReportData(reportData)
    return mapReportDataToJson(softwareUpdateReportData)
  }

  fun mapReportDataToJson(softwareUpdateReportData: SoftwareUpdateReportData): String? {
    val report = jsonGenerator.generateSoftwareUpdateReport(softwareUpdateReportData)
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

  fun createPdfReportData(softwareUpdateReportData: SoftwareUpdateReportData): SoftwareUpdateReportData {
    // sort reportData
    softwareUpdateReportData.fontFamily = commonPdfReportUtils.getReportFontFamily()
    softwareUpdateReportData.reportHeaderTexts = pdfReportUtils.reportHeaderTexts
    softwareUpdateReportData.title = commonPdfReportUtils.reportsViewTexts.softwareUpdateReportTitle().get()
    return softwareUpdateReportData
  }

  fun addHeaderData(data: SoftwareUpdateReportData, createDate: ZonedDateTime?, toolVersion: String?) {
    data.title = commonPdfReportUtils.reportsViewTexts.softwareUpdateReportTitle().get()
    data.reportHeaderTexts = commonPdfReportUtils.getServiceBookReportHeaderTexts(createDate, toolVersion)
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(SoftwareUpdateReportGenerator::class.java)
  }
}