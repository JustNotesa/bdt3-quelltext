/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel

import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctPopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.getNotNullConflatedFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory
import java.lang.Boolean.TRUE

class BctComponentTileModel @Inject constructor(private val uiParticipantMixin: UiParticipantMixin): BdModel() {
  @Inject
  private lateinit var popupProvider: BctPopupProvider
  val bbpSpecialStateProperty: ObjectProperty<BctBatterySpecialState> = SimpleObjectProperty()
  val bctStatusInfoProperty: ObjectProperty<BctStatusInfo> = SimpleObjectProperty()

  interface Provider {
    fun get(): BctComponentTileModel
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(BctComponentTileModel::class.java)
  }

  override fun startSubscriptions() {
    super.startSubscriptions()
    getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.Status)
      .onEach { withContext(javaFx) { bctStatusInfoProperty.set(it) } }
      .launchIn(scope)

    getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.BbpSpecialStates)
      .onEach { withContext(javaFx) { bbpSpecialStateProperty.set(it) } }
      .launchIn(scope)

  }

  fun checkSavedDataAndStartBctAction(bctAction: BctAction) {
    if (bbpSpecialStateProperty.get() == BctBatterySpecialState.STORED_DATA) {
      popupProvider.getBctResetSavedDataPopup { confirmation: Boolean ->
        if (TRUE == confirmation) {
          uiParticipantMixin.bus.rpcSync(BctAddress.Methods.ReinitBattery)
          startBctAction(bctAction)
        }
      }.show()
    } else {
      startBctAction(bctAction)
    }
  }

  private fun startBctAction(bctAction: BctAction) {
    uiParticipantMixin.bus.rpcAsync(BctAddress.Methods.StartBctAction, bctAction).thenAccept {
      it.handleLeft { bctError: ErrorResult? -> LOGGER.error("Error during start {}: {}.", bctAction, bctError) }
    }
  }
}