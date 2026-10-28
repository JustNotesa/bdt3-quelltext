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
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils.ConstantBinding
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.CAPACITY_TEST
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.WINTER_STORAGE
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement
import com.google.inject.Inject
import javafx.beans.binding.StringBinding
import org.slf4j.Logger
import org.slf4j.LoggerFactory

/**
 * Maps [BctAction] (or corresponding [BctDomainElement]) into a corresponding [StringBinding]: title, description,
 * button, error and result-not-present.
 */
class BctActionToBctActionStringBindingMapper @Inject constructor(propertiesFactory: BdPropertiesFactory) {

  private var sharedTxtProperties: TxtProperties
  private var bctOverviewTexts: BctOverviewTexts

  init {
    sharedTxtProperties = propertiesFactory.createTextProperties(TxtProperties::class.java)
    bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts::class.java)
  }

  companion object {
    val LOGGER: Logger = LoggerFactory.getLogger(this::class.java)
  }

  fun title(bctDomainElement: BctDomainElement): StringBinding {
    return when (bctDomainElement) {
      BctDomainElement.CAPACITY_TEST -> bctOverviewTexts.testResultTitle()
      BctDomainElement.WINTER_STORAGE -> sharedTxtProperties.batteryInfo()
      BctDomainElement.BATTERY -> bctOverviewTexts.availableCapacity()
      else -> {
        LOGGER.warn("BctDomainElement.$bctDomainElement is not supported for BctAction-Outcome title.")
        ConstantBinding("")
      }
    }
  }

  fun description(bctAction: BctAction): StringBinding {
    return when (bctAction) {
      CAPACITY_TEST -> bctOverviewTexts.batteryCapacityTestDescription()
      WINTER_STORAGE -> bctOverviewTexts.winterStorageDescription()
    }
  }

  fun button(bctAction: BctAction): StringBinding {
    return when (bctAction) {
      CAPACITY_TEST -> bctOverviewTexts.startNewTest()
      WINTER_STORAGE -> bctOverviewTexts.startNewWinterStorage()
    }
  }

  fun resultNotPresent(bctDomainElement: BctDomainElement): StringBinding {
    return when (bctDomainElement) {
      BctDomainElement.CAPACITY_TEST -> bctOverviewTexts.testResultNotPresent()
      BctDomainElement.WINTER_STORAGE -> bctOverviewTexts.winterStorageResultNotPresent()
      BctDomainElement.BATTERY -> bctOverviewTexts.capacityTestResultNotPresent()
      else -> {
        LOGGER.warn("BctDomainElement.$bctDomainElement is not supported for BctAction-Outcome resultNotPresent.")
        ConstantBinding("")
      }
    }
  }

  fun error(bctAction: BctAction): StringBinding {
    return when (bctAction) {
      CAPACITY_TEST -> bctOverviewTexts.bctMeasurementErrorResult()
      WINTER_STORAGE -> bctOverviewTexts.bctDischargeErrorResult()
    }
  }
}