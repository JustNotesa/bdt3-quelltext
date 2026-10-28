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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.report.ReportsViewTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.dealersettings.DealerSettingsTexts
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@ExperimentalUnsignedTypes
class ReportsDealerFormatter @Inject constructor(
  private val statisticsFormatter: ReportsStatisticsFormatter,
  private val supportModesFormatter: ReportsSupportModesFormatter,
  private val componentTestTextsProvider: ComponentTestTextsProvider,
  propertiesFactory: BdPropertiesFactory,
  private val sharedProperties: SharedProperties,
  private val mixin: UiParticipantMixin, // TODO: needed for bus access, remove if possible
) {
  companion object {
    private val UPDATE_AVAILABLE_CACHE_MS = TimeUnit.HOURS.toMillis(1)
  }

  private val dealerSettingsTexts = propertiesFactory.createTextProperties(DealerSettingsTexts::class.java)
  private val rideStatisticsTexts = propertiesFactory.createTextProperties(RideStatisticsTableTexts::class.java)
  private val reportsViewTexts = propertiesFactory.createTextProperties(ReportsViewTexts::class.java)

  private var cachedUpdateAvailableState: Pair<Long, Boolean>? = null

  fun addDealerSpecificData(data: ReportData, report: DealerReportData) {
    report.title = componentTestTextsProvider.dealerReportTitle()
    report.subtitleLabel = " "
    report.subtitleValue = " "

    report.statisticsTitle = rideStatisticsTexts.header().get()

    statisticsFormatter.addEBikeStatistics(data, report)
    addDiagnosticToolInfoDealer(report)
    supportModesFormatter.setAssistModeValues(data, report)
  }

  private fun addDiagnosticToolInfoDealer(report: DealerReportData) {
    report.toolUpdateAvailableLabel = reportsViewTexts.updateAvailableLabel().get()
    report.diagnosticToolInfoHeader = componentTestTextsProvider.applicationInformationTitle()

    val textProperties = sharedProperties.textProperty
    report.toolUpdateAvailable = if (isUpdateAvailable()) textProperties.yes().get() else textProperties.no().get()

    val pcName: String? = mixin.bus.read(IbdLicense.DataPoints.DeviceName)
    report.licenseNumberLabel = dealerSettingsTexts.deviceName().get()
    report.licenseNumber = pcName ?: textProperties.notAvailable().get()
  }

  private fun isUpdateAvailable(): Boolean {
    if (cachedUpdateAvailableState == null || System.currentTimeMillis() > cachedUpdateAvailableState!!.first) {
      val updateAvailable: Boolean = mixin.bus
        .rpcSync(BdpVersion.Methods.GetLatestBdpVersionInfo, Unit)
        .mapRight(BdpVersion.LatestBdpVersionInfo::updateAvailable)
        .orElse(false)
      val timestamp = System.currentTimeMillis() + UPDATE_AVAILABLE_CACHE_MS
      cachedUpdateAvailableState = Pair(timestamp, updateAvailable)
    }
    return cachedUpdateAvailableState!!.second
  }
}