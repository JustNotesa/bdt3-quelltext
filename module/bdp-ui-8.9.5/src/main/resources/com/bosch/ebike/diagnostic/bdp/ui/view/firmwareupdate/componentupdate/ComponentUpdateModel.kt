/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate

import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService
import com.bosch.ebike.diagnostic.feature.releaseset.ISoftwareUpdateResultService
import com.bosch.ebike.diagnostic.service.GenerationService
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class ComponentUpdateModel @Inject private constructor(private val generation: GenerationService,
  private val ibdBikeUpdateService: IbdBikeUpdateService,
  private val softwareUpdateResultService: ISoftwareUpdateResultService): BdModel() {
  val bikeConnected: BooleanProperty = SimpleBooleanProperty(true)

  override fun startSubscriptions() {
    super.startSubscriptions()

    bikeConnected.value = true

    generation.generation
      .onEach { withContext(javaFx) { bikeConnected.value = it == BikeGeneration.BES2 || it == BikeGeneration.BES3 } }
      .launchIn(scope)

  }

  fun getUpdateCheckStatus(): ComponentUpdateCheckStatus =
    ibdBikeUpdateService.getUpdateCheckStatusNow().swap().orElse(ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED)

  fun triggerUpdateCheck() = ibdBikeUpdateService.triggerUpdateCheck()
}