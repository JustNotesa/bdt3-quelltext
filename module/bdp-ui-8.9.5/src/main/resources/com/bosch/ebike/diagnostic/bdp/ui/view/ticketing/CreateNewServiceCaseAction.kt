/*
 *  Copyright 2021 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.google.inject.Inject
import java.net.URI

/**
 * Action to be triggered upon create new service case shall be created.
 */
@OptIn(ExperimentalUnsignedTypes::class)
class CreateNewServiceCaseAction @Inject constructor(
  bus: Bus,
  popupProvider: BdPopupProvider,
  browserStarter: BrowserStarter,
  serviceCaseDataCollector: ServiceCaseDataCollector,
  uiExecutor: UIExecutor,
  browserPopupProvider: BrowserPopupProvider,
  settings: Settings,
):
  BaseServiceCaseAction(bus, popupProvider, browserStarter, serviceCaseDataCollector, uiExecutor, browserPopupProvider,
    settings) {

  override fun action() {
    val popup = popupProvider.getServiceCaseCreate(zipFileNameProperty.value, ServiceCaseService.UseCase.IBD_CREATE) {
      this.handleCreateServiceCasePopupResult(it)
    }

    popup.show()
  }

  override val serviceCaseMethod: ServiceCaseServiceAddress.Methods<ServiceCaseServiceAddress.CaseParameters, Pair<SubscribableProgress, URI?>>? = ServiceCaseServiceAddress.Methods.CreateCase
}
