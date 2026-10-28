/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoListNew
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.BootloaderSoftwareVersion
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareSoftwareVersion
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion
import com.vdurmont.semver4j.Semver
import javax.inject.Inject

/**
 * Responsible for mapping of [HardwareDetail] into [BdDetailInfo] by delegating to the corresponding mapper function
 * in [BdDetailInfoList].
 */
@ExperimentalUnsignedTypes
internal class HardwareDetailFormatterListNew @Inject constructor(private val oldList: BdDetailInfoListNew) {

  fun <T> getDetailInfo(detail: HardwareDetail<T>): BdDetailInfoNew<T, *> {
    val result = when (detail.detail) {
      is HardwareSoftwareVersion -> typeCheck(oldList.getHardwareSoftwareVersion(detail.value as? Semver))
      is HardwareVersion -> typeCheck(oldList.getHardwareVersion(detail.value as? Semver))
      is PartNumber -> typeCheck(oldList.getPartNumber(detail.value as? String))
      is ProductCode -> typeCheck(oldList.getProductCode(detail.value as? String))
      is SerialNumber -> typeCheck(oldList.getSerialNumber(detail.value as? String))
      is SoftwareVersion -> typeCheck(oldList.getSoftwareVersion(detail.value as? Semver))
      is BootloaderSoftwareVersion -> typeCheck(oldList.getBootloaderSoftwareVersion(detail.value as? Semver))
      is ManufacturingDate -> typeCheck(oldList.getManufacturingDate(detail.value as? String))
    }
    @Suppress("UNCHECKED_CAST") return result as BdDetailInfoNew<T, *>
  }

  /* special function for checking that no errors were made above */
  @Suppress("unused", "NOTHING_TO_INLINE")
  private inline fun <T, S> typeCheck(it: BdDetailInfoNew<T, S>): BdDetailInfoNew<T, S> = it


}
