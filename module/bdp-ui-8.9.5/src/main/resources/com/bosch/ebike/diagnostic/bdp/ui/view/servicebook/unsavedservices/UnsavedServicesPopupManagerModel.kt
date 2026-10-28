/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class UnsavedServicesPopupManagerModel @Inject constructor(
  private val bikeFlashService: BikeFlashService,
  private val bikeAdapter: Bes3BikeAdapter,
): BdModuleModel() {
  val noConnectionSinceLastBikeUpdateProperty = SimpleBooleanProperty(false)
  val unsavedEntriesOfCurrentBikeProperty: ObjectProperty<List<ServiceBookEntry>?> = SimpleObjectProperty(null)
  val unsavedEntriesOfLastMissingBikeProperty: ObjectProperty<List<ServiceBookEntry>?> = SimpleObjectProperty(null)

  override fun startSubscriptions() {
    super.startSubscriptions()

    scope.launch(javaFx) {
      combine(bikeFlashService.currentProgress, bikeAdapter.bikeConnected) { progress, bikeConnected ->
        Pair(progress, bikeConnected)
      }.onEach {
        if (it.first != null) {
          noConnectionSinceLastBikeUpdateProperty.value = true
        } else if (it.second) {
          noConnectionSinceLastBikeUpdateProperty.value = false
        }
      }.launchIn(this)

      bus.busFlow(ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike).onEach {
        unsavedEntriesOfCurrentBikeProperty.value = it
      }.launchIn(this)
      bus.busFlow(ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike).onEach {
        unsavedEntriesOfLastMissingBikeProperty.value = it
      }.launchIn(this)
    }
  }
}