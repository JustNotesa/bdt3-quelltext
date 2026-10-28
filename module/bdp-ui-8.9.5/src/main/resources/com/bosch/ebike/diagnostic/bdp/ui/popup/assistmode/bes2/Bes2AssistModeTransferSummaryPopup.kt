/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction
import com.google.inject.assistedinject.Assisted
import java.util.function.Consumer
import javax.inject.Inject

class Bes2AssistModeTransferSummaryPopup @Inject constructor(
  viewLoader: BdFluentViewLoader, @Assisted consumer: Consumer<Boolean>,
  @Assisted("install") installable: Bes2DuApplication,
  @Assisted("remove") removable: Bes2DuApplication,
): BdViewPopup<Bes2AssistModeTransferSummaryView, Bes2AssistModeTransferSummaryViewModel, Boolean>(consumer,
  popupPriority.context, popupPriority.priority, viewLoader) {

  init {
    viewModel.assistModeTransferList.add(Bes2AssistModeTransfer(removable, AssistModeAction.DELETE))
    viewModel.assistModeTransferList.add(Bes2AssistModeTransfer(installable, AssistModeAction.INSTALL))
    viewModel.cancelAction = { close(false) }
    viewModel.transferAction = { close(true) }
  }

  companion object {
    private val popupPriority = PopupPriority.ASSIST_MODE_TRANSFER_SUMMERY
  }

  public interface Provider {
    fun get(consumer: Consumer<Boolean>, @Assisted("install") installable: Bes2DuApplication,
      @Assisted("remove") removable: Bes2DuApplication): Bes2AssistModeTransferSummaryPopup
  }


}