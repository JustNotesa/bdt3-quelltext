/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser

import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams
import javafx.beans.property.ReadOnlyBooleanProperty
import javafx.scene.layout.StackPane

/**
 * Abstraction for embedded browsers to be used within BDP.
 */
interface EmbeddedBrowser {

  fun getLayout(): StackPane

  fun executeScript(script: String): Any?

  fun isLoadingSite(): ReadOnlyBooleanProperty

  /**
   * Configures the browser to match the expected behavior:
   *  - no popups,
   *  - no context menu,
   *  - no storing of credentials.
   */
  fun configure()

  /**
   * Opens the URL with the other params if it's whitelisted, defaults to bosch-ebike.com otherwise.
   */
  fun browseTo(browserParams: EmbeddedBrowserParams)

  /**
   * Adds a list of allowed hosts, e.g. "bosch.com", "bosch-ebike.com", "some.thi.ng".
   */
  fun whitelist(hosts: List<String>)

  companion object {
    const val defaultFallbackUrl: String = "https://www.bosch-ebike.com"

    val defaultWhitelistedHosts: List<String> = listOf(
      "bosch.com",                // login
      "connected-biking.cloud",   // OBC + AWS-Buckets + CRM
      "bosch-ebike.net",          // dealer portal
      "bosch-ebike.biz",          // OEM portal
      "bosch-ebike.com",          // partner portal / customer-website
      "bosch-ebike.de",           // customer website
      "bosch.form.cloud",         // form portal for service case creation
    )

    val testingWhitelistedHosts: List<String> = listOf(
      "bosch.tech",                           // test portal
    )
  }
}