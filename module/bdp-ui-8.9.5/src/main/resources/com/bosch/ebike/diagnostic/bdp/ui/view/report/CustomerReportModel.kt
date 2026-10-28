/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.report

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DealerInformation
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.reports.NextServiceData
import com.bosch.ebike.diagnostic.domain.reports.ReportService
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class)
class CustomerReportModel @Inject constructor(
  languageWrapper: LanguageWrapper,
  settings: Settings,
  private val bus: Bus,
  private val reportService: ReportService,
  private val reportsFormatter: ReportsFormatter,
  private val systemStateService: SystemStateService,
  private val permissionsService: PermissionsService,
): AbstractReportModel<CustomerReportData>(languageWrapper, settings, bus) {
  private var latestRawData: com.bosch.ebike.diagnostic.domain.reports.ReportData? = null

  var mayAddServiceBookEntry: BooleanProperty = SimpleBooleanProperty(false)
  var isLoggedIn: BooleanProperty = SimpleBooleanProperty(false)
  val isIbd: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    val deactivatedEntriesFlow = bus.busFlow(ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike)

    permissionsService
      .hasPermission(Permission.SERVICE_CUSTOMER_REPORT)
      .onEach { withContext(javaFx) { hasReportPermission.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_DIGITAL_SERVICE_BOOK_WRITE)
      .onEach { withContext(javaFx) { mayAddServiceBookEntry.value = it } }
      .launchIn(scope)

    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedIn.value = it } }.launchIn(scope)
    systemStateService.currentContext
      .onEach { context -> withContext(javaFx) { isIbd.set(context == Context.IBD) } }
      .launchIn(scope)

    reportService.customerReportFlow.onEach { withContext(javaFx) { latestRawData = it } }.launchIn(scope)

    // also subscribe language & unit to regenerate report when they are changed (not explicitly used further on)
    combine(reportService.customerReportFlow, languageFlow, unitFlow, systemStateService.currentContext,
      deactivatedEntriesFlow) { report, _, _, context, deactivated ->
      Triple(report, context, deactivated)
    }.conflate().onEach {
      val data = reportsFormatter.formatCustomerReport(it.first, it.second, it.third)
      withContext(javaFx) { reportData.value = data }
    }.launchIn(scope)

  }

  fun addLatestReportToServiceBook(
    userInputDealerData: ReportUserInputFormData?,
    deactivatedServiceBookEntries: DeactivatedServiceBookEntries?,
    nextServiceData: NextServiceData?,
    encodedSupportModeChartImage: String?,
  ) {
    val dealerInfo = userInputDealerData?.let {
      DealerInformation(userInputDealerData.name, userInputDealerData.street, userInputDealerData.city)
    }
    if (latestRawData != null) {
      val entryDetails = EntryDetail.CustomerReportDetails(latestRawData!!, deactivatedServiceBookEntries,
        nextServiceData, encodedSupportModeChartImage)
      bus.rpcSync(ServiceBookAddress.Methods.AddUnsavedCustomerReportEntry, Pair(entryDetails, dealerInfo))
    }
  }
}