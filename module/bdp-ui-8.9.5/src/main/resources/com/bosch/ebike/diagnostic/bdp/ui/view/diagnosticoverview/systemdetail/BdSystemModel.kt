/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail

import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsService
import com.bosch.ebike.diagnostic.service.GenerationService
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.ReadOnlyObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.collections.FXCollections
import javafx.collections.ObservableList
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

@OptIn(FlowPreview::class)
class BdSystemModel @Inject constructor(private val systemDetailsService: SystemDetailsService,
  private val bikeGenerationService: GenerationService,
  private val systemGenerationBrandingService: SystemGenerationBrandingService): BdModel() {

  private val _bikeGeneration = SimpleObjectProperty<BikeGeneration?>()
  val assistModes: ObservableList<IbdAssistMode> = FXCollections.observableArrayList()
  val generalStatistics: ObjectProperty<GeneralStatisticsData?> = SimpleObjectProperty()
  val rideStatistics: ObjectProperty<RideStatisticsData?> = SimpleObjectProperty()
  val rideStatisticsChart: ObjectProperty<List<AssistModeChartData>> = SimpleObjectProperty(listOf())
  val assistModeConfiguration: ObjectProperty<AssistModeConfiguration?> = SimpleObjectProperty()
  val systemHeadingProperty get() = systemGenerationBrandingService.systemHeadingProperty
  val systemImageProperty get() = systemGenerationBrandingService.systemImageProperty
  val bikeGeneration get() = _bikeGeneration as ReadOnlyObjectProperty<BikeGeneration?>
  val brcFeaturePropertiesRelease2: ObjectProperty<RemoteControlFeaturePropertiesRelease2> = SimpleObjectProperty()
  val brcSystemLocked: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    assistModes.clear()
    generalStatistics.value = null
    rideStatistics.value = null
    rideStatisticsChart.value = listOf()
    brcFeaturePropertiesRelease2.value = null

    systemDetailsService.assistModes.onEach { newAssistModes ->
      withContext(javaFx) {
        assistModes.clear()
        assistModes += newAssistModes
      }
    }.launchIn(scope)

    systemDetailsService.generalStatistics
      .debounce(50)
      .onEach { withContext(javaFx) { generalStatistics.value = it } }
      .launchIn(scope)
    systemDetailsService.rideStatistics
      .debounce(50)
      .onEach { withContext(javaFx) { rideStatistics.value = it } }
      .launchIn(scope)
    systemDetailsService.assistModeChart
      .debounce(50)
      .onEach { withContext(javaFx) { rideStatisticsChart.value = it } }
      .launchIn(scope)
    systemDetailsService.assistModeConfiguration
      .debounce(50)
      .onEach { withContext(javaFx) { assistModeConfiguration.value = it } }
      .launchIn(scope)
    bikeGenerationService.generation
      .debounce(50)
      .onEach { withContext(javaFx) { _bikeGeneration.value = it } }
      .launchIn(scope)

    systemDetailsService.dependencyList.onEach { diagnosticDetail ->
      withContext(javaFx) {
        brcFeaturePropertiesRelease2.set(
          diagnosticDetail.find { it.detail == DiagnosticDetailId.BrcFeaturePropertiesRelease2 }?.value as RemoteControlFeaturePropertiesRelease2?)
      }
    }.launchIn(scope)

    systemDetailsService.systemDetailsFlow.onEach { diagnosticDetail ->
      withContext(javaFx) {
        brcSystemLocked.set(
          (diagnosticDetail.find { it.detail == DiagnosticDetailId.SystemLocked }?.value as Boolean? ?: false))
      }
    }.launchIn(scope)
  }
}
