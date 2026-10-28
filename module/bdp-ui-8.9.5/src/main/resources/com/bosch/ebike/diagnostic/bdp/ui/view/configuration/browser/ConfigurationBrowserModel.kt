/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike.Methods
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.BrcClockState
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ArticleNumberMappingProvider
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ArticleNumberMappingProvider.ArticleNumberToConfigurationIdMapper
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService
import com.google.inject.Inject
import com.vdurmont.semver4j.Semver
import javafx.beans.binding.BooleanExpression
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.ReadOnlyBooleanProperty
import javafx.beans.property.ReadOnlyObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.onEach
import org.slf4j.LoggerFactory
import java.io.File
import java.lang.Boolean.TRUE
import java.util.UUID
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import java.util.stream.Collectors
import java.util.stream.Stream

@OptIn(ExperimentalUnsignedTypes::class)
class ConfigurationBrowserModel @Inject private constructor(
  private val settings: Settings,
  private val articleNumberMappingProvider: ArticleNumberMappingProvider,
  private val uiExecutor: UIExecutor,
  private val bikeFlashService: BikeFlashService,
  private val permissionModel: ConfigurationBrowserPermissionModel,
  private val bikeInformationService: Bes3BusBikeInformationService,
  private val securityModuleService: SecurityModuleService,
): BdModuleModel(), ForceFlashController {

  companion object {
    private val LOGGER = LoggerFactory.getLogger(ConfigurationBrowserModel::class.java)

    @JvmStatic
    fun doVersionsMatch(bikeInformationService: Bes3BusBikeInformationService, bus: Bus,
      productionContainerId: Long): Boolean {
      return bus
        .rpcSync(Methods.GetConnectedBikeComponentsInApplication)
        .andThen { cs: List<Component> ->
          cs // foreach component
            .stream().map { c: Component ->
              val adapter = bikeInformationService.getComponentAdapter(c) // check if its versions
              adapter.getIdentificationData() // have software in container
                .andThen { v: IdentificationData ->
                  bus.rpcSync(ProductionContainerFlash.Methods.CheckCompatibility, Pair(productionContainerId, v))
                }
            }.collect(EitherUtils.streamCollectDirect())
        }
        .observeLeft(EitherUtils.log(LOGGER, "incompatible version"))
        .mapRight { issueLists: Stream<List<ErrorResult>> -> issueLists.allMatch { obj: List<ErrorResult?> -> obj.isEmpty() } }
        .orElse(false)
    }
  }

  private val bikeConnectedProperty: BooleanProperty = SimpleBooleanProperty()
  private val useRemoteDatabaseProperty: BooleanProperty = SimpleBooleanProperty()
  private val brcClockStateProperty: ObjectProperty<BrcClockState> = SimpleObjectProperty()
  private val dbUseOwnServerListener = Consumer { value: Boolean? -> useRemoteDatabaseProperty.set(value!!) }
  private val forceFlashModeProperty: ObjectProperty<ForceFlashMode> = SimpleObjectProperty(ForceFlashMode.NONE)
  private val bikeConnectedAndReadOut: BooleanProperty = SimpleBooleanProperty()
  val isCacheInitializedProgress = SubscribableProgress()
  private val browserMode = SimpleObjectProperty(ConfigurationBrowserMode.CONFIG_MANAGEMENT)

  override fun startSubscriptions() {
    super.startSubscriptions()
    permissionModel.startSubscriptions()
    if (browserMode.get() in setOf(ConfigurationBrowserMode.CONFIG_MANAGEMENT, ConfigurationBrowserMode.PRODUCTION)) {
      participant.subscribeToDataPointAndReadFromUi(
        Components.RemoteControl.DataPoints.ConnectedState) { connected: EConnectedState? ->
        bikeConnectedProperty.set(connected === EConnectedState.APPLICATION)
      }
      participant.subscribeToDataPointAndReadFromUi(Bike.DataPoints.BikeConnectedAndReadOut) { it: Boolean? ->
        bikeConnectedAndReadOut.set(java.lang.Boolean.TRUE == it)
      }
      participant.subscribeToDataPointAndReadFromUi(
        TimeDateAddress.DataPoints.BrcTimeState) { value: BrcClockState -> brcClockStateProperty.set(value) }
    } else if (browserMode.get() == ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE) {
      uiExecutor.execute { bikeConnectedAndReadOut.set(true) }
    }
    settings.readAndSubscribe(Setting.DatabaseUseOwnServer, dbUseOwnServerListener)
    setForceFlashMode(ForceFlashMode.NONE)
    bikeFlashService.currentProgress.onEach {
      if (it == null) {
        setForceFlashMode(ForceFlashMode.NONE)
      }
    }
    participant.subscribeToDataPointAndRead<Boolean>(ConfigurationDb.DataPoints.IsCacheInitialized,
      Consumer { isCacheInitialized: Boolean? ->
        if (TRUE == isCacheInitialized) {
          isCacheInitializedProgress.isCompleted = true
          participant.unsubscribeAllFromDataPoint(ConfigurationDb.DataPoints.IsCacheInitialized)
        }
      })
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    permissionModel.stopSubscriptions()
    settings.unsubscribe(Setting.DatabaseUseOwnServer, dbUseOwnServerListener)
  }

  fun bikeConnectedProperty(): ReadOnlyBooleanProperty {
    return bikeConnectedProperty
  }

  fun isBikeConnectedAndReadOut(): Boolean {
    return bikeConnectedAndReadOut.get()
  }

  fun bikeConnectedAndReadOutProperty(): BooleanProperty {
    return bikeConnectedAndReadOut
  }

  fun brcClockStateProperty(): ReadOnlyObjectProperty<BrcClockState> {
    return brcClockStateProperty
  }

  fun useRemoteDatabaseProperty(): ReadOnlyBooleanProperty {
    return useRemoteDatabaseProperty
  }

  fun writeMainUseCaseDataPoint(mainUseCase: MainUseCase?) {
    bus.write(Bike.DataPoints.MainUseCase, mainUseCase)
  }

  fun updateDatabase(): CompletableFuture<Either<ErrorResult, Unit>> {
    return bus.rpcAsync(ConfigurationDb.Methods.UpdateFromDb)
  }

  fun getProductionContainerData(configurationSet: ConfigurationSet?): Either<ErrorResult, ProductionContainerData> {
    return if (configurationSet == null) {
      Either.left(ErrorResult.InvalidArgument)
    } else {
      val containerId = bus.read(configurationSet.DataPoints.ProductionContainer)
      if (containerId == null) {
        Either.left(ErrorResult.InvalidArgument)
      } else {
        bus.rpcSync(ProductionContainer.Methods.GetProductionContainerData, containerId)
      }
    }
  }

  fun getArticleNumberToConfigurationIdMapper(
    availableConfigurations: List<ProductionConfiguration>): ArticleNumberToConfigurationIdMapper {
    return articleNumberMappingProvider.getArticleNumberToConfigurationIdMapper(bus,
      availableConfigurations.stream().map { productionConfiguration: ProductionConfiguration ->
        ConfigurationItem.make(bus, productionConfiguration.details.dbId)
      }.collect(Collectors.toList()))
  }

  fun startProductionContainerFlash(bikeProductionData: BikeProductionData): Either<ErrorResult, SubscribableProgress> {
    return bus.rpcSync(ProductionContainerFlash.Methods.StartTransfer, bikeProductionData)
  }

  fun getConfigurationData(actualConfig: ConfigurationDetails): Either<ErrorResult, ConfigurationData> {
    return bus.rpcSync(actualConfig.base.Methods.GetBean)
  }

  fun shouldIgnoreBduConfig(): Boolean {
    val connectedState = bus.read(Components.DriveUnit.DataPoints.ConnectedState)
    return connectedState !== EConnectedState.APPLICATION
  }

  val oemBikeIdFromBdu: String?
    get() = bus.read(Components.DriveUnit.DataPoints.OemBikeId)
  val batteryLockKeyFromBdu: String?
    get() = bus.read(Components.DriveUnit.DataPoints.BatteryKeyLockNumber)
  val noteFromBdu: String?
    get() = bus.read(Components.DriveUnit.DataPoints.OemFreeTextField)

  fun loadConfigurationDataFromDB(
    actualConfig: ConfigurationDetails): CompletableFuture<Either<ErrorResult, ConfigurationData>> {
    return bus.rpcAsync(actualConfig.base.Methods.LoadFromDb)
  }

  fun getFolderPath(details: ConfigurationDetails): String? {
    return bus.read(details.folderBase.DataPoints.Path)
  }

  val bdpVersion: Either<ErrorResult, Semver>
    get() = bus.rpcSync(BdpVersion.Methods.GetCurrentBdpVersion)
  val smSerialNumber: String?
    get() = securityModuleService.serialNumber.value

  fun addConfigurationData(details: ConfigurationDetails): Either<ErrorResult, ConfigurationData> {
    return bus.rpcSync(details.parent.Methods.Configurations.Add, ConfigurationData(details))
  }

  fun updateConfigWithMove(data: ConfigurationData): Either<ErrorResult, ConfigurationData> {
    return bus.rpcSync(ConfigurationDb.Methods.UpdateConfigWithMove, data)
  }

  fun setBean(data: ConfigurationData, toBeSet: ConfigurationData): Either<ErrorResult, ConfigurationData> {
    return bus.rpcSync(data.base.Methods.SetBean, toBeSet)
  }

  fun setFolderFromId(details: ConfigurationDetails) {
    details.setFolderFromId(bus)
  }

  fun addConfiguration(data: ConfigurationData): Either<ErrorResult, ConfigurationData> {
    return bus.rpcSync(data.parent.Methods.Configurations.Add, ConfigurationData(data))
  }

  fun readOemConfigurationFromBike(): Either<ErrorResult, ConfigurationData> {
    return bus.rpcSync(Methods.ReadOemConfiguration)
  }

  val bikeIdFromBdu: UUID?
    get() = bus.read(Components.DriveUnit.DataPoints.BikeId)
  val bikeIdFromBrc: UUID?
    get() = bus.read(Components.RemoteControl.DataPoints.BikeId)
  val isIdConflictPresent: Boolean?
    get() = bus.read(IdConflict.DataPoints.IsIdConflictPresent)

  fun getProductionContainerId(configurationSet: ConfigurationSet): Long? {
    return bus.read(configurationSet.DataPoints.ProductionContainer)
  }

  fun exportConfigurations(file: File, productionContainerId: Long, configurations: List<ConfigurationDetails>,
    consumer: Consumer<Either<ErrorResult, Unit>>) {
    bus.rpcAsync(ProductionContainer.Methods.ExportConfigurations,
      Triple(file.toPath(), productionContainerId, configurations), consumer)
  }

  fun doVersionsMatch(productionContainerId: Long): Boolean {
    return doVersionsMatch(bikeInformationService, bus, productionContainerId)
  }

  fun forceFlashModeProperty(): ReadOnlyObjectProperty<ForceFlashMode> {
    return forceFlashModeProperty
  }

  override fun setForceFlashMode(newValue: ForceFlashMode) {
    forceFlashModeProperty.set(newValue)
  }

  fun getBrowserMode(): ConfigurationBrowserMode {
    return browserMode.get()
  }

  fun browserModeProperty(): SimpleObjectProperty<ConfigurationBrowserMode> {
    return browserMode
  }

  fun setBrowserMode(browserMode: ConfigurationBrowserMode) {
    this.browserMode.set(browserMode)
  }

  fun getAbsConfig(productionContainer: ProductionContainerData): Either<ErrorResult, AbsConfigData> {
    return bus.rpcSync(ProductionContainer.Methods.GetAbsConfigData, productionContainer.absConfigId)
  }

  fun getMayTransferConfigurationToBike(): BooleanExpression? {
    return permissionModel.mayTransferConfigurationToBike
  }

  fun isDongleConnected(): BooleanExpression? {
    return permissionModel.isDongleConnected
  }

}