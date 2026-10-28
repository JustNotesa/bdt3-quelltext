/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration

@ExperimentalUnsignedTypes
sealed class BdDetailVisibilityDefinition(
  val condition: (List<DiagnosticDetail<*>>, Boolean, Context, Settings) -> Boolean) {

  companion object {
    fun isDetailVisible(detailId: DiagnosticDetailId<*>, diagnosticDetailList: List<DiagnosticDetail<*>>,
      isCustomerReport: Boolean, context: Context, settings: Settings): Boolean {
      return getVisibilityDefinition(detailId).condition(diagnosticDetailList, isCustomerReport, context, settings)
    }

    private fun getVisibilityDefinition(detailId: DiagnosticDetailId<*>): BdDetailVisibilityDefinition {
      return when (detailId) {
        DiagnosticDetailId.HighPowerPortActive -> LowHighPowerPortVisibilityOld
        DiagnosticDetailId.LowPowerPortActive -> LowHighPowerPortVisibilityOld
        DiagnosticDetailId.MultiPurposePowerPort -> MultiPurposePortVisibilityOld
        DiagnosticDetailId.MultiPurposePortConfigurableByIbd -> MultiPurposePortVisibility
        DiagnosticDetailId.BduComponentLockNonce -> ComponentLockFeatureEnabledVisibility
        DiagnosticDetailId.HighPowerPortConfigurableByIbd -> HighPowerPortFilterVisibility
        DiagnosticDetailId.LowPowerPortConfigurableByIbd -> LowPowerPortFilterVisibility
        DiagnosticDetailId.ConnectModuleReady -> ConnectModuleReadyVisibility
        DiagnosticDetailId.EbikeRecoveryIdentifier -> EBikeRecoveryIdentifierVisibility
        DiagnosticDetailId.WalkAssistanceMaxSpeed -> WalkAssistanceMaxSpeedVisibility
        else -> AlwaysVisible
      }
    }
  }

  object AlwaysVisible: BdDetailVisibilityDefinition({ _, _, _, _ -> true })

  object LowHighPowerPortVisibilityOld: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    !Bike.hasMultiPurposePort(diagnosticDetailList.find {
      it.detail == DiagnosticDetailId.WrappedHardwareDetailId(HardwareDetailId.ProductCode) && Bike.getComponent(
        it.value as? String ?: "") == Components.DriveUnit
    }?.value as? String)
  })

  object MultiPurposePortVisibilityOld: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    Bike.hasMultiPurposePort(diagnosticDetailList.find {
      it.detail == DiagnosticDetailId.WrappedHardwareDetailId(HardwareDetailId.ProductCode) && Bike.getComponent(
        it.value as? String ?: "") == Components.DriveUnit
    }?.value as? String)
  })

  object MultiPurposePortVisibility: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    Bike.hasMultiPurposePort((diagnosticDetailList.find {
      it.detail == DiagnosticDetailId.MultiPurposePortConfigurableByIbd
    }?.value as? Bes3MultiPurposePortConfiguration)?.productCode)
  })

  object ComponentLockFeatureEnabledVisibility: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    (diagnosticDetailList.find {
      it.detail == DiagnosticDetailId.BduComponentLockNonce
    }?.value as? ComponentLockConfiguration)?.componentLockFeatureEnabled == true
  })

  object HighPowerPortFilterVisibility: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    !Bike.hasMultiPurposePort((diagnosticDetailList.find {
      it.detail == DiagnosticDetailId.HighPowerPortConfigurableByIbd
    }?.value as? Bes3OemPortConfiguration)?.productCode)
  })

  object LowPowerPortFilterVisibility: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    !Bike.hasMultiPurposePort((diagnosticDetailList.find {
      it.detail == DiagnosticDetailId.LowPowerPortConfigurableByIbd
    }?.value as? Bes3OemPortConfiguration)?.productCode)
  })

  object ConnectModuleReadyVisibility:
    BdDetailVisibilityDefinition({ diagnosticDetailList, isCustomerReport, context, _ ->
      val connectModuleReady = (diagnosticDetailList.find { it.detail == DiagnosticDetailId.ConnectModuleReady })?.value as? Boolean
        ?: false
      (!isCustomerReport && context != Context.IBD) || connectModuleReady
    })

  object EBikeRecoveryIdentifierVisibility: BdDetailVisibilityDefinition({ diagnosticDetailList, _, _, _ ->
    val recoveryIdentifier = (diagnosticDetailList.find { it.detail == DiagnosticDetailId.EbikeRecoveryIdentifier })?.value as? String
    recoveryIdentifier == null || recoveryIdentifier.isNotEmpty()
  })

  object WalkAssistanceMaxSpeedVisibility:
    BdDetailVisibilityDefinition({ diagnosticDetailList, isCustomerReport, _, _ ->
      val walkAssistEnabled = (diagnosticDetailList.find { it.detail == DiagnosticDetailId.WalkAssistEnabledIbd })?.value as? Boolean
        ?: false
      !isCustomerReport || walkAssistEnabled
    })
}