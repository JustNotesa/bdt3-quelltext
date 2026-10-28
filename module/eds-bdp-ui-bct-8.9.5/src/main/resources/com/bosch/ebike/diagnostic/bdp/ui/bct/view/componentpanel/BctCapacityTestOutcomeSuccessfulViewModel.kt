/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import com.bosch.ebike.diagnostic.common.common.util.decimalRound
import com.google.inject.Inject
import javafx.beans.binding.Bindings
import javafx.beans.binding.StringExpression
import javafx.beans.property.SimpleIntegerProperty
import java.math.RoundingMode

class BctCapacityTestOutcomeSuccessfulViewModel @Inject constructor(
  private val bctMeasurementModel: BctMeasurementModel, private val languageWrapper: LanguageWrapper): BdViewModel {

  @InjectTexts
  private lateinit var bctOverviewTexts: BctOverviewTexts

  val nominalCapacityProperty = SimpleIntegerProperty()
  val measuredCapacityProperty = SimpleIntegerProperty()
  val percentProperty = SimpleIntegerProperty()

  override fun init() {
    measuredCapacityProperty.bind(bctMeasurementModel.measuredCapacity)
    ListenerHandle.createReadableFor(bctMeasurementModel.calculatedPercentage) { newPercentage ->
      percentProperty.set((decimalRound(newPercentage.toDouble(), RoundingMode.HALF_DOWN) * 100).toInt())
    }.readAndSubscribe()
    ListenerHandle.createReadableFor(bctMeasurementModel.bbpDetails) { bbpDetails ->
      nominalCapacityProperty.set(bbpDetails.nominalCapacity ?: 0)
    }.readAndSubscribe()
  }

  override fun load() {
    bctMeasurementModel.startSubscriptions()
  }

  override fun unload() {
    bctMeasurementModel.stopSubscriptions()
  }

  fun getFormattedBctCapacityTestFinishedValue(): StringExpression? =
    BindingUtils.messageFormat(bctOverviewTexts.bctCapacityTestFinishedValue(),
      languageWrapper.selectedLanguageProperty(),
      BindingUtils.createMappedBinding(bctMeasurementModel.calculatedPercentage) {
        decimalRound(it.toDouble(), RoundingMode.HALF_DOWN)
      }, Bindings.concat(measuredCapacityProperty, UnitHint.WATT_HOURS.unitString), 1.0,
      Bindings.concat(nominalCapacityProperty, UnitHint.WATT_HOURS.unitString))
}