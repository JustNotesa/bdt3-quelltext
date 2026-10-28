/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoListBase
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.BootloaderSoftwareVersion
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareSoftwareVersion
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion
import javax.inject.Inject

/**
 * Responsible for mapping of [HardwareDetail] into [BdDetailInfo] by delegating to the corresponding mapper function
 * in [BdDetailInfoList].
 */
@OptIn(ExperimentalUnsignedTypes::class)
class HardwareDetailFormatterList @Inject constructor(
    val oldList: BdDetailInfoListBase,
) {

  fun <T> getDetailInfo(detail: HardwareDetail<T>, component: Component = dummyComponent): BdDetailInfo<T, *> {
    val result = when (detail.detail) {
      is HardwareSoftwareVersion -> oldList.getHardwareSoftwareVersion(component)
      is HardwareVersion -> oldList.getHardwareVersion(component)
      is PartNumber -> oldList.getPartNumber(component)
      is ProductCode -> oldList.getProductCode(component)
      is SerialNumber -> oldList.getSerialNumber(component)
      is SoftwareVersion -> oldList.getSoftwareVersion(component)
      is BootloaderSoftwareVersion -> oldList.getBootloaderSoftwareVersion(component)
      is ManufacturingDate -> oldList.getManufacturingDate(component)
    }
    @Suppress("UNCHECKED_CAST") return result as BdDetailInfo<T, *>
  }

  // TODO remove need for this, calculate unique ID of detail some other way
  val dummyComponent = Components.RemoteControl

  /* special function for checking that no errors were made above */
  @SuppressWarnings("kotlin:S1144")
  @Suppress("unused", "NOTHING_TO_INLINE")
  private inline fun <T, S> HardwareDetailId<T>.typeCheck(it: BdDetailInfo<T, S>): BdDetailInfo<T, S> = it
}
