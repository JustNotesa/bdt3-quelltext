package com.bosch.ebike.diagnostic.bdp.ui.bct.view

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
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BctOverviewModel @Inject constructor(
  val permissionsService: PermissionsService,
  private val bctRunnable: BctRunnable,
  private val systemStateService: SystemStateService,
): BdModel() {

  val mayCreateServiceCase: BooleanProperty = SimpleBooleanProperty(false)
  val mayUpdateServiceCase: BooleanProperty = SimpleBooleanProperty(false)
  val isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)
  val isContextSp: BooleanProperty = SimpleBooleanProperty(false)
  val isContextIbd: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_CREATE).onEach {
      withContext(javaFx) { mayCreateServiceCase.value = it }
    }.launchIn(scope)
    permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_UPDATE).onEach {
      withContext(javaFx) { mayUpdateServiceCase.value = it }
    }.launchIn(scope)
    systemStateService.isLoggedIn.onEach {
      withContext(javaFx) { isLoggedIn.value = it }
    }.launchIn(scope)
    systemStateService.currentContext.onEach {
      withContext(javaFx) {
        isContextSp.value = it == Context.SP
        isContextIbd.value = it == Context.IBD
      }
    }.launchIn(scope)

  }

  fun createServiceCase() {
    scope.launch {
      bctRunnable.createServiceCase()
    }
  }

  fun updateServiceCase() {
    scope.launch {
      bctRunnable.updateServiceCase()
    }
  }
}