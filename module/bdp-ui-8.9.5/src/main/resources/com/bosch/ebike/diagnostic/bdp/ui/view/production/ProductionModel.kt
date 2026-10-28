/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.production

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike.DataPoints
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.value.ObservableBooleanValue
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class, FlowPreview::class)
class ProductionModel @Inject private constructor(
  private val bikeInformationService: Bes3BusBikeInformationService,
  private val bus: Bus, private val bikeFlashService: BikeFlashService,
): BdModel() {
  val bikeConnectedAndReadOut: BooleanProperty = SimpleBooleanProperty()
  val remoteInApplication: BooleanProperty = SimpleBooleanProperty()
  val connectedBikeComponents: ObjectProperty<List<Diagnosable>> = SimpleObjectProperty()
  val bikeReadOutAndRemoteInApplication: ObservableBooleanValue = bikeConnectedAndReadOut.and(remoteInApplication)
  val currentSubscribableProgress: ObjectProperty<SubscribableProgress> = SimpleObjectProperty()

  var lastConnectedBrcId: String? = null

  override fun startSubscriptions() {
    super.startSubscriptions()
    bikeConnectedAndReadOut.value = false
    remoteInApplication.value = false
    connectedBikeComponents.value = listOf()

    bikeInformationService.bikeConnectedAndReadOut
      .debounce(100)
      .onEach { withContext(javaFx) { bikeConnectedAndReadOut.value = it } }
      .launchIn(scope)
    bikeInformationService.connectedComponents
      .debounce(100)
      .onEach { withContext(javaFx) { connectedBikeComponents.value = it } }
      .launchIn(scope)

    bus.busFlow(listOf(Components.RemoteControl.DataPoints.ConnectedState)) {
      bus.read(Components.RemoteControl.DataPoints.ConnectedState) == EConnectedState.APPLICATION
    }.onEach { withContext(javaFx) { remoteInApplication.value = it } }.launchIn(scope)

    bikeFlashService.currentProgress
      .onEach { withContext(javaFx) { currentSubscribableProgress.value = it?.progress } }
      .launchIn(scope)
  }

  fun startAutoCloseOnConnectNewBikeSubscription() {
    scope.launch {
      bus.busFlow(listOf(Components.RemoteControl.DataPoints.SerialNumber)) {
        bus.read(Components.RemoteControl.DataPoints.SerialNumber)
      }.onEach {
        it?.let {
          if (it != lastConnectedBrcId && bikeFlashService.currentProgress.value?.progress?.isCompleted == true) {
            bikeFlashService.clearProgress()
          }
          lastConnectedBrcId = it
        }
      }.launchIn(this)
    }
  }

  fun setMainUseCaseToProduction() {
    scope.launch(io) {
      bus.write(DataPoints.MainUseCase, MainUseCase.PRODUCTION)
    }
  }

  fun isFlashInProgress(): Boolean = bikeFlashService.currentProgress.value?.progress != null
}
