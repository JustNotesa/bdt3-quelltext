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

import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.DataPointFilter
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration
import org.apache.commons.lang3.StringUtils
import java.time.Instant

class HardwareDetailFormatterFilter {
  /**
   * Determines whether a value needs to be replaced by 'not available' or '-'
   */
  fun <T, S> filterDetail(bdDetailInfo: BdDetailInfoNew<T, S>, bdDetailInfoList: List<DiagnosticDetail<*>>,
    dependencies: List<DiagnosticDetail<*>>): FilterResult {
    return when (bdDetailInfo.detailId) {
      DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper -> applyAbsHoseFilter(bdDetailInfoList)
      DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder -> applyAbsHoseFilter(bdDetailInfoList)
      DiagnosticDetailId.BcmLatestGnssTimestamp -> applyLatestGnssTimestampFilter(bdDetailInfo.value as? Long)
      DiagnosticDetailId.ModemFirmwareVersion -> applyBlankFilter(bdDetailInfo.value as? String)
      DiagnosticDetailId.BduLockFeatureEnabled -> applyBduLockFilter(dependencies)
      DiagnosticDetailId.BduLocked -> applyBduLockFilter(dependencies)
      DiagnosticDetailId.Bes2BikeLightConfiguration -> FilterResult.PASSED
      DiagnosticDetailId.Bes3BikeLightConfiguration -> applyLightAvailableFilter(
        bdDetailInfo.value as? Bes3BikeLightConfiguration)

      DiagnosticDetailId.BikeLightPower -> applyLightAvailableFilterOld(bdDetailInfoList)
      DiagnosticDetailId.SystemLockFeatureEnabled -> applyBrcLockFilter(dependencies)
      DiagnosticDetailId.SystemLocked -> applyBrcLockFilter(dependencies)
      else -> FilterResult.PASSED
    }
  }

  private fun applyAbsHoseFilter(bdDetailInfoList: List<DiagnosticDetail<*>>): FilterResult {
    val absCalibrationType = bdDetailInfoList.find { it.detail == DiagnosticDetailId.AbsCalibrationType }?.value as? String
    return if (CalibrationType.hasBrakeHoses(absCalibrationType)) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_APPLICABLE
    }
  }

  private fun applyLatestGnssTimestampFilter(value: Long?): FilterResult {
    if (value == null) {
      return FilterResult.NOT_AVAILABLE
    }
    val instant = Instant.ofEpochSecond(value, 0)
    if (instant.isBefore(DataPointFilter.YEAR_2000)) {
      return FilterResult.NOT_AVAILABLE
    }
    return FilterResult.PASSED
  }

  /**
   * Filter that maps null-or-empty-or-blank input as [FilterResult.NOT_AVAILABLE],
   * otherwise [FilterResult.PASSED].
   */
  private fun applyBlankFilter(str: String?): FilterResult {
    return if (StringUtils.isBlank(str)) FilterResult.NOT_AVAILABLE else FilterResult.PASSED
  }

  private fun applyBduLockFilter(dependencies: List<DiagnosticDetail<*>>): FilterResult {
    val featureProperties = dependencies.find {
      it.detail == DiagnosticDetailId.BduFeaturePropertiesRelease1
    }?.value as? DriveUnitFeaturePropertiesRelease1
    return if (featureProperties != null && featureProperties.componentLockingSupport) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_AVAILABLE
    }
  }

  private fun applyBrcLockFilter(dependencies: List<DiagnosticDetail<*>>): FilterResult {
    val featureProperties = dependencies.find {
      it.detail == DiagnosticDetailId.BrcFeaturePropertiesRelease2
    }?.value as? RemoteControlFeaturePropertiesRelease2
    return if (featureProperties != null && featureProperties.systemLocking) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_AVAILABLE
    }
  }

  private fun applyLightAvailableFilter(lightAvailableConfiguration: Bes3BikeLightConfiguration?): FilterResult {
    val lightAvailable = lightAvailableConfiguration?.lightAvailable
    return if (true == lightAvailable) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_APPLICABLE
    }
  }

  private fun applyLightAvailableFilterOld(bdDetailInfoList: List<DiagnosticDetail<*>>): FilterResult {
    val lightAvailable = bdDetailInfoList.find {
      it.detail == DiagnosticDetailId.BikeLightAvailable
    }?.value as? Boolean
    return if (lightAvailable == true) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_APPLICABLE
    }
  }
}