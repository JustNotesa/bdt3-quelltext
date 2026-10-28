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
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportData
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.CustomerReportTexts
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import javafx.beans.binding.Bindings
import javafx.beans.property.SimpleObjectProperty
import java.time.format.FormatStyle
import javax.inject.Inject

@ExperimentalUnsignedTypes
class ReportsCustomerFormatter @Inject constructor(
  private val componentTestTextsProvider: ComponentTestTextsProvider,
  propertiesFactory: BdPropertiesFactory,
  private val kmMiUnitSystemWrapper: KilometerMilesUnitSystemWrapper,
  private val sharedProperties: SharedProperties,
  private val formatter: BdFormatter,
) {
  private val generalStatisticsTexts = propertiesFactory.createTextProperties(GeneralStatisticsTexts::class.java)
  private val customerReportsTexts = propertiesFactory.createTextProperties(CustomerReportTexts::class.java)

  fun addCustomerSpecificData(data: ReportData, report: CustomerReportData) {
    report.title = componentTestTextsProvider.customerReportTitle()

    report.eBikeInformationsMap[generalStatisticsTexts.totalDistance().get()] = kmMiUnitSystemWrapper
      .getFormattedLongBinding(SimpleObjectProperty(data.generalStatistics?.totalDistanceDriven), 1000.0,
        sharedProperties.textProperty.notAvailable().get())
      .get()

    report.statisticsTitle = componentTestTextsProvider.eBikeStatisticTitle()
  }

  fun addDeactivatedServiceBookEntriesCallout(deactivatedServiceBookEntries: DeactivatedServiceBookEntries?,
    report: CustomerReportData) {
    if ((deactivatedServiceBookEntries?.number != null) && (deactivatedServiceBookEntries.number!! > 0)) {
      val nextDeletionTime = if (deactivatedServiceBookEntries.nextDeletionTime != null) formatter.localizeDate(
        deactivatedServiceBookEntries.nextDeletionTime!!.toZonedDateTime(), FormatStyle.MEDIUM)
      else Bindings.createStringBinding({ "?" })
      report.errorDeactivatedServiceEntries = customerReportsTexts
        .deactivatedServiceBookItems()
        .get()
        .format(nextDeletionTime.get())
    }
  }
}