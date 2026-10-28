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
import javafx.beans.binding.BooleanExpression
import javafx.beans.binding.StringBinding
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConfigurationManagementTileStateManager @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  uiParticipantMixin: UiParticipantMixin): AbstractDatabaseTileStateManager(bdPropertiesFactory, uiParticipantMixin) {
  private val configurationManagementTileTextProperties: ConfigurationManagementTileTextProperties
  private var isVisibleProperty: BooleanProperty = SimpleBooleanProperty() // keep as field to prevent GC

  init {
    configurationManagementTileTextProperties = bdPropertiesFactory.createTextProperties(
      ConfigurationManagementTileTextProperties::class.java)
    startTileProperty.headingProperty().bind(configurationManagementTileTextProperties.configMgmt())
    startTileProperty.iconProperty().set(BdIcon.DIRECTORY)
    startTileProperty.iconFillProperty().set(BdColor.VIOLET_TO_DARK_BLUE.get())
  }

  override fun doInit() {
    super.doInit()
    isVisibleProperty.bind(model.mayUseConfigManagement.and(model.isInOemWorkerMode.not()))
  }

  override fun isVisible(): BooleanExpression {
    return isVisibleProperty
  }

  override fun getTileDescription(): StringBinding {
    return configurationManagementTileTextProperties.configMgmtDescr()
  }

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface ConfigurationManagementTileTextProperties: TextProperties {
    fun configMgmt(): StringBinding
    fun configMgmtDescr(): StringBinding
  }
}