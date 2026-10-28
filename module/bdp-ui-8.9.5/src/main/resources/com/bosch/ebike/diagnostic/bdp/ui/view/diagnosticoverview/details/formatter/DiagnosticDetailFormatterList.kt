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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanEShift
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatterList
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeDiskSizeFront
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeFoundationFront
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsCalibrationType
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsMode
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsReleasedAfterAssembly
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedName
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AutoDownShift
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AutoGearEnabled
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DefaultGear
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredAhOverLifetime
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredWhOverLifetime
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DurationInThermalProtection
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeDisablerFunction
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeRecoveryIdentifier
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelCircumference
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturingDateUnformatted
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaxAssistanceSpeed
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumChargingCurrent
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumGearRatio
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumPackTemperature
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumCellVoltage
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumPackTemperature
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModemFirmwareVersion
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePortConfigurableByIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePowerPort
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfChargeCycles
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfGears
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceOem
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceUser
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SecondarySpeedSource
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SoftwareVersionStr
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StateOfChargeBbp
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StatusDisablerFunction
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Time
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeFormat
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeZone
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TuningFlag
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Units
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistConfigurableIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistEnabledIbd
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistanceMaxSpeed
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3
import javafx.beans.binding.Bindings
import javax.inject.Inject

@OptIn(ExperimentalUnsignedTypes::class)
internal class DiagnosticDetailFormatterList @Inject constructor(
  val list: BdDetailInfoList,
  private val hardwareDetailFormatterList: HardwareDetailFormatterList,
  val formatter: BdFormatter,
  val language: LanguageWrapper,
) {

  fun <T> getDetailInfo(base: DiagnosticOverviewComponent, detail: DiagnosticDetail<T>): BdDetailInfo<T, *> {
    val result = when (val d = detail.detail) {
      is WrappedHardwareDetailId<T> -> hardwareDetailFormatterList.getDetailInfo(
        HardwareDetail(d.hardwareDetailId, detail.value), getComponent(base))

      is BleMacAddress -> d.typeCheck(list.getBleMacAddress(getBleDevice(base)))
      is BleVendorId -> d.typeCheck(list.getBleVendorId(getBleDevice(base)))
      is BleComponentId -> d.typeCheck(list.getBleComponentId(getBleDevice(base)))
      is HardwareVersionStr -> d.typeCheck(list.getBleHwVersion(getBleDevice(base)))
      is ModemFirmwareVersion -> d.typeCheck(list.modemFirmwareVersion)
      is SoftwareVersionStr -> d.typeCheck(list.getBleSwVersion(getBleDevice(base)))
      is HighPowerPortActive -> d.typeCheck(list.highPowerPortActive)
      is BduLockFeatureEnabled -> d.typeCheck(list.bduLockFeatureEnabled)
      is BduLocked -> d.typeCheck(list.componentLockedBdu)
      is LowPowerPortActive -> d.typeCheck(list.lowPowerPortActive)
      is MultiPurposePowerPort -> d.typeCheck(list.multiPurposePowerPort)
      is PrimarySpeedSource -> d.typeCheck(list.primarySpeedSource)
      is SecondarySpeedSource -> d.typeCheck(list.secondSpeedSource)
      is AbsBrakeDiskSizeFront -> d.typeCheck(list.frontBrakeDiscSize)
      is AbsBrakeFoundationFront -> d.typeCheck(list.frontBrakeFoundation)
      is AbsBrakeHoseLengthFromCaliper -> d.typeCheck(list.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper)
      is AbsBrakeHoseLengthFromMasterCylinder -> d.typeCheck(
        list.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem)

      is AbsCalibrationType -> d.typeCheck(list.absCalibrationType)
      is BduComponentLockNonce -> d.typeCheck(list.componentLockNonceBdu)
      is BduMaximumMotorTorque -> d.typeCheck(list.maximumAvailableMotorTorque)
      is BduSystemId -> d.typeCheck(list.bikeIdBdu)
      is BrcBatterySoc -> d.typeCheck(list.internalBatteryVoltageBrc)
      is BrcSystemId -> d.typeCheck(list.bikeIdBrc)
      is BrcTime -> d.typeCheck(list.timeBrcOld)
      is BcmShippingMode -> d.typeCheck(list.shippingMode)
      is BcmTransportationModeConfiguration -> d.typeCheck(list.transportationModeConfiguration)
      is BcmBatteryStatus -> d.typeCheck(list.batteryStatusBcm)
      is BcmBatteryVoltage -> d.typeCheck(list.batteryVoltageBcm)
      is BcmLatestGnssTimestamp -> d.typeCheck(list.latestGnssTimestamp)
      is BcmAlarmFeatureEnabledConfiguration -> d.typeCheck(list.alarmFeatureEnabledConfiguration)
      is BcmAlarmFeatureSettingsMotionAlarm -> d.typeCheck(list.alarmFeatureSettingsMotionAlarm)
      is BcmAlarmFeatureSettingsSignificantMotionAlarm -> d.typeCheck(list.alarmFeatureSettingsSignificantMotionAlarm)

      is AbsMode -> d.typeCheck(list.absMode)
      is AbsReleasedAfterAssembly -> d.typeCheck(list.absReleasedAfterAssembly)
      is FrontWheelSpeedSensorAssemblyTest -> d.typeCheck(list.frontWheelSpeedSensorAssemblyTest)
      is RearWheelSpeedSensorAssemblyTest -> d.typeCheck(list.rearWheelSpeedSensorAssemblyTest)
      is PresentCellVoltage -> d.typeCheck(list.getPresentCellVoltage(getBattery(base)))
      is MinimumCellVoltage -> d.typeCheck(list.minimumCellVoltage)
      is DeliveredWhOverLifetime -> d.typeCheck(list.getDeliveredWhOverLifetime(getBattery(base)))
      is DurationInThermalProtection -> d.typeCheck(list.getDurationInThermalProtection(getBattery(base)))
      is MaximumChargingCurrent -> d.typeCheck(list.getMaximumChargingCurrent(getBattery(base)))
      is PresentCellTemperature -> d.typeCheck(list.getPresentCellTemperature(getBattery(base)))
      is MaximumPackTemperature -> d.typeCheck(list.getMaximumPackTemperature(getBattery(base)))
      is MinimumPackTemperature -> d.typeCheck(list.getMinimumPackTemperature(getBattery(base)))
      is NumberOfChargeCycles -> d.typeCheck(list.getNumberOfChargeCycles(getBattery(base)))
      is StateOfChargeBbp -> d.typeCheck(list.getStateOfChargeBbp(getBattery(base)))
      is BleBatteryCharge -> d.typeCheck(list.getBleBatteryCharge(getBleDevice(base)))
      is AutoGearEnabled -> d.typeCheck(list.autoGearEnabled)
      is AutoDownShift -> d.typeCheck(list.autoDownShift)
      is DefaultGear -> d.typeCheck(list.defaultGear)
      is GearboxHwVersion -> d.typeCheck(list.gearboxHwVersion)
      is GearboxProductId -> d.typeCheck(list.gearboxProductId)
      is GearboxSerialNumber -> d.typeCheck(list.gearboxSerialNumber)
      is GearboxSwVersion -> d.typeCheck(list.gearboxSoftwareVersion)
      is GearboxVendorId -> d.typeCheck(list.gearboxVendorId)
      is GearboxType -> d.typeCheck(list.gearboxType)
      is NumberOfGears -> d.typeCheck(list.numberOfGears)
      is EbikeDisablerFunction -> d.typeCheck(list.disablerFunction)
      is StatusDisablerFunction -> d.typeCheck(list.disablerFunctionStatus)
      is EbikeRecoveryIdentifier -> d.typeCheck(list.disablerRecoveryIdentifier)
      is BatteryCode -> d.typeCheck(list.batteryCode)
      is ComponentType -> d.typeCheck(list.componentType)
      is ManufacturingDateUnformatted -> d.typeCheck(list.manufacturingDate)
      is DeliveredAhOverLifetime -> d.typeCheck(list.deliveredAhOverLifetime)
      is ApplicationGearshiftName -> d.typeCheck(list.applicationGearshiftCurrentName)
      is ApplicationGearshiftId -> d.typeCheck(list.applicationGearshiftCurrentId)
      is BatteryKeyLockNumber -> d.typeCheck(list.batteryKeyLockNumber)
      is FrontWheelCircumference -> d.typeCheck(list.frontWheelCircumference)
      is WalkAssistanceMaxSpeed -> d.typeCheck(list.walkAssistConfigurationMaximumSpeed)
      is MaxAssistanceSpeed -> d.typeCheck(list.maxAssistantSpeed)
      is MaximumGearRatio -> d.typeCheck(list.maximumGearRatio)
      is OemBikeId -> d.typeCheck(list.oemBikeId)
      is OemBikeModelId -> d.typeCheck(list.oemBikeModelId)
      is OemBrandName -> d.typeCheck(list.oemBrandName)
      is OemManufacturingDate -> d.typeCheck(list.oemManufacturingDate)
      is OemManufacturingLine -> d.typeCheck(list.oemManufacturingLine)
      is OemManufacturingLocation -> d.typeCheck(list.oemManufacturingLocation)
      is RearWheelCircumferenceOem -> d.typeCheck(list.rearWheelCircumferenceOem)
      is RearWheelCircumferenceUser -> d.typeCheck(list.rearWheelCircumferenceUser)
      is SystemId -> d.typeCheck(list.bikeIdBdu)
      is TuningFlag -> d.typeCheck(list.speedManipulation)
      is WalkAssistConfigurableIbd -> d.typeCheck(list.walkAssistConfigurableIbd)
      is WalkAssistEnabledIbd -> d.typeCheck(list.walkAssistEnabled)
      is ApplicationProductId -> d.typeCheck(list.applicationProductCurrentId)
      is ApplicationProductName -> d.typeCheck(list.applicationProductCurrentName)
      is ApplicationRegioSpeedId -> d.typeCheck(list.applicationRegioSpeedCurrentId)
      is ApplicationRegioSpeedName -> d.typeCheck(list.applicationRegioSpeedCurrentName)
      is Bes3BikeCategory -> d.typeCheck(list.bikeCategory)
      is BikeLightAvailable -> d.typeCheck(list.bikeLightAvailable)
      is BikeLightConfigurableIbd -> d.typeCheck(list.bikeLightConfigurableIbd)
      is Bes3BikeLightConfiguration -> d.typeCheck(list.bikeLightConfiguration)
      is BikeLightPower -> d.typeCheck(list.bikeLightPower)
      is HighPowerPortConfigurableByIbd -> d.typeCheck(list.highPowerPortConfigurableByIbd)
      is Language -> d.typeCheck(list.language)
      is LowPowerPortConfigurableByIbd -> d.typeCheck(list.lowPowerPortConfigurableByIbd)
      is MultiPurposePortConfigurableByIbd -> d.typeCheck(list.multiPurposePortConfigurableByIbd)
      is OemFreeTextField -> d.typeCheck(list.oemFreeTextField)
      is Time -> d.typeCheck(list.timeBrc)
      is TimeFormat -> d.typeCheck(list.timeFormat)
      is TimeZone -> d.typeCheck(list.timeZone)
      is Units -> d.typeCheck(list.units)
      is DiagnosticDetailId.ConnectModuleReady -> d.typeCheck(
        list.getConnectModuleReady(isCustomerReport = false, isIbd = false))

      is DiagnosticDetailId.SystemLockFeatureEnabled -> d.typeCheck(list.systemLockFeatureEnabled)
      is DiagnosticDetailId.SystemLocked -> d.typeCheck(list.systemLocked)
      is DiagnosticDetailId.RangeExtenderReady -> d.typeCheck(list.rangeExtenderReady)
      is DiagnosticDetailId.PurionBatteryChargeState -> d.typeCheck(list.purionBatteryChargeState)
      is DiagnosticDetailId.AbsVariantChecksum -> d.typeCheck(list.absVariantChecksum)
      is DiagnosticDetailId.AbsVariantId -> d.typeCheck(list.absVariantId)
      is DiagnosticDetailId.ApplicationId -> d.typeCheck(list.applicationId)
      is DiagnosticDetailId.Bes2BikeCategory -> d.typeCheck(list.bes2BikeCategory)
      is DiagnosticDetailId.BikeLightOutput -> d.typeCheck(list.bikeLightOutput)
      is DiagnosticDetailId.Bes2BikeLightConfiguration -> d.typeCheck(list.bes2BikeLightConfiguration)
      is DiagnosticDetailId.DriveOffEnabled -> d.typeCheck(list.driveOffEnabled)
      is DiagnosticDetailId.MinimumGearRatio -> d.typeCheck(list.minimumGearRatio)
      is DiagnosticDetailId.ModelYear -> d.typeCheck(list.modelYear)
      is DiagnosticDetailId.RearWheelCircumferenceChecksum -> d.typeCheck(list.rearWheelCircumferenceChecksum)
      is DiagnosticDetailId.Bes2Language -> d.typeCheck(list.bes2language)
      is DiagnosticDetailId.NyonBatteryChargeValue -> d.typeCheck(list.nyonBatteryChargeValue)
      is DiagnosticDetailId.BackendSoftwareVersion -> d.typeCheck(list.backendSoftwareVersion)
      is DiagnosticDetailId.FrontendSoftwareVersion -> d.typeCheck(list.frontendSoftwareVersion)
      is DiagnosticDetailId.MapSoftwareVersion -> d.typeCheck(list.mapSoftwareVersion)
      is DiagnosticDetailId.TripTime -> d.typeCheck(list.tripTime)
      is DiagnosticDetailId.TripDistance -> d.typeCheck(list.tripDistance)
      is DiagnosticDetailId.MaxSpeed -> d.typeCheck(list.maxSpeed)
      is DiagnosticDetailId.AbsPartNumberKit -> d.typeCheck(list.absPartNumberKit)
      is DiagnosticDetailId.AbsPartNumberHydraulicUnit -> d.typeCheck(list.absPartNumberHydraulicUnit)
      is DiagnosticDetailId.AbsManufactureDate -> d.typeCheck(list.absManufactureDate)
      is DiagnosticDetailId.AbsSerialNumber -> d.typeCheck(list.absSerialNumber)
      is DiagnosticDetailId.AbsSoftwareVersion -> d.typeCheck(list.absSoftwareVersion)
      is DiagnosticDetailId.AbsHardwareVersion -> d.typeCheck(list.absHardwareVersion)
      is DiagnosticDetailId.NumberOfAbsControls -> d.typeCheck(list.absNumberOfControls)
      is DiagnosticDetailId.NumberOfFrontWheelSlipEvents -> d.typeCheck(list.absNumberOfFrontWheelSlipEvents)
      is DiagnosticDetailId.NumberOfRearWheelLiftEvents -> d.typeCheck(list.absNumberOfRearWheelLiftEvents)
      is DiagnosticDetailId.AbsSynchronizationStatus -> d.typeCheck(list.absSynchronizationStatus)
      is DiagnosticDetailId.AbsNumberOfSoftwareUpdates -> d.typeCheck(list.absNumberOfSoftwareUpdates)
      is DiagnosticDetailId.WssTestStatusFront -> d.typeCheck(list.absWssTestStatusFront)
      is DiagnosticDetailId.WssTestStatusBack -> d.typeCheck(list.absWssTestStatusBack)
      is DiagnosticDetailId.StartupAssistModeConfiguration -> d.typeCheck(list.startAssistModeConfiguration)
      is DiagnosticDetailId.ManufacturerName -> d.typeCheck(list.getManufacturerName(getThirdPartyDevice(base)))
      // default: set empty values so that e.g. feature properties are not shown in the report
      else -> return BdDetailInfoBuilder.create<T>(Bindings.createStringBinding({ "" })).build()
    }
    @Suppress("UNCHECKED_CAST") return result as BdDetailInfo<T, *>
  }

  // TODO remove need for this, calculate unique ID of detail some other way
  private val dummyBattery = Components.PrimaryBattery
  private fun getBattery(base: DiagnosticOverviewComponent) =
    base.idObj.unwrapBes3() as? Components.Battery ?: dummyBattery

  private val dummyComponent = Components.RemoteControl
  private fun getComponent(base: DiagnosticOverviewComponent?) =
    base?.idObj?.unwrapBes3() as? Component ?: dummyComponent

  private val dummyBleDevice = BleDevice(0)
  private fun getBleDevice(base: DiagnosticOverviewComponent): BleDevice {
    return base.idObj.unwrapBes3() as? BleDevice ?: dummyBleDevice
  }

  private val dummyThirdPartyDevice = CanEShift

  private fun getThirdPartyDevice(base: DiagnosticOverviewComponent): ThirdPartyComponent<*> {
    return base.idObj.unwrapBes3() as? ThirdPartyComponent<*> ?: dummyThirdPartyDevice
  }

  private fun DiagnosticOverviewComponentId.unwrapBes3() = (this as? DiagnosticOverviewComponentIdBes3)?.base

  /* special function for checking that no errors were made above */
  @Suppress("unused", "NOTHING_TO_INLINE")
  private inline fun <T, S> DiagnosticDetailId<T>.typeCheck(it: BdDetailInfo<T, S>): BdDetailInfo<T, S> = it
}