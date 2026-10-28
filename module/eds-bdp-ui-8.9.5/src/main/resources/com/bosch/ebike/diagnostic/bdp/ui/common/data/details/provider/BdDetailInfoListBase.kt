/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.Companion.create
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.Companion.simple
import com.google.inject.Inject
import com.vdurmont.semver4j.Semver

open class BdDetailInfoListBase @Inject constructor(
  protected val propertiesFactory: BdPropertiesFactory,
  protected val formatter: BdFormatter,
) {
  val bdDetailsSharedComponentDetailsTexts: BdDetailsSharedComponentDetailsTexts = propertiesFactory.createTextProperties(
    BdDetailsSharedComponentDetailsTexts::class.java)

  //region general
  fun getPartNumber(c: Component): BdDetailInfo<String, String> {
    return create(bdDetailsSharedComponentDetailsTexts.partNumber(), c.DataPoints.PartNumber)
      .setConverter { value: String -> formatter.formatPartNumber(value) }
      .build()
  }

  fun getProductCode(c: Component): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.productCode(), c.DataPoints.ProductCode)
  }

  fun getSerialNumber(c: Component): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.serialNumber(), c.DataPoints.SerialNumber)
  }

  fun getManufacturingDate(c: Component): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.dateOfManufacture(), c.DataPoints.ManufacturingDate)
  }

  fun getHardwareVersion(c: Component): BdDetailInfo<Semver, Semver> {
    return simple(bdDetailsSharedComponentDetailsTexts.hwVersion(), c.DataPoints.HardwareVersion)
  }

  fun getHardwareSoftwareVersion(c: Component): BdDetailInfo<Semver, Semver> {
    return simple(bdDetailsSharedComponentDetailsTexts.hwSwVersion(), c.DataPoints.HardwareSoftwareVersion)
  }

  fun getBootloaderSoftwareVersion(c: Component): BdDetailInfo<Semver, Semver> {
    return simple(bdDetailsSharedComponentDetailsTexts.blSwVersion(), c.DataPoints.BootloaderSoftwareVersion)
  }

  fun getSoftwareVersion(c: Component): BdDetailInfo<Semver, Semver> {
    return simple(bdDetailsSharedComponentDetailsTexts.swVersion(), c.DataPoints.SoftwareVersion)
  }
}