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
import java.lang.Boolean.TRUE
import java.net.URI

/**
 * Action to be triggered upon service case for service partner shall be edit.
 */
@OptIn(ExperimentalUnsignedTypes::class)
class EditServiceCaseServicePartnerAction @Inject constructor(
  bus: Bus,
  popupProvider: BdPopupProvider,
  private val browserStarter: BrowserStarter,
  serviceCaseDataCollector: ServiceCaseDataCollector,
  uiExecutor: UIExecutor,
  browserPopupProvider: BrowserPopupProvider,
  settings: Settings,
):
  BaseServiceCaseAction(bus, popupProvider, browserStarter, serviceCaseDataCollector, uiExecutor, browserPopupProvider,
    settings) {

  override fun action() {
    val popup = popupProvider.getServiceCaseCreate(zipFileNameProperty.value, ServiceCaseService.UseCase.SP_UPDATE) {
      this.handleEditServiceCasePopupResult(it)
    }

    popup.show()
  }

  private// Lambdas containing only one statement should not nest this statement in a block
  fun handleEditServiceCasePopupResult(result: Pair<Boolean, String>) {
    if (TRUE == result.first) {
      val submittingAttachmentPopup = createAndShowSubmittingAttachmentPopup()
      val salesforceId = result.second
      val bctBbpData = serviceCaseDataCollector.bctBbpDataProperty.value
      val metaData = serviceCaseDataCollector.metaDataProperty.value

      bus.rpcAsync(ServiceCaseServiceAddress.Methods.UpdateCaseServicePartner,
        ServiceCaseServiceAddress.UpdateCaseSpParameters(salesforceId, generateDealerReportJson(), bctBbpData, metaData,
          browserStarter::browseTo)) { either ->
        handleInitiateServiceCaseResult(submittingAttachmentPopup, either)
      }
    }
  }

  // does not apply here
  override val serviceCaseMethod: ServiceCaseServiceAddress.Methods<ServiceCaseServiceAddress.CaseParameters, Pair<SubscribableProgress, URI?>>? = null
}
