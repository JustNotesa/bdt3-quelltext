/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId
import com.google.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class ComponentUpdateStatusTileModel @Inject private constructor(
  private val bikeUpdateBikeInformationService: BikeUpdateBikeInformationService,
): BdModel() {

  private val otherSubscriptions = Job()

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    otherSubscriptions.cancelChildren()
  }

  fun subscribeToComponentChanges(component: IbdUpdateComponentId, callback: (BikeUpdateComponentInfo) -> Unit) =
    scope.launch(javaFx + otherSubscriptions) {
      bikeUpdateBikeInformationService.getComponentInfo(component).onEach(callback).launchIn(this)
    }

  fun getTypeVariant(component: IbdUpdateComponentId) =
    bikeUpdateBikeInformationService.getComponentInfoNow(component).typeVariant
}