/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.customer

import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BbpTypeVariantProvider
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportGenerator
import com.bosch.ebike.diagnostic.bdp.ui.common.report.EncodedComponentImageProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PdfReportUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsPostalFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.google.inject.Inject

@OptIn(ExperimentalUnsignedTypes::class)
class CustomerCapacityReportGenerator @Inject constructor(
  private val jsonGenerator: CustomerCapacityReportJsonGenerator,
  private val postalInformationReportCollector: PostalInformationReportCollector,
  private val encodedImageProvider: EncodedComponentImageProvider, pdfUtils: PdfReportUtils,
  reportsPostalFormatter: ReportsPostalFormatter, systemStateService: SystemStateService):
  AbstractCapacityReportGenerator(pdfUtils, reportsPostalFormatter, systemStateService) {

  fun generateJson(data: CustomerCapacityReportUiData): String? {
    return jsonGenerator.generateJson(data)
  }

  fun generateReportUiData(cumulatedData: CustomerCapacityReportCumulatedData?): CustomerCapacityReportUiData {
    val uiData = CustomerCapacityReportUiData()
    super.addBaseData(uiData, cumulatedData)

    postalInformationReportCollector.addCustomerData(uiData.customerInformation)

    return uiData
  }

  override fun generateBbpInfoData(bbpDetails: BbpDetails?): ComponentReportData {
    val bbpReportData = generateBasicBbpInfoData(bbpDetails)
    bbpReportData.componentDataMap[capacityReportTexts.swVersion().get()] = bbpDetails?.swVersion
    val typeVariant = BbpTypeVariantProvider().getBbpTypeVariant(bbpDetails?.productCode)
    if (typeVariant != null) {
      bbpReportData.encodedComponentImage = encodedImageProvider.typeVariantToEncodedImage(typeVariant)
    }
    return bbpReportData
  }

  override fun getReportTitle(): String = capacityReportTexts.customerReport().get()
}