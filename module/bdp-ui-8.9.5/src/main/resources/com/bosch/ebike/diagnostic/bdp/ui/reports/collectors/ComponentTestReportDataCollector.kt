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

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.ActuatorTestDetails
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.ActuatorTestReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ComponentTestReportData
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview.ActuatorTestResultCollector
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ComponentTestJsonReportGenerator
import com.google.inject.Inject

class ComponentTestReportDataCollector @Inject constructor(
  postalInformationReportCollector: PostalInformationReportCollector,
  eBikeInformationReportCollector: EBikeInformationReportCollector,
  private val resultsCollector: ActuatorTestResultCollector,
  private val actuatorTestReportGenerator: ActuatorTestReportGenerator,
  private val componentTestReportGenerator: ComponentTestJsonReportGenerator,
): AbstractServiceBookEntryDataCollector<ComponentTestReportData>(postalInformationReportCollector,
  eBikeInformationReportCollector) {

  override fun generateJson(reportData: ComponentTestReportData): String? {
    return componentTestReportGenerator.generateJson(reportData)
  }

  override fun getReportData(serviceBookEntry: ServiceBookEntry): ComponentTestReportData {
    val reportData = ComponentTestReportData()

    // General
    actuatorTestReportGenerator.addHeaderData(reportData, serviceBookEntry.date, serviceBookEntry.toolVersion)

    reportData.dealerInformation = getPostalInformation(serviceBookEntry)
    reportData.eBikeInformationReportData = getEBikeInformation(serviceBookEntry)

    reportData.subtitleLabel = actuatorTestReportGenerator.executedOnLabel
    reportData.subtitleValue = actuatorTestReportGenerator.getExecutedOnValue(serviceBookEntry.date,
      serviceBookEntry.odometer)

    // Actuator Test
    if (serviceBookEntry.entryType == EntryType.COMPONENT_TEST) {
      val testResults = serviceBookEntry.entryDetails as ActuatorTestDetails
      resultsCollector.addActuatorTestResults(reportData, testResults.componentTestResultList)
    }

    return reportData
  }
}