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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BATTERY
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE
import com.google.inject.Inject
import javafx.beans.binding.StringBinding

/**
 * Maps [BctDomainElement] (null allowed) into a (non-null) "name" [StringBinding].
 */
class BctDomainElementToNameMapper @Inject constructor(propertiesFactory: BdPropertiesFactory):
  (BctDomainElement?) -> StringBinding {

  private var sharedTxtProperties: TxtProperties
  private var bctOverviewTexts: BctOverviewTexts

  init {
    sharedTxtProperties = propertiesFactory.createTextProperties(TxtProperties::class.java)
    bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts::class.java)
  }

  override fun invoke(bctDomainElement: BctDomainElement?): StringBinding {
    return when (bctDomainElement) {
      BCT -> sharedTxtProperties.bct()
      BATTERY -> sharedTxtProperties.battery()
      CAPACITY_TEST -> bctOverviewTexts.batteryCapacityTest()
      WINTER_STORAGE -> bctOverviewTexts.prepareWinterStorage()
      else -> sharedTxtProperties.unknown()
    }
  }
}