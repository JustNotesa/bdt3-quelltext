/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class StartTileModel @Inject constructor(
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
  private val bus: Bus,
): BdModel() {

  val mayProduceBike = SimpleBooleanProperty(false)
  val mayUseConfigManagement = SimpleBooleanProperty(false)
  val mayUseBct = SimpleBooleanProperty(false)
  val isLoggedIn = SimpleBooleanProperty(false)
  val isInOemWorkerMode = SimpleBooleanProperty(false)
  val hasValidCertificate = SimpleBooleanProperty(false)
  var connectedBctCount: Int? = 0

  override fun startSubscriptions() {
    super.startSubscriptions()
    bus.busFlow(BctAddress.DataPoints.NumberOfBcts).distinctUntilChanged().onEach {
      connectedBctCount = it
    }.launchIn(scope)

    permissionsService.hasPermission(Permission.PRODUCTION_CONFIGURATION_MANAGEMENT).onEach {
      withContext(javaFx) { mayUseConfigManagement.set(it) }
    }.launchIn(scope)

    permissionsService.hasPermission(Permission.PRODUCTION_PRODUCE_BIKE).onEach {
      withContext(javaFx) { mayProduceBike.set(it) }
    }.launchIn(scope)

    permissionsService.hasPermission(Permission.SERVICE_BCT).onEach {
      withContext(javaFx) { mayUseBct.set(it) }
    }.launchIn(scope)

    systemStateService.isLoggedIn.onEach {
      withContext(javaFx) { isLoggedIn.set(it) }
    }.launchIn(scope)

    systemStateService.isInOemWorkerMode.onEach {
      withContext(javaFx) { isInOemWorkerMode.set(it) }
    }.launchIn(scope)

    systemStateService.hasValidCertificate.onEach {
      withContext(javaFx) { hasValidCertificate.set(it) }
    }.launchIn(scope)
  }

}