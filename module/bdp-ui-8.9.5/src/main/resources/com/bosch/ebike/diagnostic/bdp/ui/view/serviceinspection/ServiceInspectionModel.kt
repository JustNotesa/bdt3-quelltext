/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult
import com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionService
import com.google.inject.Inject
import javafx.beans.binding.BooleanExpression
import javafx.beans.property.ObjectProperty
import javafx.beans.property.ReadOnlyObjectProperty
import javafx.beans.property.ReadOnlyObjectWrapper
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class)
class ServiceInspectionModel @Inject constructor(
  private val serviceInspectionService: ServiceInspectionService,
  private val bus: Bus,
): BdModel() {
  val connectedComponents: ObjectProperty<List<InspectionCategory>> = SimpleObjectProperty(listOf())
  val bikeInspectionCategories: ObjectProperty<BikeInspectionCategories?> = SimpleObjectProperty(null)
  private val _serviceInspectionResult = ReadOnlyObjectWrapper(ServiceInspectionResult())
  val serviceInspectionResult: ReadOnlyObjectProperty<ServiceInspectionResult?>
    get() = _serviceInspectionResult.readOnlyProperty

  private val _hasCompletedResults = SimpleBooleanProperty(false)
  val hasCompletedResults: BooleanExpression = _hasCompletedResults

  override fun startSubscriptions() {
    super.startSubscriptions()
    
    combine(serviceInspectionService.currentBikeIdentifier,
      serviceInspectionService.connectedComponents) { id, components ->
      Pair(id, components)
    }.onEach {
      withContext(javaFx) { connectedComponents.value = it.second }
      if (it.first != null) {
        withContext(javaFx) {
          bikeInspectionCategories.value = BikeInspectionCategories(it.second, it.first!!)
        }
      } else {
        // this should not happen. BikeId should be read out when change to components are detected
        LOGGER.error("No bike id available on changed components.")
      }
    }.launchIn(scope)

    serviceInspectionService.lastInspectionResult
      .onEach { withContext(javaFx) { _serviceInspectionResult.value = it } }
      .launchIn(scope)

    scope.launch {
      val hasResult = serviceInspectionService.lastInspectionResult.map { inspectionResult ->
        inspectionResult?.inspections?.values?.flatMap { it.values }?.any { it != ServiceActionResult.NOT_CHECKED }
          ?: false
      }
      hasResult.onEach { withContext(javaFx) { _hasCompletedResults.value = it } }.launchIn(this)
    }
  }

  fun setMainUseCase() {
    scope.launch(io) {
      val useCase = bus.read(Bike.DataPoints.MainUseCase)
      if (MainUseCase.DIAGNOSIS != useCase) {
        bus.write(Bike.DataPoints.MainUseCase, MainUseCase.DIAGNOSIS)
      }
    }
  }

  fun setInspectionResult(newValue: ServiceInspectionResult?) {
    serviceInspectionService.lastInspectionResult.value = newValue
  }

  fun clearInspectionResult() {
    serviceInspectionService.clearLastInspectionResult()
  }

  fun getOemBikeId(): String? {
    return serviceInspectionService.getOemBikeId()
  }

}