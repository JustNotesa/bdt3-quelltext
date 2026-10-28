/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter

import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.google.inject.Inject

class DiagnosticDetailSpecialTreatments @Inject private constructor(val bus: Bus) {
  fun <T> postProcessDetail(info: DiagnosticDetail<T>, detail: BdDetail<T>): BdDetail<T> {
    when (info.detail) {
      DiagnosticDetailId.BrcSystemId, DiagnosticDetailId.BduSystemId, DiagnosticDetailId.SystemId -> formatSystemId(
        detail)

      DiagnosticDetailId.BduComponentLockNonce -> hideIfIbd(detail)
      else -> {}
    }

    return detail
  }

  private fun <T> formatSystemId(detail: BdDetail<T>) {
    val isBoschSystemIdErroneous = bus.read(IdConflict.DataPoints.IsIdConflictPresent)
    detail.valueMaxLinesProperty().set(2)
    detail.valuePreferNoWordSplitProperty().set(false)
    detail.erroneousProperty().value = isBoschSystemIdErroneous
  }

  private fun <T> hideIfIbd(detail: BdDetail<T>) {
    val currentRole = bus.read(UserAddress.DataPoints.CurrentRole)
    val isIbd = currentRole?.isIbd == true
    detail.visible = detail.visible && !isIbd
    detail.managed = detail.managed && !isIbd
  }
}