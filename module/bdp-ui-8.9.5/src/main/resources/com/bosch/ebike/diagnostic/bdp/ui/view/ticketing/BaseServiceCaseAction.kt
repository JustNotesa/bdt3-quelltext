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

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm.ServiceCaseServiceAddress
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter
import com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserParams
import com.bosch.ebike.diagnostic.bdp.ui.browser.popup.BrowserPopupProvider
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider
import com.bosch.ebike.diagnostic.common.bus.Bus
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress
import com.google.inject.Inject
import com.vdurmont.semver4j.Semver
import de.saxsys.mvvmfx.utils.commands.Action
import javafx.beans.property.ObjectProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.property.SimpleStringProperty
import javafx.beans.property.StringProperty
import org.slf4j.LoggerFactory
import java.io.IOException
import java.lang.Boolean.TRUE
import java.net.URI

/**
 * Action to be triggered upon create new service case shall be created.
 */
@ExperimentalUnsignedTypes
abstract class BaseServiceCaseAction @Inject internal constructor(
  protected val bus: Bus,
  protected val popupProvider: BdPopupProvider,
  private val browserStarter: BrowserStarter,
  protected val serviceCaseDataCollector: ServiceCaseDataCollector,
  private val uiExecutor: UIExecutor,
  private val browserPopupProvider: BrowserPopupProvider,
  private val settings: Settings,
): Action() {

  protected var zipFileNameProperty: StringProperty = SimpleStringProperty()
  private var subscribableProgress: SubscribableProgress? = null
  private var cancellingUpload = false

  abstract val serviceCaseMethod: ServiceCaseServiceAddress.Methods<ServiceCaseServiceAddress.CaseParameters, Pair<SubscribableProgress, URI?>>?

  init {
    serviceCaseDataCollector.startSubscriptions()
    this.zipFileNameProperty.set(ZIPFILE_NAME)
  }

  public abstract override fun action()

  fun handleCreateServiceCasePopupResult(result: Pair<Boolean, String>) {
    if (TRUE == result.first) {
      uiExecutor.execute {
        val submittingPopup = createAndShowSubmittingAttachmentPopup()
        initiateServiceCase(submittingPopup, generateDealerReportJson())
      }
    }
  }

  protected fun createAndShowSubmittingAttachmentPopup(): BdPopupControl<Boolean> {
    LOGGER.debug("Continue action for service case triggered")
    cancellingUpload = false
    val popup = popupProvider.getSubmittingAttachment(zipFileNameProperty.value) { this.onSubmittingPopupDone(it) }
    popup.show()
    return popup
  }

  private fun onSubmittingPopupDone(abort: Boolean?) {
    if (TRUE == abort) {
      LOGGER.info("Cancel button clicked!")
      cancellingUpload = true
      if (subscribableProgress != null) {
        subscribableProgress!!.abort()
      }
    }
  }

  private fun initiateServiceCase(submittingPopup: BdPopupControl<Boolean>, dealerReportJson: String?) {
    if (serviceCaseMethod != null) {
      val bctBbpData = serviceCaseDataCollector.bctBbpDataProperty.get()
      val metaData = serviceCaseDataCollector.metaDataProperty.get()

      bus.rpcAsync(serviceCaseMethod!!, ServiceCaseServiceAddress.CaseParameters(dealerReportJson, bctBbpData, metaData,
        this::handleServiceCaseUri)) { either ->
        handleInitiateServiceCaseResult(submittingPopup, either)
      }
    } else {
      LOGGER.warn("Service case method was null.")
      handleInitiateServiceCaseResult(submittingPopup,
        Either.left(ErrorResult.ErrorMessage("Service case method was null.")))
    }
  }

  private fun handleServiceCaseUri(uri: URI) {
    if (settings[Setting.EnableEmbeddedBrowser]) {
      val bdpVersion = getBdpVersion()
      val token = getAccessToken()
      val browserParams = EmbeddedBrowserParams(
        url = uri.toURL(),
        userAgent = "bdp/$bdpVersion",
        jwt = token?.encodedForm(),
        callback = { wasSuccessful -> LOGGER.info("Create/edit case: success=$wasSuccessful") },
      )

      uiExecutor.execute {
        val popup = browserPopupProvider.getEmbeddedBrowserPopup(browserParams)
        popup.show()
      }
    } else {
      browserStarter.browseTo(uri)
    }
  }

  private fun getBdpVersion() = bus.rpcSync(BdpVersion.Methods.GetCurrentBdpVersion).orElse(Semver("0.0.0")).toString()

  private fun getAccessToken(): AccessToken? {
    var token = bus.read(Authentication.DataPoints.AccessToken)
    if (token != null && token.hasExpired()) {
      LOGGER.debug("Token expired, refreshing...")
      bus.rpcSync(Authentication.Methods.UpdateTokens, Unit)
      token = bus.read(Authentication.DataPoints.AccessToken)
    }
    if (token?.encodedForm() == null) {
      LOGGER.error("Access token (JWT) is null")
    }
    return token
  }

  protected fun handleInitiateServiceCaseResult(submittingPopup: BdPopupControl<Boolean>,
    either: Either<ErrorResult, Pair<SubscribableProgress, URI?>>) {
    if (either.isLeft) {
      val e = either.left
      LOGGER.warn("Error in ticket: {}", e)
      abortedCase(submittingPopup)
    } else {
      val (first, uriForBrowser) = either.right
      subscribableProgress = first
      manageSubscribableProgress(submittingPopup, uriForBrowser)
    }
  }

  private fun manageSubscribableProgress(submittingPopup: BdPopupControl<Boolean>, uriForBrowser: URI?) {
    if (cancellingUpload) {
      subscribableProgress!!.abort()
    }

    subscribableProgress!!.subscribeAndReadProgress { p -> LOGGER.debug("Upload progress: {}", p) }
    subscribableProgress!!.subscribeAndReadCompleted { isCompleted: Boolean ->
      if (TRUE == isCompleted && !subscribableProgress!!.isAborted) {
        submittingPopup.close(false)
        if (!settings[Setting.EnableEmbeddedBrowser]) {
          createAndShowSubmitAttachmentSuccessfulPopup(uriForBrowser)
        }
        LOGGER.info("upload completed: {}", true)
        subscribableProgress = null
      }
    }

    subscribableProgress!!.subscribeAndReadAborted { aborted ->
      if (aborted != null) {
        abortedCase(submittingPopup)
        subscribableProgress = null
      }
    }
  }

  private fun abortedCase(submittingPopup: BdPopupControl<Boolean>) {
    if (!cancellingUpload) {
      submittingPopup.close(false)
      createAndShowSubmitAttachmentFailedPopup()
    }
  }

  private fun createAndShowSubmitAttachmentSuccessfulPopup(uriForBrowser: URI?) {
    popupProvider.getSubmitAttachmentSuccessful(zipFileNameProperty.value, getLinkActionProperty(uriForBrowser)) {
      LOGGER.debug("Progress completed")
    }.show()
  }

  // The diamond operator ("<>") should be used
  @Suppress("UNUSED_EXPRESSION")
  private fun getLinkActionProperty(uriForBrowser: URI?): ObjectProperty<Runnable> {
    return SimpleObjectProperty(Runnable {
      if (uriForBrowser != null) {
        try {
          browserStarter.browseTo(uriForBrowser)
        } catch (e: IOException) {
          LOGGER.error("Could not open browser at {}", uriForBrowser)
        }
      } else null
    })
  }

  internal fun createAndShowSubmitAttachmentFailedPopup() {
    popupProvider.getSubmitAttachmentFailed(zipFileNameProperty.value) { this.handleFailurePopupResult(it) }.show()
  }

  private fun handleFailurePopupResult(result: Boolean?) {
    LOGGER.debug("Failed to create the attachment for a service case")
    if (TRUE == result) {
      action()
    }
  }

  protected fun generateDealerReportJson(): String? {
    return serviceCaseDataCollector.getDealerReportJsonString()
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(BaseServiceCaseAction::class.java)
    const val ZIPFILE_NAME = "eBike_report.zip"
  }
}
