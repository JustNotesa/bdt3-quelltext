/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.profile.login

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.binding.BooleanExpression
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class LoginStateModel @Inject constructor(
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
  private val bus: Bus,
): BdModel() {
  val isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)

  val mayUseGeneralProfile: BooleanProperty = SimpleBooleanProperty(false)
  val isInOemWorkerModeProperty: BooleanProperty = SimpleBooleanProperty(false)
  val isIbd: BooleanProperty = SimpleBooleanProperty(false)
  lateinit var profileAddressFlow: Flow<UserProfileData?>
  lateinit var userNameFlow: Flow<String?>
  var profileAdressProperty: ObjectProperty<UserProfileData?> = SimpleObjectProperty()
  var userNameProperty: ObjectProperty<String?> = SimpleObjectProperty()
  override fun startSubscriptions() {
    super.startSubscriptions()

    systemStateService.isLoggedIn.onEach {
      withContext(javaFx) {
        isLoggedIn.value = it
      }
    }.launchIn(scope)

    systemStateService.currentContext.onEach { context ->
      withContext(javaFx) {
        isIbd.value = context == Context.IBD
      }
    }.launchIn(scope)

    systemStateService.isInOemWorkerMode.onEach {
      withContext(javaFx) {
        isInOemWorkerModeProperty.value = it
      }
    }.launchIn(scope)

    profileAddressFlow = bus.busFlow(ProfileAddress.DataPoints.Profile)
    profileAddressFlow.onEach {
      withContext(javaFx) {
        profileAdressProperty.value = it
      }
    }.launchIn(scope)

    userNameFlow = bus.busFlow(UserAddress.DataPoints.UserName)
    userNameFlow.onEach {
      withContext(javaFx) {
        userNameProperty.value = it
      }
    }.launchIn(scope)

    permissionsService.hasPermission(Permission.GENERAL_PROFILE).onEach {
      withContext(javaFx) {
        mayUseGeneralProfile.value = it
      }
    }.launchIn(scope)

  }

  fun isOnlineIbd(): BooleanExpression = isIbd.and(isLoggedIn)
  fun mayViewOrEdit(): BooleanExpression {
    return isOnlineIbd().and(mayUseGeneralProfile)
  }

  fun readProfileData(): UserProfileData? {
    return profileAdressProperty.get()
  }

  fun readUserName(): String? {
    return userNameProperty.get()
  }
}