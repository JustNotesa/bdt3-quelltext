/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus

class SettingsIntegrationModel @Inject private constructor(
  private val permissionsService: PermissionsService,
  private val bus: Bus,
): BdModel() {
  val mayUseSettings: BooleanProperty = SimpleBooleanProperty(true)
  val isInWorkerMode: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()
    // settings were just opened -> we are probably allowed to use them
    mayUseSettings.value = true
    permissionsService
      .hasPermission(Permission.GENERAL_SETTINGS)
      .onEach { mayUseSettings.value = it }
      .launchIn(scope + javaFx)

    bus.busFlow(UserAddress.DataPoints.WorkerMode).onEach { isInWorkerMode.value = it }.launchIn(scope + javaFx)
  }
}