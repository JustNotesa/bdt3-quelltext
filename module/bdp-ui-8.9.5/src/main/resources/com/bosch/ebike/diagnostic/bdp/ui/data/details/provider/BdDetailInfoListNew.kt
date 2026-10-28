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

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType
import com.bosch.ebike.bes3.messagebus.TestResultEnumType
import com.bosch.ebike.bes3.messagebus.Timestamp
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsIdSuffix
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsSharedComponentDetailsTexts
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n
import com.bosch.ebike.diagnostic.common.common.Formatting
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus
import com.bosch.ebike.diagnostic.data.BikeTimeFormat
import com.bosch.ebike.diagnostic.data.BikeUnits
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSynchronizationStatus
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput.INVALID
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput._12V
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput._6V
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
import org.apache.commons.codec.binary.Hex
import java.nio.ByteBuffer
import java.time.Instant
import java.time.LocalDate
import java.time.format.FormatStyle
import java.util.UUID
import kotlin.math.min
import kotlin.math.roundToLong
import kotlin.time.Duration

@ExperimentalUnsignedTypes
@Singleton
class BdDetailInfoListNew @Inject constructor(
  private val formatter: BdFormatter,
  private val configurationDetailsI18n: ConfigurationDetailsI18n,
  private val typeTranslator: TypeTranslator,
  private val languageWrapper: LanguageWrapper,
  propertiesFactory: BdPropertiesFactory,
) {
  private var componentTexts: BdDetailsSharedComponentDetailsTexts = propertiesFactory.createTextProperties(
    BdDetailsSharedComponentDetailsTexts::class.java)
  private var systemTexts: BdDetailsSharedSystemDetailsTexts = propertiesFactory.createTextProperties(
    BdDetailsSharedSystemDetailsTexts::class.java)

  private fun <T> wrap(hardwareId: HardwareDetailId<T>): DiagnosticDetailId.WrappedHardwareDetailId<T> {
    return DiagnosticDetailId.WrappedHardwareDetailId(hardwareId)
  }

  //region general
  fun getPartNumber(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(wrap(HardwareDetailId.PartNumber), componentTexts.partNumber(), detailValue)
      .setConverter(formatter::formatPartNumber)
      .build()
  }

  fun getProductCode(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.ProductCode),
      componentTexts.productCode(), detailValue)
  }

  fun getSerialNumber(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.SerialNumber),
      componentTexts.serialNumber(), detailValue)
  }

  fun getManufacturingDate(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.ManufacturingDate),
      componentTexts.dateOfManufacture(), detailValue)
  }

  fun getHardwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.HardwareVersion),
      componentTexts.hwVersion(), detailValue)
  }

  fun getHardwareSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.HardwareSoftwareVersion),
      componentTexts.hwSwVersion(), detailValue)
  }

  fun getBootloaderSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.BootloaderSoftwareVersion),
      componentTexts.blSwVersion(), detailValue)
  }

  fun getSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew.simple(wrap(HardwareDetailId.SoftwareVersion),
      componentTexts.swVersion(), detailValue)
  }

  //endregion
  //region bas
  fun getFrontBrakeDiscSize(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsBrakeDiskSizeFront, componentTexts.absBrakeDiscSizeFront(), detailValue)
      .setUnitHint(UnitHint.MM)
      .build()
  }

  fun getAbsCalibrationType(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsCalibrationType, componentTexts.absCalibrationType(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translateAbsCalibrationType)
      .build()
  }

  fun getFrontWheelSpeedSensorAssemblyTest(
    detailValue: TestResultEnumType.TestResultEnum?): BdDetailInfoNew<TestResultEnumType.TestResultEnum, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest, componentTexts.absFrontWheelSpeedSensorTest(),
        detailValue)
      .setConverter(AbsWssTestStatus.Companion::fromBes3Repr)
      .chainConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getRearWheelSpeedSensorAssemblyTest(
    detailValue: TestResultEnumType.TestResultEnum?): BdDetailInfoNew<TestResultEnumType.TestResultEnum, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest, componentTexts.absRearWheelSpeedSensorTest(),
        detailValue)
      .setConverter(AbsWssTestStatus.Companion::fromBes3Repr)
      .chainConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getFrontBrakeFoundation(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsBrakeFoundationFront,
        componentTexts.absBrakeFoundationFront(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translateAbsFrontBrakeDiscCaliper)
      .build()
  }

  fun getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper,
        componentTexts.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(), detailValue)
      .setUnitHint(UnitHint.MM)
      .build()
  }

  fun getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder,
        componentTexts.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(), detailValue)
      .setUnitHint(UnitHint.MM)
      .build()
  }

  fun getAbsMode(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.AbsMode, componentTexts.absMode(), detailValue).build()
  }

  fun getAbsReleasedAfterAssembly(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsReleasedAfterAssembly, componentTexts.absStatusSynchronization(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getFrontWheelCircumference(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.FrontWheelCircumference, systemTexts.frontWheelCircumference(), detailValue)
      .setUnitHint(UnitHint.MM)
      .build()
  }

  //endregion
  //region bbp
  fun getStateOfChargeBbp(detailValue: Short?): BdDetailInfoNew<Short, Short> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.StateOfChargeBbp, componentTexts.stateOfCharge(), detailValue)
      .setUnitHint(UnitHint.PERCENT)
      .build()
  }

  fun getPresentCellVoltage(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.PresentCellVoltage, componentTexts.presentCellVoltage(), detailValue)
      .setUnitHint(UnitHint.VOLT)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getMaximumPackTemperature(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MaximumPackTemperature, componentTexts.maximumPackTemperature(), detailValue)
      .setUnitHint(UnitHint.TEMPERATURE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getMinimumPackTemperature(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MinimumPackTemperature, componentTexts.minimumPackTemperature(), detailValue)
      .setUnitHint(UnitHint.TEMPERATURE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getDurationInThermalProtection(detailValue: Long?): BdDetailInfoNew<Long, Long> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.DurationInThermalProtection, componentTexts.durationInThermalProtection(), detailValue)
      .setConverter { value -> value / 60 }
      .setUnitHint(UnitHint.MINUTES)
      .build()
  }

  fun getDeliveredWhOverLifetime(detailValue: Long?): BdDetailInfoNew<Long, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.DeliveredWhOverLifetime, componentTexts.deliveredKWhOverLifetime(), detailValue)
      .setConverter { value -> value / 1000.0 }
      .setUnitHint(UnitHint.KILO_WATT_HOURS)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getPresentCellTemperature(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.PresentCellTemperature, componentTexts.currentPackTemperature(), detailValue)
      .setUnitHint(UnitHint.TEMPERATURE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getNumberOfChargeCycles(detailValue: Double?): BdDetailInfoNew<Double, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.NumberOfChargeCycles, componentTexts.numberOfChargeCycles(), detailValue)
      .setConverter(Double::toInt)
      .build()
  }

  fun getMaximumChargingCurrent(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MaximumChargingCurrent, componentTexts.maximumChargingCurrent(), detailValue)
      .setUnitHint(UnitHint.AMPERE)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getBatteryKeyLockNumber(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.BatteryKeyLockNumber, systemTexts.batteryLockKeyNumber(),
      detailValue)
  }

  //endregion
  //region bcm
  fun getBatteryStatusBcm(detailValue: InternalBatteryStatus?): BdDetailInfoNew<InternalBatteryStatus, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmBatteryStatus, componentTexts.stateOfCharge(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getBatteryVoltageBcm(detailValue: Int?): BdDetailInfoNew<Int, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmBatteryVoltage, componentTexts.internalBatterySOC(), detailValue)
      .setConverter { value -> value / 1000.0 }
      .setUnitHint(UnitHint.VOLT)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getTransportationModeConfiguration(detailValue: TransportationModeConfiguration?): BdDetailInfoNew<TransportationModeConfiguration, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmTransportationModeConfiguration, componentTexts.transportModeActivated(),
        detailValue)
      .setConverter(BooleanTranslator.toYesNo { it.transportationMode })
      .build()
  }

  fun getShippingMode(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmShippingMode, componentTexts.shippingModeActivated(), detailValue)
      .setConverter(BooleanTranslator.not(BooleanTranslator.booleanToYesNo()))
      .build()
  }

  fun getAlarmFeatureEnabledConfiguration(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration, componentTexts.alarmActivated(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getLatestGnssTimestamp(detailValue: Long?): BdDetailInfoNew<Long, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmLatestGnssTimestamp, componentTexts.lastGPSTimestamp(), detailValue)
      .setConverter(typeTranslator.latestGnssTimestampTranslator)
      .build()
  }

  fun getAlarmFeatureSettingsMotionAlarm(detailValue: AlarmFeatureSetting?): BdDetailInfoNew<AlarmFeatureSetting, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm, componentTexts.motionAlarm(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .setIdSuffix(BdDetailsIdSuffix.MOTION_ALARM)
      .build()
  }

  fun getAlarmFeatureSettingsSignificantMotionAlarm(detailValue: AlarmFeatureSetting?): BdDetailInfoNew<AlarmFeatureSetting, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm, componentTexts.significantMotionAlarm(),
        detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .setIdSuffix(BdDetailsIdSuffix.SIGNIFICANT_MOTION_ALARM)
      .build()
  }

  // treat empty/blank as "Not available"
  fun getModemFirmwareVersion(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ModemFirmwareVersion, componentTexts.modemFirmwareVersion(), detailValue)
      .build()
  }

  //endregion
  //region bdu
  fun getPrimarySpeedSource(detailValue: SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum?): BdDetailInfoNew<SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.PrimarySpeedSource, componentTexts.primarySpeedSensorIBD(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getSecondarySpeedSource(detailValue: OemSpeedSourceConfiguration?): BdDetailInfoNew<OemSpeedSourceConfiguration, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.SecondarySpeedSource, configurationDetailsI18n.translation.secondSpeedSource(),
        detailValue)
      .setConverter { it.oemSecondSpeedSource }
      .chainConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getHighPowerPortActive(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.HighPowerPortActive, componentTexts.highPowerPortConfigurationIBD(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .setIdSuffix(BdDetailsIdSuffix.HIGH_POWER_PORT_ACTIVE)
      .build()
  }

  fun getLowPowerPortActive(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.LowPowerPortActive, componentTexts.lowPowerPortConfigurationIBD(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .setIdSuffix(BdDetailsIdSuffix.LOW_POWER_PORT_ACTIVE)
      .build()
  }

  fun getMultiPurposePowerPort(detailValue: MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum?): BdDetailInfoNew<MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MultiPurposePowerPort, componentTexts.multiPurposePort(), detailValue)
      .setConverter(MultiPurposePortStatus.Companion::of)
      .chainConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getSystemIdBdu(detailValue: UUID?): BdDetailInfoNew<UUID, UUID> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.BduSystemId, componentTexts.boschSystemId(), detailValue)
  }

  fun getBduLockFeatureEnabled(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BduLockFeatureEnabled, componentTexts.componentLockFeatureEnabled(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getComponentLockedBdu(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BduLocked, componentTexts.componentLocked(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getComponentLockNonceBdu(detailValue: ComponentLockConfiguration?): BdDetailInfoNew<ComponentLockConfiguration, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BduComponentLockNonce, componentTexts.componentNonceValue(), detailValue)
      .setConverter(typeTranslator.componentLockConfigurationTranslator)
      .setIdSuffix(BdDetailsIdSuffix.LOCK_NONCE_VALUE)
      .build()
  }

  fun getOemBikeId(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.OemBikeId, systemTexts.oemBikeID(), detailValue)
  }

  fun getOemBikeModelId(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.OemBikeModelId, systemTexts.bikeModelId(), detailValue)
  }

  fun getOemBrandName(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.OemBrandName, systemTexts.oemBrandIdentifier(), detailValue)
  }

  fun getOemManufacturingDate(detailValue: LocalDate?): BdDetailInfoNew<LocalDate, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.OemManufacturingDate, systemTexts.oemManufacturingDate(), detailValue)
      .setConverter(typeTranslator.bikeDateTranslatorDate)
      .build()
  }

  fun getOemManufacturingLocation(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.OemManufacturingLocation,
      systemTexts.oemManufacturingLocation(), detailValue)
  }

  fun getOemManufacturingLine(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.OemManufacturingLine, systemTexts.oemManufacturingLine(),
      detailValue)
  }

  fun getSpeedManipulation(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.TuningFlag, systemTexts.tuningFlag(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getTuningDetection(detailId: DiagnosticDetailId<*>,
    detailValue: TuningDetectionInformation?): BdDetailInfoNew<TuningDetectionInformation, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(detailId, systemTexts.tuningFlag(), detailValue)
      .setConverter(BooleanTranslator.toYesNo { it.tuningDetectionFlag })
      .build()
  }

  fun getRearWheelCircumferenceOem(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.RearWheelCircumferenceOem, systemTexts.rearWheelCircumference(), detailValue)
      .setUnitHint(UnitHint.MM)
      .build()
  }

  fun getRearWheelCircumferenceUser(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.RearWheelCircumferenceUser, systemTexts.rearWheelCircumfereenceUser(), detailValue)
      .setUnitHint(UnitHint.MM)
      .build()
  }

  fun getMaximumGearRatio(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.MaximumGearRatio, systemTexts.maxGearRatio(), detailValue)
  }

  fun getMaximumAvailableMotorTorque(detailValue: MaximumMotorTorque?): BdDetailInfoNew<MaximumMotorTorque, Long> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BduMaximumMotorTorque, componentTexts.maximumAvailableMotorTorque(), detailValue)
      .setConverter(MaximumMotorTorque::value)
      .chainConverter(Double::roundToLong)
      .setUnitHint(UnitHint.NEWTON_METRE)
      .build()
  }

  fun getApplicationGearshiftCurrentName(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationGearshiftName, systemTexts.applicationGearshiftCurrent(), detailValue)
      .setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME)
      .build()
  }

  fun getApplicationGearshiftCurrentId(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationGearshiftId, systemTexts.applicationGearshiftCurrentID(), detailValue)
      .setIdSuffix(BdDetailsIdSuffix.CONFIG_ID)
      .build()
  }

  fun getWalkAssistConfigurableIbd(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.WalkAssistConfigurableIbd, systemTexts.walkAssistConfigurableByIBD(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .setIdSuffix(BdDetailsIdSuffix.WALK_ASSIST_CONFIGURABLE)
      .build()
  }

  fun getWalkAssistEnabled(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.WalkAssistEnabledIbd, systemTexts.walkassistEnabledIBD(), detailValue)
      .setConverter(BooleanTranslator.booleanToEnabledDisabled())
      .setIdSuffix(BdDetailsIdSuffix.WALK_ASSIST_ENABLED)
      .build()
  }

  fun getWalkAssistConfigurationMaximumSpeed(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.WalkAssistanceMaxSpeed, configurationDetailsI18n.translation.walkAssistSpeed(),
        detailValue)
      .setUnitHint(UnitHint.KMH_MPH)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getMaxAssistantSpeed(detailValue: Double?): BdDetailInfoNew<Double, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MaxAssistanceSpeed, systemTexts.maxAssistSpeed(), detailValue)
      .setConverter(Double::toInt)
      .setUnitHint(UnitHint.KMH_MPH)
      .build()
  }

  fun getOemFreeTextField(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.OemFreeTextField, systemTexts.oemFreeTextField(),
      detailValue)
  }

  fun getApplicationProductCurrentName(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationProductName, systemTexts.productLine(), detailValue)
      .setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME)
      .build()
  }

  fun getApplicationProductCurrentId(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationProductId, systemTexts.applicationProductCurrent(), detailValue)
      .setIdSuffix(BdDetailsIdSuffix.CONFIG_ID)
      .build()
  }

  fun getBikeCategory(detailValue: Bes3BikeCategory?): BdDetailInfoNew<Bes3BikeCategory, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.Bes3BikeCategory, systemTexts.bikeCategory(), detailValue)
      .setConverterBinding { configurationDetailsI18n.translate(it.toMessageBus()) }
      .build()
  }

  fun getApplicationRegioSpeedCurrentName(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationRegioSpeedName, systemTexts.applicationRegioSpeedCurrent(), detailValue)
      .setIdSuffix(BdDetailsIdSuffix.CONFIG_NAME)
      .build()
  }

  fun getApplicationRegioSpeedCurrentId(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationRegioSpeedId, systemTexts.applicationRegioSpeedCurrentID(), detailValue)
      .setIdSuffix(BdDetailsIdSuffix.CONFIG_ID)
      .build()
  }

  fun getStartAssistModeConfiguration(detailValue: StartAssistModePositionEnumType.StartAssistModePositionEnum?): BdDetailInfoNew<StartAssistModePositionEnumType.StartAssistModePositionEnum, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.StartupAssistModeConfiguration,
        configurationDetailsI18n.translation.startupAssistMode(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getHighPowerPortConfigurableByIbd(detailValue: Bes3OemPortConfiguration?): BdDetailInfoNew<Bes3OemPortConfiguration, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.HighPowerPortConfigurableByIbd, systemTexts.highPowerPortConfigurableByIBD(),
        detailValue)
      .setConverter(BooleanTranslator.toEnabledDisabled(Bes3OemPortConfiguration::highPowerPortConfigurableByIbd))
      .setIdSuffix(BdDetailsIdSuffix.HIGH_POWER_PORT_CONFIGURABLE)
      .build()
  }

  fun getLowPowerPortConfigurableByIbd(detailValue: Bes3OemPortConfiguration?): BdDetailInfoNew<Bes3OemPortConfiguration, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.LowPowerPortConfigurableByIbd, systemTexts.lowPowerPortConfigurableByIBD(),
        detailValue)
      .setConverter(BooleanTranslator.toEnabledDisabled(Bes3OemPortConfiguration::lowPowerPortConfigurableByIbd))
      .setIdSuffix(BdDetailsIdSuffix.LOW_POWER_PORT_CONFIGURABLE)
      .build()
  }

  fun getMultiPurposePortConfigurableByIbd(detailValue: Bes3MultiPurposePortConfiguration?): BdDetailInfoNew<Bes3MultiPurposePortConfiguration, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MultiPurposePortConfigurableByIbd, systemTexts.multiPurposePortConfigurableByIBD(),
        detailValue)
      .setConverter(
        BooleanTranslator.toEnabledDisabled(Bes3MultiPurposePortConfiguration::multiPurposePortConfigurableByIbd))
      .setIdSuffix(BdDetailsIdSuffix.MULTI_PURPOSE_PORT_CONFIGURABLE)
      .build()
  }

  fun getBikeLightAvailable(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BikeLightAvailable, systemTexts.bikeLightAvailable(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getBikeLightConfiguration(detailValue: Bes3BikeLightConfiguration?): BdDetailInfoNew<Bes3BikeLightConfiguration, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.Bes3BikeLightConfiguration, systemTexts.bikeLightConfiguration(), detailValue)
      .setConverterBinding { configurationDetailsI18n.translate(it.value.toMessageBus()) }
      .build()
  }

  fun getBikeLightPower(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BikeLightPower, systemTexts.bikeLightPower(), detailValue)
      .setUnitHint(UnitHint.WATT)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getBikeLightConfigurableIbd(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BikeLightConfigurableIbd, systemTexts.bikeLightConfigurationOEM(), detailValue)
      .setConverter(BooleanTranslator.booleanToEnabledDisabled())
      .build()
  }

  fun getConnectModuleReady(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ConnectModuleReady, systemTexts.connectModuleReady(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getRangeExtenderReady(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.RangeExtenderReady, systemTexts.rangeExtenderReady(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }
  // endregion

  // region bes2 bdu
  fun getAutoGearEnabled(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AutoGearEnabled, componentTexts.autoGearEnabled(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getAutoDownShift(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AutoDownShift, componentTexts.autoDownShift(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getDefaultGear(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.DefaultGear, componentTexts.defaultGear(), detailValue)
      .build()
  }

  fun getGearboxHwVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.GearboxHwVersion, componentTexts.hwVersion(), detailValue)
      .build()
  }

  fun getGearboxProductId(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.GearboxProductId, componentTexts.productId(), detailValue)
      .build()
  }

  fun getGearboxSerialNumber(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.GearboxSerialNumber, componentTexts.serialNumber(), detailValue)
      .build()
  }

  fun getGearboxSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.GearboxSwVersion, componentTexts.swVersion(), detailValue)
      .build()
  }

  fun getGearboxVendorId(detailValue: Bes2VendorId?): BdDetailInfoNew<Bes2VendorId, Bes2VendorId> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.GearboxVendorId, componentTexts.vendorId(), detailValue)
      .build()
  }

  fun getGearboxType(detailValue: Bes2GearboxType?): BdDetailInfoNew<Bes2GearboxType, Bes2GearboxType> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.GearboxType, componentTexts.gearboxType(), detailValue)
      .build()
  }

  fun getNumberOfGears(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.NumberOfGears, componentTexts.numberOfGears(), detailValue)
      .build()
  }

  fun getDisablerFunction(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.EbikeDisablerFunction, componentTexts.disablerFunction(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getDisablerFunctionStatus(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.StatusDisablerFunction, componentTexts.disablerFunctionStatus(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getDisablerRecoveryIdentifier(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.EbikeRecoveryIdentifier, componentTexts.disablerRecoveryIdentifier(), detailValue)
      .build()
  }

  fun getComponentType(detailValue: Bes2ComponentType?): BdDetailInfoNew<Bes2ComponentType, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ComponentType, componentTexts.componentType(), detailValue)
      .setConverter(Bes2ComponentType::name)
      .build()
  }

  fun getManufacturingDateUnformatted(detailValue: LocalDate?): BdDetailInfoNew<LocalDate, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ManufacturingDateUnformatted, componentTexts.dateOfManufacture(), detailValue)
      .setConverter {
        formatter.formatDate(it, FormatStyle.SHORT)
      }
      .build()
  }

  fun getAbsVariantChecksum(detailValue: UByte?): BdDetailInfoNew<UByte, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.AbsVariantChecksum, componentTexts.absVariantChecksum(),
      detailValue) {
      this.setConverter { "0x${Hex.encodeHexString(byteArrayOf(it.toByte())).uppercase()}" }
    }
  }

  fun getAbsVariantId(detailValue: UByte?): BdDetailInfoNew<UByte, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.AbsVariantId, componentTexts.absVariantId(), detailValue) {
      this.setConverter { "0x${Hex.encodeHexString(byteArrayOf(it.toByte())).uppercase()}" }
    }
  }

  fun getApplicationId(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.ApplicationId, componentTexts.applicationId(), detailValue)
      .build()
  }

  fun getBes2BikeCategory(detailValue: Bes2BikeCategory?): BdDetailInfoNew<Bes2BikeCategory, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.Bes2BikeCategory, componentTexts.bes2BikeCategory(),
      detailValue) {
      this.setConverterBinding(configurationDetailsI18n::translate)
    }
  }

  fun getBikeLightOutput(detailValue: Bes2BduLightOutput?): BdDetailInfoNew<Bes2BduLightOutput, Int> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.BikeLightOutput, componentTexts.bikeLightOutput(),
      detailValue) {
      this.setConverter {
        when (it) {
          INVALID, _6V -> 6
          _12V -> 12
        }
      }.setUnitHint(UnitHint.VOLT)
    }
  }

  fun getBes2BikeLightConfiguration(
    detailValue: Bes2BikeLightConfiguration?): BdDetailInfoNew<Bes2BikeLightConfiguration, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.Bes2BikeLightConfiguration,
      systemTexts.bikeLightConfiguration(), detailValue) {
      this.setConverter {
        when (it) {
          Bes2BikeLightConfiguration.ALWAYS_OFF -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF
          Bes2BikeLightConfiguration.USE_LIGHT_STATUS_AT_SHUTDOWN -> Bes3BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN
          Bes2BikeLightConfiguration.ALWAYS_ON -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_ON
        }
      }.chainConverterBinding { configurationDetailsI18n.translate(it.toMessageBus()) }
    }
  }

  fun getDriveOffEnabled(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.DriveOffEnabled, componentTexts.driveOffEnabled(),
      detailValue) {
      this.setConverter(BooleanTranslator.booleanToYesNo())
    }
  }

  fun getMinimumGearRatio(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.MinimumGearRatio, componentTexts.minimumGearRatio(),
      detailValue) {
      this
    }
  }

  fun getModelYear(detailValue: Bes2ModelYear?): BdDetailInfoNew<Bes2ModelYear, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.ModelYear, componentTexts.modelYear(), detailValue) {
      this.setConverter {
        when (it) {
          Bes2ModelYear.BEFORE_MY17 -> "< MY17"
          Bes2ModelYear.UNDEFINED -> configurationDetailsI18n.sharedProperties.unknown().get()
          else -> it.name
        }
      }
    }
  }

  fun getRearWheelCircumferenceChecksum(detailValue: UShort?): BdDetailInfoNew<UShort, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.RearWheelCircumferenceChecksum,
      componentTexts.rearWheelCircumferenceChecksum(), detailValue) {
      this.setConverter {
        "0x${
          Hex.encodeHexString(ByteBuffer.allocate(2).putShort(it.toShort()).array()).uppercase()
        }"
      }
    }
  }
  // endregion

  // region bes2 bui
  fun getPurionBatteryChargeState(detailValue: Bes2BuiPurionBatteryChargeState?): BdDetailInfoNew<Bes2BuiPurionBatteryChargeState, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.PurionBatteryChargeState, componentTexts.purionBatteryChargeState(), detailValue)
      .setConverter(BooleanTranslator.toOkNotOk { it == Bes2BuiPurionBatteryChargeState.OK })
      .build()
  }

  fun getNyonBatteryChargeValue(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.NyonBatteryChargeValue, componentTexts.nyonBatteryChargeValue(), detailValue)
      .setUnitHint(UnitHint.PERCENT)
      .build()
  }

  fun getBackendSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BackendSoftwareVersion, componentTexts.softwareVersionBackend(), detailValue)
      .build()
  }

  fun getFrontendSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.FrontendSoftwareVersion, componentTexts.swVersion(), detailValue)
      .build()
  }

  fun getMapSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.MapSoftwareVersion, componentTexts.mapSoftwareVersion(),
      detailValue) {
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
  }

  fun getTripTime(detailValue: Duration?): BdDetailInfoNew<Duration, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.TripTime, systemTexts.tripTime(), detailValue)
      .setConverter {
        val hour = it.inWholeHours
        val minute = it.inWholeMinutes - (it.inWholeHours * 60)
        "%02d:%02d".format(hour, minute)
      }
      .build()
  }

  fun getTripDistance(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.TripDistance, systemTexts.tripDistance(), detailValue)
      .setNumberFormat(Formatting.EXACTLY_TWO_DECIMALS)
      .setUnitHint(UnitHint.KM_MI)
      .build()
  }

  fun getMaxSpeed(detailValue: Double?): BdDetailInfoNew<Double, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MaxSpeed, systemTexts.maxSpeed(), detailValue)
      .setConverter(Double::toInt)
      .setUnitHint(UnitHint.KMH_MPH)
      .build()
  }
  //endregion

  // region bes2 bas
  fun getAbsPartNumberKit(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsPartNumberKit, componentTexts.absPartNumberKit(), detailValue)
      .build()
  }

  fun getAbsPartNumberHydraulicUnit(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsPartNumberHydraulicUnit, componentTexts.absPartNumberHydraulicUnit(), detailValue)
      .build()
  }

  fun getAbsSerialNumber(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsSerialNumber, componentTexts.absSerialNumber(), detailValue)
      .build()
  }

  fun getAbsSoftwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsSoftwareVersion, componentTexts.absSoftwareVersion(), detailValue)
      .build()
  }

  fun getAbsHardwareVersion(detailValue: Semver?): BdDetailInfoNew<Semver, Semver> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsHardwareVersion, componentTexts.absHardwareVersion(), detailValue)
      .build()
  }

  fun getAbsManufactureDate(detailValue: LocalDate?): BdDetailInfoNew<LocalDate, LocalDate> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsManufactureDate, componentTexts.absManufactureDate(), detailValue)
      .build()
  }

  fun getAbsNumberOfControls(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsHardwareVersion, componentTexts.absNumberOfControls(), detailValue)
      .build()
  }

  fun getAbsNumberOfFrontWheelSlipEvents(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.NumberOfFrontWheelSlipEvents, componentTexts.absNumberOfFrontWheelSlipEvents(),
        detailValue)
      .build()
  }

  fun getAbsNumberOfRearWheelLiftEvents(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.NumberOfRearWheelLiftEvents, componentTexts.absNumberOfRearWheelLiftEvents(),
        detailValue)
      .build()
  }

  fun getBes2AbsSynchronizationStatus(detailValue: Bes2AbsSynchronizationStatus?): BdDetailInfoNew<Bes2AbsSynchronizationStatus, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsSynchronizationStatus, componentTexts.absSynchronizationStatus(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getAbsNumberOfSoftwareUpdates(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.AbsNumberOfSoftwareUpdates, componentTexts.absNumberOfSoftwareUpdates(), detailValue)
      .build()
  }

  fun getAbsWssTestStatusFront(detailValue: AbsWssTestStatus?): BdDetailInfoNew<AbsWssTestStatus, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.WssTestStatusFront, componentTexts.absWssTestFront(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getAbsWssTestStatusBack(detailValue: AbsWssTestStatus?): BdDetailInfoNew<AbsWssTestStatus, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.WssTestStatusBack, componentTexts.absWssTestBack(), detailValue)
      .setConverterBinding(configurationDetailsI18n::translate)
      .build()
  }
  // endregion

  // region bes2 bms
  fun getBatteryCode(detailValue: ByteArray?): BdDetailInfoNew<ByteArray, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BatteryCode, componentTexts.batteryCode(), detailValue)
      .setConverter {
        val hexedValue = Hex.encodeHexString(it)
        "0x${hexedValue.substring(0 until min(10, hexedValue.length))}..."
      }
      .build()
  }

  fun getDeliveredAhOverLifetime(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.DeliveredAhOverLifetime, componentTexts.deliveredKAhOverLifetime(), detailValue)
      .setConverter { it / 1000.0 }
      .setUnitHint(UnitHint.KILO_AMPERE_HOURS)
      .build()
  }

  fun getMinimumCellVoltage(detailValue: Double?): BdDetailInfoNew<Double, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.MinimumCellVoltage, componentTexts.minimumCellVoltage(), detailValue)
      .setUnitHint(UnitHint.VOLT)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }
  //endregion

  //region brc
  fun getSystemIdBrc(detailValue: UUID?): BdDetailInfoNew<UUID, UUID> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.BrcSystemId, componentTexts.boschSystemId(), detailValue)
  }

  fun getInternalBatteryVoltageBrc(detailValue: Int?): BdDetailInfoNew<Int, Double> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BrcBatterySoc, componentTexts.internalBatterySOC(), detailValue)
      .setConverter { it / 1000.0 }
      .setUnitHint(UnitHint.VOLT)
      .setNumberFormat(Formatting.EXACTLY_ONE_DECIMAL)
      .build()
  }

  fun getTimeBrcOld(detailValue: Timestamp?): BdDetailInfoNew<Timestamp, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BrcTime, componentTexts.time(), detailValue)
      .setConverter(typeTranslator.timestampTranslatorOld)
      .build()
  }

  fun getTimeBrc(detailValue: Instant?): BdDetailInfoNew<Instant, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.Time, componentTexts.time(), detailValue)
      .setConverter(typeTranslator.timestampTranslator)
      .build()
  }

  fun getLanguage(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.Language, systemTexts.language(), detailValue)
      .setConverter(SystemLanguage::fromLocaleString)
      .chainConverterBinding(configurationDetailsI18n::translate)
      .build()
  }

  fun getBes2language(detailValue: Bes2BuiLanguage?): BdDetailInfoNew<Bes2BuiLanguage, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.Bes2Language, systemTexts.language(), detailValue) {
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
  }

  fun getTimeFormat(detailValue: BikeTimeFormat?): BdDetailInfoNew<BikeTimeFormat, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.TimeFormat, systemTexts.timeFormat(), detailValue)
      .setConverterBinding { configurationDetailsI18n.translate(it.toMessageBus()) }
      .build()
  }

  fun getTimeZone(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.create(DiagnosticDetailId.TimeZone, systemTexts.timeZone(), detailValue).build()
  }

  fun getUnits(detailValue: BikeUnits?): BdDetailInfoNew<BikeUnits, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.Units, systemTexts.units(), detailValue)
      .setConverterBinding { configurationDetailsI18n.translate(it.toMessageBus()) }
      .build()
  }

  fun getSystemLockFeatureEnabled(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.SystemLockFeatureEnabled, systemTexts.systemLockFeatureEnabled(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  fun getSystemLocked(detailValue: Boolean?): BdDetailInfoNew<Boolean, BooleanText> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.SystemLocked, systemTexts.systemLocked(), detailValue)
      .setConverter(BooleanTranslator.booleanToYesNo())
      .build()
  }

  //endregion

  //region ble
  fun getBleBatteryCharge(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    val builder = BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BleBatteryCharge, systemTexts.batteryCharge(), detailValue)
      .setUnitHint(UnitHint.PERCENT)
    return builder.build()
  }

  fun getBleHwVersion(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.HardwareVersionStr, componentTexts.hwVersion(), detailValue)
  }

  fun getBleSwVersion(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.SoftwareVersionStr, componentTexts.swVersion(), detailValue)
  }

  fun getBleMacAddress(detailValue: ByteArray?): BdDetailInfoNew<ByteArray, String> {
    return BdDetailInfoBuilderNew
      .create(DiagnosticDetailId.BleMacAddress, componentTexts.macAddress(), detailValue)
      .setConverter(formatter::macToString)
      .build()
  }

  fun getBleVendorId(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.BleVendorId, componentTexts.bleVendorId(), detailValue)
  }

  fun getBleComponentId(detailValue: Int?): BdDetailInfoNew<Int, Int> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.BleComponentId, componentTexts.bleComponentId(),
      detailValue)
  }

  fun getManufacturerName(detailValue: String?): BdDetailInfoNew<String, String> {
    return BdDetailInfoBuilderNew.simple(DiagnosticDetailId.ManufacturerName, componentTexts.manufacturerName(),
      detailValue)
  }
  //endregion
}