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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.Companion.MigrationNeeded
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileTextProperties
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.bus.InitDone
import com.bosch.ebike.diagnostic.common.bus.InitializationErrors
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import javafx.beans.binding.StringBinding
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

abstract class AbstractDatabaseTileStateManager(bdPropertiesFactory: BdPropertiesFactory,
  uiParticipantMixin: UiParticipantMixin): AbstractStartTileStateManagerBase(bdPropertiesFactory, uiParticipantMixin) {
  private val databaseTileTexts: DatabaseTileTextProperties
  private val startTileTextProperties: StartTileTextProperties

  init {
    databaseTileTexts = bdPropertiesFactory.createTextProperties(DatabaseTileTextProperties::class.java)
    startTileTextProperties = bdPropertiesFactory.createTextProperties(StartTileTextProperties::class.java)
  }

  override fun doInit() {
    super.doInit()
    uiParticipantMixin.bus.busFlow(InitDone(Database)).onEach { doUpdateTileState() }.launchIn(scope)
    uiParticipantMixin.bus.busFlow(InitializationErrors(Database)).onEach { doUpdateTileState() }.launchIn(scope)

    ListenerHandle.createReadableFor(model.hasValidCertificate) { _ ->
      scope.launch { doUpdateTileState() }
    }.readAndSubscribe()
  }

  private suspend fun doUpdateTileState() {
    updateTileState(getTileState(isDbInitDone(), readDatabaseInitializationErrors()))
  }

  override suspend fun doUpdateTileState(state: States?) {
    updateTileState(getTileState(isDbInitDone(), readDatabaseInitializationErrors()))
  }

  protected open fun disableIfDongleMissing() = false

  private fun getTileState(dbInitDone: Boolean, databaseInitErrors: List<ErrorResult>?): TileState {
    return if (!isVisible().get()) {
      TileState.INVISIBLE
    } else {
      if (disableIfDongleMissing() && !model.hasValidCertificate.get()) {
        TileState.MISSING_HSM
      } else if (!dbInitDone) {
        TileState.DATABASE_INITIALIZING
      } else if (databaseInitErrors?.isEmpty() == false) {
        if (databaseInitErrors[0] == MigrationNeeded) {
          TileState.DATABASE_MIGRATION_NEEDED
        } else {
          TileState.DATABASE_GENERAL_INITIALIZATION_ERROR
        }
      } else {
        TileState.VISIBLE
      }
    }
  }

  private fun isDbInitDone(): Boolean {
    return uiParticipantMixin.bus.read(InitDone(Database)) == true
  }


  private fun readDatabaseInitializationErrors(): List<ErrorResult> {
    return uiParticipantMixin.bus.read(InitializationErrors(Database)) ?: emptyList()
  }

  override fun updateTileContent(tileState: TileState?) {
    when (tileState) {
      TileState.DATABASE_INITIALIZING -> {
        doDeactivate.set(true)
        startTileProperty.descriptionProperty().bind(databaseTileTexts.disabledReasonDatabaseIsInitializing())
      }

      TileState.DATABASE_GENERAL_INITIALIZATION_ERROR, TileState.DATABASE_MIGRATION_NEEDED -> {
        doDeactivate.set(true)
        startTileProperty.descriptionProperty().bind(databaseTileTexts.disabledReasonDatabaseError())
      }

      TileState.MISSING_HSM -> {
        doDeactivate.set(true)
        startTileProperty
          .descriptionProperty()
          .bind(startTileTextProperties.disabledReasonProductionNoDongleConnected())
      }

      else -> {
        doDeactivate.set(false);
        startTileProperty.descriptionProperty().bind(getTileDescription());
      }
    }
  }

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface DatabaseTileTextProperties: TextProperties {
    fun disabledReasonDatabaseIsInitializing(): StringBinding
    fun disabledReasonDatabaseError(): StringBinding
  }
}
