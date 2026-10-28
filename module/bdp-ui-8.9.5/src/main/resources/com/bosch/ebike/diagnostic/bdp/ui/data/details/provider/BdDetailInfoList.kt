/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum
import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum
import com.bosch.ebike.bes3.messagebus.TimeZone
import com.bosch.ebike.bes3.messagebus.Timestamp
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSettings
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.Companion.create
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.Companion.simple
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoListBase
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsIdSuffix
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n
import com.bosch.ebike.diagnostic.common.common.Formatting
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus
import com.bosch.ebike.diagnostic.data.BikeTimeFormat
import com.bosch.ebike.diagnostic.data.BikeUnits
import com.bosch.ebike.diagnostic.domain.hsm.Hsm
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSynchronizationStatus
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum
import com.google.inject.Inject
import com.google.inject.Singleton
import com.vdurmont.semver4j.Semver
import javafx.beans.binding.StringBinding
import org.apache.commons.codec.binary.Hex
import java.nio.ByteBuffer
import java.time.Instant
import java.time.LocalDate
import java.time.ZonedDateTime
import java.time.format.FormatStyle
import java.util.UUID
import kotlin.math.min
import kotlin.math.roundToLong
import kotlin.time.Duration


@OptIn(ExperimentalUnsignedTypes::class)
@Singleton
class BdDetailInfoList @Inject constructor(
  propertiesFactory: BdPropertiesFactory,
  formatter: BdFormatter,
  private val configurationDetailsI18n: ConfigurationDetailsI18n,
  val dataPointFilter: DataPointFilter,
  typeTranslator: TypeTranslator,
  private val settings: Settings,
  private val languageWrapper: LanguageWrapper,
): BdDetailInfoListBase(propertiesFactory, formatter) {
  private val bdDetailsSharedSystemDetailsTexts: BdDetailsSharedSystemDetailsTexts
  private val basDps = Components.AntiLockBrakeSystem.DataPoints
  private val bcmDps = Components.ConnectModule.DataPoints
  private val bduDps = Components.DriveUnit.DataPoints
  private val brcDps = Components.RemoteControl.DataPoints

  init {
    bdDetailsSharedSystemDetailsTexts = propertiesFactory.createTextProperties(
      BdDetailsSharedSystemDetailsTexts::class.java)
  }

  //region bas
  val frontBrakeDiscSize: BdDetailInfo<Int, Int> = create(bdDetailsSharedComponentDetailsTexts.absBrakeDiscSizeFront(),
    basDps.FrontBrakeDiscSize).setUnitHint(UnitHint.MM).build()
  val absCalibrationType: BdDetailInfo<String, String> = create(
    bdDetailsSharedComponentDetailsTexts.absCalibrationType(), basDps.AbsCalibrationType)
    .setConverterBinding { value -> configurationDetailsI18n.translateAbsCalibrationType(value) }
    .build()
  val frontWheelSpeedSensorAssemblyTest: BdDetailInfo<TestResultEnum, String> = create(
    bdDetailsSharedComponentDetailsTexts.absFrontWheelSpeedSensorTest(), basDps.FrontWheelSpeedSensorAssemblyTest)
    .setConverter { AbsWssTestStatus.fromBes3Repr(it) }
    .chainConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .build()
  val rearWheelSpeedSensorAssemblyTest: BdDetailInfo<TestResultEnum, String> = create(
    bdDetailsSharedComponentDetailsTexts.absRearWheelSpeedSensorTest(), basDps.RearWheelSpeedSensorAssemblyTest)
    .setConverter { AbsWssTestStatus.fromBes3Repr(it) }
    .chainConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .build()
  val frontBrakeFoundation: BdDetailInfo<String, String> = create(
    bdDetailsSharedComponentDetailsTexts.absBrakeFoundationFront(), basDps.FrontBrakeFoundation)
    .setConverterBinding { value -> configurationDetailsI18n.translateAbsFrontBrakeDiscCaliper(value) }
    .build()
  val brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper: BdDetailInfo<Int, Int> = create(
    bdDetailsSharedComponentDetailsTexts.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(),
    basDps.BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper)
    .setUnitHint(UnitHint.MM)
    .setGlobalStateFilter(dataPointFilter.absHoseFilter, dataPointFilter.absHoseFilterDependencies)
    .setTooltip(
      bdDetailsSharedComponentDetailsTexts.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliperTooltip()) { true }
    .build()
  val brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem: BdDetailInfo<Int, Int> = create(
    bdDetailsSharedComponentDetailsTexts.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(),
    basDps.BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem)
    .setUnitHint(UnitHint.MM)
    .setGlobalStateFilter(dataPointFilter.absHoseFilter, dataPointFilter.absHoseFilterDependencies)
    .setTooltip(
      bdDetailsSharedComponentDetailsTexts.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystemTooltip()) { true }
    .build()
  val absMode: BdDetailInfo<String, String> = create(bdDetailsSharedComponentDetailsTexts.absMode(),
    basDps.AbsMode).build()
  val absReleasedAfterAssembly: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.absStatusSynchronization(), basDps.AbsReleasedAfterAssembly)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .build()
  val frontWheelCircumference: BdDetailInfo<Double, Double> = create(
    bdDetailsSharedSystemDetailsTexts.frontWheelCircumference(), basDps.FrontWheelCircumference)
    .setUnitHint(UnitHint.MM)
    .build()

  //endregion
  //region bbp
  fun getStateOfChargeBbp(battery: Components.Battery): BdDetailInfo<Short, Short> {
    return create(bdDetailsSharedComponentDetailsTexts.stateOfCharge(), battery.DataPoints.StateOfCharge)
      .setUnitHint(UnitHint.PERCENT)
      .setTooltip(bdDetailsSharedComponentDetailsTexts.batteryStateOfChargeTooltip()) { true }
      .build()
  }

  fun getPresentCellVoltage(battery: Components.Battery): BdDetailInfo<Double, Double> {
    return create(bdDetailsSharedComponentDetailsTexts.presentCellVoltage(), battery.DataPoints.PresentCellVoltage)
      .setUnitHint(UnitHint.VOLT)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getMaximumPackTemperature(battery: Components.Battery): BdDetailInfo<Double, Double> {
    return create(bdDetailsSharedComponentDetailsTexts.maximumPackTemperature(),
      battery.DataPoints.MaximumPackTemperature)
      .setUnitHint(UnitHint.TEMPERATURE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getMinimumPackTemperature(battery: Components.Battery): BdDetailInfo<Double, Double> {
    return create(bdDetailsSharedComponentDetailsTexts.minimumPackTemperature(),
      battery.DataPoints.MinimumPackTemperature)
      .setUnitHint(UnitHint.TEMPERATURE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getDurationInThermalProtection(battery: Components.Battery): BdDetailInfo<Long, Long> {
    return create(bdDetailsSharedComponentDetailsTexts.durationInThermalProtection(),
      battery.DataPoints.DurationInThermalProtection)
      .setConverter { value -> value / 60 }
      .setUnitHint(UnitHint.MINUTES)
      .build()
  }

  fun getDeliveredWhOverLifetime(battery: Components.Battery): BdDetailInfo<Long, Double> {
    return create(bdDetailsSharedComponentDetailsTexts.deliveredKWhOverLifetime(),
      battery.DataPoints.DeliveredWhOverLifetime)
      .setConverter { value -> value / 1000.0 }
      .setUnitHint(UnitHint.KILO_WATT_HOURS)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getPresentCellTemperature(battery: Components.Battery): BdDetailInfo<Double, Double> {
    return create(bdDetailsSharedComponentDetailsTexts.currentPackTemperature(),
      battery.DataPoints.PresentCellTemperature)
      .setUnitHint(UnitHint.TEMPERATURE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getNumberOfChargeCycles(battery: Components.Battery): BdDetailInfo<Double, Int> {
    return create(bdDetailsSharedComponentDetailsTexts.numberOfChargeCycles(),
      battery.DataPoints.NumberOfFullChargeCycles).setConverter { obj -> obj.toInt() }.build()
  }

  fun getMaximumChargingCurrent(battery: Components.Battery): BdDetailInfo<Double, Double> {
    return create(bdDetailsSharedComponentDetailsTexts.maximumChargingCurrent(),
      battery.DataPoints.MaximumChargingCurrent)
      .setUnitHint(UnitHint.AMPERE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  val batteryKeyLockNumber: BdDetailInfo<String, String> = simple(
    bdDetailsSharedSystemDetailsTexts.batteryLockKeyNumber(), bduDps.BatteryKeyLockNumber)

  //endregion
  //region bcm
  val batteryStatusBcm: BdDetailInfo<InternalBatteryStatus, String> = create(
    bdDetailsSharedComponentDetailsTexts.stateOfCharge(), bcmDps.BatteryStatus)
    .setConverterBinding { configurationDetailsI18n.translate(it) }
    .setTooltip(bdDetailsSharedComponentDetailsTexts.sixtySecondAfterStartAvailableTooltip()) { true }
    .build()
  val batteryVoltageBcm: BdDetailInfo<Int, Double> = create(bdDetailsSharedComponentDetailsTexts.internalBatterySOC(),
    bcmDps.BatteryVoltage)
    .setConverter { value -> value / 1000.0 }
    .setUnitHint(UnitHint.VOLT)
    .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
    .setTooltip(bdDetailsSharedComponentDetailsTexts.sixtySecondAfterStartAvailableTooltip()) { true }
    .build()
  val transportationModeConfiguration: BdDetailInfo<TransportationModeConfiguration, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.transportModeActivated(), bcmDps.TransportationModeConfiguration)
    .setConverter(BooleanTranslator.toYesNo { obj -> obj.transportationMode })
    .build()
  val shippingMode: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.shippingModeActivated(), bcmDps.ShippingMode)
    .setConverter(BooleanTranslator.not(BooleanTranslator.booleanToYesNo()))
    .build()
  val alarmFeatureEnabledConfiguration: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.alarmActivated(), bcmDps.AlarmFeatureEnabledConfiguration)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .build()
  val latestGnssTimestamp: BdDetailInfo<Long, String> = create(bdDetailsSharedComponentDetailsTexts.lastGPSTimestamp(),
    bcmDps.LatestGnssTimestamp)
    .setConverter(typeTranslator.latestGnssTimestampTranslator)
    .setGlobalStateFilter(dataPointFilter.latestGnssTimestampFilter,
      dataPointFilter.latestGnssTimestampFilterDependencies)
    .build()
  val alarmFeatureSettingsMotionAlarm: BdDetailInfo<AlarmFeatureSetting, String> = create<AlarmFeatureSetting>(
    bdDetailsSharedComponentDetailsTexts.motionAlarm())
    .setIdFromDataPoint(bcmDps.AlarmFeatureSettings)
    .setConverterBinding { configurationDetailsI18n.translate(it) }
    .setIdSuffix(BdDetailsIdSuffix.MOTION_ALARM)
    .build()
  val alarmFeatureSettingsMotionAlarmOld: BdDetailInfo<AlarmFeatureSettings, String> = create(
    bdDetailsSharedComponentDetailsTexts.motionAlarm(), bcmDps.AlarmFeatureSettings).setConverterBinding {
    configurationDetailsI18n.translate(it.alarmOnMovement)
  }.setIdSuffix(BdDetailsIdSuffix.MOTION_ALARM).build()
  val alarmFeatureSettingsSignificantMotionAlarm: BdDetailInfo<AlarmFeatureSetting, String> = create<AlarmFeatureSetting>(
    bdDetailsSharedComponentDetailsTexts.significantMotionAlarm())
    .setIdFromDataPoint(bcmDps.AlarmFeatureSettings)
    .setConverterBinding {
      configurationDetailsI18n.translate(it)
    }
    .setIdSuffix(BdDetailsIdSuffix.SIGNIFICANT_MOTION_ALARM)
    .build()
  val alarmFeatureSettingsSignificantMotionAlarmOld: BdDetailInfo<AlarmFeatureSettings, String> = create(
    bdDetailsSharedComponentDetailsTexts.significantMotionAlarm(), bcmDps.AlarmFeatureSettings).setConverterBinding {
    configurationDetailsI18n.translate(it.alarmOnSignificantMovement)
  }.setIdSuffix(BdDetailsIdSuffix.SIGNIFICANT_MOTION_ALARM).build()

  // treat empty/blank as "Not available"
  val modemFirmwareVersion: BdDetailInfo<String, String> = create(
    bdDetailsSharedComponentDetailsTexts.modemFirmwareVersion(), bcmDps.ModemFirmwareVersion)
    .setGlobalStateFilter(dataPointFilter.blankFilter, emptySet()) // treat empty/blank as "Not available"
    .build()

  //endregion
  //region bdu
  val primarySpeedSource: BdDetailInfo<SpeedSourceConfigurationEnum, String> = create(
    bdDetailsSharedComponentDetailsTexts.primarySpeedSensorIBD(), bduDps.SpeedSource)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .build()
  val secondSpeedSource: BdDetailInfo<OemSpeedSourceConfiguration, String> = create(
    configurationDetailsI18n.translation.secondSpeedSource(), bduDps.OemSpeedSourceConfiguration)
    .setConverter { obj -> obj.oemSecondSpeedSource }
    .chainConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .build()
  val highPowerPortActive: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.highPowerPortConfigurationIBD(), bduDps.HighPowerPortActive)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setIdSuffix(BdDetailsIdSuffix.HIGH_POWER_PORT_ACTIVE)
    .setVisibility(dataPointFilter.getLowHighPowerPortFilterOld(),
      dataPointFilter.lowHighPowerPortFilterOldDependencies)
    .build()
  val lowPowerPortActive: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.lowPowerPortConfigurationIBD(), bduDps.LowPowerPortActive)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setIdSuffix(BdDetailsIdSuffix.LOW_POWER_PORT_ACTIVE)
    .setVisibility(dataPointFilter.getLowHighPowerPortFilterOld(),
      dataPointFilter.lowHighPowerPortFilterOldDependencies)
    .build()
  val multiPurposePowerPort: BdDetailInfo<MultiPurposePortConfigurationEnum, String> = create(
    bdDetailsSharedComponentDetailsTexts.multiPurposePort(), bduDps.MultiPurposePortStatus)
    .setConverter { MultiPurposePortStatus.of(it) }
    .chainConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .setVisibility(dataPointFilter.getMultiPurposePortFilterOld(),
      dataPointFilter.multiPurposePortFilterOldDependencies)
    .build()
  val bikeIdBdu: BdDetailInfo<UUID, UUID> = simple(bdDetailsSharedComponentDetailsTexts.boschSystemId(), bduDps.BikeId)
  val bduLockFeatureEnabled: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedComponentDetailsTexts.componentLockFeatureEnabled())
    .setIdFromDataPoint(bduDps.ComponentLockConfiguration)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setGlobalStateFilter(dataPointFilter.getBduLockFilter(), dataPointFilter.bduLockFilterDependencies)
    .build()
  val componentLockedBdu: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.componentLocked(), bduDps.ComponentLocked)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setGlobalStateFilter(dataPointFilter.getBduLockFilter(), dataPointFilter.bduLockFilterDependencies)
    .build()

  fun componentLockFeatureEnabledBdu(): BdDetailInfo<ComponentLockConfiguration, BooleanText> {
    return create(bdDetailsSharedComponentDetailsTexts.componentLockFeatureEnabled(), bduDps.ComponentLockConfiguration)
      .setConverter(BooleanTranslator.toYesNo { obj -> obj.componentLockFeatureEnabled })
      .setIdSuffix(BdDetailsIdSuffix.IS_LOCK_FEATURE_ENABLED)
      .setGlobalStateFilter(dataPointFilter.getBduLockFilter(), dataPointFilter.bduLockFilterDependencies)
      .build()
  }

  val componentLockNonceBdu: BdDetailInfo<ComponentLockConfiguration, String> = create(
    bdDetailsSharedComponentDetailsTexts.componentNonceValue(), bduDps.ComponentLockConfiguration)
    .setConverter(typeTranslator.componentLockConfigurationTranslator)
    .setIdSuffix(BdDetailsIdSuffix.LOCK_NONCE_VALUE)
    .setVisibility({ lockFeature -> lockFeature?.componentLockFeatureEnabled == true }, setOf())
    .build()
  val oemBikeId: BdDetailInfo<String, String> = simple(bdDetailsSharedSystemDetailsTexts.oemBikeID(), bduDps.OemBikeId)
  val oemBikeModelId: BdDetailInfo<String, String> = simple(bdDetailsSharedSystemDetailsTexts.bikeModelId(),
    bduDps.OemBikeModelId)
  val oemBrandName: BdDetailInfo<String, String> = simple(bdDetailsSharedSystemDetailsTexts.oemBrandIdentifier(),
    bduDps.OemBrandName)
  val oemManufacturingDate: BdDetailInfo<LocalDate, String> = create<LocalDate>(
    bdDetailsSharedSystemDetailsTexts.oemManufacturingDate())
    .setIdFromDataPoint(bduDps.OemManufacturingDate)
    .setConverter(typeTranslator.bikeDateTranslatorDate)
    .build()
  val oemManufacturingDateOld: BdDetailInfo<DateDDMMYYYY, String> = create(
    bdDetailsSharedSystemDetailsTexts.oemManufacturingDate(), bduDps.OemManufacturingDate)
    .setConverter(typeTranslator.bikeDateTranslatorDateDDMMYYYY)
    .build()
  val oemManufacturingLocation: BdDetailInfo<String, String> = simple(
    bdDetailsSharedSystemDetailsTexts.oemManufacturingLocation(), bduDps.OemManufacturingLocation)
  val oemManufacturingLine: BdDetailInfo<String, String> = simple(
    bdDetailsSharedSystemDetailsTexts.oemManufacturingLine(), bduDps.OemManufacturingLine)
  val speedManipulationOld: BdDetailInfo<SpeedManipulationStatus, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.tuningFlag(), bduDps.SpeedManipulationStatus)
    .setConverter(BooleanTranslator.toYesNo { obj -> obj.status })
    .build()
  val speedManipulation: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedSystemDetailsTexts.tuningFlag())
    .setIdFromDataPoint(bduDps.SpeedManipulationStatus)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .build()
  val tuningDetection: BdDetailInfo<TuningDetectionInformation, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.tuningFlag(), bduDps.TuningDetection)
    .setConverter(BooleanTranslator.toYesNo { obj -> obj.tuningDetectionFlag })
    .build()
  val rearWheelCircumferenceOem: BdDetailInfo<Double, Double> = create(
    bdDetailsSharedSystemDetailsTexts.rearWheelCircumference(), bduDps.RearWheelCircumferenceOem)
    .setUnitHint(UnitHint.MM)
    .build()
  val rearWheelCircumferenceUser: BdDetailInfo<Double, Double> = create(
    bdDetailsSharedSystemDetailsTexts.rearWheelCircumfereenceUser(), bduDps.RearWheelCircumferenceUser)
    .setUnitHint(UnitHint.MM)
    .build()
  val maximumGearRatio: BdDetailInfo<Double, Double> = simple(bdDetailsSharedSystemDetailsTexts.maxGearRatio(),
    bduDps.MaximumGearRatio)
  val maximumAvailableMotorTorque: BdDetailInfo<MaximumMotorTorque, Long> = create(
    bdDetailsSharedComponentDetailsTexts.maximumAvailableMotorTorque(), bduDps.MaximumAvailableMotorTorque)
    .setConverter { obj -> obj.value() }
    .chainConverter { a -> a.roundToLong() }
    .setUnitHint(UnitHint.NEWTON_METRE)
    .build()
  val applicationGearshiftCurrentNameOld: BdDetailInfo<IdentifierAvailableApplication, String> = createForApplicationName(
    bdDetailsSharedSystemDetailsTexts.applicationGearshiftCurrent(), bduDps.GearshiftApplicationAvailable)
  val applicationGearshiftCurrentName: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedSystemDetailsTexts.applicationGearshiftCurrent())
    .setIdFromDataPoint(bduDps.GearshiftApplicationAvailable)
    .setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME)
    .build()
  val applicationGearshiftCurrentIdOld: BdDetailInfo<IdentifierAvailableApplication, String> = createForApplicationId(
    bdDetailsSharedSystemDetailsTexts.applicationGearshiftCurrentID(), bduDps.GearshiftApplicationAvailable)
  val applicationGearshiftCurrentId: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedSystemDetailsTexts.applicationGearshiftCurrentID())
    .setIdFromDataPoint(bduDps.GearshiftApplicationAvailable)
    .setIdSuffix(BdDetailsIdSuffix.CONFIG_ID)
    .build()
  val walkAssistConfigurableIbdOld: BdDetailInfo<WalkAssistConfigurationOem, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.walkassistEnabledIBD(), bduDps.WalkAssistConfigurationOem)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.walkAssistConfigurable })
    .setIdSuffix(BdDetailsIdSuffix.WALK_ASSIST_CONFIGURABLE)
    .build()
  val walkAssistConfigurableIbd: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedSystemDetailsTexts.walkassistEnabledIBD())
    .setIdFromDataPoint(bduDps.WalkAssistConfigurationOem)
    .setConverter(BooleanTranslator.booleanToEnabledDisabled())
    .setIdSuffix(BdDetailsIdSuffix.WALK_ASSIST_CONFIGURABLE)
    .build()
  val walkAssistEnabledOld: BdDetailInfo<WalkAssistConfiguration, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.walkAssistConfigurableByIBD(), bduDps.WalkAssistConfiguration)
    .setConverter(BooleanTranslator.toYesNo { obj -> obj.enabled })
    .setIdSuffix(BdDetailsIdSuffix.WALK_ASSIST_ENABLED)
    .build()
  val walkAssistEnabled: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedSystemDetailsTexts.walkAssistConfigurableByIBD())
    .setIdFromDataPoint(bduDps.WalkAssistConfiguration)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setIdSuffix(BdDetailsIdSuffix.WALK_ASSIST_ENABLED)
    .build()
  val walkAssistConfigurationMaximumSpeedOld: BdDetailInfo<WalkAssistConfiguration, Double> = create(
    configurationDetailsI18n.translation.walkAssistSpeed(), bduDps.WalkAssistConfiguration)
    .setConverter { walkAssistConfiguration -> walkAssistConfiguration.maximumSpeed / 100.0 }
    .setUnitHint(UnitHint.KMH_MPH)
    .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
    .build()
  val walkAssistConfigurationMaximumSpeed: BdDetailInfo<Double, Double> = create<Double>(
    configurationDetailsI18n.translation.walkAssistSpeed())
    .setIdFromDataPoint(bduDps.WalkAssistConfiguration)
    .setUnitHint(UnitHint.KMH_MPH)
    .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
    .build()
  val maxAssistantSpeed: BdDetailInfo<Double, Int> = create<Double>(bdDetailsSharedSystemDetailsTexts.maxAssistSpeed())
    .setConverter { it.toInt() }
    .setUnitHint(UnitHint.KMH_MPH)
    .build()
  val oemFreeTextField: BdDetailInfo<String, String> = simple(bdDetailsSharedSystemDetailsTexts.oemFreeTextField(),
    bduDps.OemFreeTextField)
  val applicationProductCurrentNameOld: BdDetailInfo<IdentifierAvailableApplication, String> = createForApplicationName(
    bdDetailsSharedSystemDetailsTexts.productLine(), bduDps.ProductApplicationAvailable)
  val applicationProductCurrentName: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedSystemDetailsTexts.productLine())
    .setIdFromDataPoint(bduDps.ProductApplicationAvailable)
    .setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME)
    .build()
  val applicationProductCurrentIdOld: BdDetailInfo<IdentifierAvailableApplication, String> = createForApplicationId(
    bdDetailsSharedSystemDetailsTexts.applicationProductCurrent(), bduDps.ProductApplicationAvailable)
  val applicationProductCurrentId: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedSystemDetailsTexts.applicationProductCurrent())
    .setIdFromDataPoint(bduDps.ProductApplicationAvailable)
    .setIdSuffix(BdDetailsIdSuffix.CONFIG_ID)
    .build()
  val bikeCategoryOld: BdDetailInfo<BikeCategoryEnum, String> = create(bdDetailsSharedSystemDetailsTexts.bikeCategory(),
    bduDps.BikeCategory).setConverterBinding { value -> configurationDetailsI18n.translate(value) }.build()
  val bikeCategory: BdDetailInfo<Bes3BikeCategory, String> = create<Bes3BikeCategory>(
    bdDetailsSharedSystemDetailsTexts.bikeCategory())
    .setIdFromDataPoint(bduDps.BikeCategory)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value.toMessageBus()) }
    .build()
  val applicationRegioSpeedCurrentNameOld: BdDetailInfo<IdentifierAvailableApplication, String> = createForApplicationName(
    bdDetailsSharedSystemDetailsTexts.applicationRegioSpeedCurrent(), bduDps.RegioSpeedApplicationAvailable)
  val applicationRegioSpeedCurrentName: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedSystemDetailsTexts.applicationRegioSpeedCurrent())
    .setIdFromDataPoint(bduDps.RegioSpeedApplicationAvailable)
    .setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME)
    .build()
  val applicationRegioSpeedCurrentIdOld: BdDetailInfo<IdentifierAvailableApplication, String> = createForApplicationId(
    bdDetailsSharedSystemDetailsTexts.applicationRegioSpeedCurrentID(), bduDps.RegioSpeedApplicationAvailable)
  val applicationRegioSpeedCurrentId: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedSystemDetailsTexts.applicationRegioSpeedCurrentID())
    .setIdFromDataPoint(bduDps.RegioSpeedApplicationAvailable)
    .setIdSuffix(BdDetailsIdSuffix.CONFIG_ID)
    .build()
  val startAssistModeConfiguration: BdDetailInfo<StartAssistModePositionEnum, String> = create(
    configurationDetailsI18n.translation.startupAssistMode(), bduDps.StartAssistModeConfiguration)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .setVisibility({ false }, setOf())
    .build()
  val highPowerPortConfigurableByIbdOld: BdDetailInfo<OemPortConfiguration, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.highPowerPortConfigurableByIBD(), bduDps.OemPortConfiguration)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.highPowerPortConfigurableByIbd })
    .setIdSuffix(BdDetailsIdSuffix.HIGH_POWER_PORT_CONFIGURABLE)
    .setVisibility(dataPointFilter.getLowHighPowerPortFilterOld(),
      dataPointFilter.lowHighPowerPortFilterOldDependencies)
    .build()
  val highPowerPortConfigurableByIbd: BdDetailInfo<Bes3OemPortConfiguration, BooleanText> = create<Bes3OemPortConfiguration>(
    bdDetailsSharedSystemDetailsTexts.highPowerPortConfigurableByIBD())
    .setIdFromDataPoint(bduDps.OemPortConfiguration)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.highPowerPortConfigurableByIbd })
    .setIdSuffix(BdDetailsIdSuffix.HIGH_POWER_PORT_CONFIGURABLE)
    .setVisibility(dataPointFilter.lowHighPowerPortFilter, setOf())
    .build()
  val lowPowerPortConfigurableByIbdOld: BdDetailInfo<OemPortConfiguration, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.lowPowerPortConfigurableByIBD(), bduDps.OemPortConfiguration)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.lowPowerPortConfigurableByIbd })
    .setIdSuffix(BdDetailsIdSuffix.LOW_POWER_PORT_CONFIGURABLE)
    .setVisibility(dataPointFilter.getLowHighPowerPortFilterOld(),
      dataPointFilter.lowHighPowerPortFilterOldDependencies)
    .build()
  val lowPowerPortConfigurableByIbd: BdDetailInfo<Bes3OemPortConfiguration, BooleanText> = create<Bes3OemPortConfiguration>(
    bdDetailsSharedSystemDetailsTexts.lowPowerPortConfigurableByIBD())
    .setIdFromDataPoint(bduDps.OemPortConfiguration)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.lowPowerPortConfigurableByIbd })
    .setIdSuffix(BdDetailsIdSuffix.LOW_POWER_PORT_CONFIGURABLE)
    .setVisibility(dataPointFilter.lowHighPowerPortFilter, setOf())
    .build()
  val multiPurposePortConfigurableByIbdOld: BdDetailInfo<OemMultiPurposePortConfiguration, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.multiPurposePortConfigurableByIBD(), bduDps.OemMultiPurposePortConfiguration)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.multiPurposePortConfigurableByIbd })
    .setIdSuffix(BdDetailsIdSuffix.MULTI_PURPOSE_PORT_CONFIGURABLE)
    .setVisibility(dataPointFilter.getMultiPurposePortFilterOld(),
      dataPointFilter.multiPurposePortFilterOldDependencies)
    .build()
  val multiPurposePortConfigurableByIbd: BdDetailInfo<Bes3MultiPurposePortConfiguration, BooleanText> = create<Bes3MultiPurposePortConfiguration>(
    bdDetailsSharedSystemDetailsTexts.multiPurposePortConfigurableByIBD())
    .setIdFromDataPoint(bduDps.OemMultiPurposePortConfiguration)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj -> obj.multiPurposePortConfigurableByIbd })
    .setIdSuffix(BdDetailsIdSuffix.MULTI_PURPOSE_PORT_CONFIGURABLE)
    .setVisibility(dataPointFilter.multiPurposePortFilter, setOf())
    .build()
  val bikeLightAvailable: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.bikeLightAvailable(), bduDps.BikeLightAvailable)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .build()
  val bikeLightConfigurationOld: BdDetailInfo<BikeLightConfigurationEnum, String> = create(
    bdDetailsSharedSystemDetailsTexts.bikeLightConfiguration(), bduDps.BikeLightConfiguration)
    .setConverterBinding { value: BikeLightConfigurationEnum -> configurationDetailsI18n.translate(value) }
    .setGlobalStateFilter(dataPointFilter.getLightAvailableFilterOld(),
      dataPointFilter.lightAvailableFilterDependencies)
    .build()
  val bikeLightConfiguration: BdDetailInfo<Bes3BikeLightConfiguration, String> = create<Bes3BikeLightConfiguration>(
    bdDetailsSharedSystemDetailsTexts.bikeLightConfiguration())
    .setIdFromDataPoint(bduDps.BikeLightConfiguration)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value.value.toMessageBus()) }
    .setGlobalStateFilter(dataPointFilter.lightAvailableFilter, setOf())
    .build()
  val bikeLightPower: BdDetailInfo<Double, Double> = create(bdDetailsSharedSystemDetailsTexts.bikeLightPower(),
    bduDps.BikeLightPower)
    .setUnitHint(UnitHint.WATT)
    .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
    .setGlobalStateFilter(dataPointFilter.getLightAvailableFilterOld(),
      dataPointFilter.lightAvailableFilterDependencies)
    .build()
  val bikeLightConfigurableIbdOld: BdDetailInfo<BikeLightConfigurationOem, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.bikeLightConfigurationOEM(), bduDps.BikeLightConfigurationOem)
    .setConverter(BooleanTranslator.toEnabledDisabled { obj: BikeLightConfigurationOem -> obj.bikeLightConfigurable })
    .build()
  val bikeLightConfigurableIbd: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedSystemDetailsTexts.bikeLightConfigurationOEM())
    .setIdFromDataPoint(bduDps.BikeLightConfigurationOem)
    .setConverter(BooleanTranslator.booleanToEnabledDisabled())
    .build()

  fun getConnectModuleReady(isCustomerReport: Boolean, isIbd: Boolean): BdDetailInfo<Boolean, BooleanText> {
    return create(bdDetailsSharedSystemDetailsTexts.connectModuleReady(), bduDps.ConnectModuleReady)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .setVisibility({ isReady -> ((!isCustomerReport && !isIbd) || (isReady == true)) }, setOf())
      .build()
  }

  val rangeExtenderReady: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.rangeExtenderReady(), bduDps.RangeExtenderReady)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .build()
  // endregion

  // region bes2 bdu
  val autoGearEnabled: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedComponentDetailsTexts.autoGearEnabled()).setConverter(BooleanTranslator.booleanToYesNo()).build()
  val autoDownShift: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedComponentDetailsTexts.autoDownShift()).setConverter(BooleanTranslator.booleanToYesNo()).build()
  val defaultGear: BdDetailInfo<Int, Int> = create<Int>(bdDetailsSharedComponentDetailsTexts.defaultGear()).build()
  val gearboxHwVersion: BdDetailInfo<Semver, Semver> = create<Semver>(
    bdDetailsSharedComponentDetailsTexts.hwVersion()).build()
  val gearboxProductId: BdDetailInfo<Int, Int> = create<Int>(bdDetailsSharedComponentDetailsTexts.productId()).build()
  val gearboxSerialNumber: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedComponentDetailsTexts.serialNumber()).build()
  val gearboxSoftwareVersion: BdDetailInfo<Semver, Semver> = create<Semver>(
    bdDetailsSharedComponentDetailsTexts.swVersion()).build()
  val gearboxVendorId: BdDetailInfo<Bes2VendorId, Bes2VendorId> = create<Bes2VendorId>(
    bdDetailsSharedComponentDetailsTexts.vendorId()).build()
  val gearboxType: BdDetailInfo<Bes2GearboxType, Bes2GearboxType> = create<Bes2GearboxType>(
    bdDetailsSharedComponentDetailsTexts.gearboxType()).build()
  val numberOfGears: BdDetailInfo<Int, Int> = create<Int>(bdDetailsSharedComponentDetailsTexts.numberOfGears()).build()
  val disablerFunction: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedComponentDetailsTexts.disablerFunction()).setConverter(BooleanTranslator.booleanToYesNo()).build()
  val disablerFunctionStatus: BdDetailInfo<Boolean, BooleanText> = create<Boolean>(
    bdDetailsSharedComponentDetailsTexts.disablerFunctionStatus())
    .setConverter(BooleanTranslator.booleanToYesNo())
    .build()
  val disablerRecoveryIdentifier: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedComponentDetailsTexts.disablerRecoveryIdentifier())
    .setVisibility({ identifier -> identifier == null || identifier.isNotEmpty() }, setOf())
    .build()
  val componentType = create<Bes2ComponentType>(bdDetailsSharedComponentDetailsTexts.componentType())
    .setConverter { it.name }
    .build()
  val manufacturingDate = create<LocalDate>(bdDetailsSharedComponentDetailsTexts.dateOfManufacture()).setConverter {
    formatter.formatDate(it, FormatStyle.SHORT)
  }.build()


  val absVariantChecksum: BdDetailInfo<UByte, String> = create(
    bdDetailsSharedComponentDetailsTexts.absVariantChecksum()) {
    this.setConverter { "0x${Hex.encodeHexString(byteArrayOf(it.toByte())).uppercase()}" }
  }
  val absVariantId: BdDetailInfo<UByte, String> = create(bdDetailsSharedComponentDetailsTexts.absVariantId()) {
    this.setConverter { "0x${Hex.encodeHexString(byteArrayOf(it.toByte())).uppercase()}" }
  }
  val applicationId: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedComponentDetailsTexts.applicationId()).build()
  val bes2BikeCategory: BdDetailInfo<Bes2BikeCategory, String> = create(
    bdDetailsSharedComponentDetailsTexts.bes2BikeCategory()) {
    this.setConverterBinding(configurationDetailsI18n::translate)
  }
  val bikeLightOutput: BdDetailInfo<Bes2BduLightOutput, Int> = create(
    bdDetailsSharedComponentDetailsTexts.bikeLightOutput()) {
    this.setConverter {
      when (it) {
        Bes2BduLightOutput.INVALID -> 6
        Bes2BduLightOutput._6V -> 6
        Bes2BduLightOutput._12V -> 12
      }
    }.setUnitHint(UnitHint.VOLT)
  }
  val bes2BikeLightConfiguration: BdDetailInfo<Bes2BikeLightConfiguration, String> = create(
    bdDetailsSharedSystemDetailsTexts.bikeLightConfiguration()) {
    this.setConverter {
      when (it) {
        Bes2BikeLightConfiguration.ALWAYS_OFF -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF
        Bes2BikeLightConfiguration.USE_LIGHT_STATUS_AT_SHUTDOWN -> Bes3BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN
        Bes2BikeLightConfiguration.ALWAYS_ON -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_ON
      }
    }.chainConverterBinding { configurationDetailsI18n.translate(it.toMessageBus()) }
  }
  val driveOffEnabled: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedComponentDetailsTexts.driveOffEnabled()) {
    this.setConverter(BooleanTranslator.booleanToYesNo())
  }
  val minimumGearRatio: BdDetailInfo<Double, Double> = create(bdDetailsSharedComponentDetailsTexts.minimumGearRatio()) {
    this
  }
  val modelYear: BdDetailInfo<Bes2ModelYear, String> = create(bdDetailsSharedComponentDetailsTexts.modelYear()) {
    this.setConverter {
      when (it) {
        Bes2ModelYear.BEFORE_MY17 -> "< MY17"
        Bes2ModelYear.UNDEFINED -> configurationDetailsI18n.sharedProperties.unknown().get()
        else -> it.name
      }
    }
  }
  val rearWheelCircumferenceChecksum: BdDetailInfo<UShort, String> = create(
    bdDetailsSharedComponentDetailsTexts.rearWheelCircumferenceChecksum()) {
    this.setConverter { "0x${Hex.encodeHexString(ByteBuffer.allocate(2).putShort(it.toShort()).array()).uppercase()}" }
  }
  // endregion

  // region bes2 bui
  val purionBatteryChargeState = create<Bes2BuiPurionBatteryChargeState>(
    bdDetailsSharedComponentDetailsTexts.purionBatteryChargeState())
    .setConverter(BooleanTranslator.toOkNotOk { it == Bes2BuiPurionBatteryChargeState.OK })
    .build()
  val nyonBatteryChargeValue: BdDetailInfo<Int, Int> = create<Int>(
    bdDetailsSharedComponentDetailsTexts.nyonBatteryChargeValue()).setUnitHint(UnitHint.PERCENT).build()
  val backendSoftwareVersion: BdDetailInfo<Semver, Semver> = create<Semver>(
    bdDetailsSharedComponentDetailsTexts.softwareVersionBackend()).build()
  val frontendSoftwareVersion: BdDetailInfo<Semver, Semver> = create<Semver>(
    bdDetailsSharedComponentDetailsTexts.swVersion()).build()
  val mapSoftwareVersion: BdDetailInfo<Semver, String> = create(
    bdDetailsSharedComponentDetailsTexts.mapSoftwareVersion()) {
    this.setConverter { semver ->
      val customMapVersion = StringBuilder()
      customMapVersion.append(semver.major * 256 + semver.minor)
      if (semver.patch < 10) {
        customMapVersion.append(0)
      }
      customMapVersion.append(semver.patch)
      if (semver.build.length < 2) {
        customMapVersion.append(0)
      }
      customMapVersion.append(semver.build)
      customMapVersion.toString()
    }
  }
  val tripTime: BdDetailInfo<Duration, String> = create<Duration>(bdDetailsSharedSystemDetailsTexts.tripTime())
    .setConverter {
      val hour = it.inWholeHours
      val minute = it.inWholeMinutes - (it.inWholeHours * 60)
      "%02d:%02d".format(hour, minute)
    }
    .build()
  val tripDistance: BdDetailInfo<Double, Double> = create<Double>(bdDetailsSharedSystemDetailsTexts.tripDistance())
    .setNumberFormat(Formatting.EXACTLY_TWO_DECIMALS)
    .setUnitHint(UnitHint.KM_MI)
    .build()
  val maxSpeed: BdDetailInfo<Double, Int> = create<Double>(bdDetailsSharedSystemDetailsTexts.maxSpeed())
    .setConverter { it.toInt() }
    .setUnitHint(UnitHint.KMH_MPH)
    .build()
  //endregion

  // region bes2 bas
  val absPartNumberKit: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedComponentDetailsTexts.absPartNumberKit()).build()
  val absPartNumberHydraulicUnit: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedComponentDetailsTexts.absPartNumberHydraulicUnit()).build()
  val absSerialNumber: BdDetailInfo<String, String> = create<String>(
    bdDetailsSharedComponentDetailsTexts.absSerialNumber()).build()
  val absSoftwareVersion: BdDetailInfo<Semver, Semver> = create<Semver>(
    bdDetailsSharedComponentDetailsTexts.absSoftwareVersion()).build()
  val absHardwareVersion: BdDetailInfo<Semver, Semver> = create<Semver>(
    bdDetailsSharedComponentDetailsTexts.absHardwareVersion()).build()
  val absManufactureDate: BdDetailInfo<LocalDate, LocalDate> = create<LocalDate>(
    bdDetailsSharedComponentDetailsTexts.absManufactureDate()).build()

  val absNumberOfControls: BdDetailInfo<Int, Int> = create<Int>(
    bdDetailsSharedComponentDetailsTexts.absNumberOfControls()).build()
  val absNumberOfFrontWheelSlipEvents: BdDetailInfo<Int, Int> = create<Int>(
    bdDetailsSharedComponentDetailsTexts.absNumberOfFrontWheelSlipEvents()).build()
  val absNumberOfRearWheelLiftEvents: BdDetailInfo<Int, Int> = create<Int>(
    bdDetailsSharedComponentDetailsTexts.absNumberOfRearWheelLiftEvents()).build()
  val absSynchronizationStatus: BdDetailInfo<Bes2AbsSynchronizationStatus, String> = create<Bes2AbsSynchronizationStatus>(
    bdDetailsSharedComponentDetailsTexts.absSynchronizationStatus()).setConverterBinding { status ->
    configurationDetailsI18n.translate(status)
  }.build()
  val absNumberOfSoftwareUpdates: BdDetailInfo<Int, Int> = create<Int>(
    bdDetailsSharedComponentDetailsTexts.absNumberOfSoftwareUpdates()).build()
  val absWssTestStatusFront: BdDetailInfo<AbsWssTestStatus, String> = create<AbsWssTestStatus>(
    bdDetailsSharedComponentDetailsTexts.absWssTestFront()).setConverterBinding { status ->
    configurationDetailsI18n.translate(status)
  }.build()
  val absWssTestStatusBack: BdDetailInfo<AbsWssTestStatus, String> = create<AbsWssTestStatus>(
    bdDetailsSharedComponentDetailsTexts.absWssTestBack()).setConverterBinding { status ->
    configurationDetailsI18n.translate(status)
  }.build()
  // endregion

  // region bes2 bms
  val batteryCode = create<ByteArray>(bdDetailsSharedComponentDetailsTexts.batteryCode()).setConverter {
    val hexedValue = Hex.encodeHexString(it)
    "0x${hexedValue.substring(0 until min(10, hexedValue.length))}..."
  }.build()

  val deliveredAhOverLifetime = create<Double>(bdDetailsSharedComponentDetailsTexts.deliveredKAhOverLifetime())
    .setConverter { it / 1000.0 }
    .setUnitHint(UnitHint.KILO_AMPERE_HOURS)
    .build()

  val minimumCellVoltage = create<Double>(bdDetailsSharedComponentDetailsTexts.minimumCellVoltage())
    .setUnitHint(UnitHint.VOLT)
    .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
    .build()
  //endregion

  //region brc
  val bikeIdBrc: BdDetailInfo<UUID, UUID> = simple(bdDetailsSharedComponentDetailsTexts.boschSystemId(), brcDps.BikeId)
  val internalBatteryVoltageBrc: BdDetailInfo<Int, Double> = create(
    bdDetailsSharedComponentDetailsTexts.internalBatterySOC(), brcDps.InternalBatteryVoltage)
    .setConverter { it / 1000.0 }
    .setUnitHint(UnitHint.VOLT)
    .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
    .build()
  val timeBrcOld: BdDetailInfo<Timestamp, String> = create(bdDetailsSharedComponentDetailsTexts.time(), brcDps.Time)
    .setConverter(typeTranslator.timestampTranslatorOld)
    .build()
  val timeBrc: BdDetailInfo<Instant, String> = create<Instant>(bdDetailsSharedComponentDetailsTexts.time())
    .setIdFromDataPoint(brcDps.Time)
    .setConverter(typeTranslator.timestampTranslator)
    .build()
  val language: BdDetailInfo<String, String> = create(bdDetailsSharedSystemDetailsTexts.language(), brcDps.Language)
    .setConverter { localeStr -> SystemLanguage.fromLocaleString(localeStr) }
    .chainConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .build()
  val bes2language: BdDetailInfo<Bes2BuiLanguage, String> = create(bdDetailsSharedSystemDetailsTexts.language()) {
    this.setConverter { lang ->
      val bdLanguage = when (lang) {
        Bes2BuiLanguage.GERMAN -> BdLanguage.GERMAN
        Bes2BuiLanguage.ENGLISH -> BdLanguage.ENGLISH
        Bes2BuiLanguage.FRENCH -> BdLanguage.FRENCH
        Bes2BuiLanguage.ITALIAN -> BdLanguage.ITALIAN
        Bes2BuiLanguage.SPANISH -> BdLanguage.SPANISH
        Bes2BuiLanguage.JAPANESE -> BdLanguage.JAPANESE
        Bes2BuiLanguage.DUTCH -> BdLanguage.DUTCH
        Bes2BuiLanguage.INDEPENDENT -> null
        Bes2BuiLanguage.DANISH -> BdLanguage.DANISH
        Bes2BuiLanguage.SWEDISH -> BdLanguage.SWEDISH
        Bes2BuiLanguage.PORTUGUESE -> BdLanguage.PORTUGUESE
      }
      bdLanguage?.locale?.getDisplayLanguage(languageWrapper.selectedLanguageProperty().get().locale)
        ?: configurationDetailsI18n.sharedProperties.unknown().get()
    }
  }
  val timeFormatOld: BdDetailInfo<TimeFormatEnum, String> = create(bdDetailsSharedSystemDetailsTexts.timeFormat(),
    brcDps.TimeFormat).setConverterBinding { value -> configurationDetailsI18n.translate(value) }.build()
  val timeFormat: BdDetailInfo<BikeTimeFormat, String> = create<BikeTimeFormat>(
    bdDetailsSharedSystemDetailsTexts.timeFormat())
    .setIdFromDataPoint(brcDps.TimeFormat)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value.toMessageBus()) }
    .build()
  val timeZoneOld: BdDetailInfo<TimeZone, String> = create(bdDetailsSharedSystemDetailsTexts.timeZone(),
    brcDps.TimeZone).setConverter { obj -> obj.value }.build()
  val timeZone: BdDetailInfo<String, String> = create<String>(bdDetailsSharedSystemDetailsTexts.timeZone())
    .setIdFromDataPoint(brcDps.TimeZone)
    .build()
  val unitsOld: BdDetailInfo<UnitEnum, String> = create(bdDetailsSharedSystemDetailsTexts.units(), brcDps.Units)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value) }
    .build()
  val units: BdDetailInfo<BikeUnits, String> = create<BikeUnits>(bdDetailsSharedSystemDetailsTexts.units())
    .setIdFromDataPoint(brcDps.Units)
    .setConverterBinding { value -> configurationDetailsI18n.translate(value.toMessageBus()) }
    .build()
  val systemLockFeatureEnabled: BdDetailInfo<Boolean, BooleanText> = create(
    bdDetailsSharedSystemDetailsTexts.systemLockFeatureEnabled(), brcDps.SystemLockFeatureEnabled)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setGlobalStateFilter(dataPointFilter.getBrcLockFilter(), dataPointFilter.brcLockFilterDependencies)
    .build()
  val systemLocked: BdDetailInfo<Boolean, BooleanText> = create(bdDetailsSharedSystemDetailsTexts.systemLocked(),
    brcDps.SystemLocked)
    .setConverter(BooleanTranslator.booleanToYesNo())
    .setGlobalStateFilter(dataPointFilter.getBrcLockFilter(), dataPointFilter.brcLockFilterDependencies)
    .build()

  //endregion

  //region hsm
  val hsmSerialNumber: BdDetailInfo<String, String> = create(bdDetailsSharedComponentDetailsTexts.hsmSerial(),
    Hsm.DataPoints.SerialNumber).build()

  val hsmExpirationDate: BdDetailInfo<ZonedDateTime, String> = create(
    bdDetailsSharedComponentDetailsTexts.hsmValidUntil(), Hsm.DataPoints.ExpirationDate)
    .setConverter(typeTranslator.zonedDateTranslator)
    .build()
  //endregion

  //region swsm
  val swsmSerialNumber: BdDetailInfo<String, String> = create(bdDetailsSharedComponentDetailsTexts.swsmSerial(),
    Swsm.DataPoints.SerialNumber).build()

  val swsmExpirationDate: BdDetailInfo<ZonedDateTime, String> = create(
    bdDetailsSharedComponentDetailsTexts.swsmValidUntil(), Swsm.DataPoints.ExpirationDate)
    .setConverter(typeTranslator.zonedDateTranslator)
    .build()
  //endregion

  //region ble
  fun getBleBatteryCharge(bleDevice: BleDevice): BdDetailInfo<Int, Int> {
    val builder = create(bdDetailsSharedSystemDetailsTexts.batteryCharge(), bleDevice.DataPoints.BatteryLevel)
      .setTooltip(bdDetailsSharedComponentDetailsTexts.bleBatteryStateOfChargeTooltip()) { p ->
        p != null && p <= 30
      }
      .setUnitHint(UnitHint.PERCENT)
    return builder.build()
  }

  fun getBleProductName(bleDevice: BleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.productName(), bleDevice.DataPoints.ProductName)
  }

  fun getBleProductCode(boschBleDevice: BoschBleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.productCode(), boschBleDevice.DataPoints.ProductCode)
  }

  fun getBleModelNumber(bleDevice: BleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.partNumber(), bleDevice.DataPoints.ModelNumber)
  }

  fun getBleSerialNumber(bleDevice: BleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.serialNumber(), bleDevice.DataPoints.SerialNumber)
  }

  fun getBleManufacturingDate(boschBleDevice: BoschBleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.dateOfManufacture(), boschBleDevice.DataPoints.ManufacturingDate)
  }

  fun getBleHwVersion(bleDevice: BleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.hwVersion(), bleDevice.DataPoints.HardwareRevision)
  }

  fun getBleSwVersion(bleDevice: BleDevice): BdDetailInfo<String, String> {
    return simple(bdDetailsSharedComponentDetailsTexts.swVersion(), bleDevice.DataPoints.SoftwareRevision)
  }

  fun getBleMacAddress(bleDevice: BleDevice): BdDetailInfo<ByteArray, String> {
    return create(bdDetailsSharedComponentDetailsTexts.macAddress(), bleDevice.DataPoints.BleAddress)
      .setConverter { byteArray -> formatter.macToString(byteArray) }
      .build()
  }

  fun getBleVendorId(bleDevice: BleDevice): BdDetailInfo<Int, Int> {
    return simple(bdDetailsSharedComponentDetailsTexts.bleVendorId(), bleDevice.DataPoints.VendorId)
  }

  fun getBleComponentId(bleDevice: BleDevice): BdDetailInfo<Int, Int> {
    return simple(bdDetailsSharedComponentDetailsTexts.bleComponentId(), bleDevice.DataPoints.ComponentId)
  }

  fun getBleBootloaderVersion(boschBleDevice: BoschBleDevice): BdDetailInfo<Semver, Semver> {
    return create(bdDetailsSharedComponentDetailsTexts.blSwVersion(),
      boschBleDevice.DataPoints.BootloaderSoftwareVersion).build()
  } //endregion


  // third party devices
  fun getManufacturerName(thirdPartyDevice: ThirdPartyComponent<*>): BdDetailInfo<String, String> {
    return create(bdDetailsSharedComponentDetailsTexts.manufacturerName(),
      thirdPartyDevice.DataPoints.ManufacturerName).build()
  }

  //region helpers
  private fun createForApplicationName(label: StringBinding,
    dataPoint: BikeDataPoint<IdentifierAvailableApplication>): BdDetailInfo<IdentifierAvailableApplication, String> {
    return create(label, dataPoint).setConverter { obj -> obj.name }.setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME).build()
  }

  private fun createForApplicationId(label: StringBinding,
    dataPoint: BikeDataPoint<IdentifierAvailableApplication>): BdDetailInfo<IdentifierAvailableApplication, String> {
    return create(label, dataPoint).setConverter { it.configId.value }.setIdSuffix(BdDetailsIdSuffix.CONFIG_ID).build()
  }
  //endregion
}