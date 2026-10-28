/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.asFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import java.util.function.Consumer

@OptIn(ExperimentalCoroutinesApi::class)
abstract class AbstractCapacityReportModel<DATA: AbstractCapacityReportCumulatedData> @Inject constructor(
  protected val bus: Bus, private val languageWrapper: LanguageWrapper, private val settings: Settings,
  private val bctMeasurementModel: BctMeasurementModel): BdModel() {

  companion object {
    const val DEBOUNCE_MS = 50L
  }

  val recreateReportChangeProperty: BooleanProperty = SimpleBooleanProperty(false)
  val bctOperationStatusProperty: ObjectProperty<BctOperationStatus> = SimpleObjectProperty()
  val capacityReportCumulatedDataProperty: ObjectProperty<DATA?> = SimpleObjectProperty()

  lateinit var bbpDetailsFlow: Flow<BbpDetails?>
  lateinit var capacityTestResultFlow: Flow<CapacityTestResultReportCumulatedData>
  lateinit var languageOrUnitChanged: Flow<Unit>
  lateinit var bctStatusFlow: Flow<BctStatusInfo?>

  private lateinit var unitFlow: MutableStateFlow<UnitSystem>
  private val unitSystemListener = Consumer<UnitSystem> { unitFlow.value = it }

  override fun startSubscriptions() {
    super.startSubscriptions()

    bbpDetailsFlow = bus.busFlow(BctAddress.DataPoints.BbpDetails)
    bctStatusFlow = bus.busFlow(BctAddress.DataPoints.Status).distinctUntilChanged()
    val measCapacityFlow = bctMeasurementModel.getCappedMeasuredCapacityFlow()
    val measuredRatioFlow = bctMeasurementModel.getMeasurementRatioFlow()

    capacityTestResultFlow = combine(bbpDetailsFlow, bctStatusFlow, measCapacityFlow,
      measuredRatioFlow) { bbpDetails, statusFlow, measCap, measRatio ->
      CapacityTestResultReportCumulatedData(nominalCapacity = bbpDetails?.nominalCapacity,
        fullChargeCycles = bbpDetails?.fullChargeCycles?.toInt(), measuredCapacity = measCap,
        measuredCapacityPercentage = measRatio.times(100).toInt(),
        testWasCanceled = statusFlow?.operationStatus != BctOperationStatus.MEASUREMENT_FINISHED)
    }

    unitFlow = MutableStateFlow(settings[Setting.UnitSystem])
    settings.subscribe(Setting.UnitSystem, unitSystemListener)

    val languageFlow = languageWrapper.selectedLanguageProperty().asFlow()

    languageOrUnitChanged = combine(unitFlow, languageFlow) { _, _ -> }

    bctStatusFlow.onEach {
      withContext(javaFx) { bctOperationStatusProperty.value = it?.operationStatus }
    }.launchIn(scope)
  }

  fun getBatterySerialNumber(): String? {
    return bus.read(BctAddress.DataPoints.BbpDetails)?.serialNumber
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()

    settings.unsubscribe(Setting.UnitSystem, unitSystemListener)
  }
}