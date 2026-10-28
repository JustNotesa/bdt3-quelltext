/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo
import com.google.inject.Inject
import com.vdurmont.semver4j.Semver
import javafx.beans.property.SimpleObjectProperty
import javafx.collections.FXCollections
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.slf4j.LoggerFactory

class ComponentUpdateCheckModel @Inject private constructor(
  private val ibdBikeUpdateService: IbdBikeUpdateService,
  private val ibdBikeUpdateBikeInformationService: BikeUpdateBikeInformationService,
  val bus: Bus,
): BdModel() {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(ComponentUpdateCheckModel::class.java)
  }

  val updateCheckStatus = SimpleObjectProperty(ComponentUpdateCheckStatus.PENDING)
  val availableReleaseSets = FXCollections.observableArrayList<IbdUpdateReleaseSetInfo>()

  override fun startSubscriptions() {
    super.startSubscriptions()
    availableReleaseSets.clear()
    updateCheckStatus.value = ComponentUpdateCheckStatus.PENDING

    ibdBikeUpdateService.availableReleaseSets.onEach {
      it.handle({
        scope.launch(javaFx) {
          availableReleaseSets.clear()
          updateCheckStatus.value = it
        }
        LOGGER.info("Update check status: {}", it)
      }) {
        scope.launch(javaFx) {
          availableReleaseSets.setAll(it)
          updateCheckStatus.value = ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED
        }
        LOGGER.info("Update check status: UPDATE_CHECK_FINISHED")
      }
    }.launchIn(scope)
  }

  fun getBdpVersion() = bus
    .rpcSync(BdpVersion.Methods.GetCurrentBdpVersion)
    .observeLeft(EitherUtils.log(LOGGER, "Error getting BDP version"))
    .orElse(Semver("0.0.0"))
    .withClearedSuffixAndBuild()

  fun getTypeVariant(component: IbdUpdateComponentId): TYPE_VARIANT =
    ibdBikeUpdateBikeInformationService.getComponentInfoNow(component).typeVariant
}