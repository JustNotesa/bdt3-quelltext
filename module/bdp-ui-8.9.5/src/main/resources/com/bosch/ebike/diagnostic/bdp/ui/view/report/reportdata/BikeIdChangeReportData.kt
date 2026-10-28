/*
 * Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.report.FontFamily
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle

/**
 * Data class for the report of any service book entry.
 */
data class BikeIdChangeReportData(val entry: ServiceBookEntry): ReportWithHeaderAndSubtitle() {
  var fontFamily = FontFamily.DEFAULT
  var details = entry.entryDetails

  var dealerInformationReportData = PostalInformationReportData()
  var eBikeInformationReportData = EBikeInformationReportData()

}