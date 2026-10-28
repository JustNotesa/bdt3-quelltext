/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct

import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import kotlin.math.min

object BctMeasurementCalculationsUtils {
  @JvmStatic
  fun calcMeasuredCapacity(measuredCapacity: Int?, nominalCapacity: Int?): Int {
    return if (measuredCapacity == null || measuredCapacity == -1) {
      -1
    } else if (checkBbpDetailsConditions(nominalCapacity) && (measuredCapacity > nominalCapacity!!)) {
      nominalCapacity
    } else measuredCapacity
  }

  @JvmStatic
  fun calcMeasuredPercentage(measuredCapacity: Int?, nominalCapacity: Int?): Double {
    val calculatedCapacity = calcMeasuredCapacity(measuredCapacity, nominalCapacity)
    return if (calculatedCapacity != -1 && checkBbpDetailsConditions(nominalCapacity)) {
      min(calculatedCapacity.toDouble() / nominalCapacity!!.toDouble(), 1.0)
    } else {
      0.0
    }
  }

  @JvmStatic
  fun calcMeasuredPercentage(measuredCapacity: Int?, bbpDetails: BbpDetails?): Double {
    return calcMeasuredPercentage(measuredCapacity, bbpDetails?.nominalCapacity)
  }

  @JvmStatic
  private fun checkBbpDetailsConditions(nominalCapacity: Int?): Boolean {
    return nominalCapacity != null && nominalCapacity > 0
  }

  @JvmStatic
  fun calcMeasuredCapacity(measuredCapacity: Int?, bbpDetails: BbpDetails?): Int {
    return calcMeasuredCapacity(measuredCapacity, bbpDetails?.nominalCapacity)
  }
}