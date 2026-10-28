/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType
import com.bosch.ebike.bes3.messagebus.TestResultEnumType
import com.bosch.ebike.bes3.messagebus.Timestamp
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoListNew
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew
import com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter.HardwareDetailFormatterListNew
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus
import com.bosch.ebike.diagnostic.data.BikeTimeFormat
import com.bosch.ebike.diagnostic.data.BikeUnits
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeDiskSizeFront
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeFoundationFront
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsCalibrationType
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsHardwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsManufactureDate
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsMode
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsNumberOfSoftwareUpdates
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsPartNumberHydraulicUnit
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsPartNumberKit
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsReleasedAfterAssembly
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsSerialNumber
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsSoftwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsSynchronizationStatus
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsVariantChecksum
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsVariantId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AutoDownShift
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AutoGearEnabled
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BackendSoftwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BatteryCode
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BatteryKeyLockNumber
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmBatteryStatus
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmBatteryVoltage
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmLatestGnssTimestamp
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmShippingMode
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmTransportationModeConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduComponentLockNonce
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLockFeatureEnabled
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLocked
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduMaximumMotorTorque
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduSystemId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2Language
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeCategory
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeLightConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightAvailable
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightConfigurableIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightPower
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleBatteryCharge
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleComponentId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleMacAddress
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleVendorId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcBatterySoc
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcSystemId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcTime
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ComponentType
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ConnectModuleReady
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DefaultGear
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredAhOverLifetime
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredWhOverLifetime
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DriveOffEnabled
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DurationInThermalProtection
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeDisablerFunction
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeRecoveryIdentifier
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelCircumference
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontendSoftwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxHwVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxProductId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxSerialNumber
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxSwVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxType
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxVendorId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HardwareVersionStr
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortActive
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortConfigurableByIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Language
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortActive
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortConfigurableByIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturerName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturingDateUnformatted
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MapSoftwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaxAssistanceSpeed
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaxSpeed
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumChargingCurrent
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumGearRatio
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumPackTemperature
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumCellVoltage
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumGearRatio
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumPackTemperature
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModelYear
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModemFirmwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePortConfigurableByIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePowerPort
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfAbsControls
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfChargeCycles
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfFrontWheelSlipEvents
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfGears
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfRearWheelLiftEvents
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NyonBatteryChargeValue
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBikeId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBikeModelId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBrandName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemFreeTextField
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemManufacturingDate
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemManufacturingLine
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemManufacturingLocation
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PresentCellTemperature
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PresentCellVoltage
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PrimarySpeedSource
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PurionBatteryChargeState
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RangeExtenderReady
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceChecksum
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceOem
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceUser
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SecondarySpeedSource
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SoftwareVersionStr
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StartupAssistModeConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StateOfChargeBbp
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StatusDisablerFunction
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLockFeatureEnabled
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLocked
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Time
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeFormat
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeZone
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TripDistance
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TripTime
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TuningFlag
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Units
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistConfigurableIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistEnabledIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistanceMaxSpeed
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WssTestStatusBack
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WssTestStatusFront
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
import com.vdurmont.semver4j.Semver
import javafx.beans.binding.Bindings
import java.time.Instant
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject
import kotlin.time.Duration

