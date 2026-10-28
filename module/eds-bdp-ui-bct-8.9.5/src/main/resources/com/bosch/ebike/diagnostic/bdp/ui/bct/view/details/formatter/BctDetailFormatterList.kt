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

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatterList
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoListBase
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.NumberFilter
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import javax.inject.Inject

/**
 * Responsible for mapping of [BctDetail] into [BdDetailInfo] by delegating to the corresponding mapper function in
 * either [HardwareDetailFormatterList] or [BdDetailInfoListBase].
 */
class BctDetailFormatterList @Inject constructor(
    list: BdDetailInfoListBase,
    private val hardwareDetailFormatterList: HardwareDetailFormatterList,
    numberFilter: NumberFilter,
) {

  val bbpNumberOfFullChargeCycles: BdDetailInfo<Double, Int> = BdDetailInfoBuilder
    .create<Double>(list.bdDetailsSharedComponentDetailsTexts.numberOfChargeCycles())
    .setIdFromDetailId(BctDetailId.NumberOfFullChargeCycles)
    .setConverter(Double::toInt)
    .build()

  val nominalCapacity: BdDetailInfo<Int, Int> = BdDetailInfoBuilder
    .create<Int>(list.bdDetailsSharedComponentDetailsTexts.nominalCapacity())
    .setIdFromDetailId(BctDetailId.NominalCapacity)
    .setGlobalStateFilter(numberFilter.getNegativeFilter(), emptySet()) // treat negative as "Not available"
    .setUnitHint(UnitHint.WATT_HOURS)
    .build()

  val soc: BdDetailInfo<Int, Int> = BdDetailInfoBuilder
    .create<Int>(list.bdDetailsSharedComponentDetailsTexts.stateOfCharge())
    .setIdFromDetailId(BctDetailId.Soc)
    .setGlobalStateFilter(numberFilter.getNegativeFilter(), emptySet()) // treat negative as "Not available"
    .setUnitHint(UnitHint.PERCENT)
    .build()

  fun <T> getDetailInfo(detail: BctDetail<T>): BdDetailInfo<T, *> {
    val result = when (val d = detail.detail) {
      is BctDetailId.WrappedHardwareDetailId<T> -> hardwareDetailFormatterList.getDetailInfo(
        HardwareDetail(d.hardwareDetailId, detail.value))

      is BctDetailId.NumberOfFullChargeCycles -> bbpNumberOfFullChargeCycles
      is BctDetailId.NominalCapacity -> nominalCapacity
      is BctDetailId.Soc -> soc
    }
    @Suppress("UNCHECKED_CAST") return result as BdDetailInfo<T, *>
  }
}
