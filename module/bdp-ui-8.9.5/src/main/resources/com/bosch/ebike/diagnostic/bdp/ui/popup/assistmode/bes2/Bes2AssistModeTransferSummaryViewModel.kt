/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeTransferSummaryTexts
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeTransferSummaryTexts.SharedTexts
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeTransferSummaryTexts.TransferTexts
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2.Bes2ApplicationsTableTexts
import javafx.beans.binding.StringBinding
import javafx.collections.FXCollections
import javafx.event.EventHandler

class Bes2AssistModeTransferSummaryViewModel: BdViewModel {

  var transferAction: () -> Unit = {}
  var cancelAction: () -> Unit = {}

  val btnCancelProperty = BdButtonProperty()
  val btnStartTransferProperty = BdButtonProperty()
  val calInfoProperty = BdCalloutProperty()
  val assistModeTransferList = FXCollections.observableArrayList<Bes2AssistModeTransfer>()

  @InjectTexts
  private lateinit var bes2TableTexts: Bes2ApplicationsTableTexts

  @InjectTexts
  private lateinit var infoTexts: AssistModeTransferSummaryTexts.TableTexts

  @InjectTexts
  private lateinit var transferViewTexts: TransferTexts

  @InjectTexts
  private lateinit var sharedTexts: SharedTexts

  @InjectTexts
  private lateinit var transferTexts: AssistModeTransferSummaryTexts.AssistModeTransferTexts

  override fun init() {
    btnCancelProperty.onAction = EventHandler { cancelAction() }
    btnCancelProperty.labelTextProperty().bind(sharedTexts.cancel())
    btnCancelProperty.typeProperty().set(BdButtonBase.ButtonType.SECONDARY)
    btnStartTransferProperty.onAction = EventHandler { transferAction() }
    btnStartTransferProperty.labelTextProperty().bind(transferViewTexts.transferToBike())
    btnStartTransferProperty.typeProperty().set(BdButtonBase.ButtonType.PRIMARY)
    calInfoProperty.typeProperty().set(BdCalloutBase.CalloutType.INFO)
  }

  fun titleTextBinding(): StringBinding {
    return transferViewTexts.transferToBike()
  }

  fun infoText(): StringBinding {
    return transferTexts.hintBikeShutdown()
  }

  fun firstColumTitle(): StringBinding {
    return bes2TableTexts.headingId()
  }

  fun secondColumnTitle(): StringBinding {
    return bes2TableTexts.headingName()
  }

  fun thirdColumnTitle(): StringBinding {
    return bes2TableTexts.headingDescription()
  }

  fun actionInstallText(): StringBinding {
    return infoTexts.install()
  }

  fun actionDeinstallText(): StringBinding {
    return infoTexts.deinstall()
  }

}