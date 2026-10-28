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

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.BikeIdChangeReportDataCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.ComponentTestReportDataCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.CustomerReportDataCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.InspectionReportDataCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.SoftwareUpdateReportDataCollector
import com.google.inject.Inject

@ExperimentalUnsignedTypes
class ServiceBookEntryJsonReportGenerator @Inject constructor(
  private val componentTestReportDataCollector: ComponentTestReportDataCollector,
  private val inspectionReportDataCollector: InspectionReportDataCollector,
  private val softwareUpdateReportDataCollector: SoftwareUpdateReportDataCollector,
  private val customerReportDataCollector: CustomerReportDataCollector,
  private val bikeIdChangeReportDataCollector: BikeIdChangeReportDataCollector,
) {

  fun generateJson(entry: ServiceBookEntry): String? {
    return when (entry.entryType) {
      EntryType.COMPONENT_TEST -> componentTestReportDataCollector.generateJson(entry)

      EntryType.SERVICE_INSPECTION -> inspectionReportDataCollector.generateJson(entry)

      EntryType.SOFTWARE_UPDATE -> softwareUpdateReportDataCollector.generateJson(entry)

      EntryType.CUSTOMER_REPORT -> customerReportDataCollector.generateJson(entry)

      EntryType.BIKE_ID_CHANGE -> bikeIdChangeReportDataCollector.generateJson(entry)
    }
  }
}