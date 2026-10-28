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

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData
import com.bosch.ebike.diagnostic.domain.reports.NextServiceData
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import javax.inject.Inject

@ExperimentalUnsignedTypes
open class ReportsFormatter @Inject constructor(
  private val baseFormatter: ReportsBaseFormatter,
  private val customerFormatter: ReportsCustomerFormatter,
  private val dealerFormatter: ReportsDealerFormatter,
  private val manufacturerFormatter: ReportsManufacturerFormatter,
  private val pdfReportUtils: PdfReportUtils,
) {
  fun formatCustomerReport(data: ReportData, context: Context,
    deactivatedServiceBookEntries: DeactivatedServiceBookEntries?): CustomerReportData {
    val report = CustomerReportData()

    baseFormatter.addBaseReportData(data, report, true, context)
    customerFormatter.addCustomerSpecificData(data, report)
    customerFormatter.addDeactivatedServiceBookEntriesCallout(deactivatedServiceBookEntries, report)
    pdfReportUtils.addNextServiceInformation(report, pdfReportUtils.actualNextServiceData)

    return report
  }

  fun formatCustomerServiceBookReport(data: ReportData, context: Context,
    deactivatedServiceBookEntries: DeactivatedServiceBookEntries?,
    nextServiceData: NextServiceData?): CustomerReportData {
    val report = CustomerReportData()

    baseFormatter.addBaseServiceBookData(data, report, true, context)
    customerFormatter.addCustomerSpecificData(data, report)
    customerFormatter.addDeactivatedServiceBookEntriesCallout(deactivatedServiceBookEntries, report)
    pdfReportUtils.addNextServiceInformation(report, nextServiceData ?: NextServiceData())

    return report
  }

  fun formatDealerReport(data: ReportData, context: Context): DealerReportData {
    val report = DealerReportData()

    baseFormatter.addBaseReportData(data, report, false, context)
    dealerFormatter.addDealerSpecificData(data, report)

    return report
  }

  fun formatManufacturerReport(data: ReportData, context: Context): DealerReportData {
    val report = DealerReportData()

    baseFormatter.addBaseReportData(data, report, false, context)
    manufacturerFormatter.addManufacturerSpecificData(data, report)

    return report
  }
}