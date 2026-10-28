/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller

import com.bosch.ebike.bes3.messagebus.LcdTestModeEnumType.LcdTestModeEnum
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.DataPoints
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.service.CoroutineBindings
import com.google.inject.Inject
import com.google.inject.name.Named
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.slf4j.LoggerFactory

/**
 * Controller class for BRC LCD tests
 */
@OptIn(ExperimentalUnsignedTypes::class)
class BrcLcdTestController @Inject constructor(private val bus: Bus,
  @Named(CoroutineBindings.SCOPE) private val scope: CoroutineScope) {
  private var job: Job? = null

  companion object {
    private val LOGGER = LoggerFactory.getLogger(BrcLcdTestController::class.java)
    private const val CYCLE_TIME = 5000
  }

  fun startTest() {
    job = timerFlow().onEach { setLcdTestMode() }.launchIn(scope)
  }

  fun timerFlow() = flow {
    while (true) {
      emit(Unit)
      delay(CYCLE_TIME.toLong())
    }
  }

  fun stopTest() {
    job?.cancel()
    bus
      .rpcSync(DataPoints.LcdTestMode.SetInBackground, LcdTestModeEnum.LCD_TEST_OFF)
      .handleLeft(EitherUtils.log(LOGGER, "Failed to write LCD test mode"))
  }

  private fun switchColor(): LcdTestModeEnum {
    val testMode = bus.read(DataPoints.LcdTestMode)
    return when (testMode) {
      LcdTestModeEnum.LCD_TEST_OFF -> LcdTestModeEnum.LCD_TEST_RED
      LcdTestModeEnum.LCD_TEST_RED -> LcdTestModeEnum.LCD_TEST_GREEN
      LcdTestModeEnum.LCD_TEST_GREEN -> LcdTestModeEnum.LCD_TEST_BLUE
      LcdTestModeEnum.LCD_TEST_BLUE -> LcdTestModeEnum.LCD_TEST_WHITE
      LcdTestModeEnum.LCD_TEST_WHITE -> LcdTestModeEnum.LCD_TEST_RED
      else -> LcdTestModeEnum.LCD_TEST_OFF
    }
  }

  private fun setLcdTestMode() {
    bus
      .rpcSync(DataPoints.LcdTestMode.SetInBackground, switchColor())
      .handleLeft(EitherUtils.log(LOGGER, "Failed to write LCD test mode"))
  }

}