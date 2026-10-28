/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils.getWorstComponentState
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty
import com.bosch.ebike.diagnostic.base.ui.style.BdColor
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.ProductNameService
import com.bosch.ebike.diagnostic.common.bus.legacy.busFlow
import com.bosch.ebike.diagnostic.common.common.data.RoleType
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

class NavigationTileModel @Inject constructor(@Assisted base: DiagnosticOverviewComponentId,
  private val mixin: UiParticipantMixin, private val diagnosableProductNameProvider: DiagnosableProductNameProvider,
  private val diagnosticOverviewService: DiagnosticOverviewService): BdModel() {
  interface Provider {
    fun get(base: DiagnosticOverviewComponentId): NavigationTileModel
  }

  val latestComponentInfoProperty = SimpleObjectProperty<DiagnosticOverviewComponent>()
  val icoStatusProperty = BdIconViewProperty()
  var productNameService: ProductNameService

  private var componentFlow: Flow<DiagnosticOverviewComponent>

  var isIbdAndLoggedInFlow: Flow<Boolean>

  init {
    componentFlow = diagnosticOverviewService.getOverviewFlow(base)
    productNameService = diagnosableProductNameProvider.get(componentFlow);
    isIbdAndLoggedInFlow = combine(mixin.bus.busFlow(UserAddress.DataPoints.CurrentRole),
      mixin.bus.busFlow(UserAddress.DataPoints.IsLoggedIn)) { currentRole, isLoggedIn ->
      (currentRole == RoleType.IBD && isLoggedIn == true)
    }
  }

  override fun startSubscriptions() {
    super.startSubscriptions()
    productNameService.startSubscriptions()

    componentFlow.onEach {
      withContext(javaFx) { latestComponentInfoProperty.set(it) }
    }.launchIn(scope)

    combine(
      isIbdAndLoggedInFlow,
      componentFlow,
    ) { isIbdAndLoggedIn, componentInfo ->
      val worstComponentState = getWorstComponentState(componentInfo.runtimeStates)
      val worstIssueSeverity = ComponentUtils.evaluateWorstIssueSeverity(componentInfo.issues)
      withContext(javaFx) {
        val (newIcon, newColor) = updateStateIcon(worstComponentState, worstIssueSeverity, isIbdAndLoggedIn,
          componentInfo)
        icoStatusProperty.iconProperty().set(newIcon)
        icoStatusProperty.fillProperty().set(newColor.get())
      }
    }.launchIn(scope)
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()
    productNameService.stopSubscriptions()
  }

  internal fun updateStateIcon(worstComponentState: ComponentStateWrapper?,
    worstIssueSeverity: ComponentIssueDetails.Severity?, isIbdAndLoggedIn: Boolean,
    componentInfo: DiagnosticOverviewComponent): Pair<BdIcon, BdColor> {
    if (!componentInfo.connected) {
      icoStatusProperty.visibleProperty().set(false)
      return BdIcon.EMPTY to BdColor.TRANSPARENT
    } else {
      icoStatusProperty.visibleProperty().set(true)
    }
    if (ComponentRuntimeState.UNPROGRAMMED.isWrappedIn(worstComponentState)) {
      return BdIcon.SETTINGS_ATTENTION to BdColor.BLACK
    } else if (isIbdAndLoggedIn && componentInfo.updateAvailable && worstIssueSeverity !in setOf(
        ComponentIssueDetails.Severity.CRITICAL_ERROR, ComponentIssueDetails.Severity.ERROR)) {
      return BdIcon.COMPONENT_UPDATE_WARNING_COLOR to BdColor.WARNING
    }
    return when (worstIssueSeverity) {
      ComponentIssueDetails.Severity.CRITICAL_ERROR -> BdIcon.ALERT_ERROR_FILLED to BdColor.BLACK
      ComponentIssueDetails.Severity.ERROR -> BdIcon.ALERT_ERROR_FILLED to BdColor.ERROR
      ComponentIssueDetails.Severity.WARNING -> BdIcon.ALERT_WARNING_FILLED to BdColor.WARNING
      ComponentIssueDetails.Severity.INFO -> BdIcon.ALERT_INFO to BdColor.BLACK
      null -> BdIcon.ALERT_SUCCESS_FILLED to BdColor.OK
    }
  }

}