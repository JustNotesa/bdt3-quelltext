/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.timesync

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus

class TimeSynchronizationModel @Inject constructor(
  private val permissionsService: PermissionsService,
): BdModel() {
  val maySynchronizeTime: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.GENERAL_TIME_SYNC)
      .onEach { maySynchronizeTime.value = it }
      .launchIn(scope + javaFx)
  }
}