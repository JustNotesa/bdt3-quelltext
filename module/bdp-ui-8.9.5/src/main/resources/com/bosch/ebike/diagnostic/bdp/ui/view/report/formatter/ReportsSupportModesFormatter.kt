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

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.RideStatisticsChartItem
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartLegendTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartProperty
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartWithLegend
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UISupplierExecutor
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.HtmlChartData
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SupportModeData
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData
import javafx.beans.binding.StringBinding
import org.slf4j.LoggerFactory
import javax.inject.Inject

@ExperimentalUnsignedTypes
class ReportsSupportModesFormatter @Inject private constructor(
  private val sharedProperties: SharedProperties,
  private val pngChartConverter: PngChartConverter,
  private val kmMiUnitSystemWrapper: KilometerMilesUnitSystemWrapper,
  private val uiSupplierExecutor: UISupplierExecutor,
  bdPropertiesFactory: BdPropertiesFactory,
) {
  private val logger = LoggerFactory.getLogger(ReportsFormatter::class.java)

  private var supportModeTableTexts: SupportModeTableTexts = bdPropertiesFactory.createTextProperties(
    SupportModeTableTexts::class.java)
  private var supportModeChartTexts: SupportModeChartTexts = bdPropertiesFactory.createTextProperties(
    SupportModeChartTexts::class.java)
  private var supportModeChartLegendTexts: SupportModeChartLegendTexts = bdPropertiesFactory.createTextProperties(
    SupportModeChartLegendTexts::class.java)
  private var configurationDetailsI18nTexts: BikeDataI18n.Translation = bdPropertiesFactory.createTextProperties(
    BikeDataI18n.Translation::class.java)
  private var translationStartAssistModePositionEnum: BikeDataI18n.TranslationStartAssistModePositionEnum = bdPropertiesFactory.create(
    BikeDataI18n.TranslationStartAssistModePositionEnum::class.java)

  fun setSupportModesData(data: ReportData,
    report: com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData) {
    report.supportModeHeader = supportModeTableTexts.header().get()
    report.supportModesSettingHeader = supportModeTableTexts.setting().get()
    report.supportModesShortNameHeader = supportModeTableTexts.displayName().get()
    report.supportModesLongNameHeader = supportModeTableTexts.completeDescription().get()
    report.supportModesApplicationHeader = supportModeTableTexts.applicationNumber().get()
    val supportModeDataList = mutableListOf<SupportModeData>()
    data.assistModes.filter { it.active }.sortedWith(IbdAssistMode.getMinToMaxStrengthThenNameComparer()).forEach {
      supportModeDataList.add(SupportModeData(
        supportModeTableTexts.active().get(),
        if (it.userAdjusted) it.shortName + "*" else it.shortName,
        it.longName,
        concatIdAndVersion(it.id, it.version),
      ))
    }
    data.assistModes.filter { !it.active }.forEach {
      supportModeDataList.add(SupportModeData(
        supportModeTableTexts.inactive().get(),
        it.shortName,
        it.longName,
        concatIdAndVersion(it.id, it.version),
      ))
    }
    report.supportModesList = supportModeDataList

    if (data.assistModes.any { it.active && it.userAdjusted }) {
      report.supportModeReportData.supportModeModifiedText = sharedProperties.textProperty.supportModeModified().get()
    }
  }

  private fun concatIdAndVersion(id: String, version: Int): String {
    return "$id ($version)"
  }

  fun createSupportModeWrapperChartData(data: ReportData): HtmlChartData {
    // deleting and creating the new chart data has to be done on the UI thread.
    return uiSupplierExecutor.runSupplierAndWait {
      val supportModeChart = SupportModeChartWithLegend(createRideStatisticsChartData(data.assistModeChart),
        supportModeChartLegendTexts)
      pngChartConverter.getChartData(supportModeChart, 10)
    }
  }

  private fun toRideStatisticsChartItem(chartData: AssistModeChartData): RideStatisticsChartItem? {
    val distance = kmMiUnitSystemWrapper.convertToUser(chartData.distanceValue)
    when (chartData) {
      is AssistModeChartData.ActualAssistModeChartData -> {
        return RideStatisticsChartItem(chartData.displayName, chartData.tooltipName, distance, chartData.energyValue)
      }

      is AssistModeChartData.OffAssistModeChartData -> {
        val offText = supportModeChartTexts.off().get()
        return RideStatisticsChartItem(offText, offText, distance, chartData.energyValue)
      }

      is AssistModeChartData.OtherAssistModeChartData -> {
        val otherDisplayText = supportModeChartTexts.other().get()
        val otherTooltipText = supportModeChartTexts.otherTooltip().get()
        return RideStatisticsChartItem(otherDisplayText, otherTooltipText, distance, chartData.energyValue)
      }

      else -> {
        logger.error("Unexpected class {}", chartData.javaClass.simpleName, Exception())
        return null
      }
    }
  }

  private fun createRideStatisticsChartData(data: List<AssistModeChartData>): SupportModeChartProperty {
    val distanceUnitText = kmMiUnitSystemWrapper.unitBinding
    val rideStatisticsChart = SupportModeChartProperty()
    rideStatisticsChart.distanceUnitProperty().bind(distanceUnitText)
    rideStatisticsChart.energyUnitProperty().bind(sharedProperties.textProperty.kwh())

    rideStatisticsChart.items.setAll(data.stream().map(this::toRideStatisticsChartItem).filter { it != null }.toList())

    return rideStatisticsChart
  }

  fun setAssistModeValues(data: ReportData, report: DealerReportData) {
    val textProperties = sharedProperties.textProperty
    val canBeChanged: StringBinding = if (data.assistModeConfiguration?.addingAssistModesLocked == true) textProperties.disabled() else textProperties.enabled()
    report.addingAssistModesLocked = canBeChanged.get()
    report.addingAssistModesLockedLabel = configurationDetailsI18nTexts.assistModesConfigurableIbd().get()

    report.startAssistanceModeLabel = configurationDetailsI18nTexts.startupAssistMode().get()
    report.startAssistanceMode = data.assistModeConfiguration?.startupAssistModeConfiguration?.let {
      translationStartAssistModePositionEnum.translate(it.toMessageBus()).get()
    } ?: configurationDetailsI18nTexts.defaultValue().get()

    val startAssistModeConfigurable: StringBinding = if (data.assistModeConfiguration?.startupAssistModeConfigurable == true) textProperties.enabled() else textProperties.disabled()
    report.assistanceModeConfigLocked = startAssistModeConfigurable.get()
    report.assistanceModeConfigLockedLabel = configurationDetailsI18nTexts.startupAssistModeConfigurableIbd().get()
  }
}