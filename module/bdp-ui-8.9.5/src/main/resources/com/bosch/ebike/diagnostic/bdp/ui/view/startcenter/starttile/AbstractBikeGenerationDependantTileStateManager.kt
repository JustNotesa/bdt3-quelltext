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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb.Bes2BikeConnectionState
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.service.GenerationService
import javafx.beans.binding.BooleanExpression
import javafx.beans.binding.StringBinding
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@OptIn(FlowPreview::class)
abstract class AbstractBikeGenerationDependantTileStateManager constructor(bdPropertiesFactory: BdPropertiesFactory,
  private val generationService: GenerationService, uiParticipantMixin: UiParticipantMixin,
  private val settings: Settings): AbstractStartTileStateManagerBase(bdPropertiesFactory, uiParticipantMixin) {

  private var bes2Pid: Short? = null
  private val bikeGenerationStartTileTexts: BikeGenerationStartTileTextProperties

  init {
    bikeGenerationStartTileTexts = bdPropertiesFactory.createTextProperties(
      BikeGenerationStartTileTextProperties::class.java)
  }

  override fun doInit() {
    super.doInit()
    // Workaround because BikeGeneration service does not deliver value BES2 for connected but offline bike
    uiParticipantMixin.bus.busFlow(Bes2BikeConnectionState.DataPoints.Bes2Pid).onEach {
      bes2Pid = it
      doUpdateTileState()
    }.launchIn(scope)

    //read - to trigger initialization of current state
    generationService.generation.onEach {
      doUpdateTileState(it)
    }.launchIn(scope)
  }


  override fun updateTileContent(tileState: TileState?) {
    when (tileState) {
      TileState.LOGIN_BES2, TileState.LOGIN_BES2_DISABLED -> {
        doDeactivate.set(true)
        startTileProperty.descriptionProperty().bind(bikeGenerationStartTileTexts.disabledReasonBes2NotLoggedIn())
      }

      TileState.LOGIN -> {
        doDeactivate.set(false)
        startTileProperty.descriptionProperty().bind(bikeGenerationStartTileTexts.disabledReasonDiagnosticNotLoggedIn())
      }

      TileState.ANALYZE_CONNECTION_PROBLEM -> {
        doDeactivate.set(true)
        startTileProperty
          .descriptionProperty()
          .bind(bikeGenerationStartTileTexts.disabledReasonDiagnosticNoEbikeConnected())
      }

      TileState.INTERNET_CONNECTION_PROBLEM -> {
        doDeactivate.set(true)
        startTileProperty
          .descriptionProperty()
          .bind(bikeGenerationStartTileTexts.disabledReasonDiagnosticNoInternetConnection())
      }

      else -> {
        doDeactivate.set(false);
        startTileProperty.descriptionProperty().bind(getTileDescription());
      }
    }
  }

  fun getTileState(bikeGeneration: BikeGeneration, state: States?): TileState {
    return when (state) {
      // @formatter:off
      States.LOGGED_IN_IBD,
      States.LOGGED_OUT_IBD,
      States.LOGIN_FAILED_IBD,
      States.OFFLINE_MODE_IBD -> handleIbdState(state, getBikeGenerationFilteredByFeatureFlag(bikeGeneration))

      States.LOGGED_IN_OEM,
      States.LOGGED_OUT_OEM,
      States.LOGIN_FAILED_OEM,
      States.OFFLINE_MODE_OEM,
      States.LOGGED_IN_SP,
      States.LOGGED_OUT_SP,
      States.LOGIN_FAILED_SP -> handleOemAdminAndSpState(state,
        getBikeGenerationFilteredByFeatureFlag(bikeGeneration))

      States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE,
      States.OFFLINE_MODE_WORKER,
      States.LOGGED_IN_OEM_WORKER -> handleOemWorkerState(state,
        getBikeGenerationFilteredByFeatureFlag(bikeGeneration))

      // @formatter:on
      else -> TileState.INVISIBLE
    }
  }

  private fun handleIbdState(states: States, bikeGeneration: BikeGeneration): TileState {
    return when (states to bikeGeneration) {
      States.LOGGED_IN_IBD to BikeGeneration.BES2 -> TileState.VISIBLE
      States.LOGGED_IN_IBD to BikeGeneration.BES3 -> TileState.VISIBLE
      States.LOGGED_OUT_IBD to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.LOGGED_OUT_IBD to BikeGeneration.NONE -> bes2Workaround()

      States.LOGGED_OUT_IBD to BikeGeneration.BES3 -> TileState.LOGIN
      States.LOGIN_FAILED_IBD to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.LOGIN_FAILED_IBD to BikeGeneration.NONE -> bes2Workaround()

      States.LOGIN_FAILED_IBD to BikeGeneration.BES3 -> TileState.LOGIN
      States.OFFLINE_MODE_IBD to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.OFFLINE_MODE_IBD to BikeGeneration.NONE -> bes2Workaround()

      States.OFFLINE_MODE_IBD to BikeGeneration.BES3 -> TileState.LOGIN

      else -> getConnectionProblemState(bikeGeneration)
    }
  }

  private fun handleOemAdminAndSpState(states: States, bikeGeneration: BikeGeneration): TileState {
    return when (states to bikeGeneration) {
      States.LOGGED_IN_OEM to BikeGeneration.BES3 -> TileState.VISIBLE
      States.LOGGED_OUT_OEM to BikeGeneration.BES3 -> TileState.VISIBLE
      States.LOGIN_FAILED_OEM to BikeGeneration.BES3 -> TileState.VISIBLE
      States.OFFLINE_MODE_OEM to BikeGeneration.BES3 -> TileState.VISIBLE

      States.LOGGED_IN_OEM to BikeGeneration.BES2 -> TileState.VISIBLE

      States.LOGGED_OUT_OEM to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.LOGGED_OUT_OEM to BikeGeneration.NONE -> bes2Workaround()

      States.LOGIN_FAILED_OEM to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.LOGIN_FAILED_OEM to BikeGeneration.NONE -> bes2Workaround()

      States.OFFLINE_MODE_OEM to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.OFFLINE_MODE_OEM to BikeGeneration.NONE -> bes2Workaround()

      States.LOGGED_IN_SP to BikeGeneration.BES2 -> TileState.VISIBLE
      States.LOGGED_IN_SP to BikeGeneration.BES3 -> TileState.VISIBLE

      States.LOGGED_OUT_SP to BikeGeneration.BES3 -> TileState.VISIBLE
      States.LOGGED_OUT_SP to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.LOGGED_OUT_SP to BikeGeneration.NONE -> bes2Workaround()
      States.LOGIN_FAILED_SP to BikeGeneration.BES3 -> TileState.VISIBLE
      States.LOGIN_FAILED_SP to BikeGeneration.BES2 -> TileState.LOGIN_BES2
      States.LOGIN_FAILED_SP to BikeGeneration.NONE -> bes2Workaround()

      else -> getConnectionProblemState(bikeGeneration)
    }
  }

  private fun handleOemWorkerState(states: States, bikeGeneration: BikeGeneration): TileState {
    if (!settings[Setting.DiagnosticTileEnabledForWorker]) {
      return TileState.INVISIBLE
    } else {
      return when (states to bikeGeneration) {
        States.LOGGED_IN_OEM_WORKER to BikeGeneration.BES2 -> TileState.VISIBLE
        States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE to BikeGeneration.BES2 -> TileState.LOGIN_BES2_DISABLED
        States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE to BikeGeneration.NONE -> bes2DisabledWorkaround()

        States.OFFLINE_MODE_WORKER to BikeGeneration.BES2 -> TileState.LOGIN_BES2_DISABLED
        States.OFFLINE_MODE_WORKER to BikeGeneration.NONE -> bes2DisabledWorkaround()

        States.LOGGED_IN_OEM_WORKER to BikeGeneration.BES3 -> TileState.VISIBLE
        States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE to BikeGeneration.BES3 -> TileState.VISIBLE
        States.OFFLINE_MODE_WORKER to BikeGeneration.BES3 -> TileState.VISIBLE

        else -> getConnectionProblemState(bikeGeneration)
      }
    }
  }

  private fun bes2Workaround(): TileState {
    return if (null != bes2Pid && settings[Setting.NativeBes2Diagnosis]) {
      TileState.LOGIN_BES2
    } else {
      TileState.ANALYZE_CONNECTION_PROBLEM
    }
  }

  private fun bes2DisabledWorkaround(): TileState {
    return if (null != bes2Pid && settings[Setting.NativeBes2Diagnosis]) {
      TileState.LOGIN_BES2_DISABLED
    } else {
      TileState.ANALYZE_CONNECTION_PROBLEM
    }
  }

  private fun getConnectionProblemState(bikeGeneration: BikeGeneration) =
    if (bikeGeneration !in listOf(BikeGeneration.BES2, BikeGeneration.BES3)) {
      TileState.ANALYZE_CONNECTION_PROBLEM
    } else {
      TileState.INVISIBLE
    }

  private fun getBikeGenerationFilteredByFeatureFlag(bikeGeneration: BikeGeneration): BikeGeneration {
    return when (bikeGeneration) {
      BikeGeneration.BES2 -> if (settings[Setting.NativeBes2Diagnosis]) {
        BikeGeneration.BES2
      } else {
        BikeGeneration.NONE
      }

      else -> bikeGeneration
    }
  }

  private suspend fun doUpdateTileState(bikeGeneration: BikeGeneration,
    state: States? = uiParticipantMixin.bus.read(StateMachineAddress.DataPoints.CurrentState)) {
    updateTileState(getTileState(bikeGeneration, state))
  }

  protected suspend fun doUpdateTileState() {
    doUpdateTileState(generationService.generation.value)
  }

  override suspend fun doUpdateTileState(state: States?) {
    doUpdateTileState(generationService.generation.value, state)
  }

  override fun isVisible(): BooleanExpression {
    return SimpleBooleanProperty(true)
  }

  @Bundle(tag = "control", prefix = "StartTile")
  interface BikeGenerationStartTileTextProperties: TextProperties {

    fun disabledReasonBes2NotLoggedIn(): StringBinding

    fun disabledReasonDiagnosticNotLoggedIn(): StringBinding

    fun disabledReasonDiagnosticNoEbikeConnected(): StringBinding

    fun disabledReasonDiagnosticNoInternetConnection(): StringBinding

  }
}