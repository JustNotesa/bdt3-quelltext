/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class TicketingModel @Inject constructor(private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService): BdModel() {

  val mayCreateServiceCase: BooleanProperty = SimpleBooleanProperty(false)
  val mayUpdateServiceCase: BooleanProperty = SimpleBooleanProperty(false)
  val mayViewServiceCasesLink: BooleanProperty = SimpleBooleanProperty(false)
  val mayUseServiceScreenShare: BooleanProperty = SimpleBooleanProperty(false)
  val isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)
  val isInWorkerMode: BooleanProperty = SimpleBooleanProperty(false)
  val isIbd: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SERVICE_SERVICE_CASE_CREATE)
      .onEach { withContext(javaFx) { mayCreateServiceCase.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SERVICE_CASE_UPDATE)
      .onEach { withContext(javaFx) { mayUpdateServiceCase.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SERVICE_CASE_OVERVIEW)
      .onEach { withContext(javaFx) { mayViewServiceCasesLink.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SCREEN_SHARE)
      .onEach { withContext(javaFx) { mayUseServiceScreenShare.value = it } }
      .launchIn(scope)
    systemStateService.currentContext.onEach {
      withContext(javaFx) { isIbd.value = it == Context.IBD }
    }.launchIn(scope)
    systemStateService.isLoggedIn.onEach {
      withContext(javaFx) { isLoggedIn.value = it }
    }.launchIn(scope)
    systemStateService.isInOemWorkerMode.onEach {
      withContext(javaFx) { isInWorkerMode.value = it }
    }.launchIn(scope)
  }

}