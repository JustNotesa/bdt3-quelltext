/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser.desktop

import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter
import java.awt.Desktop
import java.io.IOException
import java.net.URI

internal class DesktopBrowserStarter: BrowserStarter {
  @Throws(IOException::class)
  override fun browseTo(uri: URI?) {
    if (uri != null && Desktop.isDesktopSupported()) {
      Desktop.getDesktop().browse(uri)
    } else {
      throw IOException("Could not open browser at $uri")
    }
  }
}