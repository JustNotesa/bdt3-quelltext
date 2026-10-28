/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctRunnable
import com.google.inject.Inject

class BctRunnableImpl @Inject constructor(
  private val createNewServiceCaseAction: CreateNewServiceCaseAction,
  private val updateServiceCaseAction: EditServiceCaseServicePartnerAction,
): BctRunnable {
  override fun createServiceCase() {
    createNewServiceCaseAction.action()
  }

  override fun updateServiceCase() {
    updateServiceCaseAction.action()
  }
}