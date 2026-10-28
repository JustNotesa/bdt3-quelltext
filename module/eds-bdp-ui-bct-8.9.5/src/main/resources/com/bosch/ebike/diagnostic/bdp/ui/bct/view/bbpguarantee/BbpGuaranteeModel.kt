/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee

import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.BctBbpGuaranteeService
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.util.EnumSet

class BbpGuaranteeModel @Inject constructor(private val bus: Bus,
  private val bctBbpGuaranteeService: BctBbpGuaranteeService): BdModel() {
  companion object {
    val batteryDataAvailable: EnumSet<BctOperationStatus> = EnumSet.of(BctOperationStatus.BATTERY_DATA_QUERY_FINISHED,
      BctOperationStatus.MEASUREMENT_FINISHED, BctOperationStatus.MEASUREMENT_ERROR,
      BctOperationStatus.DISCHARGE_FINISHED, BctOperationStatus.DISCHARGE_ERROR)
  }

  val bctStatus: ObjectProperty<BctStatusInfo> = SimpleObjectProperty()
  val isInGuarantee: ObjectProperty<Boolean?> = SimpleObjectProperty()
  val testResultAssessment: ObjectProperty<TestResultAssessment> = SimpleObjectProperty()
  val batteryUsage: ObjectProperty<BatteryUsage?> = SimpleObjectProperty()
  val purchaseDate: ObjectProperty<LocalDate?> = SimpleObjectProperty()
  val manufacturingDate: ObjectProperty<LocalDate?> = SimpleObjectProperty()

  override fun startSubscriptions() {
    super.startSubscriptions()
    bus.busFlow(BctAddress.DataPoints.Status).onEach {
      withContext(javaFx) { bctStatus.set(it) }
    }.launchIn(scope)
    bctBbpGuaranteeService.isInGuarantee.onEach {
      withContext(javaFx) { isInGuarantee.value = it }
    }.launchIn(scope)
    bctBbpGuaranteeService.batteryUsage.onEach {
      withContext(javaFx) { batteryUsage.value = it }
    }.launchIn(scope)
    bctBbpGuaranteeService.purchasingDate.onEach {
      withContext(javaFx) { purchaseDate.value = it }
    }.launchIn(scope)
    bctBbpGuaranteeService.testResultAssessment.onEach {
      withContext(javaFx) { testResultAssessment.value = it }
    }.launchIn(scope)
    bctBbpGuaranteeService.manufacturingDate.onEach {
      withContext(javaFx) { manufacturingDate.value = it }
    }.launchIn(scope)
  }

  fun forceInGuaranteeToNull(forced: Boolean) {
    scope.launch {
      bctBbpGuaranteeService.forceInGuaranteeToNull(forced)
    }
  }

  fun setPurchaseDate(purchaseDate: LocalDate?) {
    scope.launch {
      bctBbpGuaranteeService.setPurchasingDate(purchaseDate)
    }
  }

  fun setBatteryUsage(batteryUsage: BatteryUsage?) {
    scope.launch {
      bctBbpGuaranteeService.setBatteryUsage(batteryUsage)
    }
  }
}