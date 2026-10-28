/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted
import javafx.beans.property.BooleanProperty
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import javax.annotation.Nullable

class ComponentPanelModel @Inject constructor(
  @Assisted @Nullable private val diagnosable: DiagnosticOverviewComponent?,
  private val overviewService: DiagnosticOverviewService,
  private val permissionsService: PermissionsService,
): BdModel() {
  interface Provider {
    fun get(diagnosable: DiagnosticOverviewComponent): ComponentPanelModel
  }

  val diagnosticOverviewComponent: ObjectProperty<DiagnosticOverviewComponent?> = SimpleObjectProperty(diagnosable)
  val mayViewIssuesProperty: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    if (diagnosable != null) {
      diagnosableFlow!!
        .conflate()
        .onEach { withContext(javaFx) { diagnosticOverviewComponent.set(it) } }
        .launchIn(scope)
    }

    permissionsService
      .hasPermission(Permission.SERVICE_ERRORS)
      .onEach { withContext(javaFx) { mayViewIssuesProperty.value = it } }
      .launchIn(scope)
  }

  val diagnosableFlow
    get() = diagnosable?.let { overviewService.getOverviewFlow(it.idObj) }
}