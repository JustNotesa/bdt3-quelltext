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
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.reports.ReportService
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

@OptIn(ExperimentalUnsignedTypes::class)
class ManufacturerReportModel @Inject constructor(
  languageWrapper: LanguageWrapper,
  settings: Settings,
  private val bus: Bus,
  private val reportService: ReportService,
  private val reportsFormatter: ReportsFormatter,
  protected val systemStateService: SystemStateService,
  private val permissionsService: PermissionsService,
): AbstractReportModel<DealerReportData>(languageWrapper, settings, bus) {

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SERVICE_MANUFACTURER_REPORT)
      .onEach { withContext(javaFx) { hasReportPermission.value = it } }
      .launchIn(scope)

    // also subscribe unit to regenerate report when it's changed (not explicitly used further on)
    combine(reportService.manufacturerReportFlow, languageFlow, unitFlow,
      systemStateService.currentContext) { report, language, _, context ->
      Triple(report, language, context)
    }.conflate().onEach {
      val data = reportsFormatter.formatManufacturerReport(it.first, it.third)
      withContext(javaFx) { reportData.value = data }
    }.launchIn(scope)
  }
}