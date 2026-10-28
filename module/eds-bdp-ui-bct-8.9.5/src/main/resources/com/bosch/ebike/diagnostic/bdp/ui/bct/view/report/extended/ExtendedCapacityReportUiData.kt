/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportUiData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData

/**
 * (UI-) data class holding the information of BCT extended capacity reports.
 */
class ExtendedCapacityReportUiData: AbstractCapacityReportUiData() {
  var bctInformationData: ComponentReportData? = null
  var capacityTestErrorData: ErrorCodeReportData? = null
  var guaranteeResultReportData: GuaranteeResultReportUiData? = null
}