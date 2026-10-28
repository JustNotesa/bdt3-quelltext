/*
 *  Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import org.slf4j.LoggerFactory
import java.util.UUID
import java.util.concurrent.CompletableFuture

@OptIn(ExperimentalUnsignedTypes::class)
class ResolveIdConflictModel @Inject constructor(
  val bus: Bus,
): BdModel() {
  val serviceBookWillBeTransferred: BooleanProperty = SimpleBooleanProperty(false)
  val serviceBookWillBeDeactivated: BooleanProperty = SimpleBooleanProperty(false)

  fun updateServiceBookProperties() {
    val odometer = bus.read(Components.DriveUnit.DataPoints.Odometer)
    val brcBikeId = bus.read(Components.RemoteControl.DataPoints.BikeId)
    val bduBikeId = bus.read(Components.DriveUnit.DataPoints.BikeId)

    atLeastOneServiceBookEntryExists(brcBikeId, bduBikeId) { entriesExist ->
      val brcIsNew = isEmptyId(brcBikeId)
      val bduIsNew = odometer?.let { it <= MAX_ODOMETER_VALUE_METERS_BDU_CONSIDERED_NEW } ?: false
      val brcOrBduIsNew = brcIsNew || bduIsNew

      serviceBookWillBeDeactivated.value = entriesExist && !brcOrBduIsNew
      serviceBookWillBeTransferred.value = entriesExist && brcOrBduIsNew
    }
  }

  fun updateSystemIdInCloud() {
    LOGGER.debug("Informing cloud about bikeId change.")
    bus.rpcAsync(ServiceBookAddress.Methods.UpdateSystemIdInCloud, Unit) {
      it.handle({
        LOGGER.error("Error on Informing OBC about bikeId change.")
      }, {
        LOGGER.info("Successfully informed OBC about bikeId change.")
      })
    }
  }

  private fun isEmptyId(id: UUID?): Boolean {
    // see https://ebike.jamacloud.com/perspective.req#/items/130925?projectId=48
    return (id == null) || (UUID.fromString("00000000-0000-0000-0000-000000000000").equals(id))
  }

  private fun atLeastOneServiceBookEntryExists(brcBikeId: UUID?, bduBikeId: UUID?,
    onEntryChecksDone: (Boolean) -> Unit) {
    val brcEntriesExistFuture: CompletableFuture<Either<ErrorResult, Boolean>> = if (brcBikeId != null) bus.rpcAsync(
      ServiceBookAddress.Methods.IsServiceBookNonEmptyForId, brcBikeId) else CompletableFuture.completedFuture(
      Either.right(false))
    val bduEntriesExistFuture: CompletableFuture<Either<ErrorResult, Boolean>> = if (bduBikeId != null) bus.rpcAsync(
      ServiceBookAddress.Methods.IsServiceBookNonEmptyForId, bduBikeId) else CompletableFuture.completedFuture(
      Either.right(false))

    brcEntriesExistFuture.thenAcceptBoth(bduEntriesExistFuture) { brcEntriesExistResult, bduEntriesExistResult ->
      val entriesExistForBrc = brcEntriesExistResult.orElse(false)
      val entriesExistForBdu = bduEntriesExistResult.orElse(false)

      onEntryChecksDone(entriesExistForBdu || entriesExistForBrc)
    }
  }

  companion object {
    const val MAX_ODOMETER_VALUE_METERS_BDU_CONSIDERED_NEW = 5000L
    private val LOGGER = LoggerFactory.getLogger(ResolveIdConflictModel::class.java)
  }
}