/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.service.productname

import com.bosch.ebike.diagnostic.bdp.ui.common.service.CoroutineUiBindings
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties
import com.bosch.ebike.diagnostic.common.common.service.CoroutineBindings
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted
import com.google.inject.name.Named
import javafx.beans.property.SimpleStringProperty
import javafx.beans.property.StringProperty
import javafx.beans.value.ObservableStringValue
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus

class DiagnosticOverviewComponentProductNameService @Inject private constructor(
  @Assisted val componentFlow: Flow<DiagnosticOverviewComponent>,
  val sharedProperties: SharedProperties,
  @Named(CoroutineBindings.SCOPE) val scope: CoroutineScope,
  @Named(CoroutineUiBindings.DP_JAVAFX) val javaFx: CoroutineDispatcher,
): ProductNameService {
  interface Provider {
    operator fun get(c: Flow<DiagnosticOverviewComponent>): DiagnosticOverviewComponentProductNameService
  }

  private val productName: StringProperty = SimpleStringProperty()


  private fun updateName(newProductName: ProductName) {
    productName.unbind()
    when (val p = newProductName) {
      is ProductName.Given -> productName.set(p.name)
      ProductName.NotAvailable -> productName.bind(sharedProperties.textProperty.notAvailable())
      ProductName.UnknownName -> productName.bind(sharedProperties.textProperty.unknownName())
    }
  }

  private var job: Job? = null
  override fun startSubscriptions() {
    stopSubscriptions()
    job = componentFlow.map { it.productName }.onEach { updateName(it) }.launchIn(scope + javaFx)
  }

  override fun stopSubscriptions() {
    job?.cancel()
    job = null
  }

  override fun productName(): ObservableStringValue {
    return productName
  }

  override fun getProductNameForReport(): String {
    return productName.get()
  }
}