/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.util.unitconversions

import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.TemperatureUnitWrapper
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import java.math.RoundingMode
import javax.inject.Inject

class UnitWrapper @Inject private constructor(
  private val formatter: BdFormatter,
  private val temperatureUnitWrapper: TemperatureUnitWrapper,
  private val unitSystemWrapper: MilliMeterInchUnitSystemWrapper,
  private val kmhMphUnitSystemWrapper: KmhMphUnitSystemWrapper,
  private val kilometerMilesUnitSystemWrapper: KilometerMilesUnitSystemWrapper,
) {
  fun formatNumberWithUnit(value: Number, unitHint: UnitHint?, numberFormat: String): String {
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
}