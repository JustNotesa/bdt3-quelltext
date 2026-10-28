/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.data.detail

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType
import com.bosch.ebike.bes3.messagebus.UnitEnumType
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness
import java.time.LocalDate
import java.util.UUID
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus as EMultiPurposePortStatus

sealed class Detail<T> {
  companion object {
    fun values(): List<Detail<*>> = Detail::class.nestedClasses.mapNotNull { it.objectInstance as? Detail<*>? }
  }

  /*ATTENTION:
     Changes here could have results in many other screens/views for example: Reports, SystemDetail, BikeConfiguration, BikeConfigurationTransfer (list of changed values), ...
     additionally the DataComparer for configurations is effected too*/
  object AbsBuiltIn: Detail<Boolean>()
  object AbsCalibration: Detail<String>()
  object ArticleNumber: Detail<String>()
  object AssistModesConfigurableIbd: Detail<Boolean>()
  object BikeCategory: Detail<BikeCategoryEnumType.BikeCategoryEnum>()
  object Brand: Detail<String>()
  object BatteryKeyLockNumber: Detail<String>()
  object BikeId: Detail<UUID>()
  object DisplayLanguage: Detail<String>()
  object FrontBrakeDiscCalliper: Detail<String>()
  object FrontBrakeDiscDiameter: Detail<Int>()
  object FrontWheelCircumference: Detail<Double>()
  object GearshiftType: Detail<String>()
  object GearshiftTypeId: Detail<String>()
  object HighPowerPortConfigurableIbd: Detail<Boolean>()
  object HighPowerPortStatus: Detail<Configuration.PowerPortStatus>()
  object LengthUnit: Detail<UnitEnumType.UnitEnum>()
  object LightConfigurableIbd: Detail<Boolean>()
  object LightAttached: Detail<Boolean>()
  object LightPower: Detail<Double>()
  object LightStatus: Detail<BikeLightConfigurationEnumType.BikeLightConfigurationEnum>()
  object LowPowerPortConfigurableIbd: Detail<Boolean>()
  object LowPowerPortStatus: Detail<Configuration.PowerPortStatus>()
  object MultiPurposePortConfigurableIbd: Detail<Boolean>()
  object MultiPurposePortStatus: Detail<EMultiPurposePortStatus>()
  object MaxGearRatio: Detail<Double>()
  object MaxSpeed: Detail<String>()
  object MaxSpeedId: Detail<String>()
  object Name: Detail<String>()
  object ProductLine: Detail<String>()
  object ProductLineId: Detail<String>()
  object ProductionDate: Detail<LocalDate>()
  object ProductionSite: Detail<String>()
  object RearWheelCircumferenceCorrected: Detail<Double>()
  object RearWheelCircumferenceOem: Detail<Double>()
  object ReleaseSet: Detail<String>()
  object SecondSpeedSource: Detail<SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum>()
  object SpeedSource: Detail<SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum>()
  object StartupAssistMode: Detail<StartAssistModePositionEnumType.StartAssistModePositionEnum>()
  object StartupAssistModeConfigurableIbd: Detail<Boolean>()
  object OemBikeId: Detail<String>()
  object TimeFormat: Detail<TimeFormatEnumType.TimeFormatEnum>()
  object WalkAssistanceConfigurableIbd: Detail<Boolean>()
  object WalkAssistanceEnabled: Detail<Boolean>()
  object WalkAssistanceSpeed: Detail<Double>()
  object FullPath: Detail<String>()
  object ConnectModuleReadiness: Detail<EConnectModuleReadiness>()
  object RangeExtenderReadiness: Detail<Boolean>()
  object NumberOfBleDevices: Detail<Short>()
}