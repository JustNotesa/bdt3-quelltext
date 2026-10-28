/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates

import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel
import com.bosch.ebike.diagnostic.domain.hsm.api.HsmService
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.api.SmUpdateService
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import com.google.inject.Inject
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory
import java.util.function.Consumer

class CertificateRenewalModel @Inject constructor(
  private val permissionsService: PermissionsService,
  private val hsmService: HsmService,
  private val smUpdateService: SmUpdateService,
): BdModel() {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(CertificateRenewalModel::class.java)
  }

  val mayRenewCertificate: BooleanProperty = SimpleBooleanProperty(false)

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SECURITY_HSM_UPDATE)
      .onEach { mayRenewCertificate.value = it }
      .launchIn(scope + javaFx)
  }

  fun updateHsm(onDone: Consumer<LicenseRenewState>) {
    scope.launch {
      val result = hsmService.getUpdateableSm().andThen { it.use { smUpdateService.updateHsm(it) } }
      withContext(javaFx) {
        result.handle({ e ->
          LOGGER.error("Could not update HSM: {}", e)
          val renewState: LicenseRenewState = if (e is SmUpdateService.Blacklisted) {
            LicenseRenewState.DONGLE_STOLEN
          } else if (e is SmUpdateService.ObcError) {
            LicenseRenewState.CLOUD_FAILED
          } else {
            LicenseRenewState.HSM_ERROR
          }
          onDone.accept(renewState)
        }) {
          LOGGER.info("Successfully updated HSM")
          onDone.accept(LicenseRenewState.SUCCESS)
        }
      }
    }
  }
}