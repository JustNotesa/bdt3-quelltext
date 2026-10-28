/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.application.menu

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheck
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService
import com.google.inject.Inject
import javafx.beans.property.IntegerProperty
import javafx.beans.property.SimpleIntegerProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import java.util.function.Consumer

class ApplicationMenuModel @Inject private constructor(
  private val duInfoService: Bes2MotorInformationService,
  private val releaseSetService: ReleaseSetServiceBes2,
  private val mixin: ParticipantMixin,
): BdModel() {

  val numberOfAvailableApplications: IntegerProperty = SimpleIntegerProperty(0)

  override fun startSubscriptions() {
    super.startSubscriptions()
    releaseSetService.availableReleaseSets.onEach {
      updateNumberOfApplicationsBes2(it)
    }.launchIn(scope)

    mixin.subscribeToDataPointAndRead<ComponentUpdateCheck>(ReleaseSetAddress.DataPoints.AvailableReleaseSets,
      Consumer { handleComponentUpdateCheck(it) })

    mixin.subscribeToDataPointAndRead(AssistModeAddress.DataPoints.SelectedReleaseSet,
      Consumer { updateNumberOfInstallableAssistModes(it) })
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    mixin.unsubscribeAllFromDataPoint(ReleaseSetAddress.DataPoints.AvailableReleaseSets)
    mixin.unsubscribeAllFromDataPoint(AssistModeAddress.DataPoints.SelectedReleaseSet)
  }

  private fun updateNumberOfApplicationsBes2(
    releaseSetResponse: Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>) {
    numberOfAvailableApplications.value = releaseSetResponse.mapRight {
      it.flatMap { it.artifacts }.filterIsInstance<Bes2DuApplication>()
    }.orElse(listOf()).filter {
      it.name != duInfoService.applicationId.value && it.productLine == duInfoService.productLine.value
    }.size
  }

  private fun handleComponentUpdateCheck(update: ComponentUpdateCheck?) {
    if (update != null && update.status == ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED) {
      val selectedReleaseSet = mixin.bus.read(AssistModeAddress.DataPoints.SelectedReleaseSet)
      updateNumberOfInstallableAssistModes(selectedReleaseSet)
    } else {
      numberOfAvailableApplications.value = 0
    }
  }

  private fun updateNumberOfInstallableAssistModes(selectedReleaseSet: IbdUpdateReleaseSetBes3?) {
    val availableAssistModes: MutableCollection<IbdVersionInfoBes3> = mutableListOf()
    selectedReleaseSet?.let { availableAssistModes.addAll(it.duAssistModes) }
    val installableAssistModes = mixin.bus
      .rpcSync(AssistModeAddress.Methods.GetInstallableAssistModes, availableAssistModes)
      .orElse(mutableListOf())

    numberOfAvailableApplications.value = installableAssistModes.size
  }
}