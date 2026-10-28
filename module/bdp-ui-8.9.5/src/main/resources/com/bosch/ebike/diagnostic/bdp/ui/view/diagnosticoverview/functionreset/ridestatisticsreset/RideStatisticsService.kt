/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.ridestatisticsreset

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DataPoints
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.service.GenerationService
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorConfigurationService
import org.slf4j.LoggerFactory
import javax.inject.Inject


@OptIn(ExperimentalUnsignedTypes::class)
class RideStatisticsService {

  companion object {
    private val LOGGER = LoggerFactory.getLogger(RideStatisticsService::class.java)
  }

  @Inject
  private lateinit var bus: Bus

  @Inject
  private lateinit var settings: Settings

  @Inject
  private lateinit var taskFactory: TaskFactory

  @Inject
  private lateinit var generationService: GenerationService

  @Inject
  private lateinit var motorConfigurationService: Bes2MotorConfigurationService

  @Inject
  private lateinit var permissionsService: PermissionsService

  fun resetStatistics() {
    val mayResetStats = permissionsService.hasPermissionNow(Permission.SERVICE_RESET_STATISTICS)
    if (!mayResetStats) {
      LOGGER.error("Missing permission to reset statistics")
      return
    }

    when (generationService.generation.value) {
      BikeGeneration.BES2 -> resetBes2Statistics()
      BikeGeneration.BES3 -> resetBes3Statistics()
      BikeGeneration.AMBIGUOUS, BikeGeneration.NONE -> { // nothing to do here
      }
    }
  }

  private fun resetBes2Statistics() {
    motorConfigurationService.resetAndReadRideStatistics()
  }

  private fun resetBes3Statistics() {
    bus.rpcSync(Components.DriveUnit.Methods.ResetRideStatistics).guard({ obj: Boolean? -> true == obj }, {
      ErrorResult.ErrorMessage("Reset of ride statistics was rejected")
    }).andThen { // The DU needs some time to internally reset the statistic data before we can read the cleared data
      val delay: Long = settings[Setting.RideStatisticsResetDelay]
      taskFactory.create(this::updateBes3Statistics).executeWithDelay(delay)
      Either.right(Unit)
    }
  }

  private fun updateBes3Statistics() {
    bus.rpcSync(DataPoints.AssistModesInformation.ForceUpdate, true).handle({ e: ErrorResult? ->
      LOGGER.error("Could not update assist mode info: {}", e)
    }, {
      LOGGER.info("Successfully updated assist mode info.")
    })

    // read value to trigger subscriptions
    bus.rpcSync(DataPoints.RideStatistics.ForceUpdate, true).handle({ e: ErrorResult? ->
      LOGGER.error("Could not update ride statistic: {}", e)
    }, {
      LOGGER.info("Successfully updated ride statistic.")
    })
  }
}