/*
 *  Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BleDeviceIdentifier
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.Methods
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.either.handleKt
import com.bosch.ebike.diagnostic.service.bes3.actuatortest.ButtonTestService
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice
import com.google.common.cache.CacheBuilder
import com.google.common.cache.CacheLoader
import com.google.inject.Inject
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import org.slf4j.LoggerFactory

@OptIn(FlowPreview::class, ExperimentalUnsignedTypes::class)
class ButtonTestModel @Inject private constructor(
  private val uiParticipantMixin: UiParticipantMixin,
  private val buttonTestService: ButtonTestService,
): BdModel() {

  companion object {
    val LOGGER = LoggerFactory.getLogger(ButtonTestModel::class.java)
    val RPC_UPDATE_DATA_PERIOD_TIME_MS = 50L
    val DEFAULT_DEVICE_ID = 99
  }

  val pressedButtonProperty: ObjectProperty<Button?> = SimpleObjectProperty()
  var job: Job? = null
    private set

  val brcButtonDeviceToDeviceIdCache = CacheBuilder.newBuilder().build(object: CacheLoader<ButtonDevice, Int?>() {
    @Throws(Exception::class)
    override fun load(deviceId: ButtonDevice): Int {
      return if (deviceId == ButtonDevice.REMOTE_CONTROL) {
        DEFAULT_DEVICE_ID
      } else {
        runBlocking {
          buttonTestService
            .getPeripheralForButtonDevice(deviceId)
            .observeLeft(EitherUtils.log(LOGGER, "Error on getBleCentralGetPeripheralForButtonDevice {}"))
            // explicitly throw on error, see CacheLoader::load doc
            .right
        }
      }
    }
  })

  fun startPolling(deviceIdentifier: DeviceIdentifier, isBle: Boolean) {
    LOGGER.info("Start polling for pressed buttons")

    job = flow {
      while (true) {
        buttonTestService.pressedButtons.forceUpdate(false).handleKt({
          EitherUtils.log(LOGGER, it, "error reading pressed buttons of remote control")
          emit(null)
        }, {
          emit(it)
        })
        delay(RPC_UPDATE_DATA_PERIOD_TIME_MS)
      }
    }.distinctUntilChanged().map {
      it?.firstOrNull { button ->
        if (isBle && button.device != ButtonDevice.REMOTE_CONTROL) {
          brcButtonDeviceToDeviceIdCache[button.device] == getDeviceId(deviceIdentifier)
        } else if (!isBle) {
          ButtonDevice.REMOTE_CONTROL == button.device
        } else {
          false
        }
      }
    }.flowOn(io).onEach {
      LOGGER.info("Debounced button press event: $it")
      pressedButtonProperty.value = it
    }.flowOn(javaFx).launchIn(scope)
  }

  fun stopPolling() {
    LOGGER.info("Stop polling for pressed buttons")
    job?.cancel()
    pressedButtonProperty.set(null)
    brcButtonDeviceToDeviceIdCache.invalidateAll()
  }

  fun getDeviceId(deviceIdentifier: DeviceIdentifier): Int {
    var deviceId = DEFAULT_DEVICE_ID
    if (deviceIdentifier is BleDeviceIdentifier) {
      deviceId = uiParticipantMixin.bus
        .rpcSync(Methods.BleIdentifierForDevice, deviceIdentifier)
        .orElse(DEFAULT_DEVICE_ID)
    }
    return deviceId
  }
}