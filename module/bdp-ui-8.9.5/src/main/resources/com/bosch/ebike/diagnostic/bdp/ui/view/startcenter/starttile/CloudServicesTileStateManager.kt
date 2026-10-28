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
import javafx.beans.binding.BooleanExpression
import javafx.beans.binding.StringBinding
import javafx.beans.property.SimpleBooleanProperty
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CloudServicesTileStateManager @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  uiParticipantMixin: UiParticipantMixin): AbstractStartTileStateManagerBase(bdPropertiesFactory, uiParticipantMixin) {
  private val cloudServicesTileTexts: CloudServicesTileTextProperties

  init {
    cloudServicesTileTexts = bdPropertiesFactory.createTextProperties(CloudServicesTileTextProperties::class.java)
    startTileProperty.headingProperty().bind(cloudServicesTileTexts.cloudServices())
    startTileProperty.iconProperty().set(BdIcon.CLOUD)
    startTileProperty.iconFillProperty().set(BdColor.TURQUOISE_TO_LIGHT_GREEN.get())
  }

  override fun updateTileContent(tileState: TileState?) {
    when (tileState) {
      TileState.LOGIN -> {
        doDeactivate.set(true)
        startTileProperty.descriptionProperty().bind(cloudServicesTileTexts.disabledReasonCloudServicesNotLoggedIn())
      }

      else -> {
        doDeactivate.set(false);
        startTileProperty.descriptionProperty().bind(getTileDescription());
      }
    }
  }

  override fun isVisible(): BooleanExpression {
    return SimpleBooleanProperty(true)
  }

  override suspend fun doUpdateTileState(state: States?) {
    updateTileState(getTileState(state))
  }

  private fun getTileState(states: States?): TileState {
    return when (states) {
      States.LOGGED_IN_OEM, States.LOGGED_IN_SP -> TileState.VISIBLE

      States.LOGGED_OUT_OEM, States.LOGIN_FAILED_OEM, States.OFFLINE_MODE_OEM, States.LOGGED_OUT_SP, States.LOGIN_FAILED_SP -> TileState.LOGIN

      else -> TileState.INVISIBLE
    }
  }

  override fun getTileDescription(): StringBinding {
    return cloudServicesTileTexts.cloudServicesDescr()
  }

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface CloudServicesTileTextProperties: TextProperties {
    fun cloudServices(): StringBinding
    fun cloudServicesDescr(): StringBinding
    fun disabledReasonCloudServicesNotLoggedIn(): StringBinding
  }
}