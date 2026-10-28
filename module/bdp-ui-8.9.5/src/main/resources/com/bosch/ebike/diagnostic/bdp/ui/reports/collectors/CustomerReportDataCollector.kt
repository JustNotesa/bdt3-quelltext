/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.CustomerReportDetails
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.CustomerJsonReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.google.inject.Inject

@ExperimentalUnsignedTypes
class CustomerReportDataCollector @Inject constructor(
  postalInformationReportCollector: PostalInformationReportCollector,
  eBikeInformationReportCollector: EBikeInformationReportCollector,
  private val reportsFormatter: ReportsFormatter,
  private val customerReportGenerator: CustomerJsonReportGenerator,
  private val pdfReportUtils: CommonPdfReportUtils,
  private val systemStateService: SystemStateService,
): AbstractServiceBookEntryDataCollector<CustomerReportData>(postalInformationReportCollector,
  eBikeInformationReportCollector) {

  override fun generateJson(reportData: CustomerReportData): String? {
    return customerReportGenerator.generateServiceBookEntry(reportData)
  }

  override fun getReportData(serviceBookEntry: ServiceBookEntry): CustomerReportData {
    val customerReportDetails = serviceBookEntry.entryDetails as CustomerReportDetails
    val reportData = reportsFormatter.formatCustomerServiceBookReport(customerReportDetails.reportData,
      systemStateService.getCurrentContextNow(), customerReportDetails.deactivatedServiceBookEntries,
      customerReportDetails.nextServiceData)

    reportData.dealerInformation = getPostalInformation(serviceBookEntry)
    reportData.reportHeaderTexts = createServiceBookReportHeader(serviceBookEntry)
    reportData.reportFooterTexts = pdfReportUtils.getReportFooterTexts()

    pdfReportUtils.addTitleWithExecutedOnInSubtitle(reportData,
      pdfReportUtils.reportsViewTexts.customerReportTitle().get(), serviceBookEntry.date, serviceBookEntry.odometer)

    return reportData
  }

  private fun createServiceBookReportHeader(entry: ServiceBookEntry) =
    pdfReportUtils.getServiceBookReportHeaderTexts(entry.date, entry.toolVersion)
}