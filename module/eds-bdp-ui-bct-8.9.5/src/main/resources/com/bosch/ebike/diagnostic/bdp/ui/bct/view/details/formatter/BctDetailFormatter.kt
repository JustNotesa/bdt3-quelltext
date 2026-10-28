/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.formatter

import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatter
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail
import javax.inject.Inject

/**
 * Responsible for formatting of BCT details, i.e. formatting of BCT related [BdDetailInfo] i.e. [BctDetail], more
 * accurately for their mapping into [BdDetail].
 */
class BctDetailFormatter @Inject private constructor(
  private val hardwareDetailFormatter: HardwareDetailFormatter,
  private val detailList: BctDetailFormatterList,
) {

  fun <T> toBdDetail(detail: BctDetail<T>): BdDetail<T> {
    val bdDetailInfo = detailList.getDetailInfo(detail)
    return hardwareDetailFormatter.toBdDetail(bdDetailInfo, detail.value)
  }
}
