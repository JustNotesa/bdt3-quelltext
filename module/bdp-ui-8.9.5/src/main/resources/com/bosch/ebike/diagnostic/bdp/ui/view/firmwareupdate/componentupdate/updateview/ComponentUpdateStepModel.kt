/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updateview

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateResultInfo
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateService
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult.BikeUpdateFinishedReason
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3
import com.bosch.ebike.diagnostic.feature.softwareupdate.SoftwareUpdateResultService
import com.google.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.takeWhile
import kotlinx.coroutines.launch
import org.slf4j.LoggerFactory

class ComponentUpdateStepModel @Inject private constructor(
  private val bikeUpdateService: BikeUpdateService,
  private val ibdBikeUpdateService: IbdBikeUpdateService,
  private val softwareUpdateResultService: SoftwareUpdateResultService,
  private val ibdBikeUpdateBikeInformationService: BikeUpdateBikeInformationService,
): BdModel() {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(ComponentUpdateStepModel::class.java)
  }

  private val otherSubscriptions = Job()

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    otherSubscriptions.cancelChildren()
  }

  fun getUpdateableComponents(): List<IbdUpdateComponentId> =
    ibdBikeUpdateBikeInformationService.getUpdatableComponents()

  fun subscribeToComponentInfos(component: IbdUpdateComponentId, callback: (BikeUpdateComponentInfo) -> Unit) =
    scope.launch(javaFx + otherSubscriptions) {
      ibdBikeUpdateBikeInformationService.getComponentInfo(component).onEach(callback).launchIn(this)
    }

  fun subscribeToUpdateState(forGeneration: BikeGenerationStatic, callback: (BikeUpdateProgress) -> Unit) {
    scope.launch(javaFx + otherSubscriptions) {
      bikeUpdateService.getUpdateStatus(forGeneration).onEach(callback).launchIn(this)
    }
  }

  fun downloadComponentArtefacts(componentsUpdateInfos: Map<IbdUpdateComponentId, List<IbdVersionInfo>>) =
    ibdBikeUpdateService.downloadComponentArtefacts(componentsUpdateInfos)

  fun createSoftwareUpdateResult(updateSet: IbdUpdateReleaseSetInfo, status: InstallationReportRequest.Status?,
    odometer: Long?, forcedUpdate: Boolean) {
    LOGGER.info("Creating software update result from updateSet: {}", updateSet)
    softwareUpdateResultService.createSoftwareUpdateResult(updateSet,
      BikeUpdateResultInfo(status, odometer, forcedUpdate))
  }

  fun reportInstallationResult(report: BikeUpdateInstallationReport) = scope.launch(io) {
    ibdBikeUpdateService.reportInstallationResult(report)
  }

  fun startTransfer(allUpdateFiles: List<DownloadArtifact>, involvedComponents: List<IbdUpdateComponentId>,
    forceFlash: Boolean): UpdatePlan? = bikeUpdateService
    .startTransfer(allUpdateFiles, involvedComponents, forceFlash)
    .observeLeft(EitherUtils.log(LOGGER, "Error starting transfer"))
    .orElse(null)

  fun getFallbackType(component: IbdUpdateComponentId): TypeVariant.TYPE =
    ibdBikeUpdateBikeInformationService.getFallbackType(component)

  fun reportUpdateWhenComplete(forGeneration: BikeGenerationStatic, odometer: Long?, samegradeAllowed: Boolean,
    updateSet: IbdUpdateReleaseSetInfo) {
    bikeUpdateService.getUpdateStatus(forGeneration).takeWhile { softwareUpdateStatus ->
      val softwareUpdateDone = softwareUpdateStatus.updateFinished?.also { overallState ->
        createSoftwareUpdateResult(odometer, samegradeAllowed, updateSet, overallState)
      }
      softwareUpdateDone == null
    }.launchIn(scope)
    ibdBikeUpdateService.reportUpdateWhenComplete(updateSet)
  }

  private fun createSoftwareUpdateResult(odometer: Long?, samegradeAllowed: Boolean, updateSet: IbdUpdateReleaseSetInfo,
    overallState: BikeUpdateResult) {
    if (updateSet is IbdUpdateReleaseSetInfoBes3) {
      when (overallState.reason) {
        BikeUpdateFinishedReason.ALL_OK -> {
          // successfully completed
          createSoftwareUpdateResult(updateSet, InstallationReportRequest.Status.iNSTALLATIONSUCCESSFUL, odometer,
            samegradeAllowed)
        }

        BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE, BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE, BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE, BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED -> {
          // report issue on preconditions
          createSoftwareUpdateResult(updateSet, InstallationReportRequest.Status.iNSTALLATIONERRORPRECONDITIONS,
            odometer, samegradeAllowed)
        }

        BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED -> {
          // report issue on transfer
          createSoftwareUpdateResult(updateSet, InstallationReportRequest.Status.tRANSFERFAILED, odometer,
            samegradeAllowed)
        }

        BikeUpdateFinishedReason.OTHER_ERROR -> {
          createSoftwareUpdateResult(updateSet, null, odometer, samegradeAllowed)
        }
      }
    }
  }
}
