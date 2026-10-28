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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.style.BdColor
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.service.GenerationService
import javafx.beans.binding.StringBinding
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ServiceReportsTileStateManager @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  generationService: GenerationService, uiParticipantMixin: UiParticipantMixin, settings: Settings):
  AbstractBikeGenerationDependantTileStateManager(bdPropertiesFactory, generationService, uiParticipantMixin,
    settings) {
  private val serviceReportsTileTextProperties: ServiceReportsTileTextProperties

  init {
    serviceReportsTileTextProperties = bdPropertiesFactory.createTextProperties(
      ServiceReportsTileTextProperties::class.java)
    startTileProperty.headingProperty().bind(serviceReportsTileTextProperties.serviceReports())
    startTileProperty.iconProperty().set(BdIcon.WRENCH)
    startTileProperty.iconFillProperty().set(BdColor.LIGHT_BLUE_TO_TURQUOISE.get())
  }

  override fun doInit() {
    super.doInit()
    uiParticipantMixin.bus.busFlow(IdConflict.DataPoints.IsIdConflictPresent).onEach {
      doUpdateTileState()
    }.launchIn(scope)
  }

  override fun getTileDescription(): StringBinding {
    return serviceReportsTileTextProperties.serviceReportDescr()
  }

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface ServiceReportsTileTextProperties: TextProperties {
    fun serviceReports(): StringBinding
    fun serviceReportDescr(): StringBinding
  }
}