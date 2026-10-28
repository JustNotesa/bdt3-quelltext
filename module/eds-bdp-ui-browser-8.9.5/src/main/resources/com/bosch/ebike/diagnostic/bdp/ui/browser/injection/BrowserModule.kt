/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser.injection

import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter
import com.bosch.ebike.diagnostic.bdp.ui.browser.EmbeddedBrowser
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProviderImpl
import com.bosch.ebike.diagnostic.bdp.ui.browser.desktop.DesktopBrowserStarter
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserWebkit
import com.bosch.ebike.diagnostic.common.common.inject.OverridableModule
import com.google.inject.Scopes

class BrowserModule: OverridableModule(BrowserStarter::class.java) {
  override fun configure() {
    super.configure()

    bind(BrowserStarter::class.java).to(DesktopBrowserStarter::class.java)
    bind(EmbeddedBrowser::class.java).to(EmbeddedBrowserWebkit::class.java).asEagerSingleton()
    bind(BrowserPopupProvider::class.java).to(BrowserPopupProviderImpl::class.java)
  }
}