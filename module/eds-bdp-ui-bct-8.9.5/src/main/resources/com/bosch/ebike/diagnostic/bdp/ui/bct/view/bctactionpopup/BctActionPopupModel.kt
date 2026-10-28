/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup

import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.getNotNullConflatedFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.google.inject.Inject
import javafx.beans.property.IntegerProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleIntegerProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import kotlin.math.roundToInt

class BctActionPopupModel @Inject constructor(private val uiParticipantMixin: UiParticipantMixin): BdModel() {

  var remainingRuntimeActivity: IntegerProperty = SimpleIntegerProperty()
  var totalRuntimeActivity: IntegerProperty = SimpleIntegerProperty()
  var runtimePercentage: IntegerProperty = SimpleIntegerProperty(0)
  val operationState: ObjectProperty<Pair<BctOperationStatus, Boolean>> = SimpleObjectProperty(
    Pair(BctOperationStatus.READY, false))
  val bbpDetails: ObjectProperty<BbpDetails> = SimpleObjectProperty(BbpDetails())

  override fun startSubscriptions() {
    super.startSubscriptions()

    getRemainingRuntimeFlow().onEach {
      withContext(javaFx) {
        remainingRuntimeActivity.set(it)
        calcRuntimePercentage()
        updateValidTimeAvailable()
      }
    }.launchIn(scope)

    getTotalRuntimeFlow().onEach {
      withContext(javaFx) {
        totalRuntimeActivity.set(it)
        calcRuntimePercentage()
      }
    }.launchIn(scope)

    getStatusFlow().onEach {
      withContext(javaFx) { operationState.set(it.operationStatus to operationState.get().second) }
    }.launchIn(scope)

    getBbpDetailsFlow().onEach { withContext(javaFx) { bbpDetails.set(it) } }.launchIn(scope)


  }

  private fun updateValidTimeAvailable() {
    operationState.set(operationState.get().first to (remainingRuntimeActivity.get() >= 0))
  }

  private fun calcRuntimePercentage() {
    val remainingRuntime = remainingRuntimeActivity.get()
    val totalRuntime = totalRuntimeActivity.get()
    runtimePercentage.set(if (remainingRuntime < 0 || totalRuntime < 1) 0
    else maxOf((100.0 * (1.0 - remainingRuntime.toDouble() / totalRuntime.toDouble())).roundToInt(), 0))
    LOGGER.debug("Percentage: {} Total runtime: {} Remaining runtime: {}", runtimePercentage.get(), totalRuntime,
      remainingRuntime)
  }

  private fun getStatusFlow(): Flow<BctStatusInfo> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.Status)
  }

  private fun getRemainingRuntimeFlow(): Flow<Int> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.RemainingRuntimeAction)
  }

  private fun getTotalRuntimeFlow(): Flow<Int> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.TotalRuntimeAction)
  }

  private fun getBbpDetailsFlow(): Flow<BbpDetails> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.BbpDetails)
  }

  fun stopBctAction() {
    uiParticipantMixin.bus
      .rpcSync(BctAddress.Methods.StopBctAction, Unit)
      .handleLeft { bctError -> LOGGER.error("Error during stopping bct action. {}.", bctError) }
  }
}