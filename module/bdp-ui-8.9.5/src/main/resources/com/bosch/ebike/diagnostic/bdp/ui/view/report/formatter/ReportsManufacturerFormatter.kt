/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */


package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsSharedComponentDetailsTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule
import java.time.ZonedDateTime
import java.time.format.FormatStyle
import javax.inject.Inject

@ExperimentalUnsignedTypes
class ReportsManufacturerFormatter @Inject constructor(
  private val statisticsFormatter: ReportsStatisticsFormatter,
  private val supportModesFormatter: ReportsSupportModesFormatter,
  private val componentTestTextsProvider: ComponentTestTextsProvider,
  private val propertiesFactory: BdPropertiesFactory,
  private val sharedProperties: SharedProperties,
  private val mixin: UiParticipantMixin, // TODO: needed for bus access, remove if possible
  private val bdFormatter: BdFormatter,
) {
  private val componentTileTexts = propertiesFactory.createTextProperties(ComponentTileTexts::class.java)
  private val componentDetailsTexts = propertiesFactory.createTextProperties(
    BdDetailsSharedComponentDetailsTexts::class.java)
  private val rideStatisticsTexts = propertiesFactory.createTextProperties(RideStatisticsTableTexts::class.java)

  fun addManufacturerSpecificData(data: ReportData, report: DealerReportData) {
    report.title = componentTestTextsProvider.dealerReportTitleManufacturer()
    report.subtitleLabel = " "
    report.subtitleValue = " "

    report.statisticsTitle = rideStatisticsTexts.header().get()

    statisticsFormatter.addEBikeStatistics(data, report)
    addDiagnosticToolInfoManufacturer(report)
    supportModesFormatter.setAssistModeValues(data, report)
  }

  private fun addDiagnosticToolInfoManufacturer(report: DealerReportData) {
    report.toolUpdateAvailableLabel = componentTileTexts.updates().get()

    report.diagnosticToolInfoHeader = componentTestTextsProvider.applicationInformationTitleManufacturer()
    report.toolUpdateAvailable = ""

    val swsm: Boolean = mixin.bus.read(SecurityModule.DataPoints.IsSoftwareSecurityModule) == true

    report.dongleIdLabel = if (swsm) componentDetailsTexts.swsmSerial().get() else componentDetailsTexts
      .hsmSerial()
      .get()
    val serialNumber: String? = mixin.bus.read(SecurityModule.DataPoints.SerialNumber)
    report.dongleId = serialNumber ?: sharedProperties.textProperty.notAvailable().get()

    report.dateOfExpiryLabel = if (swsm) componentDetailsTexts.swsmValidUntil().get()
    else componentDetailsTexts.hsmValidUntil().get()
    val expiration: ZonedDateTime? = mixin.bus.read(SecurityModule.DataPoints.ExpirationDate)
    report.dateOfExpiry = if (expiration != null) bdFormatter.formatDate(expiration, FormatStyle.SHORT) else sharedProperties.textProperty.notAvailable().get()
  }
}