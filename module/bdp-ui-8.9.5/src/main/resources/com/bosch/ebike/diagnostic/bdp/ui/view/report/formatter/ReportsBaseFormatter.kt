/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ReportGeneratorSharedSystemWithHeadingTexts
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.google.inject.Inject

@ExperimentalUnsignedTypes
class ReportsBaseFormatter @Inject constructor(
  private val valuesFormatter: ReportsValuesFormatter,
  private val statisticsFormatter: ReportsStatisticsFormatter,
  private val supportModesFormatter: ReportsSupportModesFormatter,
  private val postalFormatter: ReportsPostalFormatter,
  private val pdfReportUtils: PdfReportUtils,
  private val commonPdfReportUtils: CommonPdfReportUtils,
  bdPropertiesFactory: BdPropertiesFactory,
) {
  private var reportGeneratorHeadingTexts: ReportGeneratorSharedSystemWithHeadingTexts = bdPropertiesFactory.createTextProperties(
    ReportGeneratorSharedSystemWithHeadingTexts::class.java)

  fun addBaseReportData(data: ReportData, report: com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData,
    isCustomerReport: Boolean, context: Context) {

    addBaseServiceBookData(data, report, isCustomerReport, context)
    report.reportHeaderTexts = pdfReportUtils.reportHeaderTexts
    report.reportFooterTexts = pdfReportUtils.reportFooterTexts

    postalFormatter.addCustomerData(report.customerInformation)
    postalFormatter.addDealerInformation(report.dealerInformation, context == Context.IBD)
  }

  fun addBaseServiceBookData(data: ReportData,
    report: com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData, isCustomerReport: Boolean,
    context: Context) {
    report.fontFamily = commonPdfReportUtils.getReportFontFamily().name

    report.ebikeInformationHeader = reportGeneratorHeadingTexts.eBikeInformation().get()
    report.eBikeInformationsMap = valuesFormatter.getEBikeInformationMap(data, isCustomerReport, context)
    report.componentReportDataList = valuesFormatter.getComponentReportData(data, isCustomerReport, context)
    statisticsFormatter.addEBikeGeneralStatistics(data, report)
    supportModesFormatter.setSupportModesData(data, report)
    report.supportModeChartData = supportModesFormatter.createSupportModeWrapperChartData(data)
  }
}