/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.util.translation

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.google.inject.Inject
import javafx.beans.binding.StringBinding

class BooleanTextTranslator @Inject constructor(val propertiesFactory: BdPropertiesFactory) {
  private val sharedProperties: TxtProperties = propertiesFactory.createTextProperties(
    TxtProperties::class.java)

  fun translate(value: BooleanText): StringBinding {
    return when (value) {
      BooleanText.YES -> sharedProperties.yes()
      BooleanText.NO -> sharedProperties.no()
      BooleanText.ENABLED -> sharedProperties.enabled()
      BooleanText.DISABLED -> sharedProperties.disabled()
      BooleanText.AVAILABLE -> sharedProperties.available()
      BooleanText.NOT_AVAILABLE -> sharedProperties.notAvailable()
      BooleanText.ACTIVE -> sharedProperties.active()
      BooleanText.INACTIVE -> sharedProperties.inactive()
      BooleanText.OK -> sharedProperties.ok()
      BooleanText.NOT_OK -> sharedProperties.notOk()
    }
  }
}