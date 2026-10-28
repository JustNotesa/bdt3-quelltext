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

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.style.BdColor
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.service.GenerationService
import javafx.beans.binding.StringBinding
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DiagnosticTileStateManager @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  generationService: GenerationService, uiParticipantMixin: UiParticipantMixin, settings: Settings):
  AbstractBikeGenerationDependantTileStateManager(bdPropertiesFactory, generationService, uiParticipantMixin,
    settings) {
  private val diagnosticTileTextProperties: DiagnosticTileTextProperties

  init {
    diagnosticTileTextProperties = bdPropertiesFactory.createTextProperties(DiagnosticTileTextProperties::class.java)
    startTileProperty.headingProperty().bind(diagnosticTileTextProperties.diagnostic())
    startTileProperty.iconProperty().set(BdIcon.HEALTH)
    startTileProperty.iconFillProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE.get())
  }

  override fun getTileDescription(): StringBinding {
    return diagnosticTileTextProperties.diagnosticDescr()
  }

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface DiagnosticTileTextProperties: TextProperties {
    fun diagnostic(): StringBinding
    fun diagnosticDescr(): StringBinding
  }
}