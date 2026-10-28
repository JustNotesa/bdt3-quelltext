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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class ComponentDetailsModel @Inject private constructor(@Assisted val infoFlow: Flow<DiagnosticDetails?>): BdModel() {
  interface Provider {
    fun get(infoFlow: Flow<DiagnosticDetails?>): ComponentDetailsModel
  }

  var latestDetails: ObjectProperty<DiagnosticDetails?> = SimpleObjectProperty()

  override fun startSubscriptions() {
    infoFlow.conflate().onEach { withContext(javaFx) { latestDetails.value = it } }.launchIn(scope)
  }
}