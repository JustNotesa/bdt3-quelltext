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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentReportDataGenerator.YEAR_2000
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData
import com.bosch.ebike.diagnostic.common.common.data.RoleType
import com.bosch.ebike.diagnostic.domain.reports.ReportData
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes2
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes3
import com.google.inject.Inject
import javafx.beans.binding.StringBinding
import javafx.beans.property.SimpleObjectProperty
import java.math.RoundingMode
import java.time.Instant
import java.time.ZoneId
import java.time.format.FormatStyle

@ExperimentalUnsignedTypes
class ReportsStatisticsFormatter @Inject private constructor(
  private val sharedProperties: SharedProperties,
  private val componentTestTextsProvider: ComponentTestTextsProvider,
  private val bdFormatter: BdFormatter,
  private val kmMiUnitSystemWrapper: KilometerMilesUnitSystemWrapper,
  private val mixin: UiParticipantMixin, // TODO: needed for bus access, remove if possible
  propertiesFactory: BdPropertiesFactory,
) {
  private val generalStatisticsTexts = propertiesFactory.createTextProperties(GeneralStatisticsTexts::class.java)
  private val unitTranslations = propertiesFactory.createTextProperties(UnitTranslations::class.java)
  private val rideStatisticsTexts = propertiesFactory.createTextProperties(RideStatisticsTableTexts::class.java)

  fun addEBikeGeneralStatistics(data: ReportData,
    report: com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData) {
    report.statisticsTotalKmLabel = rideStatisticsTexts.distance().get()
    report.statisticsTotalEnergyLabel = rideStatisticsTexts.energy().get()
    report.statisticsEnergyWithoutMotorLabel = rideStatisticsTexts.energyWithoutDriveUnit().get()
    report.statisticsEnergyWithMotorLabel = rideStatisticsTexts.energyWithDriveUnit().get()
    report.statisticsAverageRiderCadenceLabel = rideStatisticsTexts.averageRiderCadence().get()

    val sharedTexts = sharedProperties.textProperty
    if (data.rideStatistics != null && data.rideStatistics is RideStatisticsDataBes2) {
      val bes2: RideStatisticsDataBes2 = data.rideStatistics!! as RideStatisticsDataBes2
      report.lastResetDateText = null
      report.statisticsTotalKm = ""
      report.statisticsTotalEnergy = convertToKiloAndFormat(bes2.consumedEnergyTotal) + " " + sharedTexts.kwh().get()
      report.statisticsEnergyWithoutMotor = ""
      report.statisticsEnergyWithMotor = ""
      report.statisticsAverageRiderCadence = null // does not exist for Bes2
    } else if (data.rideStatistics != null && data.rideStatistics is RideStatisticsDataBes3) {
      val bes3: RideStatisticsDataBes3 = data.rideStatistics!! as RideStatisticsDataBes3
      report.lastResetDateText = createLastResetDateText(bes3.lastReset)
      report.statisticsTotalKm = getDistanceText(bes3.totalDistanceMeter)
      val energyMotor: Int = bes3.consumedEnergyMotorSupportWh
      val energyOther: Int = bes3.consumedEnergyOthersWh
      val riderCadence: Short? = bes3.averageRiderCadence
      report.statisticsTotalEnergy = convertToKiloAndFormat(energyMotor + energyOther) + " " + sharedTexts.kwh().get()
      report.statisticsEnergyWithoutMotor = convertToKiloAndFormat(energyOther) + " " + sharedTexts.kwh().get()
      report.statisticsEnergyWithMotor = convertToKiloAndFormat(energyMotor) + " " + sharedTexts.kwh().get()
      report.statisticsAverageRiderCadence = if (riderCadence != null) "$riderCadence " + unitTranslations
        .rpm()
        .get() else null
    } else {
      report.lastResetDateText = null
      report.statisticsTotalKm = sharedTexts.notAvailable().get()
      report.statisticsTotalEnergy = sharedTexts.notAvailable().get()
      report.statisticsEnergyWithoutMotor = sharedTexts.notAvailable().get()
      report.statisticsEnergyWithMotor = sharedTexts.notAvailable().get()
      report.statisticsAverageRiderCadence = null
    }
  }

  private fun convertToKiloAndFormat(value: Int): String {
    var formattedValue = "0"
    if (value >= 1000000) {
      formattedValue = bdFormatter.localizeNumber(value / 1000.0, "#0", RoundingMode.FLOOR).value
    } else if (value >= 100000) {
      formattedValue = bdFormatter.localizeNumber(value / 1000.0, "#0.0", RoundingMode.FLOOR).value
    } else if (value >= 10) {
      formattedValue = bdFormatter.localizeNumber(value / 1000.0, "#0.00", RoundingMode.FLOOR).value
    }
    return formattedValue
  }

  private fun getDistanceText(totalDistanceMeter: Int): String {
    val adaptedDistance: Int = kmMiUnitSystemWrapper.convertToUser(totalDistanceMeter)
    val formattedDistance = convertToKiloAndFormat(adaptedDistance)
    val unitString: String = kmMiUnitSystemWrapper.unitString
    return "$formattedDistance $unitString"
  }

  fun addEBikeStatistics(data: ReportData, report: DealerReportData) {
    val notAvailable: String = sharedProperties.textProperty.notAvailable().get()

    report.setNotAvailableText(notAvailable)
    report.ebikeStatisticsMapTitle = componentTestTextsProvider.eBikeStatisticTitle()

    val role: RoleType? = mixin.bus.read(UserAddress.DataPoints.CurrentRole)
    val isRoleNullOrIbd: Boolean = role == null || role.isIbd
    val tuningFlag = getTuningFlagFromDependencyList(data.dependencyList)
    if (data.generalStatistics?.manipulationDetectionCount == null) {
      report.isManipulationDetectionVisible = !isRoleNullOrIbd
      report.manipulationDetection = notAvailable
    } else {
      report.isManipulationDetectionVisible = !isRoleNullOrIbd || tuningFlag
      report.manipulationDetection = data.generalStatistics?.manipulationDetectionCount.toString()
    }
    report.manipulationDetectionLabel = generalStatisticsTexts.manipulationDetectionCounter().get()

    report.totalDistanceLabel = generalStatisticsTexts.totalDistance().get()
    val odometerValue: StringBinding = kmMiUnitSystemWrapper.getFormattedLongBinding(
      SimpleObjectProperty(data.generalStatistics?.totalDistanceDriven), 1000.0,
      sharedProperties.textProperty.notAvailable().get())
    report.totalDistance = odometerValue.get()
    report.powerOnTimeLabel = generalStatisticsTexts.powerOnTime().get()
    val hoursUnit = unitTranslations.hours().get()
    report.powerOnTime = data.generalStatistics?.powerOnTime?.let {
      "$it $hoursUnit"
    } ?: notAvailable
    report.powerOnTimeWithDriveUnitLabel = generalStatisticsTexts.powerOnTimeWithDriveUnit().get()
    report.powerOnTimeWithDriveUnit = data.generalStatistics?.powerOnTimeWithMotorSupport?.let { "$it $hoursUnit" }
      ?: notAvailable
  }

  private fun createLastResetDateText(lastResetDate: Instant): String {
    return String.format(" " + rideStatisticsTexts.headerHintSince().get(), if (!lastResetDate.isBefore(YEAR_2000)) {
      bdFormatter.formatDateTime(lastResetDate.atZone(ZoneId.systemDefault()), FormatStyle.SHORT)
    } else {
      "--"
    })
  }

  private fun getTuningFlagFromDependencyList(dependencyList: List<DiagnosticDetail<*>>): Boolean {
    val tuningFlag = dependencyList.find { it.detail == DiagnosticDetailId.TuningFlag }?.value as? Boolean
    return tuningFlag ?: false
  }
}