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

import com.bosch.ebike.diagnostic.base.ui.control.BdText
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBar
import javafx.fxml.FXML

class FileDownloadView: BdView<FileDownloadViewModel>() {

  @FXML
  private lateinit var txtToolbarTitle: BdText

  @FXML
  private lateinit var btnToolbarClose: BdButton

  @FXML
  private lateinit var progressBar: BdProgressBar

  @FXML
  private lateinit var coInfoText: BdCallout
  override fun doInitialize() {
    txtToolbarTitle.textProperty().bind(viewModel.txtToolbarTitleProperty())
    viewModel.progressBarProperty.assign(progressBar)
    viewModel.coInfoTextProperty.assign(coInfoText)
    viewModel.btnToolbarCloseProperty.assign(btnToolbarClose)
  }
  
}