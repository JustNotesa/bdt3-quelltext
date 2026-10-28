/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct

import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.getNotNullConflatedFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.google.inject.Inject
import javafx.beans.property.DoubleProperty
import javafx.beans.property.IntegerProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleDoubleProperty
import javafx.beans.property.SimpleIntegerProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext


class BctMeasurementModel @Inject constructor(private val uiParticipantMixin: UiParticipantMixin): BdModel() {
  var bbpDetails: ObjectProperty<BbpDetails> = SimpleObjectProperty(BbpDetails())

  /**
   * Capacity as measured by BCT.
   *
   * Will be reset to "-1" when BCT is reset.
   *
   * Will be set to nominal value, if the measured value is higher.
   */
  var measuredCapacity: IntegerProperty = SimpleIntegerProperty(-1)

  /**
   * Ratio of measured against nominal capacity
   *
   * 0 < calculatedPercentage < 1
   *
   * Will be reset to "0.0" when BCT is reset.
   */
  var calculatedPercentage: DoubleProperty = SimpleDoubleProperty(0.0)


  override fun startSubscriptions() {
    super.startSubscriptions()

    combine(getNominalCapacityFlow(), getMeasuredCapacityFlow()) { nomCap, measCap ->
      withContext(javaFx) {
        measuredCapacity.set(BctMeasurementCalculationsUtils.calcMeasuredCapacity(measCap, nomCap))
        calculatedPercentage.set(BctMeasurementCalculationsUtils.calcMeasuredPercentage(measCap, nomCap))
      }
    }.launchIn(scope)
    getBbpDetailsFlow().onEach {
      withContext(javaFx) { bbpDetails.set(it) }
    }.launchIn(scope)

  }

  fun getCappedMeasuredCapacityFlow(): Flow<Int> {
    return combine(getMeasuredCapacityFlow(), getNominalCapacityFlow()) { measCap, nomCap ->
      BctMeasurementCalculationsUtils.calcMeasuredCapacity(measCap, nomCap)
    }
  }

  fun getMeasurementRatioFlow(): Flow<Double> {
    return combine(getCappedMeasuredCapacityFlow(), getNominalCapacityFlow()) { measCap, nomCap ->
      BctMeasurementCalculationsUtils.calcMeasuredPercentage(measCap, nomCap)
    }
  }

  fun getNominalCapacityFlow(): Flow<Int?> {
    return getBbpDetailsFlow().map { bbpDetails -> bbpDetails.nominalCapacity }.distinctUntilChanged()
  }

  private fun getBbpDetailsFlow(): Flow<BbpDetails> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.BbpDetails)
  }

  private fun getMeasuredCapacityFlow(): Flow<Int?> {
    return uiParticipantMixin.bus.busFlow(BctAddress.DataPoints.MeasuredCapacity).conflate()
  }
}
