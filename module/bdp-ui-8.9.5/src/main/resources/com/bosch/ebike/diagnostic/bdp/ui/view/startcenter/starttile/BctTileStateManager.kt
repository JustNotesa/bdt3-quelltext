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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.control.starttile.TileState
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.style.BdColor
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import javafx.beans.binding.BooleanExpression
import javafx.beans.binding.StringBinding
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BctTileStateManager @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  uiParticipantMixin: UiParticipantMixin): AbstractStartTileStateManagerBase(bdPropertiesFactory, uiParticipantMixin) {
  private val bctTileTexts: BctTileTextProperties
  private var isVisibleProperty: BooleanProperty = SimpleBooleanProperty() // keep as field to prevent GC

  init {
    bctTileTexts = bdPropertiesFactory.createTextProperties(BctTileTextProperties::class.java)
    startTileProperty.headingProperty().bind(bctTileTexts.bct())
    startTileProperty.setIcon(BdIcon.BCT_SYMBOL)
    startTileProperty.iconFillProperty().set(BdColor.LIGHT_GREEN_TO_DARK_GREEN.get())
  }

  override fun doInit() {
    super.doInit()
    isVisibleProperty.bind(model.mayUseBct.and(model.isInOemWorkerMode.not()))

    uiParticipantMixin.bus.busFlow(BctAddress.DataPoints.NumberOfBcts).onEach {
      doUpdateTileState(it)
    }.launchIn(scope)
  }

  override fun updateTileContent(tileState: TileState?) {
    when (tileState) {
      TileState.ANALYZE_BCT_CONNECTION_PROBLEM -> {
        doDeactivate.set(true)
        startTileProperty.descriptionProperty().bind(bctTileTexts.disabledReasonBctNoBctConnected())
      }

      else -> {
        doDeactivate.set(false);
        startTileProperty.descriptionProperty().bind(getTileDescription());
      }
    }
  }

  override fun getTileDescription(): StringBinding {
    return bctTileTexts.bctDescr()
  }

  private suspend fun doUpdateTileState() {
    updateTileState(getTileState(uiParticipantMixin.bus.read(BctAddress.DataPoints.NumberOfBcts)))
  }

  override suspend fun doUpdateTileState(state: States?) {
    updateTileState(getTileState(uiParticipantMixin.bus.read(BctAddress.DataPoints.NumberOfBcts)))
  }

  private suspend fun doUpdateTileState(numberOfBcts: Int?) {
    updateTileState(getTileState(numberOfBcts))
  }

  private fun getTileState(bctConnectedCount: Int?): TileState {
    return if (isVisible().not().get()) {
      TileState.INVISIBLE
    } else if (bctConnectedCount == 1) {
      TileState.VISIBLE
    } else {
      TileState.ANALYZE_BCT_CONNECTION_PROBLEM
    }
  }

  override fun isVisible(): BooleanExpression {
    return isVisibleProperty
  }

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface BctTileTextProperties: TextProperties {
    fun bct(): StringBinding
    fun bctDescr(): StringBinding
    fun disabledReasonBctNoBctConnected(): StringBinding
  }
}