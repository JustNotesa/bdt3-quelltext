/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo
import com.bosch.ebike.diagnostic.base.domain.framework.util.DownloadTracker
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateService
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine
import com.google.inject.Inject
import com.vdurmont.semver4j.Semver
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.collections.FXCollections
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.takeWhile
import kotlinx.coroutines.plus
import kotlin.jvm.optionals.getOrDefault

class Bes2ApplicationsModel @Inject private constructor(
  private val duInfoService: Bes2MotorInformationService,
  private val releaseSetService: ReleaseSetServiceBes2,
  private val updateService: BikeUpdateService,
  private val ibdUpdateService: IbdBikeUpdateService,
  private val propertiesFactory: BdPropertiesFactory,
): BdModel() {

  private val sharedTexts = propertiesFactory.createTextProperties(SharedProperties.TxtProperties::class.java)
  private var bduFlashDriver: Bes2ComponentFirmware? = null

  val installedApplications = FXCollections.observableArrayList<Bes2DuApplication>()
  val availableApplications = FXCollections.observableArrayList<Bes2DuApplication>()
  val updateStatus: ObjectProperty<BikeUpdateProgress> = SimpleObjectProperty();

  override fun startSubscriptions() {
    super.startSubscriptions()
    releaseSetService.availableReleaseSets.onEach {
      updateApplications(it)
      updateBduFlashDriver(it)
    }.launchIn(scope)
  }

  private fun updateBduFlashDriver(releaseSet: Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>) {
    bduFlashDriver = releaseSet.mapRight {
      it
        .flatMap { it.artifacts }
        .filterIsInstance<Bes2ComponentFirmware>()
        .filter { it.firmwareType == Bes2SoftwareComponentType.FLASH_DRIVER && it.componentType.isBdu() }
        .firstOrNull()
    }.orElse(null)
  }

  private fun updateApplications(
    releaseSetResponse: Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>) {
    installedApplications.clear()
    getInstalledApplication(releaseSetResponse)?.let { installedApplications.setAll(it) }

    val applications = getAvailableApplications(
      releaseSetResponse).filter { !it.isInstalledOnBike() && it.matchesBike() }
    availableApplications.setAll(applications)
  }

  private fun getAvailableApplications(
    releaseSetResponse: Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>): List<Bes2DuApplication> {
    return releaseSetResponse.mapRight {
      it.flatMap { it.artifacts }.filterIsInstance<Bes2DuApplication>()
    }.orElse(listOf())
  }

  private fun Bes2DuApplication.isInstalledOnBike() = duInfoService.applicationId.value?.let { it == this.name } == true

  private fun Bes2DuApplication.matchesBike() = duInfoService.productLine.value == this.productLine

  @OptIn(ExperimentalStdlibApi::class)
  private fun getInstalledApplication(
    releaseSetResponse: Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>): Bes2DuApplication? {
    var application = duInfoService.applicationId.value
    return application?.let {
      getAvailableApplications(releaseSetResponse)
        .stream()
        .filter { it.name == application }
        .findFirst()
        .getOrDefault(Bes2DuApplication(application, Semver("0.0.0"), sharedTexts.notAvailable().get(), "", 0, listOf(),
          ByteArray(0), Bes2DuProductLine.UNDEFINED, sharedTexts.notAvailable().get()))
    }
  }

  fun downloadApplication(application: Bes2DuApplication): Map<SubscribableProgress, List<DownloadArtifact>> {
    LOGGER.info("BES2 application update - Download")

    val flashDriver = bduFlashDriver
    flashDriver ?: return mapOf(
      Pair(SubscribableProgress.failed(ErrorResult.ErrorMessage("No flash driver found")), listOf()))

    val component = IbdUpdateComponentIdBes2(Bes2Component.Motor)
    val versionInfos = listOf<IbdVersionInfo>(application, flashDriver)
    val result = ibdUpdateService.downloadComponentArtefacts(mapOf(Pair(component, versionInfos)))
    val artifacts = result[component]?.map { it.artifact }.orEmpty()
    if (artifacts.isEmpty()) {
      return mapOf(Pair(SubscribableProgress.failed(ErrorResult.ErrorMessage("No download artifacts found")), listOf()))
    }

    val progress = DownloadTracker().trackDownloadPercentages(result[component], true)
    return mapOf(Pair(progress, artifacts))
  }

  fun updateApplication(artifacts: List<DownloadArtifact>): SubscribableProgress {
    LOGGER.info("BES2 application update - Update")

    val progress = updateService
      .startTransfer(artifacts, listOf(IbdUpdateComponentIdBes2(Bes2Component.Motor)), false, true)
      .mapRight {
        val progress = SubscribableProgress()
        subscribeUpdateProgress(progress)
        progress
      }
      .orElseGet { SubscribableProgress.failed(it) }

    return progress
  }

  private fun subscribeUpdateProgress(updateProgress: SubscribableProgress) {
    updateService.getUpdateStatus(BikeGenerationStatic.BES2).takeWhile {
      updateStatus.set(it)
      updateProgress.progress = it.overallProgress
      it.updateFinished?.let { result ->
        if (result.reason == BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK) {
          updateProgress.isCompleted = true
        } else {
          updateProgress.abortedReason = ErrorResult.ErrorMessage(result.reason.name)
        }
      }
      it.updateFinished == null
    }.launchIn(scope + Job())
  }
}