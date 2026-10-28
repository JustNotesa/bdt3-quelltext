/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.details

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class BctComponentDetailsModel @Inject private constructor(@Assisted val bctFlow: Flow<BctHardwareDetails?>,
  val bus: Bus): BdModel() {
  interface Provider {
    fun get(bctFlow: Flow<BctHardwareDetails?>): BctComponentDetailsModel
  }

  var latestDetails: ObjectProperty<BctHardwareDetails?> = SimpleObjectProperty()

  override fun startSubscriptions() {
    super.startSubscriptions()
    bctFlow.conflate().onEach { withContext(javaFx) { latestDetails.value = it } }.launchIn(scope)
  }
}

