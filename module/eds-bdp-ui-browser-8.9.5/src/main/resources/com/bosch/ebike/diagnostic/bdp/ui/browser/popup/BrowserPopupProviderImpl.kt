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

import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.google.inject.Inject

class BrowserPopupProviderImpl @Inject constructor(
  private val embeddedBrowserPopupProvider: EmbeddedBrowserPopup.Provider): BrowserPopupProvider {

  override fun getEmbeddedBrowserPopup(browserParams: EmbeddedBrowserParams): BdPopupControl<Boolean> {
    val popup = embeddedBrowserPopupProvider.get(browserParams)
    popup.init()
    return popup
  }
}