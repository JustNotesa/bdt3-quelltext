/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base

/**
 * Data class holding the capacity test results for the BCT capacity reports.
 */
data class CapacityTestResultReportCumulatedData(
  var nominalCapacity: Int?,
  var fullChargeCycles: Int?,
  var measuredCapacity: Int?,
  var measuredCapacityPercentage: Int?,
  var testWasCanceled: Boolean = false,
) {}
