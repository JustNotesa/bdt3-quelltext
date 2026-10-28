/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.factory

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.CreateNewServiceCaseAction
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.EditServiceCaseServicePartnerAction
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import com.google.inject.Singleton
import javafx.beans.binding.Bindings
import javafx.beans.binding.StringBinding
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.value.ObservableBooleanValue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import java.lang.Boolean.FALSE


@Singleton
class TicketingFactory @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  val permissionsService: PermissionsService, val systemStateService: SystemStateService):
  AbstractUiService(listOf(permissionsService, systemStateService)) {

  companion object {
    /**
     * Node Id's
     */
    const val BTN_CREATE_SERVICE_CASE = "btnCreateServiceCase"

    const val BTN_EDIT_SERVICE_CASE = "btnEditServiceCase"
  }

  @Bundle(tag = "diagnostic", prefix = "DiagnosticOverviewViewModel")
  interface DiagnosticOverviewSharedTexts: TextProperties {
    fun txtNotLoggedIn(): StringBinding
  }

  private val sharedTextProperties: TxtProperties
  private val diagtextProperties: DiagnosticOverviewSharedTexts

  private val mayCreateServiceCases = SimpleBooleanProperty(false)
  private val mayUpdateServiceCases = SimpleBooleanProperty(false)
  private val isLoggedIn = SimpleBooleanProperty(false)
  private val isContextSp = SimpleBooleanProperty(false)
  private val isContextIbd = SimpleBooleanProperty(false)

  @Inject
  private lateinit var newServiceCaseAction: CreateNewServiceCaseAction

  @Inject
  private lateinit var editServiceCaseServicePartnerAction: EditServiceCaseServicePartnerAction

  @Inject
  private lateinit var languageWrapper: LanguageWrapper

  init {
    sharedTextProperties = bdPropertiesFactory.createTextProperties(TxtProperties::class.java)
    diagtextProperties = bdPropertiesFactory.createTextProperties(DiagnosticOverviewSharedTexts::class.java)
  }

  override fun doInit() {

    permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_CREATE).onEach {
      withContext(javaFx) { mayCreateServiceCases.value = it }
    }.launchIn(scope)
    permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_UPDATE).onEach {
      withContext(javaFx) { mayUpdateServiceCases.value = it }
    }.launchIn(scope)
    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedIn.value = it } }.launchIn(scope)
    systemStateService.currentContext.onEach {
      withContext(javaFx) {
        isContextSp.value = it == Context.SP
        isContextIbd.value = it == Context.IBD
      }
    }.launchIn(scope)

  }


  /**
   * initializes the given [BdButtonProperty] `newServiceCase` with the defaults for create a new service case. <br></br>
   * Sets:
   *  * background to secondary
   *  * icon
   *  * button type to tertiary
   *  * action
   *  * id
   *
   * Bindings:
   *  * text
   *  * deactivation text
   *  * visibility
   *  * managed
   *
   * @param newServiceCase property to be initialized
   */
  fun initNewServiceCaseButtonPropertyForActionBar(newServiceCase: BdButtonProperty) {
    initCreateServiceCaseButtonProperty(newServiceCase, isLoggedIn, isContextIbd)
    newServiceCase.iconProperty().set(BdIcon.DOCUMENT_ADD)
    newServiceCase.labelTextProperty().bind(sharedTextProperties.createNewServiceCase())
    newServiceCase.onAction = EventHandler { _: ActionEvent? -> newServiceCaseAction.action() }
    newServiceCase.idProperty().set(BTN_CREATE_SERVICE_CASE)
    newServiceCase.disableProperty().bind(isContextIbd.not())
    newServiceCase.visibleProperty().bind(mayCreateServiceCases)
    newServiceCase.managedProperty().bind(mayCreateServiceCases)
  }

  /**
   * initializes the given [BdButtonProperty] `editServiceCase` with the defaults for edit a service case. <br></br>
   * Sets:
   *  * background to secondary
   *  * icon
   *  * button type to tertiary
   *  * action
   *  * id
   *
   * Bindings:
   *  * text
   *  * deactivation text
   *  * visibility
   *  * managed
   *
   *
   * @param editServiceCase property to be initialized
   */
  fun initEditServiceCaseButtonPropertyForActionBar(editServiceCase: BdButtonProperty) {
    initEditServiceCaseButtonProperty(editServiceCase, isLoggedIn)
    editServiceCase.iconProperty().set(BdIcon.DOCUMENT_EDIT)
    editServiceCase.labelTextProperty().bind(sharedTextProperties.editServiceCase())
    editServiceCase.onAction = EventHandler { _: ActionEvent? -> editServiceCaseServicePartnerAction.action() }
    editServiceCase.idProperty().set(BTN_EDIT_SERVICE_CASE)
    editServiceCase.visibleProperty().bind(mayUpdateServiceCases.and(isContextSp))
    editServiceCase.managedProperty().bind(mayUpdateServiceCases.and(isContextSp))
  }

  private fun initCreateServiceCaseButtonProperty(bdButtonProperty: BdButtonProperty,
    isLoggedIn: ObservableBooleanValue, isContextIbd: ObservableBooleanValue) {

    val deactivationTextProperty = Bindings.createStringBinding({
      if (FALSE.equals(isContextIbd.get())) {
        sharedTextProperties.notAvailable().get()
      } else if (FALSE.equals(isLoggedIn.get())) {
        diagtextProperties.txtNotLoggedIn().get()
      } else {
        null
      }
    }, isLoggedIn, isContextIbd, languageWrapper.selectedLanguageProperty())

    initCommonServiceCaseButtonProperty(bdButtonProperty, deactivationTextProperty)
  }

  private fun initEditServiceCaseButtonProperty(bdButtonProperty: BdButtonProperty,
    isLoggedIn: ObservableBooleanValue) {
    val deactivationTextProperty = Bindings.createStringBinding({
      if (FALSE.equals(isLoggedIn.get())) {
        diagtextProperties.txtNotLoggedIn().get()
      } else {
        null
      }
    }, isLoggedIn, languageWrapper.selectedLanguageProperty())

    initCommonServiceCaseButtonProperty(bdButtonProperty, deactivationTextProperty)
  }

  private fun initCommonServiceCaseButtonProperty(bdButtonProperty: BdButtonProperty,
    deactivationTextProperty: StringBinding) {
    bdButtonProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY)
    bdButtonProperty.typeProperty().set(BdButtonBase.ButtonType.TERTIARY)
    bdButtonProperty.managedProperty().bind(bdButtonProperty.visibleProperty())
    bdButtonProperty.deactivationTextProperty().bind(deactivationTextProperty)
  }
}