/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.extended

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.GuaranteeAssessmentResultToTextMapper
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ErrorCodeReportData
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.google.inject.Inject
import org.apache.commons.lang3.StringUtils

@OptIn(ExperimentalUnsignedTypes::class)
class ExtendedCapacityReportGenerator @Inject constructor(
  private val jsonGenerator: ExtendedCapacityReportJsonGenerator, pdfUtils: PdfReportUtils,
  reportsPostalFormatter: ReportsPostalFormatter, systemStateService: SystemStateService,
  private val guaranteeAssessmentResultToTextMapper: GuaranteeAssessmentResultToTextMapper):
  AbstractCapacityReportGenerator(pdfUtils, reportsPostalFormatter, systemStateService) {
  fun generateJson(data: ExtendedCapacityReportUiData): String? {
    return jsonGenerator.generateJson(data)
  }

  fun generateReportUiData(cumulatedData: ExtendedCapacityReportCumulatedData?): ExtendedCapacityReportUiData {
    val uiData = ExtendedCapacityReportUiData()
    super.addBaseData(uiData, cumulatedData)

    if (cumulatedData != null) {
      uiData.bctInformationData = generateBctInfoData(cumulatedData)
      uiData.capacityTestErrorData = generateCapacityTestIssueData(cumulatedData.capacityTestIssues)
      if (StringUtils.isNotEmpty(
          cumulatedData.guaranteeReportCumulatedData?.purchaseDate) && cumulatedData.guaranteeReportCumulatedData?.batteryUsage != null) uiData.guaranteeResultReportData = generateGuaranteeResultReportData(
        cumulatedData.guaranteeReportCumulatedData)
    }

    return uiData
  }

  internal fun generateGuaranteeResultReportData(
    guaranteeReportCumulatedData: GuaranteeResultReportCumulatedData?): GuaranteeResultReportUiData {
    return GuaranteeResultReportUiData(labelGuaranteeAssessmentTitle = capacityReportTexts.guaranteeAssessment().get(),
      labelManufacturingDate = capacityReportTexts.dateOfManufacture().get(),
      manufacturingDate = guaranteeReportCumulatedData?.manufacturingDate ?: "",
      labelPurchaseDate = capacityReportTexts.purchaseDate().get(),
      purchaseDate = guaranteeReportCumulatedData?.purchaseDate ?: "",
      labelBatteryUsage = capacityReportTexts.usage().get(),
      batteryUsage = if (guaranteeReportCumulatedData?.batteryUsage!! == BatteryUsage.PRIVATE) capacityReportTexts
        .privateUsage()
        .get() else capacityReportTexts.commercialUsage().get(),
      labelGuaranteeAssessment = capacityReportTexts.guaranteeAssessment().get(),
      guaranteeAssessment = guaranteeAssessmentResultToTextMapper.guaranteeResultMapper(
        guaranteeReportCumulatedData.guaranteeAssessment),
      labelCapacityTestAssessment = capacityReportTexts.assessmentResult().get(), //
      capacityTestAssessment = //
      if (guaranteeReportCumulatedData.capacityAssessment == TestResultAssessment.WITHIN_GUARANTEE_OUTSIDE_SPEC) //
        capacityReportTexts.withinGuaranteeOutsideSpecNoServiceCase() to BdCalloutBase.CalloutType.ERROR //
      else guaranteeAssessmentResultToTextMapper.capacityTestMapper(guaranteeReportCumulatedData.capacityAssessment))
  }

  override fun getReportTitle(): String = capacityReportTexts.extendedReport().get()
  override fun generateBbpInfoData(bbpDetails: BbpDetails?): ComponentReportData {
    val bbpReportData = generateBasicBbpInfoData(bbpDetails)
    bbpReportData.componentDataMap[capacityReportTexts.productCode().get()] = bbpDetails?.productCode
    bbpReportData.componentDataMap[capacityReportTexts.dateOfManufacture().get()] = bbpDetails?.manufacturingDate
    bbpReportData.componentDataMap[capacityReportTexts.hwVersion().get()] = bbpDetails?.hwVersion
    bbpReportData.componentDataMap[capacityReportTexts.blSwVersion().get()] = bbpDetails?.bootloaderVersion
    bbpReportData.componentDataMap[capacityReportTexts.swVersion().get()] = bbpDetails?.swVersion
    return bbpReportData
  }

  fun generateBctInfoData(
    extendedCapacityReportCumulatedData: ExtendedCapacityReportCumulatedData): ComponentReportData {
    val name = capacityReportTexts.bctInformationTitle().get()
    val bctInfoData = ComponentReportData(name)

    bctInfoData.componentDataMap = mapOf(
      Pair(capacityReportTexts.partNumber().get(), extendedCapacityReportCumulatedData.bctDetails?.partNumber ?: " "),
      Pair(capacityReportTexts.serialNumber().get(),
        extendedCapacityReportCumulatedData.bctDetails?.serialNumber ?: " "),
      Pair(capacityReportTexts.swVersion().get(), extendedCapacityReportCumulatedData.bctDetails?.swVersion ?: " "),
      Pair(capacityReportTexts.hwVersion().get(), extendedCapacityReportCumulatedData.bctDetails?.hwVersion ?: " "),
    )
    bctInfoData.errorCodeReportData = generateIssueData(extendedCapacityReportCumulatedData.bctIssues)

    return bctInfoData
  }

  fun generateCapacityTestIssueData(bctIssues: List<BctIssue>): ErrorCodeReportData {
    val result = generateIssueData(bctIssues)
    result.header = capacityReportTexts.headerActionProblems().get()
    return result
  }

  private fun generateIssueData(bctIssues: List<BctIssue>): ErrorCodeReportData {
    val result = ErrorCodeReportData()

    result.errorCodeDataList = bctIssues.map { toErrorCodeData(it) }

    result.header = capacityReportTexts.diagnostic().get()
    result.errorCodeHeader = capacityReportTexts.code().get()
    result.errorCodeDescriptionHeader = capacityReportTexts.description().get()
    result.errorCodeTitleHeader = capacityReportTexts.title().get()

    return result
  }

  private fun toErrorCodeData(issue: BctIssue): ErrorCodeData {
    return ErrorCodeData(issue.issueId, issue.name, issue.description)
  }
}