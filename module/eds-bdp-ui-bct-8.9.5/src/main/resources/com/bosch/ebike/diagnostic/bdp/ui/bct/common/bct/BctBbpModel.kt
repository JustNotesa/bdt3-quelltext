/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct

import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.getNotNullConflatedFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState.NOT_CONNECTED
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.property.SimpleStringProperty
import javafx.beans.property.StringProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class BctBbpModel @Inject constructor(private val uiParticipantMixin: UiParticipantMixin): BdModel() {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(BctBbpModel::class.java)
  }

  var bbpProductName: StringProperty = SimpleStringProperty()
  var bbpProductCode: StringProperty = SimpleStringProperty()
  var bctProductName: StringProperty = SimpleStringProperty()
  var bctProductCode: StringProperty = SimpleStringProperty()
  val bbpTypeVariant: ObjectProperty<TYPE_VARIANT> = SimpleObjectProperty()
  val specialState: ObjectProperty<BctBatterySpecialState> = SimpleObjectProperty(NOT_CONNECTED)
  val operationState: ObjectProperty<Pair<BctOperationStatus, Boolean>> = SimpleObjectProperty(
    Pair(BctOperationStatus.READY, false))
  private val bbpTypeVariantProvider = BbpTypeVariantProvider()

  override fun startSubscriptions() {
    super.startSubscriptions()

    getBbpDetailsFlow().onEach {
      withContext(javaFx) {
        bbpProductName.value = it.productName
        bbpProductCode.value = it.productCode
        updateBbpTypeVariant(it)
      }
    }.launchIn(scope)

    getBctDetailsFlow().onEach {
      withContext(javaFx) {
        bctProductName.value = it.productName?.name
        bctProductCode.value = it.productCode?.name
      }
    }.launchIn(scope)



    getSpecialStateFlow().onEach {
      withContext(javaFx) { specialState.set(it) }
    }.launchIn(scope)

    getStatusFlow().onEach {
      withContext(javaFx) { operationState.set(Pair(it.operationStatus, operationState.get().second)) }
    }.launchIn(scope)

  }

  fun reinitBattery(): Either<ErrorResult, Unit> {
    return uiParticipantMixin.bus.rpcSync<Unit, Unit>(BctAddress.Methods.ReinitBattery, Unit)
  }

  fun connectBattery() {
    val resultFuture: Either<ErrorResult, CompletableFuture<Either<BctError, BctStatusInfo>>> = uiParticipantMixin.bus.rpcSync(
      BctAddress.Methods.ConnectBattery)
    logConnectBattery(resultFuture, "BctError during ConnectBattery: ")
  }

  private fun logConnectBattery(result: Either<ErrorResult, CompletableFuture<Either<BctError, BctStatusInfo>>>,
    customMessage: String) {
    result.observeLeft { errorResult: ErrorResult ->
      LOGGER.warn(customMessage + errorResult)
    }.handleRight { future: CompletableFuture<Either<BctError, BctStatusInfo>> ->
      future.thenAccept { either: Either<BctError, BctStatusInfo> ->
        either.observeLeft { bctError: BctError -> LOGGER.warn(customMessage + bctError) }
      }
    }
  }

  fun connectBattery(errorCallback: Consumer<BctProtocolError>, successCallback: Runnable) {
    uiParticipantMixin.bus.rpcSync(BctAddress.Methods.ConnectBattery).observeLeft { errorResult: ErrorResult ->
      LOGGER.warn("ErrorResult during ConnectBattery: $errorResult")
      val (status) = errorResult as BctError
      errorCallback.accept(status.bctProtocolError)
    }.handleRight { future: CompletableFuture<Either<BctError, BctStatusInfo>> ->
      future.thenAccept { either: Either<BctError, BctStatusInfo> ->
        either.observeLeft { (status) ->
          errorCallback.accept(status.bctProtocolError)
        }.handleRight { successCallback.run() }
      }
    }
  }

  private fun getBctDetailsFlow(): Flow<BctDetails> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.BctDetails)
  }

  private fun getBbpDetailsFlow(): Flow<BbpDetails> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.BbpDetails)
  }

  private fun getSpecialStateFlow(): Flow<BctBatterySpecialState> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.BbpSpecialStates)
  }

  private fun updateBbpTypeVariant(bbpDetails: BbpDetails?) {
    val productCode = bbpDetails?.productCode
    val typeVariant = bbpTypeVariantProvider.getBbpTypeVariant(productCode)
    bbpTypeVariant.set(typeVariant)
  }

  private fun getStatusFlow(): Flow<BctStatusInfo> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.Status)
  }
}