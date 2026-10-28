/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BrandInfo
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.either.handleKt
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponse
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.future.await
import kotlinx.coroutines.plus

@OptIn(ExperimentalCoroutinesApi::class)
class ContainerSourceChooseModel @Inject private constructor(private val bus: Bus,
  private val permissionsService: PermissionsService): BdModel() {
  private val getBrandsTrigger = state(false)
  private val getReleaseSetsTrigger = state<String>()
  val mayDownloadProductionContainer: BooleanProperty = SimpleBooleanProperty(false)

  val brandsFetchState: ObjectProperty<FetchState<BrandInfo>> = SimpleObjectProperty(FetchState.FetchResult(listOf()))
  val releaseSetsFetchState: ObjectProperty<FetchState<ReleaseSetOemResponse>> = SimpleObjectProperty(
    FetchState.FetchResult(listOf()))

  private suspend fun getBrands(): Either<ErrorResult, List<BrandInfo>> {
    return bus.rpcAsync(ProductionContainerDownload.Methods.GetBrands).await()
  }

  private suspend fun getReleaseSets(brandId: String): Either<ErrorResult, List<ReleaseSetOemResponse>> {
    return bus.rpcAsync(ProductionContainerDownload.Methods.GetReleaseSets, brandId).await()
  }

  override fun startSubscriptions() {
    super.startSubscriptions()

    brandsFetchState.value = FetchState.FetchResult(listOf())
    releaseSetsFetchState.value = FetchState.FetchResult(listOf())

    getBrandsTrigger.transformLatest<_, FetchState<BrandInfo>> {
      emit(FetchState.fetching())
      getBrands().handleKt({ e -> emit(FetchState.FetchError(e)) }) {
        emit(FetchState.FetchResult(it))
      }
    }.flowOn(io).onEach { brandsFetchState.value = it }.flowOn(javaFx).launchIn(scope)

    getReleaseSetsTrigger.transformLatest<_, FetchState<ReleaseSetOemResponse>> { brandId ->
      if (brandId == null) {
        emit(FetchState.FetchResult(listOf()))
      } else {
        emit(FetchState.fetching())
        getReleaseSets(brandId).handleKt({ e -> emit(FetchState.FetchError(e)) }) {
          emit(FetchState.FetchResult(it))
        }
      }
    }.flowOn(io).onEach { releaseSetsFetchState.value = it }.flowOn(javaFx).launchIn(scope)

    permissionsService
      .hasPermission(Permission.PRODUCTION_DOWNLOAD_CONTAINER)
      .onEach { mayDownloadProductionContainer.value = it }
      .launchIn(scope + javaFx)
  }

  fun triggerGetBrands() {
    getBrandsTrigger.update { !it }
  }

  fun triggerGetReleaseSets(brandId: String?) {
    getReleaseSetsTrigger.value = brandId
  }
}