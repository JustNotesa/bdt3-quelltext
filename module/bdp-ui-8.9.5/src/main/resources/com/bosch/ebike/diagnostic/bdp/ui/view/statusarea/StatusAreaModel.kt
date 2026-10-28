/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileView
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile.NavigationTileViewModel
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService
import com.bosch.ebike.diagnostic.service.GenerationService
import de.saxsys.mvvmfx.ViewTuple
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.collections.FXCollections
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus
import kotlinx.coroutines.withContext
import javax.inject.Inject

class StatusAreaModel @Inject constructor(private val service: DiagnosticOverviewService,
  private val generation: GenerationService, private val viewLoader: BdFluentViewLoader,
  private val navigationTileViewModelProvider: NavigationTileViewModel.Provider): BdModuleModel() {

  val bikeConnected: BooleanProperty = SimpleBooleanProperty()
  val connectedComponentsList = FXCollections.observableArrayList<ViewTuple<NavigationTileView, NavigationTileViewModel>>()

  override fun startSubscriptions() {
    super.startSubscriptions()

    val bikeConnectedFlow = generation.generation.map { it == BikeGeneration.BES2 || it == BikeGeneration.BES3 }.flowOn(default)
    val connectedComponentsUiComponents = service.configuredComponents.conflate().map {
      it.map(DiagnosticOverviewComponent::idObj)
    }.distinctUntilChanged().map {
      it.map { component ->
        // the load has to be performed within the FX application thread!
        viewLoader.load(NavigationTileView::class.java, navigationTileViewModelProvider.get(component))
      }
    }.flowOn(default)
    bikeConnectedFlow.combine(connectedComponentsUiComponents) { connected, components ->
      bikeConnected.value = connected
      connectedComponentsList.clear()
      connectedComponentsList.setAll(components)
    }.launchIn(scope + javaFx)
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    bikeConnected.set(false)
    connectedComponentsList
      .stream()
      .map(ViewTuple<NavigationTileView, NavigationTileViewModel>::getViewModel)
      .forEach(BdViewModel::unload)
    connectedComponentsList.clear()
  }

}