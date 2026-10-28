/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.download

import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority
import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted

class FileDownloadPopup @Inject private constructor(@Assisted progress: SubscribableProgress,
                                                    viewLoader: BdFluentViewLoader):
  BdViewPopup<FileDownloadView, FileDownloadViewModel, Unit>({}, popupPriority.context, popupPriority.priority,
    viewLoader) {

  companion object {
    private val popupPriority = PopupPriority.BIKE_TRANSFER
  }

  interface Provider {
    fun get(progress: SubscribableProgress): FileDownloadPopup
  }

  init {
    viewModel.closePopupCallback = { close(null) }
    viewModel.subscribeProgressBar(progress)
  }

}