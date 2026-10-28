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

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.BbpTileController
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.BctTileController
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.CapacityTestTileController
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.WinterStorageTileController
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain
import com.google.inject.Inject

class BctOverviewTileControllerHolder @Inject private constructor(
  val bctTileController: BctTileController, val bbpTileController: BbpTileController,
  val capacityTestTileController: CapacityTestTileController,
  val winterStorageTileController: WinterStorageTileController,
) {

  init {
    bctTileController.viewModel.bctDomainElement = BctDomain.BctDomainElement.BCT
    bbpTileController.viewModel.bctDomainElement = BctDomain.BctDomainElement.BATTERY
    capacityTestTileController.viewModel.bctDomainElement = BctDomain.BctDomainElement.CAPACITY_TEST
    winterStorageTileController.viewModel.bctDomainElement = BctDomain.BctDomainElement.WINTER_STORAGE
  }
}