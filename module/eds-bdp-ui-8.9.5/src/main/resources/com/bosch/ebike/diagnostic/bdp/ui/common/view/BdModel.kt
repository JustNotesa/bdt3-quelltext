/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.common.view

import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import kotlinx.coroutines.cancelChildren

abstract class BdModel: AbstractUiService() {

  override fun doInit() {
    // nothing to do
  }

  open fun startSubscriptions() {
    scope.coroutineContext.cancelChildren()
  }

  open fun stopSubscriptions() {
    scope.coroutineContext.cancelChildren()
  }
}