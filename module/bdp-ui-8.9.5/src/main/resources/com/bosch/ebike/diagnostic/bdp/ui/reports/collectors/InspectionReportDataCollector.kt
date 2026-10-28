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

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ServiceInspectionReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportData
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionAction
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionCategoryModel
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionListModelHelper
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult
import com.google.inject.Inject
import java.time.ZonedDateTime

class InspectionReportDataCollector @Inject constructor(
  postalInformationReportCollector: PostalInformationReportCollector,
  eBikeInformationReportCollector: EBikeInformationReportCollector,
  private val inspectionListModelHelper: InspectionListModelHelper,
  private val inspectionReportGenerator: ServiceInspectionReportGenerator,
): AbstractServiceBookEntryDataCollector<InspectionReportData<InspectionCategoryModel, InspectionAction>>(
  postalInformationReportCollector, eBikeInformationReportCollector) {

  override fun generateJson(reportData: InspectionReportData<InspectionCategoryModel, InspectionAction>): String? {
    return inspectionReportGenerator.mapReportDataToJson(reportData)
  }

  override fun getReportData(
    serviceBookEntry: ServiceBookEntry): InspectionReportData<InspectionCategoryModel, InspectionAction> {
    var reportData = InspectionReportData<InspectionCategoryModel, InspectionAction>()

    if (serviceBookEntry.entryType === EntryType.SERVICE_INSPECTION) {
      val entryDetails = serviceBookEntry.entryDetails as EntryDetail.ServiceInspectionDetails
      val inspectionResults = entryDetails.inspectionResults
      val note = inspectionResults.note
      reportData = getInspectionReportData(inspectionResults, note, serviceBookEntry.date, serviceBookEntry.odometer)
    }

    val date = if (serviceBookEntry.date != null) serviceBookEntry.date else ZonedDateTime.now()
    val toolVersion: String? = serviceBookEntry.toolVersion
    inspectionReportGenerator.addHeaderData(reportData, date, toolVersion)
    reportData.dealerInformation = getPostalInformation(serviceBookEntry)
    reportData.eBikeInformationReportData = getEBikeInformation(serviceBookEntry)

    return reportData
  }

  private fun getInspectionReportData(inspectionResults: ServiceInspectionResult, note: String,
    zonedDateTime: ZonedDateTime?,
    odometerValue: Long?): InspectionReportData<InspectionCategoryModel, InspectionAction> {
    val inspectionResultModel: Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> = inspectionListModelHelper.createListFromResult(
      inspectionResults)
    return inspectionReportGenerator.createPdfReportData(note, inspectionResultModel, zonedDateTime, odometerValue)
  }
}