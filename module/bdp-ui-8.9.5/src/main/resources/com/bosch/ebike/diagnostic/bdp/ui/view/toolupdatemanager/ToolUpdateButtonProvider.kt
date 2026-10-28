/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.Menu
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButtonFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.menu.ToolUpdateManagerMetaNavigationButtonView
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.binding.StringBinding
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import java.util.function.Supplier

@Bundle(tag = "diagnostic", prefix = "LoginStateView")
interface ToolUpdateTexts: TextProperties {
  fun youAreNotLoggedIn(): StringBinding
}

class ToolUpdateButtonProvider @Inject constructor(
  private val menuButtonFactory: BdMenuButtonFactory,
  private val menu: Menu,
  private val viewLoader: BdFluentViewLoader,
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
): AbstractUiService(listOf(permissionsService, systemStateService)) {

  val TOOL_UPDATE_META_BUTTON_SORT_ORDER = 5

  @InjectTexts
  private lateinit var toolUpdateTexts: ToolUpdateTexts

  private val mayUpdateBdp = SimpleBooleanProperty(true)
  private val isLoggedIn = SimpleBooleanProperty(true)

  @Inject
  override fun doInit() {
    permissionsService
      .hasPermission(Permission.GENERAL_BDP_UPDATE)
      .onEach { withContext(javaFx) { mayUpdateBdp.value = it } }
      .launchIn(scope)
    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedIn.value = it } }.launchIn(scope)
  }

  fun createUpdateButton(popupSupplier: Supplier<BdPopupControl<Void>>) {
    val viewTuple = viewLoader.load(ToolUpdateManagerMetaNavigationButtonView::class.java)
    viewTuple.viewModel.setToolUpdateManagerPopupSupplier(popupSupplier)
    val visibilityBinding = mayUpdateBdp.and(viewTuple.viewModel.isAnyIconVisible)

    val updateButton = menuButtonFactory.createButton(MenuItem.TOOL_UPDATE, TOOL_UPDATE_META_BUTTON_SORT_ORDER,
      ToolUpdateManagerStarter.BTN_TOOL_UPDATE, null, null, visibilityBinding)
    updateButton.graphicProperty().value = viewTuple.view

    ListenerHandle.createReadableFor(isLoggedIn) { loggedIn ->
      if (!loggedIn) {
        updateButton.deactivationTextProperty().bind(toolUpdateTexts.youAreNotLoggedIn())
      } else {
        updateButton.deactivationTextProperty().unbind()
        updateButton.deactivationTextProperty().value = null
      }
    }.readAndSubscribe()

    menu.addMetaNavigationItem(updateButton)
  }
}