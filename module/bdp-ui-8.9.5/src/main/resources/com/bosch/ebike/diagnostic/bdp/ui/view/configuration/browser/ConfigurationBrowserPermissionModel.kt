/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class)
class ConfigurationBrowserPermissionModel @Inject constructor(private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService): BdModel() {

  val mayTransferConfigurationToBike: BooleanProperty = SimpleBooleanProperty(false)
  val isDongleConnected: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.PRODUCTION_CONFIGURATION_TRANSFER)
      .onEach { withContext(javaFx) { mayTransferConfigurationToBike.value = it } }
      .launchIn(scope)

    systemStateService.hasValidCertificate
      .onEach { withContext(javaFx) { isDongleConnected.value = it } }
      .launchIn(scope)
  }

}