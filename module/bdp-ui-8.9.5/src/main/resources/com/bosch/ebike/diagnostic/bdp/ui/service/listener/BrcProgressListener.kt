/*
 *  Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.service.listener

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService
import com.google.inject.Inject
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class BrcProgressListener @Inject private constructor(
  private val bus: Bus,
  private val popupProvider: BdPopupProvider,
  private val bikeFlashService: BikeFlashService,
): AbstractUiService(listOf(bikeFlashService)) {

  private var popup: BdPopupControl<Void>? = null

  override fun doInit() {

    bikeFlashService.currentProgress.onEach {
      updateProgress(it)
    }.launchIn(scope)
  }

  override fun doShutdown() {
    super.doShutdown()
    updateProgress(null)
  }

  fun updateProgress(update: Bes3BikeUpdate?) {
    if (popup != null) {
      scope.launch(javaFx) {
        popup!!.close(null)
        popup = null
      }
    }

    if (update != null) {
      scope.launch(javaFx) {
        val newPopup = popupProvider.getBikeTransfer(update)
        popup = newPopup
        newPopup.show()
      }
    }
  }

}
