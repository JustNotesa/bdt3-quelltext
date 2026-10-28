/*
 *  Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes2
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component
import com.google.inject.Inject
import javafx.beans.binding.BooleanBinding
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.collections.FXCollections
import javafx.collections.ObservableList
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus
import org.slf4j.LoggerFactory
import java.util.function.Consumer

class ProblemModel @Inject constructor(private val permissionsService: PermissionsService,
  private val bes2BikeInformationService: Bes2BikeInformationService, private val mixin: UiParticipantMixin):
  BdModel() {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(ProblemModel::class.java)
  }

  val mayDeleteIssuesProperty: BooleanProperty = SimpleBooleanProperty(false)
  val hideDeleteIssuesProperty = SimpleBooleanProperty(false)
  val deleteIssuesButtonVisibilityBinding: BooleanBinding = mayDeleteIssuesProperty.and(hideDeleteIssuesProperty.not())
  val issues: ObservableList<Issue<out IssueMetaData>> = FXCollections.observableArrayList()
  private var bes3Component: Component? = null
  private var bes2Component: Bes2Component? = null

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SERVICE_DELETE_ISSUES)
      .onEach { mayDeleteIssuesProperty.value = it }
      .launchIn(scope + javaFx)

    bes3Component?.let {
      mixin.subscribeToDataPointAndReadFromUi(bes3Component!!.DataPoints.Issues, Consumer {
        issues.setAll(it)
      })
    }

    bes2Component?.let {
      bes2BikeInformationService.getInformationService(bes2Component!!).issues
        .onEach { issues.setAll(it) }
        .launchIn(scope + javaFx)
    }
  }

  override fun stopSubscriptions() {
    super.stopSubscriptions()

    bes3Component?.let {
      mixin.unsubscribeAllFromDataPoint(bes3Component!!.DataPoints.Issues)
    }
  }

  fun setComponent(overviewComponent: DiagnosticOverviewComponent) {
    issues.setAll(overviewComponent.issues)
    if (overviewComponent.idObj is DiagnosticOverviewComponentIdBes3 && (overviewComponent.idObj as DiagnosticOverviewComponentIdBes3).base is Component) {
      bes2Component = null
      bes3Component = (overviewComponent.idObj as DiagnosticOverviewComponentIdBes3).base as Component
    } else if (overviewComponent.idObj is DiagnosticOverviewComponentIdBes2) {
      bes2Component = (overviewComponent.idObj as DiagnosticOverviewComponentIdBes2).base
      bes3Component = null
    }
  }

  fun deleteIssues(issues: List<Issue<out IssueMetaData>>, onSuccess: Runnable, onError: Runnable) {
    val allowedIssueIds = issues.stream().filter { it.isAllowedToDelete }.map { it.issueId }.toList()

    LOGGER.info("Delete issues: will delete the following allowed issue ids: {}", allowedIssueIds)

    if (bes3Component != null) {
      // NOTE: the call is sync but the underlying logic will be executed async
      mixin.bus.rpcSync(bes3Component!!.Methods.DeleteIssues, Triple(allowedIssueIds, onSuccess, onError))
      return
    }
    if (bes2Component != null) {
      bes2BikeInformationService
        .getInformationService(bes2Component!!)
        .clearErrorMemory()
        .handle({ onError.run() }, { onSuccess.run() })
      return
    }
    onError.run()
  }

  fun isBes2Issue() = bes2Component != null
}