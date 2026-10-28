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

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView
import javafx.fxml.FXML
import javafx.scene.layout.StackPane

class EmbeddedBrowserView: BdView<EmbeddedBrowserViewModel>() {

  @FXML
  lateinit var embeddedBrowserPane: StackPane

  override fun doInitialize() {
    embeddedBrowserPane.children.add(viewModel.getLayout())
  }
}