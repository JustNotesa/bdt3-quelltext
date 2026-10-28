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

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.SoftwareUpdateReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SoftwareUpdateReportData
import com.google.inject.Inject

class SoftwareUpdateReportDataCollector @Inject constructor(
  postalInformationReportCollector: PostalInformationReportCollector,
  eBikeInformationReportCollector: EBikeInformationReportCollector,
  private val softwareUpdateReportGenerator: SoftwareUpdateReportGenerator,
): AbstractServiceBookEntryDataCollector<SoftwareUpdateReportData>(postalInformationReportCollector,
  eBikeInformationReportCollector) {

  override fun generateJson(reportData: SoftwareUpdateReportData): String? {
    return softwareUpdateReportGenerator.mapReportDataToJson(reportData)
  }

  override fun getReportData(serviceBookEntry: ServiceBookEntry): SoftwareUpdateReportData {
    val reportData = SoftwareUpdateReportData(serviceBookEntry)

    // General
    softwareUpdateReportGenerator.addHeaderData(reportData, serviceBookEntry.date, serviceBookEntry.toolVersion)
    reportData.dealerInformationReportData = getPostalInformation(serviceBookEntry)
    reportData.eBikeInformationReportData = getEBikeInformation(serviceBookEntry)

    return reportData
  }
}