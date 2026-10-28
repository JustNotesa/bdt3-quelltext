/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsService
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class SystemDetailsModel @Inject constructor(private val detailsService: SystemDetailsService): BdModel() {
  val latestSystemDetails: ObjectProperty<List<DiagnosticDetail<*>>> = SimpleObjectProperty(listOf())

  override fun startSubscriptions() {
    super.startSubscriptions()

    detailsService.systemDetailsFlow.onEach {
      withContext(javaFx) {
        latestSystemDetails.value = listOf()
        latestSystemDetails.value = it
      }
    }.launchIn(scope)
  }

}