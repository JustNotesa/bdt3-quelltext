/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class)
class StartCenterModel @Inject constructor(
  private val bus: Bus,
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
): BdModel() {
  val mayUpdateBdp: BooleanProperty = SimpleBooleanProperty(false)
  val isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)
  val updateInfo: ObjectProperty<BdpVersion.LatestBdpVersionInfo> = SimpleObjectProperty(null)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.GENERAL_BDP_UPDATE)
      .onEach { withContext(javaFx) { mayUpdateBdp.value = it } }
      .launchIn(scope)
    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedIn.value = it } }.launchIn(scope)
    bus
      .busFlow(ToolUpdate.DataPoints.AvailableUpdateInfo)
      .onEach { withContext(javaFx) { updateInfo.value = it } }
      .launchIn(scope)
  }

  fun setMainUseCaseToStartCenter() {
    scope.launch(io) {
      bus.write(Bike.DataPoints.MainUseCase, MainUseCase.START_CENTER)
    }
  }

}