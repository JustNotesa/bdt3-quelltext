/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser.embedded

import java.net.URL
import java.util.function.Consumer

/**
 * Stores the configuration of the embedded browser for browsing to a specific URL.
 *
 * @param url where to browse to, if set to null, an empty page will be displayed
 * @param userAgent something like "bdp/x.x.x"
 * @param jwt the encoded form of the user's JWT, if this kind of authorization is needed
 * @param callback a callback method for the result (true for success, false for failure/aborted)
 */
data class EmbeddedBrowserParams(
  val url: URL? = null,
  val userAgent: String? = null,
  val jwt: String? = null,
  var callback: Consumer<Boolean>? = null,
)