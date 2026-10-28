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

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication.CommunicationPopup
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.feature.bikecommunication.BikeCommunicationStateService
import com.bosch.ebike.diagnostic.feature.bikecommunication.CommunicationState
import com.google.inject.Inject
import com.google.inject.Singleton
import javafx.beans.property.IntegerProperty
import javafx.beans.property.SimpleIntegerProperty
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus

@Singleton
class BikeCommunicationListener @Inject constructor(private val popupProvider: PopupProvider,
  propertiesFactory: BdPropertiesFactory, private val bikeCommunicationStateService: BikeCommunicationStateService,
  private val settings: Settings): AbstractUiService(listOf(bikeCommunicationStateService)) {

  private var popup: BdPopupControl<Void>? = null
  private val remainingRequestsProperty: IntegerProperty = SimpleIntegerProperty()
  private val bikeCommunicationViewPopupTexts: CommunicationPopup.BikeCommunicationViewPopupTexts = propertiesFactory.create(
    CommunicationPopup.BikeCommunicationViewPopupTexts::class.java)

  override fun doInit() {
    val openRequests = bikeCommunicationStateService.communicationState.map { it.requestCount }.flowOn(default)
    val showPopup = bikeCommunicationStateService.communicationState
      .map { it to it.isConnecteButNotReadOut }
      .distinctUntilChanged { (_, showPopup1), (_, showPopup2) -> showPopup1 == showPopup2 }
      .flowOn(default)

    openRequests.conflate().onEach { remainingRequestsProperty.value = it }.launchIn(scope + javaFx)
    showPopup.conflate().onEach { (info, showPopup) -> showOrHidePopup(info, showPopup) }.launchIn(scope + javaFx)
  }

  // if requests are ongoing show popup.
  // after 300ms after requests are done hide popup
  private suspend fun showOrHidePopup(info: CommunicationState, showPopup: Boolean) {
    LOGGER.info("Bike communication popup state change: {} | {} | {}", info, showPopup, popup == null)
    if (showPopup && popup == null) {
      val p = popupProvider.getCommunication(remainingRequestsProperty, bikeCommunicationViewPopupTexts.header())
      popup = p
      p.show()
    } else if (!showPopup && popup != null) {
      delay(settings[Setting.BikeInitializationPopupHideDelay])
      LOGGER.info("Bike communication popup state change hide: {} | {}", info, showPopup)
      popup?.close(null)
      popup = null
    }
  }
}