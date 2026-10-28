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
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle
import com.bosch.ebike.diagnostic.bdp.ui.browser.view.EmbeddedBrowserView
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor
import com.google.inject.Inject
import javafx.beans.binding.Bindings
import javafx.beans.property.SimpleDoubleProperty
import javafx.scene.layout.StackPane
import javafx.stage.Stage

class EmbeddedBrowserPopupView: BdSimplePopupViewBase<EmbeddedBrowserPopupViewModel>() {
  companion object {
    const val HEIGHT_CALCULATION_SCRIPT = "window.getComputedStyle(document.body, null).getPropertyValue('height')"
  }

  @Inject
  private lateinit var viewLoader: BdFluentViewLoader

  @Inject
  private lateinit var uiExecutor: UIExecutor

  private val contentHeightProperty = SimpleDoubleProperty(0.0)

  override fun extend() {
    val viewTuple = viewLoader.load(EmbeddedBrowserView::class.java)

    viewTuple.viewModel.load()
    viewTuple.viewModel.browserParams.bind(viewModel.browserParams)

    val container = StackPane(viewTuple.view)
    container.minHeight = 600.0
    container.minWidth = 700.0
    container.maxWidth = 800.0

    if (Stage.getWindows().isEmpty()) {
      container.maxHeightProperty().value = 700.0
    } else {
      val maxHeightWindow = Stage.getWindows().maxBy { it.height }
      container.maxHeightProperty().bind(Bindings.createDoubleBinding({
        (maxHeightWindow.heightProperty().value * 0.85).coerceAtLeast(container.minHeight)
      }, maxHeightWindow.heightProperty()))
    }

    val contentHeightListenerHandle = ListenerHandle.createReadableFor(viewTuple.viewModel.isLoadingSite()) { _ ->
      if (!viewTuple.viewModel.isLoadingSite().value) {
        uiExecutor.execute {
          contentHeightProperty.value = (viewTuple.viewModel.executeScript(HEIGHT_CALCULATION_SCRIPT) ?: "")
            .toString()
            .replace("px", "")
            .toDoubleOrNull() ?: 0.0
        }
      }
    }.readAndSubscribe()
    viewModel.closeActionProperty().set { contentHeightListenerHandle.unsubscribe() }

    container.prefHeightProperty().bind(Bindings.createDoubleBinding({
      contentHeightProperty.value.coerceAtLeast(container.minHeight).coerceAtMost(container.maxHeightProperty().value)
    }, contentHeightProperty, container.maxHeightProperty()))

    contentRegionProperty().set(container)
  }

}