/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.service.listener

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService
import com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanStatus
import com.bosch.ebike.diagnostic.service.bes2.BoschDevNodeCleanWatchdogService
import com.google.inject.Inject
import com.google.inject.Singleton
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@Singleton
class BoschDevNodeCleanServiceListener @Inject private constructor(
  private val watchdog: BoschDevNodeCleanWatchdogService,
  application: ApplicationService,
  private val popupProvider: BdPopupProvider,
) : AbstractUiService(listOf(watchdog, application)) {
  private var currentPopup: BdPopupControl<Void>? = null

  override fun doInit() {

    watchdog.serviceState.onEach {
      showOrHidePopup(it)
    }.launchIn(scope)
  }

  private fun showOrHidePopup(state: BoschDevNodeCleanStatus) {
    when (state) {
      BoschDevNodeCleanStatus.NO_APPLICABLE_BUI_CONNECTED -> {
        // nothing to do here, just leave the popup open
      }

      BoschDevNodeCleanStatus.MISSING -> replacePopup(popupProvider.boschDevNodeCleanServiceMissingPopup)
      BoschDevNodeCleanStatus.STARTING -> replacePopup(popupProvider.boschDevNodeCleanServiceStartingPopup)
      BoschDevNodeCleanStatus.RUNNING -> currentPopup?.close(null)
      BoschDevNodeCleanStatus.START_ERROR -> replacePopup(popupProvider.boschDevNodeCleanServiceStartFailedPopup)
    }
  }

  private fun replacePopup(newPopup: BdPopupControl<Void>) {
    newPopup.show()
    currentPopup?.close(null)
    currentPopup = newPopup
  }
}