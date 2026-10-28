/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.BooleanTextTranslator
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.TemperatureUnitWrapper
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import com.vdurmont.semver4j.Semver
import javafx.beans.binding.StringBinding
import java.math.RoundingMode
import javax.inject.Inject

/**
 * Responsible for formatting of details, i.e. formatting of [BdDetailInfo] i.e. [HardwareDetail], more accurately for
 * their mapping into [BdDetail].
 */
class HardwareDetailFormatter @Inject private constructor(
  private val formatter: BdFormatter,
  private val booleanTextTranslator: BooleanTextTranslator,
  private val temperatureUnitWrapper: TemperatureUnitWrapper,
  private val unitSystemWrapper: MilliMeterInchUnitSystemWrapper,
  private val kmhMphUnitSystemWrapper: KmhMphUnitSystemWrapper,
  private val kilometerMilesUnitSystemWrapper: KilometerMilesUnitSystemWrapper,
  propertiesFactory: BdPropertiesFactory,
) {
  @Bundle(tag = "diagnostic", prefix = "ConfigurationDetailsI18n")
  public interface Translation: TextProperties {
    fun defaultValue(): StringBinding
  }

  private val sharedPropertiesTexts: TxtProperties
  private val translation: Translation

  init {
    sharedPropertiesTexts = propertiesFactory.createTextProperties(TxtProperties::class.java)
    translation = propertiesFactory.createTextProperties(Translation::class.java)
  }

  fun <T> toBdDetail(bdDetailInfo: BdDetailInfo<T, *>, detailValue: T?): BdDetail<T> {
    val result = BdDetail<T>(getDescription(bdDetailInfo), detailValue, formatValue(bdDetailInfo, detailValue),
      getNodeId(bdDetailInfo))
    result.visible = calculateVisibility(bdDetailInfo, detailValue)
    result.managed = result.visible
    result.tooltip = getTooltip(detailValue, bdDetailInfo)
    return result
  }

  private fun getNodeId(bdDetailInfo: BdDetailInfo<*, *>): String {
    return bdDetailInfo.id + bdDetailInfo.idSuffix.value
  }

  private fun getDescription(bdDetailInfo: BdDetailInfo<*, *>): StringBinding = bdDetailInfo.label

  private fun <T> formatValue(bdDetailInfo: BdDetailInfo<T, *>, value: T?): String {
    return translateValue(bdDetailInfo, value)
  }

  private fun <T, S> calculateVisibility(bdDetailInfo: BdDetailInfo<T, S>, value: T?): Boolean {
    return bdDetailInfo.visibility.test(value)
  }

  private fun <T> getTooltip(detailValue: T?, bdDetailInfo: BdDetailInfo<T, *>): String? {
    if (bdDetailInfo.tooltipVisibility.test(detailValue)) {
      return bdDetailInfo.tooltip?.get()
    }
    return null
  }

  private fun <T, S> translateValue(bdDetailInfo: BdDetailInfo<T, S>, rawValue: T?): String {
    // filter first
    when (bdDetailInfo.globalStateFilter(rawValue)) {
      FilterResult.NOT_AVAILABLE -> return sharedPropertiesTexts.notAvailable().get()
      FilterResult.NOT_APPLICABLE -> return translation.defaultValue().get()
      FilterResult.PASSED -> { /* do nothing */
      }
    }

    // handle null
    if (rawValue == null) {
      return sharedPropertiesTexts.notAvailable().get()
    }

    // unitHint with numbers
    val value = bdDetailInfo.converter(rawValue)!!
    val unitHint = bdDetailInfo.unitHint
    return if (value is Number) {
      formatNumberWithUnit(value as Number, unitHint, bdDetailInfo.numberFormat)
    } else translateByType(value)

    // base types
  }

  private fun formatNumberWithUnit(value: Number, unitHint: UnitHint?, numberFormat: String): String {
    if (UnitHint.TEMPERATURE == unitHint) {
      return convertWithUnit(temperatureUnitWrapper, value, numberFormat)
    }
    if (UnitHint.MM_INCH == unitHint) {
      return convertWithUnit(unitSystemWrapper, value, numberFormat)
    }
    if (UnitHint.KMH_MPH == unitHint) {
      return convertWithUnit(kmhMphUnitSystemWrapper, value, numberFormat)
    }
    if (UnitHint.KM_MI == unitHint) {
      return convertWithUnit(kilometerMilesUnitSystemWrapper, value, numberFormat)
    }
    val suffix = if (unitHint != null) unitHint.unitString else ""
    return if (value is Double || value is Float) {
      formatter.formatNumber(value, numberFormat, RoundingMode.HALF_EVEN) + suffix
    } else value.toString() + suffix
  }

  private fun convertWithUnit(converter: BaseUnitConversionWrapper<*>, value: Number, numberFormat: String): String {
    return if (value is Double || value is Float) {
      converter.toUserString(value.toDouble(), RoundingMode.HALF_EVEN, numberFormat)
    } else {
      converter.toUserString(value.toInt())
    }
  }

  // only extend this method very sparingly, since its hard to know which types are magically translated without reading this whole class!
  // prefer BdDetailInfo.converter wherever possible.
  private fun translateByType(value: Any): String {
    return if (value is BooleanText) {
      translateBooleanText(value)
    } else if (value is Semver && value.build != null && value.build.isNotEmpty()) {//For BES2 we have 4 digit Versions
      "" + value.major + "." + value.minor + "." + value.patch + "." + value.build
    } else value.toString()
  }

  private fun translateBooleanText(value: BooleanText): String {
    return booleanTextTranslator.translate(value).get()
  }
}
