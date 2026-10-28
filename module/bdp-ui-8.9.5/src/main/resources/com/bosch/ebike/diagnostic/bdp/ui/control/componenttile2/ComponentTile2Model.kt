/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ComponentTile2Model @Inject constructor(
  private val systemStateService: SystemStateService,
  private val permissionsService: PermissionsService,
): BdModel() {
  val mayUpdateBikeSoftware: BooleanProperty = SimpleBooleanProperty(false)

  val isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)
  val isIbd: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SERVICE_BIKE_SOFTWARE_UPDATE)
      .onEach { withContext(javaFx) { mayUpdateBikeSoftware.value = it } }
      .launchIn(scope)

    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedIn.value = it } }.launchIn(scope)
    systemStateService.currentContext.onEach { withContext(javaFx) { isIbd.value = it == Context.IBD } }.launchIn(scope)
  }
}