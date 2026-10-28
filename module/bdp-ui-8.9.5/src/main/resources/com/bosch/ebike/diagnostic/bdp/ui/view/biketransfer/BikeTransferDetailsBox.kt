/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer

import com.bosch.ebike.diagnostic.base.ui.control.BdText
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.value.ChangeListener
import javafx.geometry.Insets
import javafx.scene.layout.VBox
import org.slf4j.LoggerFactory

class BikeTransferDetailsBox: VBox() {

  companion object {
    const val HEADING_STYLECLASS = "bd-bike-transfer-view--details-heading"
    const val DETAIL_DESCRIPTION_STYLECLASS = "bd-bike-transfer-view--detail-description"
    const val DETAIL_VALUE_STYLECLASS = "bd-bike-transfer-view--details-value"
    const val DETAIL_VALUE_FONT_STYLECLASS = "bd-font-weight--bold"

    private val LOGGER = LoggerFactory.getLogger(BikeTransferDetailsBox::class.java)
  }

  val bikeTransferDetailsProperty: ObjectProperty<BikeTransferDetails> = SimpleObjectProperty<BikeTransferDetails>()

  init {
    bikeTransferDetailsProperty.addListener(ChangeListener { _, _, newValue -> updateDetails(newValue) })
  }

  private fun updateDetails(transferDetails: BikeTransferDetails?) {
    this.children.clear()
    if (transferDetails == null) {
      LOGGER.warn("Bike transfer detail data is null")
      return
    }
    LOGGER.debug("Show bike transfer update data $transferDetails")
    val heading = BdText()
    heading.textProperty().bind(transferDetails.heading())
    setMargin(heading, Insets(20.0, 0.0, 0.0, 15.0))
    heading.styleClass.add(HEADING_STYLECLASS)
    this.getChildren().add(heading)
    for (detail in transferDetails.details()) {
      val description = BdText()
      description.textProperty().bind(detail.description())
      setMargin(description, Insets(15.0, 0.0, 0.0, 15.0))
      description.styleClass.add(DETAIL_DESCRIPTION_STYLECLASS)
      this.children.add(description)
      val value = BdText()
      value.textProperty().bind(detail.value())
      setMargin(value, Insets(0.0, 0.0, 0.0, 15.0))
      value.styleClass.add(DETAIL_VALUE_STYLECLASS)
      value.styleClass.add(DETAIL_VALUE_FONT_STYLECLASS)
      this.children.add(value)
    }
  }

}