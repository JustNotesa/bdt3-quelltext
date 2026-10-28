/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser.view

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel
import com.bosch.ebike.diagnostic.bdp.ui.browser.EmbeddedBrowser
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.ReadOnlyBooleanProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.value.ChangeListener

class EmbeddedBrowserViewModel
@Inject constructor(private val embeddedBrowser: EmbeddedBrowser): BdViewModel {
  var browserParams: ObjectProperty<EmbeddedBrowserParams> = SimpleObjectProperty()

  private val onBrowserParamsChange = ChangeListener { _, _, newParams ->
    embeddedBrowser.browseTo(newParams)
  }

  fun getLayout() = embeddedBrowser.getLayout()

  fun executeScript(script: String): Any? = embeddedBrowser.executeScript(script)

  fun isLoadingSite(): ReadOnlyBooleanProperty = embeddedBrowser.isLoadingSite()

  override fun load() {
    super.load()
    browserParams.addListener(onBrowserParamsChange)
  }

  override fun unload() {
    super.unload()
    browserParams.removeListener(onBrowserParamsChange)
  }
}