/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.reports

import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.common.common.service.CoroutineBindings
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService
import com.google.inject.Inject
import com.google.inject.Singleton
import com.google.inject.name.Named
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import java.util.function.Consumer

/**
 * Provides bike data needed for the component test report and provides a caching mechanism.
 */
@OptIn(ExperimentalUnsignedTypes::class)
@Singleton
class BikeDataCollector @Inject constructor(val mixin: ParticipantMixin, val motor: Bes2MotorInformationService,
  @Named(CoroutineBindings.SCOPE) val scope: CoroutineScope) {

  /**
   * @return The value of DU's datapoint getOemBikeId of the last connected bike.
   */ // we need to cache data from last bike in order to save report also on bike disconnect:
  var lastOemBikeId: String? = null
    private set

  /**
   * @return The value of DU's datapoint getOemBrandName of the last connected bike.
   */
  var lastBrandName: String? = null
    private set

  /**
   * @return The value of DU's datapoint getBikeId (aka. systemId) of the last connected bike as a string.
   */
  var lastSystemIdAsString: String? = null
    private set

  init {
    subscribeToBes3DriveUnitConnection()
    motor.componentConnectedAndReadOut.onEach { updateBes2CachedValues(it) }.launchIn(scope)
  }

  // Lambdas containing only one statement should not nest this statement in a block
  private fun subscribeToBes3DriveUnitConnection() {
    mixin.subscribeToDataPointAndRead<Boolean>(Components.DriveUnit.DataPoints.ComponentConnectedAndFullyReadOut,
      Consumer { isConnected: Boolean? -> updateBes3CachedValues(isConnected ?: false) })
  }

  private fun updateBes3CachedValues(isConnected: Boolean) {
    if (isConnected) {
      lastOemBikeId = mixin.bus.read(Components.DriveUnit.DataPoints.OemBikeId)
      lastBrandName = mixin.bus.read(Components.DriveUnit.DataPoints.OemBrandName)
      lastSystemIdAsString = mixin.bus.read(Components.DriveUnit.DataPoints.BikeId)?.toString()
    }
  }

  private fun updateBes2CachedValues(isConnected: Boolean) {
    if (isConnected) {
      lastOemBikeId = motor.oemBikeId.value
      lastBrandName = null
      lastSystemIdAsString = null
    }
  }
}
