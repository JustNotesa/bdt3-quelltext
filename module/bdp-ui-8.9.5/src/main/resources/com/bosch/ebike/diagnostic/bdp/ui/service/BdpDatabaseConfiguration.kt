/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.service

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureComponent
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureConfiguration
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistModeReference
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Compatibility
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.DescriptionI18n
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.NameI18n
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerFile
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.BrakeDiskFront
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.Category
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeDiskCaliper
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthControlUnitWheelCaliper
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthMasterCylinderControlUnit
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.SystemType
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceFrontRange
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceRearRange
import com.bosch.ebike.diagnostic.domain.persistence.database.DatabaseConfiguration

object BdpDatabaseConfiguration: DatabaseConfiguration(
  dbChildClasses = listOf<Class<out ChildObject?>>(
    ConfigurationSetData::class.java,
    ConfigurationData::class.java,
    ConfigurationFolderData::class.java,
  ),
  dbNonChildClasses = listOf(
    BrandData::class.java, BrandData.BrandDeletion::class.java,
    ConfigurationSetData.ConfigurationSetDeletion::class.java,
    ConfigurationData.ConfigurationDeletion::class.java,
    ConfigurationFolderData.ConfigurationFolderDeletion::class.java,  //
    ProductionContainerData::class.java, AssistMode::class.java, AssistModeReference::class.java,
    Compatibility::class.java, Gear::class.java, Product::class.java, SpeedRegion::class.java, Bootloader::class.java,
    Firmware::class.java, DescriptionI18n::class.java, NameI18n::class.java,  //
    ProductionContainerFile::class.java,  //
    AbsConfigData::class.java, BrakeDiskFront::class.java, CalibrationType::class.java, Category::class.java,
    FrontBrakeDiskCaliper::class.java, SystemType::class.java, WheelCircumferenceFrontRange::class.java,
    WheelCircumferenceRearRange::class.java, ItemNumber::class.java, AssistModeData::class.java,
    FrontBrakeHoseLengthControlUnitWheelCaliper::class.java,
    FrontBrakeHoseLengthMasterCylinderControlUnit::class.java,  //
    LogEntry::class.java, ManufactureComponent::class.java, ManufactureData::class.java,
    ManufactureConfiguration::class.java,
  ),
  deletionTrackedClasses = listOf(
    BrandData::class.java,
    ConfigurationSetData::class.java,
    ConfigurationData::class.java,
    ConfigurationFolderData::class.java,
  ),
)