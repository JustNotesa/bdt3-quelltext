/*
 *  Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.service.listener

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.service.ApplicationService
import com.bosch.ebike.diagnostic.common.service.AbstractService
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter
import com.google.inject.Inject
import com.google.inject.Singleton
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@Singleton
class UsbVersionListener @Inject private constructor(
  private val popupProvider: BdPopupProvider,
  private val bike: Bes3BikeAdapter,
  private val uiExecutor: UIExecutor,
  application: ApplicationService,
): AbstractService(listOf(bike, application)) {

  companion object {
    const val USB_PROTOCOL_CURRENT_VERSION: Int = 6
  }

  private val popup: BdPopupControl<Void> by lazy {
    popupProvider.usbMissmatchPopup
  }

  override fun doInit() {
    bike.brcUsbVersion.onEach { version -> uiExecutor.execute { onUsbVersionChange(version) } }.launchIn(scope)
  }

  override fun doShutdown() {
    super.doShutdown()

    hideExistingPopup()
  }

  // if requests are ongoing show popup.
  // after 300ms after requests are done hide popup
  private fun onUsbVersionChange(version: Int?) {
    if (version == null || version <= USB_PROTOCOL_CURRENT_VERSION) {
      hideExistingPopup()
    } else {
      showUsbVersionMissmatchPopup()
    }
  }

  private fun showUsbVersionMissmatchPopup() {
    popup.show()
  }

  private fun hideExistingPopup() {
    popup.close(null)
  }
}