/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew
import com.bosch.ebike.diagnostic.bdp.ui.util.unitconversions.UnitWrapper
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.vdurmont.semver4j.Semver
import javax.inject.Inject

/**
 * Responsible for formatting of details, i.e. formatting of [BdDetailInfo] i.e. [HardwareDetail]
 */
class HardwareDetailFormatterNew @Inject constructor(
  private val detailFormatterFilter: HardwareDetailFormatterFilter,
  private val configurationDetailsI18n: ConfigurationDetailsI18n,
  private val unitWrapper: UnitWrapper,
  propertiesFactory: BdPropertiesFactory,
) {
  private val sharedPropertiesTexts = propertiesFactory.createTextProperties(TxtProperties::class.java)

  fun getDescription(bdDetailInfo: BdDetailInfoNew<*, *>): String = bdDetailInfo.label.get()

  fun <T, S> formatDetailInfo(bdDetailInfo: BdDetailInfoNew<T, S>, bdDetailInfoList: List<DiagnosticDetail<*>>,
    dependencies: List<DiagnosticDetail<*>>): String {
    return translateValue(bdDetailInfo, bdDetailInfo.value, bdDetailInfoList, dependencies)
  }

  private fun <T, S> translateValue(bdDetailInfo: BdDetailInfoNew<T, S>, rawValue: T?,
    bdDetailList: List<DiagnosticDetail<*>>, dependencies: List<DiagnosticDetail<*>>): String {
    // filter first
    when (detailFormatterFilter.filterDetail(bdDetailInfo, bdDetailList, dependencies)) {
      FilterResult.NOT_AVAILABLE -> return sharedPropertiesTexts.notAvailable().get()
      FilterResult.NOT_APPLICABLE -> return configurationDetailsI18n.translation.defaultValue().get()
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
      unitWrapper.formatNumberWithUnit(value as Number, unitHint, bdDetailInfo.numberFormat)
    } else translateByType(value)
  }

  // only extend this method very sparingly, since it's hard to know which types are magically translated without reading this whole class!
  // prefer BdDetailInfo.converter wherever possible.
  private fun translateByType(value: Any): String {
    return if (value is BooleanText) {
      translateBooleanText(value)
    } else if (value is Semver && value.build != null && value.build.isNotEmpty()) {//For BES2 we have 4 digit Versions
      "" + value.major + "." + value.minor + "." + value.patch + "." + value.build
    } else value.toString()
  }

  private fun translateBooleanText(value: BooleanText): String {
    return configurationDetailsI18n.translate(value).get()
  }
}
