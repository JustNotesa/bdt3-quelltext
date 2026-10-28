/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctOverviewTileViewModel
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.google.inject.Inject
import java.util.EnumSet

class WinterStorageTileController @Inject constructor(val viewModel: BctOverviewTileViewModel) {

  companion object {
    internal val INTERRUPTED_ERROR_STATES = EnumSet.of(
      BctOperationStatus.DISCHARGE_INTERRUPTED,
      BctOperationStatus.DISCHARGE_ERROR,
    )
  }

  init {
    viewModel.componentStateVisibilityProperty.set(true)
    ListenerHandle.createReadableFor(viewModel.operationState) { (status, _) ->
      updateTileState(status)
    }.readAndSubscribe()
  }

  private fun updateTileState(status: BctOperationStatus) {
    when (status) {
      BctOperationStatus.DISCHARGE_FINISHED -> viewModel.setActionTileStateFinished()
      in INTERRUPTED_ERROR_STATES -> viewModel.setActionTileStateError()
      else -> viewModel.setActionTileStateIdle()
    }
  }
}