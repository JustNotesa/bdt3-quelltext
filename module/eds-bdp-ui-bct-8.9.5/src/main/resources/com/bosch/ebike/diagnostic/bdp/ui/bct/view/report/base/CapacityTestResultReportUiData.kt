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

data class CapacityTestResultReportUiData(
  val labelCapacityTest: String,
  val labelFullChargeCycles: String,
  val fullChargeCycles: String,
  val labelNominalEnergyCapacity: String,
  val nominalEnergyCapacity: String,
  val labelAvailableCapacity: String,
  val labelNominalValue: String,
  val labelTestResult: String,
  val measuredCapacityPercentage: Int?,
  val measuredEnergyCapacity: String,
  val errorText: String?,
)