/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileProperty
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileTextProperties
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.Initializable
import com.google.inject.Inject
import javafx.beans.binding.BooleanExpression
import javafx.beans.binding.StringBinding
import javafx.beans.property.SimpleBooleanProperty
import javafx.event.ActionEvent
import javafx.event.EventHandler
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory

@OptIn(FlowPreview::class)
abstract class AbstractStartTileStateManagerBase(val bdPropertiesFactory: BdPropertiesFactory,
  val uiParticipantMixin: UiParticipantMixin): AbstractUiService(), Initializable {

  companion object {
    private val LOGGER = LoggerFactory.getLogger(AbstractStartTileStateManagerBase::class.java)
  }

  @Inject
  lateinit var model: StartTileModel

  private val tileStateFlow = MutableStateFlow(TileState.INVISIBLE)
  private val startTileTextProperties = bdPropertiesFactory.createTextProperties(StartTileTextProperties::class.java)

  val startTileProperty = StartTileProperty()
  val doDeactivate = SimpleBooleanProperty(false)

  init {
    ListenerHandle.createReadableFor(doDeactivate) { isDeactivated ->
      if (isDeactivated) {
        startTileProperty.deactivationTextProperty().bind(startTileProperty.descriptionProperty())
      } else {
        startTileProperty.deactivationTextProperty().unbind()
        startTileProperty.deactivationTextProperty().set(null)
      }
    }.readAndSubscribe()
  }

  override fun doInit() {
    model.startSubscriptions()


    tileStateFlow.onEach { newTileState ->
      startTileProperty.tileState = newTileState
      updateDisabledButton(newTileState)
      if (newTileState == TileState.VISIBLE) {
        doDeactivate.set(false);
        startTileProperty.descriptionProperty().bind(getTileDescription());
      }
      updateTileContent(newTileState)
    }.launchIn(scope + javaFx)

    uiParticipantMixin.bus
      .busFlow(StateMachineAddress.DataPoints.CurrentState)
      .debounce(50)
      .distinctUntilChanged()
      .onEach {
        // Ignore LOGGED_IN, since it will be followed up by a more specific State e.g. LOGGED_IN_OEM
        if (it != States.LOGGED_IN) {
          doUpdateTileState(it)
        }
      }
      .launchIn(scope)

    ListenerHandle.createReadableFor(isVisible()) { _ ->
      val state = uiParticipantMixin.bus.read(StateMachineAddress.DataPoints.CurrentState)
      scope.launch { doUpdateTileState(state) }
    }.readAndSubscribe()
  }

  protected abstract suspend fun doUpdateTileState(state: States?)

  suspend fun updateTileState(tileState: TileState) {
    withContext(javaFx) { tileStateFlow.value = tileState }
  }

  abstract fun isVisible(): BooleanExpression
  abstract fun getTileDescription(): StringBinding
  protected abstract fun updateTileContent(tileState: TileState?)

  private suspend fun handleLogin(event: ActionEvent?) {
    // Trigger state machine, this should open the login popup again
    LOGGER.info("Login clicked on start center tile")
    withContext(javaFx) {
      uiParticipantMixin.bus.rpcSync(StateMachineAddress.Methods.DispatchEvent, Events.TRIGGER)
      event?.consume()
    }

  }

  private suspend fun updateDisabledButton(tileState: TileState?) {
    when (tileState) {
      TileState.LOGIN, TileState.LOGIN_BES2, TileState.LOGIN_BES2_DISABLED -> doUpdateDisabledButton(
        startTileTextProperties.disabledActionLogin(), BdIcon.MY_BRAND_FRAME,
        TileState.LOGIN_BES2_DISABLED == tileState) { event: ActionEvent? -> scope.launch { handleLogin(event) } }

      TileState.ANALYZE_CONNECTION_PROBLEM -> doUpdateDisabledButton(
        startTileTextProperties.disabledActionAnalyzeConnectionProblem(), BdIcon.CONNECTION_OFF, true, null)

      TileState.INTERNET_CONNECTION_PROBLEM -> doUpdateDisabledButton(
        startTileTextProperties.disabledActionCheckConnection(), BdIcon.KEYS, false, null)

      TileState.DATABASE_INITIALIZING -> doUpdateDisabledButton(startTileTextProperties.disabledActionPleaseWait(),
        BdIcon.INFO_I, true, null)

      TileState.DATABASE_GENERAL_INITIALIZATION_ERROR, TileState.DATABASE_MIGRATION_NEEDED -> doUpdateDisabledButton(
        startTileTextProperties.disabledActionDatabaseProblem(), BdIcon.ALERT_WARNING, true, null)

      TileState.ANALYZE_BCT_CONNECTION_PROBLEM -> doUpdateDisabledButton(
        startTileTextProperties.disabledActionAnalyzeBctConnectionProblem(), BdIcon.CONNECTION_OFF, true, null)

      TileState.MISSING_HSM -> doUpdateDisabledButton(
        startTileTextProperties.disabledReasonProductionNoDongleConnected(), BdIcon.LOCK_CLOSED, true, null)

      else -> {
        withContext(javaFx) {
          startTileProperty.btnDisabledActionProperty.visibleProperty().set(false)
          startTileProperty.btnDisabledActionProperty.managedProperty().set(false)
        }
      }
    }
  }

  private suspend fun doUpdateDisabledButton(buttonLabelText: StringBinding, disabledButtonIcon: BdIcon,
    isButtonDisabled: Boolean, disabledActionButtonEvent: EventHandler<ActionEvent>?) {
    withContext(javaFx) {
      startTileProperty.btnDisabledActionProperty.labelTextProperty().bind(buttonLabelText)
      startTileProperty.btnDisabledActionProperty.icon = disabledButtonIcon
      startTileProperty.btnDisabledActionProperty.isDisable = isButtonDisabled
      startTileProperty.btnDisabledActionProperty.onAction = disabledActionButtonEvent
      startTileProperty.btnDisabledActionProperty.visibleProperty().set(true)
      startTileProperty.btnDisabledActionProperty.managedProperty().set(true)
    }
  }

}