@ExperimentalUnsignedTypes
internal class DiagnosticDetailFormatterListNew @Inject constructor(
  val list: BdDetailInfoListNew,
  private val hardwareDetailFormatterList: HardwareDetailFormatterListNew,
) {

  fun <T> getDetailInfo(detail: DiagnosticDetail<T>): BdDetailInfoNew<T, *> {
    val result = when (val d = detail.detail) {
      is WrappedHardwareDetailId<T> -> hardwareDetailFormatterList.getDetailInfo(
        HardwareDetail(d.hardwareDetailId, detail.value))

      is BleMacAddress -> typeCheck(list.getBleMacAddress(detail.value as? ByteArray))
      is BleVendorId -> typeCheck(list.getBleVendorId(detail.value as? Int))
      is BleComponentId -> typeCheck(list.getBleComponentId(detail.value as? Int))
      is HardwareVersionStr -> typeCheck(list.getBleHwVersion(detail.value as? String))
      is ModemFirmwareVersion -> typeCheck(list.getModemFirmwareVersion(detail.value as? String))
      is SoftwareVersionStr -> typeCheck(list.getBleSwVersion(detail.value as? String))
      is HighPowerPortActive -> typeCheck(list.getHighPowerPortActive(detail.value as? Boolean))
      is BduLockFeatureEnabled -> typeCheck(list.getBduLockFeatureEnabled(detail.value as? Boolean))
      is BduLocked -> typeCheck(list.getComponentLockedBdu(detail.value as? Boolean))
      is LowPowerPortActive -> typeCheck(list.getLowPowerPortActive(detail.value as? Boolean))
      is MultiPurposePowerPort -> typeCheck(list.getMultiPurposePowerPort(
        detail.value as? MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum))

      is PrimarySpeedSource -> typeCheck(
        list.getPrimarySpeedSource(detail.value as? SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum))

      is SecondarySpeedSource -> typeCheck(list.getSecondarySpeedSource(detail.value as? OemSpeedSourceConfiguration))
      is AbsBrakeDiskSizeFront -> typeCheck(list.getFrontBrakeDiscSize(detail.value as? Int))
      is AbsBrakeFoundationFront -> typeCheck(list.getFrontBrakeFoundation(detail.value as? String))
      is AbsBrakeHoseLengthFromCaliper -> typeCheck(
        list.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(detail.value as? Int))

      is AbsBrakeHoseLengthFromMasterCylinder -> typeCheck(
        list.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(detail.value as? Int))

      is AbsCalibrationType -> typeCheck(list.getAbsCalibrationType(detail.value as? String))
      is BduComponentLockNonce -> typeCheck(list.getComponentLockNonceBdu(detail.value as? ComponentLockConfiguration))
      is BduMaximumMotorTorque -> typeCheck(list.getMaximumAvailableMotorTorque(detail.value as? MaximumMotorTorque))
      is BduSystemId -> typeCheck(list.getSystemIdBdu(detail.value as? UUID))
      is BrcBatterySoc -> typeCheck(list.getInternalBatteryVoltageBrc(detail.value as? Int))
      is BrcSystemId -> typeCheck(list.getSystemIdBrc(detail.value as? UUID))
      is BrcTime -> typeCheck(list.getTimeBrcOld(detail.value as? Timestamp))
      is BcmShippingMode -> typeCheck(list.getShippingMode(detail.value as? Boolean))
      is BcmTransportationModeConfiguration -> typeCheck(
        list.getTransportationModeConfiguration(detail.value as? TransportationModeConfiguration))

      is BcmBatteryStatus -> typeCheck(list.getBatteryStatusBcm(detail.value as? InternalBatteryStatus))
      is BcmBatteryVoltage -> typeCheck(list.getBatteryVoltageBcm(detail.value as? Int))
      is BcmLatestGnssTimestamp -> typeCheck(list.getLatestGnssTimestamp(detail.value as? Long))
      is BcmAlarmFeatureEnabledConfiguration -> typeCheck(
        list.getAlarmFeatureEnabledConfiguration(detail.value as? Boolean))

      is BcmAlarmFeatureSettingsMotionAlarm -> typeCheck(
        list.getAlarmFeatureSettingsMotionAlarm(detail.value as? AlarmFeatureSetting))

      is BcmAlarmFeatureSettingsSignificantMotionAlarm -> typeCheck(
        list.getAlarmFeatureSettingsSignificantMotionAlarm(detail.value as? AlarmFeatureSetting))

      is AbsMode -> typeCheck(list.getAbsMode(detail.value as? String))
      is AbsReleasedAfterAssembly -> typeCheck(list.getAbsReleasedAfterAssembly(detail.value as? Boolean))
      is FrontWheelSpeedSensorAssemblyTest -> typeCheck(
        list.getFrontWheelSpeedSensorAssemblyTest(detail.value as? TestResultEnumType.TestResultEnum))

      is RearWheelSpeedSensorAssemblyTest -> typeCheck(
        list.getRearWheelSpeedSensorAssemblyTest(detail.value as? TestResultEnumType.TestResultEnum))

      is PresentCellVoltage -> typeCheck(list.getPresentCellVoltage(detail.value as? Double))
      is MinimumCellVoltage -> typeCheck(list.getMinimumCellVoltage(detail.value as? Double))
      is DeliveredWhOverLifetime -> typeCheck(list.getDeliveredWhOverLifetime(detail.value as? Long))
      is DurationInThermalProtection -> typeCheck(list.getDurationInThermalProtection(detail.value as? Long))
      is MaximumChargingCurrent -> typeCheck(list.getMaximumChargingCurrent(detail.value as? Double))
      is PresentCellTemperature -> typeCheck(list.getPresentCellTemperature(detail.value as? Double))
      is MaximumPackTemperature -> typeCheck(list.getMaximumPackTemperature(detail.value as? Double))
      is MinimumPackTemperature -> typeCheck(list.getMinimumPackTemperature(detail.value as? Double))
      is NumberOfChargeCycles -> typeCheck(list.getNumberOfChargeCycles(detail.value as? Double))
      is StateOfChargeBbp -> typeCheck(list.getStateOfChargeBbp(detail.value as? Short))
      is BleBatteryCharge -> typeCheck(list.getBleBatteryCharge(detail.value as? Int))
      is AutoGearEnabled -> typeCheck(list.getAutoGearEnabled(detail.value as? Boolean))
      is AutoDownShift -> typeCheck(list.getAutoDownShift(detail.value as? Boolean))
      is DefaultGear -> typeCheck(list.getDefaultGear(detail.value as? Int))
      is GearboxHwVersion -> typeCheck(list.getGearboxHwVersion(detail.value as? Semver))
      is GearboxProductId -> typeCheck(list.getGearboxProductId(detail.value as? Int))
      is GearboxSerialNumber -> typeCheck(list.getGearboxSerialNumber(detail.value as? String))
      is GearboxSwVersion -> typeCheck(list.getGearboxSoftwareVersion(detail.value as? Semver))
      is GearboxVendorId -> typeCheck(list.getGearboxVendorId(detail.value as? Bes2VendorId))
      is GearboxType -> typeCheck(list.getGearboxType(detail.value as? Bes2GearboxType))
      is NumberOfGears -> typeCheck(list.getNumberOfGears(detail.value as? Int))
      is EbikeDisablerFunction -> typeCheck(list.getDisablerFunction(detail.value as? Boolean))
      is StatusDisablerFunction -> typeCheck(list.getDisablerFunctionStatus(detail.value as? Boolean))
      is EbikeRecoveryIdentifier -> typeCheck(list.getDisablerRecoveryIdentifier(detail.value as? String))
      is BatteryCode -> typeCheck(list.getBatteryCode(detail.value as? ByteArray))
      is ComponentType -> typeCheck(list.getComponentType(detail.value as? Bes2ComponentType))
      is ManufacturingDateUnformatted -> typeCheck(list.getManufacturingDateUnformatted(detail.value as? LocalDate))
      is DeliveredAhOverLifetime -> typeCheck(list.getDeliveredAhOverLifetime(detail.value as? Double))
      is ApplicationGearshiftName -> typeCheck(list.getApplicationGearshiftCurrentName(detail.value as? String))
      is ApplicationGearshiftId -> typeCheck(list.getApplicationGearshiftCurrentId(detail.value as? String))
      is BatteryKeyLockNumber -> typeCheck(list.getBatteryKeyLockNumber(detail.value as? String))
      is FrontWheelCircumference -> typeCheck(list.getFrontWheelCircumference(detail.value as? Double))
      is WalkAssistanceMaxSpeed -> typeCheck(list.getWalkAssistConfigurationMaximumSpeed(detail.value as? Double))
      is MaxAssistanceSpeed -> typeCheck(list.getMaxAssistantSpeed(detail.value as? Double))
      is MaximumGearRatio -> typeCheck(list.getMaximumGearRatio(detail.value as? Double))
      is OemBikeId -> typeCheck(list.getOemBikeId(detail.value as? String))
      is OemBikeModelId -> typeCheck(list.getOemBikeModelId(detail.value as? String))
      is OemBrandName -> typeCheck(list.getOemBrandName(detail.value as? String))
      is OemManufacturingDate -> typeCheck(list.getOemManufacturingDate(detail.value as? LocalDate))
      is OemManufacturingLine -> typeCheck(list.getOemManufacturingLine(detail.value as? String))
      is OemManufacturingLocation -> typeCheck(list.getOemManufacturingLocation(detail.value as? String))
      is RearWheelCircumferenceOem -> typeCheck(list.getRearWheelCircumferenceOem(detail.value as? Double))
      is RearWheelCircumferenceUser -> typeCheck(list.getRearWheelCircumferenceUser(detail.value as? Double))
      is SystemId -> typeCheck(list.getSystemIdBdu(detail.value as? UUID))
      is TuningFlag -> typeCheck(list.getSpeedManipulation(detail.value as? Boolean))
      is WalkAssistConfigurableIbd -> typeCheck(list.getWalkAssistConfigurableIbd(detail.value as? Boolean))
      is WalkAssistEnabledIbd -> typeCheck(list.getWalkAssistEnabled(detail.value as? Boolean))
      is ApplicationProductId -> typeCheck(list.getApplicationProductCurrentId(detail.value as? String))
      is ApplicationProductName -> typeCheck(list.getApplicationProductCurrentName(detail.value as? String))
      is ApplicationRegioSpeedId -> typeCheck(list.getApplicationRegioSpeedCurrentId(detail.value as? String))
      is ApplicationRegioSpeedName -> typeCheck(list.getApplicationRegioSpeedCurrentName(detail.value as? String))
      is Bes3BikeCategory -> typeCheck(
        list.getBikeCategory(detail.value as? com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory))

      is BikeLightAvailable -> typeCheck(list.getBikeLightAvailable(detail.value as? Boolean))
      is BikeLightConfigurableIbd -> typeCheck(list.getBikeLightConfigurableIbd(detail.value as? Boolean))
      is Bes3BikeLightConfiguration -> typeCheck(list.getBikeLightConfiguration(
        detail.value as? com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration))

      is BikeLightPower -> typeCheck(list.getBikeLightPower(detail.value as? Double))
      is HighPowerPortConfigurableByIbd -> typeCheck(
        list.getHighPowerPortConfigurableByIbd(detail.value as? Bes3OemPortConfiguration))

      is Language -> typeCheck(list.getLanguage(detail.value as? String))
      is LowPowerPortConfigurableByIbd -> typeCheck(
        list.getLowPowerPortConfigurableByIbd(detail.value as? Bes3OemPortConfiguration))

      is MultiPurposePortConfigurableByIbd -> typeCheck(
        list.getMultiPurposePortConfigurableByIbd(detail.value as? Bes3MultiPurposePortConfiguration))

      is OemFreeTextField -> typeCheck(list.getOemFreeTextField(detail.value as? String))
      is Time -> typeCheck(list.getTimeBrc(detail.value as? Instant))
      is TimeFormat -> typeCheck(list.getTimeFormat(detail.value as? BikeTimeFormat))
      is TimeZone -> typeCheck(list.getTimeZone(detail.value as? String))
      is Units -> typeCheck(list.getUnits(detail.value as? BikeUnits))
      is ConnectModuleReady -> typeCheck(list.getConnectModuleReady(detail.value as? Boolean))
      is SystemLockFeatureEnabled -> typeCheck(list.getSystemLockFeatureEnabled(detail.value as? Boolean))
      is SystemLocked -> typeCheck(list.getSystemLocked(detail.value as? Boolean))
      is RangeExtenderReady -> typeCheck(list.getRangeExtenderReady(detail.value as? Boolean))
      is PurionBatteryChargeState -> typeCheck(
        list.getPurionBatteryChargeState(detail.value as? Bes2BuiPurionBatteryChargeState))

      is AbsVariantChecksum -> typeCheck(list.getAbsVariantChecksum(detail.value as? UByte))
      is AbsVariantId -> typeCheck(list.getAbsVariantId(detail.value as? UByte))
      is ApplicationId -> typeCheck(list.getApplicationId(detail.value as? String))
      is DiagnosticDetailId.Bes2BikeCategory -> typeCheck(list.getBes2BikeCategory(detail.value as? Bes2BikeCategory))
      is DiagnosticDetailId.BikeLightOutput -> typeCheck(list.getBikeLightOutput(detail.value as? Bes2BduLightOutput))
      is DiagnosticDetailId.Bes2BikeLightConfiguration -> typeCheck(
        list.getBes2BikeLightConfiguration(detail.value as? Bes2BikeLightConfiguration))

      is DriveOffEnabled -> typeCheck(list.getDriveOffEnabled(detail.value as? Boolean))
      is MinimumGearRatio -> typeCheck(list.getMinimumGearRatio(detail.value as? Double))
      is ModelYear -> typeCheck(list.getModelYear(detail.value as? Bes2ModelYear))
      is RearWheelCircumferenceChecksum -> typeCheck(list.getRearWheelCircumferenceChecksum(detail.value as? UShort))
      is Bes2Language -> typeCheck(list.getBes2language(detail.value as? Bes2BuiLanguage))
      is NyonBatteryChargeValue -> typeCheck(list.getNyonBatteryChargeValue(detail.value as? Int))
      is BackendSoftwareVersion -> typeCheck(list.getBackendSoftwareVersion(detail.value as? Semver))
      is FrontendSoftwareVersion -> typeCheck(list.getFrontendSoftwareVersion(detail.value as? Semver))
      is MapSoftwareVersion -> typeCheck(list.getMapSoftwareVersion(detail.value as? Semver))
      is TripTime -> typeCheck(list.getTripTime(detail.value as? Duration))
      is TripDistance -> typeCheck(list.getTripDistance(detail.value as? Double))
      is MaxSpeed -> typeCheck(list.getMaxSpeed(detail.value as? Double))
      is AbsPartNumberKit -> typeCheck(list.getAbsPartNumberKit(detail.value as? String))
      is AbsPartNumberHydraulicUnit -> typeCheck(list.getAbsPartNumberHydraulicUnit(detail.value as? String))
      is AbsManufactureDate -> typeCheck(list.getAbsManufactureDate(detail.value as? LocalDate))
      is AbsSerialNumber -> typeCheck(list.getAbsSerialNumber(detail.value as? String))
      is AbsSoftwareVersion -> typeCheck(list.getAbsSoftwareVersion(detail.value as? Semver))
      is AbsHardwareVersion -> typeCheck(list.getAbsHardwareVersion(detail.value as? Semver))
      is NumberOfAbsControls -> typeCheck(list.getAbsNumberOfControls(detail.value as? Int))
      is NumberOfFrontWheelSlipEvents -> typeCheck(list.getAbsNumberOfFrontWheelSlipEvents(detail.value as? Int))
      is NumberOfRearWheelLiftEvents -> typeCheck(list.getAbsNumberOfRearWheelLiftEvents(detail.value as? Int))
      is AbsSynchronizationStatus -> typeCheck(
        list.getBes2AbsSynchronizationStatus(detail.value as? Bes2AbsSynchronizationStatus))

      is AbsNumberOfSoftwareUpdates -> typeCheck(list.getAbsNumberOfSoftwareUpdates(detail.value as? Int))
      is WssTestStatusFront -> typeCheck(list.getAbsWssTestStatusFront(detail.value as? AbsWssTestStatus))
      is WssTestStatusBack -> typeCheck(list.getAbsWssTestStatusBack(detail.value as? AbsWssTestStatus))
      is StartupAssistModeConfiguration -> typeCheck(list.getStartAssistModeConfiguration(
        detail.value as? StartAssistModePositionEnumType.StartAssistModePositionEnum))

      is ManufacturerName -> typeCheck(list.getManufacturerName(detail.value as? String))
      // default: set empty values so that e.g. feature properties are not shown in the report
      else -> BdDetailInfoBuilderNew.create<T>(d, Bindings.createStringBinding({ "" }), null).build()

    }
    @Suppress("UNCHECKED_CAST") return result as BdDetailInfoNew<T, *>
  }

  /* special function for checking that no errors were made above */
  @Suppress("unused", "NOTHING_TO_INLINE")
  private inline fun <T, S> typeCheck(it: BdDetailInfoNew<T, S>): BdDetailInfoNew<T, S> = it
}