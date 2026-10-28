/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.GetBrand
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.GetConfigurationSet
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.normalize
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.DataPoints
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeRootItem
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration.ContainerCompatibility
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserMode
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.sample
import kotlinx.coroutines.plus
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield
import org.slf4j.LoggerFactory
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

@OptIn(ExperimentalUnsignedTypes::class, ExperimentalCoroutinesApi::class, FlowPreview::class)
class ConfigurationTreeModel @Inject private constructor(
  private val settings: Settings,
  private val productionConfigurationHelper: ProductionConfigurationHelper,
  private val bikeInformationService: Bes3BusBikeInformationService,
): BdModuleModel() {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(ConfigurationTreeModel::class.java)
  }

  private var bikeConfigurationCached: ConfigurationData? = null
  private var bikeDataCached: Map<Component, IdentificationData>? = null

  private val browserMode = SimpleObjectProperty(ConfigurationBrowserMode.CONFIG_MANAGEMENT)
  private val bikeConnectedAndReadOutProperty: BooleanProperty = SimpleBooleanProperty()
  val root = ConfigurationTreeRootItem("root")

  override fun doInit() {
    super.doInit()
    initializeRecalculateCompatibilitySink()
  }

  override fun startSubscriptions() {
    super.startSubscriptions()
    if (browserMode.get() == ConfigurationBrowserMode.CONFIG_MANAGEMENT || browserMode.get() == ConfigurationBrowserMode.PRODUCTION) {
      bikeInformationService.configuredComponents.sample(50).onEach {
        cacheBikeAndRecalculateCompatibility()
      }.launchIn(scope)
    } else if (browserMode.get() == ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE) {
      bikeConnectedAndReadOutProperty.set(true)
      recalculateCompatibility()
    }

    participant.subscribe(ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings) {
      recalculateCompatibility()
    }
  }

  private fun cacheBikeAndRecalculateCompatibility() {
    val isBikeConnectedAndReadOut = true == bus.read(Bike.DataPoints.BikeConnectedAndReadOut)
    bikeConnectedAndReadOutProperty.set(isBikeConnectedAndReadOut)
    bikeDataCached = getBikeDataLive()
    val bikeData = bikeDataCached
    bikeConfigurationCached = getBikeConfigurationLive()
    val config = bikeConfigurationCached
    doRecalculateCompatibility(config, bikeData, isBikeConnectedAndReadOut)
  }

  fun getBrandName(brand: Brand): String? {
    return bus.read(brand.DataPoints.Name)
  }

  fun getConfigurationSetName(configurationSet: ConfigurationSet): String? {
    return bus.read(configurationSet.DataPoints.Name)
  }

  fun getFolderPath(configurationFolder: ConfigurationFolder): String {
    return normalize(bus.read(configurationFolder.DataPoints.Path))
  }

  fun getProductionConfigurationPath(productionConfiguration: ProductionConfiguration): String? {
    return bus.read(productionConfiguration.details.folderBase.DataPoints.Path)
  }

  fun getConfigurationSet(configuration: Configuration): ConfigurationSet {
    return GetConfigurationSet(bus.read(configuration.DataPoints.ParentId)!!)
  }

  fun getBrand(configurationSet: ConfigurationSet): Brand {
    return GetBrand(bus.read(configurationSet.DataPoints.ParentId)!!)
  }

  fun subscribeAndReadForBrands(addBrand: Consumer<Brand?>, removeBrand: Consumer<Brand?>) {
    participant.subscribe(ConfigurationDb.Events.BrandAdded, addBrand)
    participant.subscribe(ConfigurationDb.Events.BrandRemoved, removeBrand)
    bus
      .rpcAsync(ConfigurationDb.Methods.GetAllBrands)
      .whenComplete { it, _ -> it.handle(EitherUtils.log(LOGGER)) { brands -> brands.forEach(addBrand) } }
  }

  fun subscribeAndReadForConfigurationSetsChanges(brand: Brand, addedConsumer: Consumer<ConfigurationSet?>,
    removedConsumer: Consumer<ConfigurationSet?>) {
    participant.subscribe(brand.Events.ConfigurationSets.Added, addedConsumer)
    participant.subscribe(brand.Events.ConfigurationSets.Removed, removedConsumer)
    bus
      .rpcSync(brand.Methods.ConfigurationSets.All)
      .handle(EitherUtils.log(LOGGER)) { sets -> sets.forEach(addedConsumer) }
  }

  fun subscribeAndReadForFolderChanges(configurationSet: ConfigurationSet, addFolder: Consumer<ConfigurationFolder?>,
    removeFolder: Consumer<ConfigurationFolder?>) {
    participant.subscribe(configurationSet.Events.Folders.Added, addFolder)
    participant.subscribe(configurationSet.Events.Folders.Removed, removeFolder)
    bus
      .rpcSync(configurationSet.Methods.Folders.All)
      .handle(EitherUtils.log(LOGGER)) { folders -> folders.forEach(addFolder) }
  }

  fun subscribeAndReadForConfigurationChanges(configurationSet: ConfigurationSet,
    addConfiguration: Consumer<Configuration?>, removeConfiguration: Consumer<Configuration?>) {
    participant.subscribe(configurationSet.Events.Configurations.Added, addConfiguration)
    participant.subscribe(configurationSet.Events.Configurations.Removed, removeConfiguration)
    bus
      .rpcSync(configurationSet.Methods.Configurations.All)
      .handle(EitherUtils.log(LOGGER)) { configurations -> configurations.forEach(addConfiguration) }
  }

  fun subscribeForConfigurationModification(configuration: Configuration, modified: Consumer<Long?>) {
    participant.subscribe(configuration.Events.Modified, modified)
  }

  fun unsubscribeForConfigurationSetsChanges(brand: Brand) {
    participant.unsubscribeAll(brand.Events.ConfigurationSets.Added)
    participant.unsubscribeAll(brand.Events.ConfigurationSets.Removed)
  }

  fun unsubscribeForConfigurationChanges(configurationSet: ConfigurationSet) {
    participant.unsubscribeAll(configurationSet.Events.Configurations.Added)
    participant.unsubscribeAll(configurationSet.Events.Configurations.Removed)
  }

  fun unsubscribeForConfigurationModification(configuration: Configuration) {
    participant.unsubscribeAll(configuration.Events.Modified)
  }

  fun getOrCreateFolder(configSet: ConfigurationSet, fullPath: String): Either<ErrorResult, ConfigurationFolderData> {
    return bus.rpcSync(configSet.Methods.Folders.GetOrCreateSingleByPath, fullPath)
  }

  fun settingsDatabaseUseOwnServer(): Boolean {
    return settings[Setting.DatabaseUseOwnServer]
  }

  fun startUpdateFromDb(): CompletableFuture<Either<ErrorResult, Unit>> {
    return bus.rpcAsync(ConfigurationDb.Methods.UpdateFromDb)
  }

  fun getBikeDataLive(): Map<Component, IdentificationData>? =
    bus
      .rpcSync(Bike.Methods.GetConnectedBikeComponentsAll)
      .andThen { components ->
        components.stream().filter { isComponentReadableByBrc(it) }.map { component ->
          bikeInformationService
            .getComponentAdapter(component)
            .getIdentificationData()
            .mapRight { data -> component to data }
        }.collect(EitherUtils.listCollectDirect())
      }
      .mapRight { entries -> entries.toMap() }
      .observeLeft(EitherUtils.log(LOGGER, "Error reading bike data"))
      .orElse(null)

  private fun isComponentReadableByBrc(component: Component): Boolean {
    if (component === Battery(1)) {
      val featureProperties = bus.read(DataPoints.RemoteControlStaticFeatureProperties)
      return featureProperties != null && featureProperties.dualBatterySoftwareUpdate
    }
    return true
  }

  fun getBikeConfigurationLive(): ConfigurationData? = bus
    .rpcSync(Bike.Methods.ReadOemConfiguration)
    .observeLeft(EitherUtils.log(LOGGER, "Error reading bike configuration"))
    .orElse(null)

  private val isBikeConnectedAndReadOut: Boolean
    get() = bikeConnectedAndReadOutProperty.get()


  fun getBrowserMode(): ConfigurationBrowserMode {
    return browserMode.get()
  }

  fun browserModeProperty(): SimpleObjectProperty<ConfigurationBrowserMode> {
    return browserMode
  }

  fun setBrowserMode(browserMode: ConfigurationBrowserMode) {
    this.browserMode.set(browserMode)
  }

  fun setOfflineBike(bikeData: Map<Component, IdentificationData>?, bikeConfiguration: ConfigurationData?) {
    bikeDataCached = bikeData
    bikeConfigurationCached = bikeConfiguration
    recalculateCompatibility()
  }


  private data class RecalculateCompatibilityStartArgs(
    val bikeConfiguration: ConfigurationData?,
    val bikeData: Map<Component, IdentificationData>?,
    val bikeConnectedAndReadOut: Boolean,
  )

  private lateinit var recalculateCompatibilitySink: SendChannel<RecalculateCompatibilityStartArgs>

  private fun initializeRecalculateCompatibilitySink() {
    recalculateCompatibilitySink =
      // we only care about the newest value => channel is configured with DROP_OLDEST and calculations are done with mapLatest
      Channel<RecalculateCompatibilityStartArgs>(1, BufferOverflow.DROP_OLDEST).also { sendChannel ->
        data class RecalculateCompatibilityIntermediateArgs(
          val config: ProductionConfiguration,
          val compatibility: ContainerCompatibility,
          val issues: List<CompatibilityIssue>,
        )

        sendChannel.consumeAsFlow().mapLatest { (bikeConfiguration, bikeData, bikeConnectedAndReadOut) ->
          root
            .stream(ConfigurationTreeItem.Order.PRE_ORDER)
            .toList()
            .filterIsInstance<FolderItem>()
            .flatMap { obj -> obj.configurationsCopy }
            .map {
              // calculate all compatibilities. By yielding on each (expensive) calculation, the whole calculation is cancellable.
              yield()
              val (first, second) = productionConfigurationHelper.evaluateContainerCompatibilityPure(bikeConfiguration,
                it, false, !bikeConnectedAndReadOut, bikeData)
              RecalculateCompatibilityIntermediateArgs(it, first, second)
            }
            .toList()
        }.flowOn(default).onEach {
          // for each result, set config state
          it.forEach { (config, compatibility, issues) ->
            //NOSONAR sonar doesn't like synch on local variables (rightfully so) but that's actually exactly what we need here
            synchronized(config) {
              config.containerCompatibilityIssues.clear()
              config.containerCompatibility = compatibility
              config.containerCompatibilityIssues.addAll(issues)
            }
          }
        }.flowOn(javaFx)
          // prevent cancelling on stop subscriptions
          .launchIn(scope + Job())
      }
  }


  private fun recalculateCompatibility() {
    doRecalculateCompatibility(bikeConfigurationCached, bikeDataCached, isBikeConnectedAndReadOut)
  }

  private fun doRecalculateCompatibility(bikeConfiguration: ConfigurationData?,
    bikeData: Map<Component, IdentificationData>?, bikeConnectedAndReadOut: Boolean) {
    runBlocking {
      recalculateCompatibilitySink.send(
        RecalculateCompatibilityStartArgs(bikeConfiguration, bikeData, bikeConnectedAndReadOut))
    }
  }

  fun recalculateCompatibility(config: ProductionConfiguration?) {
    productionConfigurationHelper.evaluateContainerCompatibility(bikeConfigurationCached, config!!, false,
      !isBikeConnectedAndReadOut, bikeDataCached)
  }
}