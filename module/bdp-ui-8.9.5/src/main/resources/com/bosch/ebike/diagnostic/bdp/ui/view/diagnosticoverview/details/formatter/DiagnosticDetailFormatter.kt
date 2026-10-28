/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter

import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatter
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import javax.inject.Inject

class DiagnosticDetailFormatter @Inject private constructor(
  private val hardwareDetailFormatter: HardwareDetailFormatter,
  private val detailList: DiagnosticDetailFormatterList,
  private val specialTreatments: DiagnosticDetailSpecialTreatments,
) {

  fun <T> toBdDetail(base: DiagnosticOverviewComponent, info: DiagnosticDetail<T>): BdDetail<T> {
    val bdDetailInfo = detailList.getDetailInfo(base, info)
    val result = hardwareDetailFormatter.toBdDetail(bdDetailInfo, info.value)
    return specialTreatments.postProcessDetail(info, result)
  }
}
