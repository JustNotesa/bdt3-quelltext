/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser.popup

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority

import com.google.inject.Inject
import com.google.inject.assistedinject.Assisted

class EmbeddedBrowserPopup @Inject constructor(
  @Assisted private val browserParams: EmbeddedBrowserParams,
  viewLoader: BdFluentViewLoader,
): BdJavaViewPopup<EmbeddedBrowserPopupView, EmbeddedBrowserPopupViewModel, Boolean>(browserParams.callback,
  PRIORITY_EMBEDDED_BROWSER_POPUP.context, PRIORITY_EMBEDDED_BROWSER_POPUP.priority, viewLoader) {

  companion object {
    private val PRIORITY_EMBEDDED_BROWSER_POPUP: PopupPriority = PopupPriority.EMBEDDED_BROWSER
  }

  interface Provider {
    fun get(browserParams: EmbeddedBrowserParams): EmbeddedBrowserPopup
  }

  fun init() {
    viewModel.closeActionProperty().set {
      viewModel.clear()
      close(false)
    }
    viewModel.browserParams.set(browserParams)
  }
}