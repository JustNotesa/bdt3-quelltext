/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionListener
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication.CommunicationPopup
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils.getNotNullConflatedFlow
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.UNKNOWN
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.BATTERY_DATA_QUERY_ERROR
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.BATTERY_DATA_QUERY_RUNNING
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.BCT_NOT_CONNECTED
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.BCT_NOT_RESPONSIVE
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.DISCHARGE_ERROR
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.DISCHARGE_FINISHED
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.DISCHARGE_INTERRUPTED
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.DISCHARGE_RUNNING
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.EOL_MODE
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.MEASUREMENT_ERROR
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.MEASUREMENT_FINISHED
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.MEASUREMENT_INTERRUPTED
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus.MEASUREMENT_RUNNING
import com.google.inject.Inject
import com.google.inject.Singleton
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import java.util.EnumSet

/**
 * Acts upon changes in the Operation State of BCT devices.
 * Upper layers should use the functionality provided by the BctParticipant.
 */
@Singleton
class BctOperationStateHandler @Inject constructor(private val uiParticipantMixin: UiParticipantMixin,
  private val popupProvider: PopupProvider, private val bctPopupProvider: BctPopupProvider,
  propertiesFactory: BdPropertiesFactory, private val eventPublisher: UserActionEventPublisher,
  private val bctDomainElementSelectionHolder: BctDomainElementSelectionHolder): AbstractUiService(),
  UserActionListener {

  companion object {
    @JvmField
    val LOGGER: Logger = LoggerFactory.getLogger(BctOperationStateHandler::class.java)

    internal val NAVIGATE_TO_CAPACITY_TEST_STATES = EnumSet.of(MEASUREMENT_RUNNING, MEASUREMENT_FINISHED,
      MEASUREMENT_ERROR)
    internal val NAVIGATE_TO_WINTER_STORAGE_STATES = EnumSet.of(DISCHARGE_RUNNING, DISCHARGE_FINISHED, DISCHARGE_ERROR)
    internal val BCT_ACTION_RUNNING_STATES = EnumSet.of(MEASUREMENT_RUNNING, DISCHARGE_RUNNING)
    internal val BCT_ACTION_INTERRUPTED_STATES = EnumSet.of(MEASUREMENT_INTERRUPTED, DISCHARGE_INTERRUPTED)
  }

  private var popupCommunication: BdPopupControl<Void>? = null
  private var popupBctAction: BdPopupControl<Void>? = null
  private var popupBctDisconnectTimeout: BdPopupControl<Void>? = null
  private var popupBctBatteryIssue: BdPopupControl<Void>? = null
  private var popupBctNotResponsive: BdPopupControl<Void>? = null
  private var popupBctMemoryFault: BdPopupControl<Void>? = null
  private var popupBctWatchdogReset: BdPopupControl<Void>? = null
  private var popupBctEolMode: BdPopupControl<Void>? = null

  private var bctProtocolError: ObjectProperty<BctProtocolError> = SimpleObjectProperty(BctProtocolError.NO_FAULT)
  private var lastClickedMenuItem: MenuItem = MenuItem.HOME
  private val operationStatus: ObjectProperty<BctOperationStatus> = SimpleObjectProperty(BCT_NOT_CONNECTED)

  private val bctProperties: CommunicationPopup.BctProperties = propertiesFactory.create(
    CommunicationPopup.BctProperties::class.java)

  // listens to events published through "UserActionEventPublisher.java" and stores latest Menu item
  override fun onUserAction(event: UserActionEvent?) {
    val newItem = event?.clickedMenuButton ?: MenuItem.HOME
    if (!newItem.isMetaNavigationMenuButton) {
      lastClickedMenuItem = newItem
    }
  }

  override fun doInit() {

    getStatusInfoFlow().onEach {
      withContext(javaFx) { bctProtocolError.set(it.bctProtocolError) }
    }.map { it.operationStatus }.distinctUntilChanged().onEach {
      withContext(javaFx) { operationStatus.set(it) }
    }.launchIn(scope)

    eventPublisher.registerForUserActionEvents(this)
    operationStatus.addListener { _, oldStatus, newStatus -> onOperationStatusChanged(oldStatus, newStatus) }
    bctProtocolError.addListener { _, _, newError -> onBctProtocolErrorChanged(newError) }
  }

  private fun doNecessaryNavigationJumps(jumpToItem: MenuItem, bctDomainElement: BctDomain.BctDomainElement = UNKNOWN) {
    if (lastClickedMenuItem != jumpToItem) {
      eventPublisher.publishEvent(jumpToItem)
    }
    bctDomainElementSelectionHolder.selectedBctDomainElement.set(bctDomainElement)
  }

  private fun onOperationStatusChanged(oldStatus: BctOperationStatus, newStatus: BctOperationStatus) {
    LOGGER.info("Changed BctOperationStatus: {}.", operationStatus)
    // Close blocking spinner popup
    if (newStatus != BATTERY_DATA_QUERY_RUNNING) {
      popupCommunication?.close(null)
      popupCommunication = null
    }
    // Close DisconnectTimeout popup
    if (newStatus !in BCT_ACTION_INTERRUPTED_STATES) {
      popupBctDisconnectTimeout?.close(null)
      popupBctDisconnectTimeout = null
    }
    // Close BctBatteryIssuePopup
    if (newStatus != BATTERY_DATA_QUERY_ERROR) {
      popupBctBatteryIssue?.close(null)
      popupBctBatteryIssue = null
    }
    //Close BctNotResponsivePopup
    if (newStatus != BCT_NOT_RESPONSIVE) {
      popupBctNotResponsive?.close(null)
      popupBctNotResponsive = null
    }
    //Close BctEolModePopup
    if (newStatus != EOL_MODE) {
      popupBctEolMode?.close(null)
      popupBctEolMode = null
    }
    // It's necessary to fist navigate to BCT overview and then to bct action view
    // prevent navigation to page and hence reload of battery data, if navigation is already there.
    if (newStatus in NAVIGATE_TO_CAPACITY_TEST_STATES) {
      doNecessaryNavigationJumps(MenuItem.BCT, CAPACITY_TEST)
    }
    if (newStatus in NAVIGATE_TO_WINTER_STORAGE_STATES) {
      doNecessaryNavigationJumps(MenuItem.BCT, WINTER_STORAGE)
    }

    when (newStatus) {
      BATTERY_DATA_QUERY_RUNNING -> {
        if (null == popupCommunication) {
          popupCommunication = popupProvider.getCommunication(null, bctProperties.header())
          popupCommunication?.show()
        }
      }

      in BCT_ACTION_RUNNING_STATES -> {
        popupBctAction?.close(null)
        popupBctAction = bctPopupProvider.bctActionPopup
        popupBctAction?.show()

      }

      BCT_NOT_CONNECTED -> {
        popupBctAction?.close(null)
        popupBctAction = null
        doNecessaryNavigationJumps(MenuItem.HOME)
      }

      BATTERY_DATA_QUERY_ERROR -> {
        //If last state was BCT_NOT_CONNECTED, that means a BCT that was already in BATTERY_DATA_QUERY_ERROR has been newly connected.
        //We don't want to show popups in that case, because it is likely outdated information.
        if (oldStatus != BCT_NOT_CONNECTED) {
          popupBctBatteryIssue = bctPopupProvider.getBctBatteryIssuePopup(bctProtocolError.get())
          popupBctBatteryIssue?.show()
        }
      }

      in BCT_ACTION_INTERRUPTED_STATES -> {
        if (null == popupBctDisconnectTimeout) {
          popupBctDisconnectTimeout = bctPopupProvider.bctActionTimeoutPopup
          popupBctDisconnectTimeout?.show()
        }
      }

      BCT_NOT_RESPONSIVE -> {
        popupBctNotResponsive?.close(null)
        popupBctNotResponsive = bctPopupProvider.bctNotResponsivePopup
        popupBctNotResponsive?.show()
      }

      EOL_MODE -> {
        popupBctEolMode?.close(null)
        popupBctEolMode = bctPopupProvider.bctEolModePopup
        popupBctEolMode?.show()
      }

      else -> {}
    }
  }

  private fun onBctProtocolErrorChanged(newError: BctProtocolError) {
    LOGGER.info("Changed BctProtocolError: {}.", newError)
    popupBctMemoryFault?.close(null)
    popupBctWatchdogReset?.close(null)

    when (newError) {
      BctProtocolError.BCT_MEMORY_FAULT -> {
        popupBctMemoryFault = bctPopupProvider.bctMemoryFaultPopup
        popupBctMemoryFault?.show()
      }

      BctProtocolError.BCT_WATCHDOG_RESET -> {
        popupBctWatchdogReset = bctPopupProvider.bctWatchdogResetPopup
        popupBctWatchdogReset?.show()
      }

      else -> {}
    }
  }


  private fun getStatusInfoFlow(): Flow<BctStatusInfo> {
    return getNotNullConflatedFlow(uiParticipantMixin, BctAddress.DataPoints.Status)
  }
}