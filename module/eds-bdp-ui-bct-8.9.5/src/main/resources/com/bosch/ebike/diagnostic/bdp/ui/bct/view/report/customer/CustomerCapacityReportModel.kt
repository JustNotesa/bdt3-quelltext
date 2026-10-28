/*
 *  Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.google.inject.Inject
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class CustomerCapacityReportModel @Inject constructor(bus: Bus, languageWrapper: LanguageWrapper, settings: Settings,
  bctMeasurementModel: BctMeasurementModel):
  AbstractCapacityReportModel<CustomerCapacityReportCumulatedData>(bus, languageWrapper, settings,
    bctMeasurementModel) {

  @OptIn(FlowPreview::class)
  override fun startSubscriptions() {
    super.startSubscriptions()

    val dataChanged = combine(capacityTestResultFlow, bbpDetailsFlow) { capacityTestInfo, bbpDetails ->
      val customerCapacityReportCumulatedData = CustomerCapacityReportCumulatedData()
      withContext(javaFx) {
        customerCapacityReportCumulatedData.capacityTestResultReportData = capacityTestInfo
        customerCapacityReportCumulatedData.bbpDetails = bbpDetails
        capacityReportCumulatedDataProperty.value = customerCapacityReportCumulatedData
      }
    }
    dataChanged.launchIn(scope)
    
    combine(dataChanged, languageOrUnitChanged) { _, _ -> }.debounce(DEBOUNCE_MS).onEach {
      withContext(javaFx) { recreateReportChangeProperty.value = !recreateReportChangeProperty.value }
    }.launchIn(scope)
  }

}