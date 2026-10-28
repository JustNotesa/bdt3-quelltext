/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportCumulatedData
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails

class ExtendedCapacityReportCumulatedData: AbstractCapacityReportCumulatedData() {
  var bctDetails: BctDetails? = null
  var bctIssues: List<BctIssue> = listOf()
  var capacityTestIssues: List<BctIssue> = listOf()
  var guaranteeReportCumulatedData: GuaranteeResultReportCumulatedData? = null
}