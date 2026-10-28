/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup

import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.google.inject.Inject
import javafx.beans.property.SimpleIntegerProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class BctActionTimeoutPopupModel @Inject constructor(private val uiParticipantMixin: UiParticipantMixin): BdModel() {
  var remainingTimeProperty = SimpleIntegerProperty(0)

  override fun startSubscriptions() {
    super.startSubscriptions()
    scope.launch(javaFx) {
      uiParticipantMixin.bus
        .busFlow(BctAddress.DataPoints.DisconnectTimeout)
        .onEach { remainingTimeProperty.value = it }
        .launchIn(this)
    }
  }

  fun stopBctAction() {
    uiParticipantMixin.bus
      .rpcSync(BctAddress.Methods.StopBctAction, Unit)
      .handleLeft { bctError -> LOGGER.error("Error during stopping bct action. {}.", bctError) }
  }
}