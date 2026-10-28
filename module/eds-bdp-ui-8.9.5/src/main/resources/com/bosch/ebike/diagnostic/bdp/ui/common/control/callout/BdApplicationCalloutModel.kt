/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.control.callout

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PkiWarningProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress
import com.bosch.ebike.diagnostic.service.bes2.BootLoaderDetectionService
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class BdApplicationCalloutModel @Inject constructor(private val bootLoaderDetectionService: BootLoaderDetectionService,
  val mixin: UiParticipantMixin, private val pkiWarningProvider: PkiWarningProvider): BdModel() {
  val batteryInBootloaderProperty: BooleanProperty = SimpleBooleanProperty(false)

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    mixin.unsubscribeAllFromDataPoint(PkiAddress.DataPoints.InconsistentPkiDetected)

    batteryInBootloaderProperty.value = false
  }

  fun startBatteryBootloaderSubscription() {
    bootLoaderDetectionService.batteryInFblDetected
      .onEach { withContext(javaFx) { batteryInBootloaderProperty.value = it } }
      .launchIn(scope)
  }

  fun startPkiWarningSubscription(pkiWarningCalloutProperty: BdCalloutProperty) {
    mixin.subscribeToDataPointAndReadFromUi(PkiAddress.DataPoints.InconsistentPkiDetected, { isInconsistent: Boolean? ->
      pkiWarningProvider.showOrHideGeneralPkiWarning(pkiWarningCalloutProperty, isInconsistent)
    })
  }

}
