/*
 *  Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base

import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportWithHeaderAndSubtitle

/**
 * Base (UI-) data class holding the information of BCT capacity reports.
 */
abstract class AbstractCapacityReportUiData: ReportWithHeaderAndSubtitle() {
  var fontFamily: String? = null
  val dealerInformation: PostalInformationReportData = PostalInformationReportData()
  var capacityTestResultReportData: CapacityTestResultReportUiData? = null
  var bbpComponentReportData: ComponentReportData? = null
}