/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb.Bes2BikeConnectionState
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike.hasMultiPurposePort
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.DataPoint
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration
import com.google.inject.Singleton
import org.apache.commons.lang3.StringUtils
import java.time.Instant
import java.util.function.Predicate
import javax.inject.Inject

@OptIn(ExperimentalUnsignedTypes::class)
@Singleton
class DataPointFilter @Inject constructor(val bus: Bus) {
  companion object {
    val YEAR_2000: Instant = Instant.ofEpochSecond(946684800)
  }

  /**
   * Filter that maps null-or-empty-or-blank input as [FilterResult.NOT_AVAILABLE],
   * otherwise [FilterResult.PASSED].
   */
  val blankFilter: (String?) -> FilterResult = { str: String? ->
    if (StringUtils.isBlank(str)) FilterResult.NOT_AVAILABLE else FilterResult.PASSED
  }

  fun <T> getLightAvailableFilterOld(): (T) -> FilterResult = {
    if (true.equals(bus.read(Bes2BikeConnectionState.DataPoints.Bes2Bike))) {
      FilterResult.PASSED
    } else {
      val lightAvailable = bus.read(Components.DriveUnit.DataPoints.BikeLightAvailable)
      if (true == lightAvailable) {
        FilterResult.PASSED
      } else {
        FilterResult.NOT_APPLICABLE
      }
    }
  }

  val lightAvailableFilter: (Bes3BikeLightConfiguration?) -> FilterResult = {
    val lightAvailable = it?.lightAvailable
    if (true == lightAvailable) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_APPLICABLE
    }
  }

  val lightAvailableFilterDependencies: Set<DataPoint<*>> = setOf<DataPoint<*>>(
    Components.DriveUnit.DataPoints.BikeLightAvailable, Bes2BikeConnectionState.DataPoints.Bes2Bike)

  val absHoseFilter: (Int?) -> FilterResult = {
    val absCalibrationType = bus.read(Components.AntiLockBrakeSystem.DataPoints.AbsCalibrationType)
    if (CalibrationType.hasBrakeHoses(absCalibrationType)) {
      FilterResult.PASSED
    } else {
      FilterResult.NOT_APPLICABLE
    }
  }

  val absHoseFilterDependencies: Set<DataPoint<*>> = setOf<DataPoint<*>>(
    Components.AntiLockBrakeSystem.DataPoints.AbsCalibrationType)

  fun <T> getBduLockFilter(): (T) -> FilterResult {
    return {
      val duFeatureProperties = bus.read(Components.DriveUnit.DataPoints.FeaturePropertiesRelease1)
      if (duFeatureProperties != null && duFeatureProperties.componentLockingSupport) {
        FilterResult.PASSED
      } else {
        FilterResult.NOT_AVAILABLE
      }
    }
  }

  val bduLockFilterDependencies: Set<DataPoint<*>> = setOf<DataPoint<*>>(
    Components.DriveUnit.DataPoints.FeaturePropertiesRelease1)

  fun <T> getBrcLockFilter(): (T) -> FilterResult {
    return {
      val duFeatureProperties = bus.read(Components.RemoteControl.DataPoints.FeaturePropertiesRelease2)
      if (duFeatureProperties != null && duFeatureProperties.systemLocking) {
        FilterResult.PASSED
      } else {
        FilterResult.NOT_AVAILABLE
      }
    }
  }

  val brcLockFilterDependencies: Set<DataPoint<*>> = setOf<DataPoint<*>>(
    Components.RemoteControl.DataPoints.FeaturePropertiesRelease2)
  val latestGnssTimestampFilter: (Long?) -> FilterResult = label@{ value ->
    if (value == null) {
      return@label FilterResult.NOT_AVAILABLE
    }
    val instant = Instant.ofEpochSecond(value, 0)
    if (instant.isBefore(YEAR_2000)) {
      return@label FilterResult.NOT_AVAILABLE
    }
    FilterResult.PASSED
  }
  val latestGnssTimestampFilterDependencies: Set<DataPoint<*>> = setOf()

  fun <T> getLowHighPowerPortFilterOld(): Predicate<T> =
    Predicate { !hasMultiPurposePort(bus.read(Components.DriveUnit.DataPoints.ProductCode)) }

  val lowHighPowerPortFilterOldDependencies: Set<DataPoint<*>> = setOf<DataPoint<*>>(
    Components.DriveUnit.DataPoints.ProductCode)
  val lowHighPowerPortFilter: Predicate<Bes3OemPortConfiguration?> = Predicate {
    !hasMultiPurposePort(it?.productCode)
  }

  fun <T> getMultiPurposePortFilterOld(): Predicate<T> =
    Predicate { hasMultiPurposePort(bus.read(Components.DriveUnit.DataPoints.ProductCode)) }

  val multiPurposePortFilterOldDependencies: Set<DataPoint<*>> = setOf<DataPoint<*>>(
    Components.DriveUnit.DataPoints.ProductCode)
  val multiPurposePortFilter: Predicate<Bes3MultiPurposePortConfiguration?> = Predicate {
    hasMultiPurposePort(it?.productCode)
  }
}
