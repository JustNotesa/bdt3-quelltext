/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.service

import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.bus.DataPoint
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import javafx.beans.value.ChangeListener
import javafx.beans.value.ObservableValue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.filterNotNull

/**
 * [Flow] utils for UI.
 */
object UiFlowUtils {

  /**
   * Gets the bus [Flow] of the given data point, filters out nulls, and conflates.
   */
  fun <T> getNotNullConflatedFlow(uiParticipantMixin: UiParticipantMixin, dataPoint: DataPoint<T>): Flow<T> {
    return uiParticipantMixin.bus.busFlow(dataPoint).filterNotNull().conflate()
  }

  /**
   * Use this instead of asFlow() from JavaFxConvert. The implementation in JavaFxConvert always uses
   * the JavaFx dispatcher directly which might not always be wanted (especially also during unit tests).
   */
  @ExperimentalCoroutinesApi
  fun <T> ObservableValue<T>.asFlow(): Flow<T> = callbackFlow<T> {
    val listener = ChangeListener<T> { _, _, newValue ->
      /*
       * Do not propagate the exception to the ObservableValue, it
       * already should've been handled by the downstream
       */
      trySend(newValue)
    }
    addListener(listener)
    send(value)
    awaitClose {
      removeListener(listener)
    }
  }.conflate()

}