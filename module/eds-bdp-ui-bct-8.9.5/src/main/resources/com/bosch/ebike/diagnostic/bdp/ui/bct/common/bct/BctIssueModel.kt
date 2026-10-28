/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.getNotNullConflatedFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory

class BctIssuesModel @Inject constructor(private val uiParticipantMixin: UiParticipantMixin): BdModel() {

  companion object {
    private val LOGGER = LoggerFactory.getLogger(BctIssuesModel::class.java)
  }

  val issues: ObjectProperty<List<BctIssue>> = SimpleObjectProperty(listOf())
  val bctActionIssues: ObjectProperty<List<BctIssue>> = SimpleObjectProperty(listOf())

  override fun startSubscriptions() {
    super.startSubscriptions()
    getIssuesFlow().onEach { withContext(javaFx) { issues.value = it } }.launchIn(scope)
    getStatusInfo().distinctUntilChanged().onEach { getBctActionIssues(it) }.launchIn(scope)

  }

  fun deleteIssues(): Either<ErrorResult, BctStatusInfo> {
    return uiParticipantMixin.bus.rpcSync(BctAddress.Methods.DeleteAllIssues)
  }

  fun loadIssues() {
    uiParticipantMixin.bus.rpcSync(BctAddress.Methods.LoadIssues)
  }

  private fun getIssuesFlow(): Flow<List<BctIssue>> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.Issues)
  }

  private fun getStatusInfo(): Flow<BctStatusInfo> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.Status)
  }

  private fun getBctActionIssues(statusInfo: BctStatusInfo) {
    uiParticipantMixin.bus
      .rpcSync(BctAddress.Methods.MapStatusToBctActionIssues, statusInfo)
      .observeLeft { errorResult: ErrorResult? ->
        LOGGER.warn("Failed mapping issues to status: {}", errorResult)
      }
      .handleRight { scope.launch(javaFx) { bctActionIssues.set(it) } }

  }
}