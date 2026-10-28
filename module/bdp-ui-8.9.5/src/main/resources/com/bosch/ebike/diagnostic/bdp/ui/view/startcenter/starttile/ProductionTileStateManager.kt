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
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductionTileStateManager @Inject constructor(bdPropertiesFactory: BdPropertiesFactory,
  uiParticipantMixin: UiParticipantMixin): AbstractDatabaseTileStateManager(bdPropertiesFactory, uiParticipantMixin) {
  private val productionTileTextProperties: ProductionTileTextProperties

  init {
    productionTileTextProperties = bdPropertiesFactory.createTextProperties(ProductionTileTextProperties::class.java)
    startTileProperty.headingProperty().bind(productionTileTextProperties.production())
    startTileProperty.iconProperty().set(BdIcon.INDUSTRY)
    startTileProperty.iconFillProperty().set(BdColor.FUCHSIA_TO_VIOLET.get())
  }

  override fun getTileDescription(): StringBinding {
    return productionTileTextProperties.productionDescr()
  }

  override fun isVisible(): BooleanExpression {
    return model.mayProduceBike
  }

  override fun disableIfDongleMissing() = true

  @Bundle(tag = "control", prefix = "StartTile")
  internal interface ProductionTileTextProperties: TextProperties {
    fun production(): StringBinding
    fun productionDescr(): StringBinding
  }
}