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

import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts
import javafx.beans.binding.StringBinding

class FileDownloadViewModel: BdViewModel {
  val progressBarProperty = BdProgressBarProperty();
  val coInfoTextProperty = BdCalloutProperty();
  val btnToolbarCloseProperty = BdButtonProperty();
  var closePopupCallback: () -> Unit = {}

  @InjectTexts
  private lateinit var componentUpdateTexts: ComponentUpdateTexts

  @InjectTexts
  private lateinit var fileDownloadTexts: FileDownloadTexts

  override fun init() {
    super.init()

    progressBarProperty.iconProperty().set(BdIcon.CLOUD_DOWNLOAD)
    progressBarProperty.stateProperty().set(BdProgressBarBase.State.ACTIVE)

    coInfoTextProperty.labelTextProperty().bind(componentUpdateTexts.downloadHint())
    coInfoTextProperty.typeProperty().set(BdCalloutBase.CalloutType.INFO)

    btnToolbarCloseProperty.onActionProperty().set({ closePopupCallback() })


  }

  fun subscribeProgressBar(progress: SubscribableProgress) {
    progress.subscribeAndReadProgress {
      progressBarProperty.percentProperty().set((it * 100).toInt())
    }

    progress.subscribeAndReadCompleted { completed ->
      if (true == completed && !progress.isAborted()) {
        progressBarProperty.stateProperty().set(BdProgressBarBase.State.SUCCESS)
        closePopupCallback()
      }
    }

    progress.subscribeAndReadAborted { error ->
      if (error != null) {
        progressBarProperty.stateProperty().set(BdProgressBarBase.State.ERROR)
        coInfoTextProperty.typeProperty().set(BdCalloutBase.CalloutType.ERROR)
        coInfoTextProperty.labelTextProperty().bind(componentUpdateTexts.errorDownloadAborted())
      }
    }
  }

  fun txtToolbarTitleProperty() = fileDownloadTexts.downloading()

  @Bundle(tag = "diagnostic", prefix = "ComponentUpdateStepView")
  interface ComponentUpdateTexts: TextProperties {
    fun downloadHint(): StringBinding
    fun errorDownloadAborted(): StringBinding
  }

  @Bundle(tag = "diagnostic", prefix = "FileDownload")
  interface FileDownloadTexts: TextProperties {
    fun downloading(): StringBinding
  }
}