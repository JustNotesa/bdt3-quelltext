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
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.BikeIdChangeReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.BikeIdChangeReportData
import com.google.inject.Inject

class BikeIdChangeReportDataCollector @Inject constructor(
  private val postalInformationReportCollector: PostalInformationReportCollector,
  private val eBikeInformationReportCollector: EBikeInformationReportCollector,
  private val bikeIdChangeReportGenerator: BikeIdChangeReportGenerator,
): AbstractServiceBookEntryDataCollector<BikeIdChangeReportData>(postalInformationReportCollector,
  eBikeInformationReportCollector) {

  override fun generateJson(reportData: BikeIdChangeReportData): String? {
    return bikeIdChangeReportGenerator.mapReportDataToJson(reportData)
  }

  override fun getReportData(serviceBookEntry: ServiceBookEntry): BikeIdChangeReportData {
    val reportData = BikeIdChangeReportData(serviceBookEntry)

    // General
    bikeIdChangeReportGenerator.addHeaderData(reportData, serviceBookEntry.date, serviceBookEntry.toolVersion)
    reportData.dealerInformationReportData = getPostalInformation(serviceBookEntry)
    reportData.eBikeInformationReportData = getEBikeInformation(serviceBookEntry)

    return reportData
  }
}