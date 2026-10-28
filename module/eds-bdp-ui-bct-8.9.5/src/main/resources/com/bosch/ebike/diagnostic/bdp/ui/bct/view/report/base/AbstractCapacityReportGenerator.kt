/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended.ExtendedCapacityReportCumulatedData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.google.inject.Inject

@OptIn(ExperimentalUnsignedTypes::class)
abstract class AbstractCapacityReportGenerator @Inject constructor(private val pdfUtils: PdfReportUtils,
  private val reportsPostalFormatter: ReportsPostalFormatter, private val systemStateService: SystemStateService) {
  @InjectTexts
  protected lateinit var capacityReportTexts: CapacityReportTexts

  fun <T: AbstractCapacityReportUiData> addBaseData(data: T, cumulatedData: AbstractCapacityReportCumulatedData?) {
    data.fontFamily = pdfUtils.reportFontFamily.name
    data.reportHeaderTexts = pdfUtils.reportHeaderTexts
    data.title = getReportTitle()

    reportsPostalFormatter.addDealerInformation(data.dealerInformation,
      systemStateService.getCurrentContextNow() == Context.IBD)

    data.capacityTestResultReportData = generateCapacityTestResultData(cumulatedData?.capacityTestResultReportData,
      cumulatedData is ExtendedCapacityReportCumulatedData)
    data.bbpComponentReportData = generateBbpInfoData(cumulatedData?.bbpDetails)
  }

  abstract fun getReportTitle(): String

  fun generateCapacityTestResultData(cumulatedData: CapacityTestResultReportCumulatedData?,
    extended: Boolean): CapacityTestResultReportUiData {

    var errorText: String? = null
    if (cumulatedData == null || cumulatedData.testWasCanceled) {
      errorText = if (extended) {
        capacityReportTexts.bctMeasurementErrorResult().get()
      } else if (cumulatedData?.measuredCapacity != null) {
        capacityReportTexts
          .testCanceledMeasuredCapacity()
          .get() + " " + cumulatedData.measuredCapacity.toString() + UnitHint.WATT_HOURS.unitString
      } else {
        capacityReportTexts.capacityTestCanceled().get()
      }
    }

    return CapacityTestResultReportUiData(
      labelCapacityTest = capacityReportTexts.capacityReportTitle().get(),
      labelFullChargeCycles = capacityReportTexts.numberOfChargeCycles().get(),
      fullChargeCycles = cumulatedData?.fullChargeCycles?.toString() ?: "",
      labelNominalEnergyCapacity = capacityReportTexts.nominalCapacity().get(),
      nominalEnergyCapacity = if (cumulatedData?.nominalCapacity != null) (cumulatedData.nominalCapacity.toString() + UnitHint.WATT_HOURS.unitString) else " ",
      labelAvailableCapacity = capacityReportTexts.availableCapacity().get(),
      labelNominalValue = capacityReportTexts.nominalValue().get(),
      labelTestResult = capacityReportTexts.testResultTitle().get(),
      measuredCapacityPercentage = cumulatedData?.measuredCapacityPercentage,
      measuredEnergyCapacity = if (cumulatedData?.measuredCapacity != null) (cumulatedData.measuredCapacity.toString() + UnitHint.WATT_HOURS.unitString) else " ",
      errorText = errorText,
    )
  }

  abstract fun generateBbpInfoData(bbpDetails: BbpDetails?): ComponentReportData

  fun generateBasicBbpInfoData(bbpDetails: BbpDetails?): ComponentReportData {
    val componentName = capacityReportTexts.battery().get() + " " + bbpDetails?.productName
    val bbpReportData = ComponentReportData(componentName)
    bbpReportData.componentDataMap[capacityReportTexts.partNumber().get()] = bbpDetails?.partNumber
    bbpReportData.componentDataMap[capacityReportTexts.serialNumber().get()] = bbpDetails?.serialNumber
    return bbpReportData
  }
}