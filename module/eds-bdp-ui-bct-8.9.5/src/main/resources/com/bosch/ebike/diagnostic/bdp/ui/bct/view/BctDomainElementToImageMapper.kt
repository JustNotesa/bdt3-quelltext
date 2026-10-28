/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.ProductImages
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE
import com.google.inject.Inject
import javafx.scene.image.Image

/**
 * Maps [BctDomainElement] (null allowed) into an [Image] (null con be returned).
 */
class BctDomainElementToImageMapper @Inject constructor(propertiesFactory: BdPropertiesFactory,
  private val bctProperties: BctProperties): (BctDomainElement?) -> Image? {

  private var productImages: ProductImages

  init {
    productImages = propertiesFactory.createImageProperties(ProductImages::class.java)
  }

  override fun invoke(bctDomainElement: BctDomainElement?): Image? {
    return when (bctDomainElement) {
      BCT -> Image(productImages.capacityTesterBCT3990())
      CAPACITY_TEST -> bctProperties.startCapacityTestImage
      WINTER_STORAGE -> bctProperties.startWinterStorageImage
      else -> null
    }
  }
}