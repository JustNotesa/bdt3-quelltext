/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike.Methods
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ObcFirmware
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel
import com.bosch.ebike.diagnostic.common.bus.InitDone
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.collections.FXCollections
import javafx.collections.ObservableList
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus
import kotlinx.coroutines.withContext
import java.util.function.Consumer
import javax.inject.Inject

@OptIn(ExperimentalUnsignedTypes::class)
class DiagnosticOverviewModel @Inject constructor(
  private val service: DiagnosticOverviewService,
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
  private val bikeFlashService: BikeFlashService,
  private val uiThreadDispatcher: UiThreadDispatcherArgumentless,
): BdModuleModel() {
  val configuredComponents: ObservableList<DiagnosticOverviewComponent> = FXCollections.observableArrayList()
  val bikeConnected: BooleanProperty = SimpleBooleanProperty()
  val odometer: ObjectProperty<Long?> = SimpleObjectProperty()
  val bikeLocked: BooleanProperty = SimpleBooleanProperty(false)
  val blePairingFeatureEnabled: BooleanProperty = SimpleBooleanProperty()
  val driveUnitManipulated: BooleanProperty = SimpleBooleanProperty()

  val mayResetStatisticsProperty: BooleanProperty = SimpleBooleanProperty(false)
  val mayResetOwnerShipProperty: BooleanProperty = SimpleBooleanProperty(false)
  val mayResetManipulationProperty: BooleanProperty = SimpleBooleanProperty(false)
  val mayUpdateBikeSoftwareProperty: BooleanProperty = SimpleBooleanProperty(false)
  val mayUseBleConnectionManagementProperty: BooleanProperty = SimpleBooleanProperty(false)
  val isIbdAndLoggedIn: BooleanProperty = SimpleBooleanProperty(false)

  val releaseSetServiceInitialize: BooleanProperty = SimpleBooleanProperty(false)

  private val orderOfComponentTypes = TypeVariant.TYPE_VARIANT.values()

  private var forceFlashController: ForceFlashController? = null

  @OptIn(FlowPreview::class)
  override fun startSubscriptions() {
    super.startSubscriptions()

    // switch to this view only possible if bike is connected
    bikeConnected.value = true
    odometer.value = null
    configuredComponents.clear()

    // bus write needed to allow bike/components flow to read out certain diagnostic values
    bus.write(Bike.DataPoints.MainUseCase, MainUseCase.DIAGNOSIS)
    uiThreadDispatcher.setCallback(Runnable { checkForUpdates() })

    service.configuredComponents.conflate().distinctUntilChanged { oldList, newList ->
      if (oldList.size != newList.size) {
        return@distinctUntilChanged false
      }
      oldList.zip(newList).all { (comp1, comp2) -> comp1.equalsIgnoringProductName(comp2) }
    }.map { compList: List<DiagnosticOverviewComponent> ->
      compList.stream().sorted(Comparator.comparingInt { comp -> orderOfComponentTypes.indexOf(comp.type) }).toList()
    }.flowOn(default).debounce(50).onEach {
      configuredComponents.setAll(it)
      // trigger "checkForUpdates()" in a non-blocking manner
      uiThreadDispatcher.callOnThread()
    }.launchIn(scope + javaFx)

    service.bikeConnected.flowOn(default).onEach { withContext(javaFx) { bikeConnected.set(it) } }.launchIn(scope)

    service.odometer.flowOn(default).onEach { withContext(javaFx) { odometer.value = it } }.launchIn(scope)

    permissionsService
      .hasPermission(Permission.SERVICE_RESET_STATISTICS)
      .onEach { withContext(javaFx) { mayResetStatisticsProperty.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_RESET_OWNERSHIP)
      .onEach { withContext(javaFx) { mayResetOwnerShipProperty.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_RESET_MANIPULATION)
      .onEach { withContext(javaFx) { mayResetManipulationProperty.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_BIKE_SOFTWARE_UPDATE)
      .onEach { withContext(javaFx) { mayUpdateBikeSoftwareProperty.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_BLE_CONNECTION_MANAGEMENT)
      .onEach { withContext(javaFx) { mayUseBleConnectionManagementProperty.value = it } }
      .launchIn(scope)

    bus
      .busFlow(InitDone(ReleaseSetAddress))
      .onEach { withContext(javaFx) { releaseSetServiceInitialize.set(it ?: false) } }
      .launchIn(scope)

    systemStateService.currentContext.combine(systemStateService.isLoggedIn) { currentContext, isLoggedIn ->
      currentContext == Context.IBD && isLoggedIn
    }.flowOn(default).onEach(isIbdAndLoggedIn::set).launchIn(scope + javaFx)

    combine(bus.busFlow(Components.DriveUnit.DataPoints.FeaturePropertiesRelease1),
      bus.busFlow(Components.DriveUnit.DataPoints.ComponentLocked)) { featureProperties, locked ->
      featureProperties?.componentLockingSupport ?: false && locked ?: false
    }.flowOn(default).onEach { withContext(javaFx) { bikeLocked.value = it } }.launchIn(scope)

    bus
      .busFlow(Components.RemoteControl.DataPoints.RemoteControlFeaturePropertiesRelease4)
      .onEach { withContext(javaFx) { blePairingFeatureEnabled.value = it?.bleCentralRole ?: false } }
      .launchIn(scope)

    bus
      .busFlow(Components.DriveUnit.DataPoints.SpeedManipulationStatus)
      .onEach { withContext(javaFx) { driveUnitManipulated.value = it?.status ?: false } }
      .launchIn(scope)

    bikeFlashService.currentProgress.onEach {
      if (it == null) {
        withContext(javaFx) { forceFlashController?.setForceFlashMode(ForceFlashController.ForceFlashMode.NONE) }
      }
    }.launchIn(scope)
  }

  private fun checkForUpdates() {
    // triggers legacy methods to update datapoints that indicate whether updates are available -> values itself are then updated by flows
    bus.rpcSync(Methods.GetBikeComponents).handle(EitherUtils.log(LOGGER)) { components: List<Component> ->
      bus.rpcAsync(ObcFirmware.Methods.CheckForUpdates, Pair(HashSet(components), null),
        Consumer { r: Either<ErrorResult, Unit> ->
          r.handleLeft(EitherUtils.log(LOGGER, "Error in async update check"))
        })
    }
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()

    driveUnitManipulated.set(false)
  }

  fun getOverviewFlow(componentId: DiagnosticOverviewComponentId): Flow<DiagnosticOverviewComponent> {
    return service.getOverviewFlow(componentId)
  }

  fun setForceFlashController(controller: ForceFlashController?) {
    forceFlashController = controller
  }
}
