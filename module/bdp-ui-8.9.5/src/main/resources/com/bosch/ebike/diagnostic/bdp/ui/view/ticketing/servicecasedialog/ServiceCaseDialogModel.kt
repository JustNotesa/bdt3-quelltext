/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class)
class ServiceCaseDialogModel @Inject constructor(
  private val bus: Bus,
  private val systemStateService: SystemStateService,
): BdModel() {
  val isBctConnected: BooleanProperty = SimpleBooleanProperty(false)
  val isBbpInfoAvailable: BooleanProperty = SimpleBooleanProperty(false)
  val isBikeConnected: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    val bctNumberFlow = bus.busFlow(BctAddress.DataPoints.NumberOfBcts)
    val bbpInfoFlow = bus.busFlow(BctAddress.DataPoints.BbpDetails)
    val brcConnectedFlow = bus.busFlow(Components.RemoteControl.DataPoints.ConnectedState)

    bctNumberFlow.onEach { withContext(javaFx) { isBctConnected.set(it == 1) } }.launchIn(scope)
    bbpInfoFlow.onEach {
      withContext(javaFx) {
        isBbpInfoAvailable.set(it?.partNumber != null)
      } // partNumber == null means the battery was not (yet) read out
    }.launchIn(scope)
    brcConnectedFlow.onEach { withContext(javaFx) { isBikeConnected.value = it?.connected } }.launchIn(scope)
  }

  fun getIsSpContext(): Boolean {
    return systemStateService.getCurrentContextNow() == Context.SP
  }
}