/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.binding.BooleanExpression
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class ConflictModel @Inject constructor(private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService): BdModel() {

  private val mayResolveSystemIdConflict: BooleanProperty = SimpleBooleanProperty(false)
  private val isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SERVICE_SYSTEM_ID_CONFLICT)
      .onEach { withContext(javaFx) { mayResolveSystemIdConflict.value = it } }
      .launchIn(scope)

    systemStateService.isLoggedIn.onEach {
      withContext(javaFx) { isLoggedIn.value = it }
    }.launchIn(scope)
  }

  fun mayResolveIdConflict(): BooleanExpression = mayResolveSystemIdConflict
  fun isLoggedIn(): BooleanExpression = isLoggedIn
}