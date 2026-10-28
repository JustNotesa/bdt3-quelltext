/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.reports.collectors

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData
import com.bosch.ebike.diagnostic.bdp.ui.reports.EBikeInformationReportCollector
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileShopDto
import com.google.inject.Inject

abstract class AbstractServiceBookEntryDataCollector<T> @Inject constructor(
  private val postalInformationReportCollector: PostalInformationReportCollector,
  private val eBikeInformationReportCollector: EBikeInformationReportCollector,
) {
  abstract fun generateJson(reportData: T): String?
  abstract fun getReportData(serviceBookEntry: ServiceBookEntry): T

  fun generateJson(serviceBookEntry: ServiceBookEntry): String? {
    val reportData = getReportData(serviceBookEntry)
    return generateJson(reportData)
  }

  fun getPostalInformation(serviceBookEntry: ServiceBookEntry): PostalInformationReportData {
    val (name, street, city) = serviceBookEntry.dealerInformation
    val ibdUserProfile = IbdUserProfileShopDto("", name, "", street, "", city, "", "")
    return postalInformationReportCollector.getPostalInformation(ibdUserProfile)
  }

  fun getEBikeInformation(serviceBookEntry: ServiceBookEntry): EBikeInformationReportData {
    val (oemBikeId, brandName, systemId) = serviceBookEntry.ebikeInformation
    return eBikeInformationReportCollector.getEBikeInformation(oemBikeId, brandName, systemId)
  }
}