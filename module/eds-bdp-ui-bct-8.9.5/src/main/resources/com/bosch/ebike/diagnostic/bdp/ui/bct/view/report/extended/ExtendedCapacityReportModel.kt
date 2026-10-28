/*
 *  Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.BctBbpGuaranteeService
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.DateValidator
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.google.inject.Inject
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class ExtendedCapacityReportModel @Inject constructor(bus: Bus, languageWrapper: LanguageWrapper, settings: Settings,
  bctMeasurementModel: BctMeasurementModel, private val bctBbpGuaranteeService: BctBbpGuaranteeService,
  private val dateValidator: DateValidator):
  AbstractCapacityReportModel<ExtendedCapacityReportCumulatedData>(bus, languageWrapper, settings,
    bctMeasurementModel) {

  lateinit var bctBppGuaranteeFlow: Flow<GuaranteeResultReportCumulatedData>

  @OptIn(FlowPreview::class)
  override fun startSubscriptions() {
    super.startSubscriptions()

    val bctInfoFlow = bus.busFlow(BctAddress.DataPoints.BctDetails)

    bctBppGuaranteeFlow = combine(bbpDetailsFlow, bctBbpGuaranteeService.isInGuarantee,
      bctBbpGuaranteeService.testResultAssessment, bctBbpGuaranteeService.batteryUsage,
      bctBbpGuaranteeService.purchasingDate) { bbpDetail, isInGuarantee, testResult, batteryUsage, purchasingDate ->
      GuaranteeResultReportCumulatedData(bbpDetail?.manufacturingDate, dateValidator.formatLocalDate(purchasingDate),
        batteryUsage, isInGuarantee ?: false, testResult)
    }

    val dataChanged = combine(capacityTestResultFlow, bbpDetailsFlow, bctInfoFlow, bctStatusFlow,
      bctBppGuaranteeFlow) { capacityTestInfo, bbpDetails, bctDetails, bctStatus, bctBbpGuarantee ->
      val extendedCapacityReportCumulatedData = ExtendedCapacityReportCumulatedData()
      withContext(javaFx) {
        extendedCapacityReportCumulatedData.capacityTestResultReportData = capacityTestInfo
        extendedCapacityReportCumulatedData.bbpDetails = bbpDetails
        extendedCapacityReportCumulatedData.bctDetails = bctDetails
        extendedCapacityReportCumulatedData.bctIssues = loadBctIssues()
        extendedCapacityReportCumulatedData.capacityTestIssues = loadCapacityTestIssues(bctStatus)
        extendedCapacityReportCumulatedData.guaranteeReportCumulatedData = bctBbpGuarantee

        capacityReportCumulatedDataProperty.value = extendedCapacityReportCumulatedData
      }
    }
    dataChanged.launchIn(scope)

    combine(dataChanged, languageOrUnitChanged) { _, _ -> }.debounce(DEBOUNCE_MS).onEach {
        withContext(javaFx) { recreateReportChangeProperty.value = !recreateReportChangeProperty.value }
      }.launchIn(scope)
  }

  fun loadBctIssues(): List<BctIssue> {
    return bus
      .rpcSync(BctAddress.Methods.LoadIssues)
      .observeLeft(EitherUtils.log(LOGGER, "Could not fetch BCT issues for BCT report"))
      .orElse(listOf())
  }

  fun loadCapacityTestIssues(status: BctStatusInfo?): List<BctIssue> {
    return if (status == null) listOf() else bus
      .rpcSync(BctAddress.Methods.MapStatusToBctActionIssues, status)
      .observeLeft(EitherUtils.log(LOGGER, "Could not fetch capacity test execution issues for BCT report"))
      .orElse(listOf())
  }
}