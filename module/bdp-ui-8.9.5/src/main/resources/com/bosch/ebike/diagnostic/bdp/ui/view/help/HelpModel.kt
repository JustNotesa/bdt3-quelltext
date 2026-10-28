/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.help

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage
import com.bosch.ebike.diagnostic.common.common.settings.Setting
import com.bosch.ebike.diagnostic.common.common.settings.Settings
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission
import javafx.beans.property.BooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory
import java.io.IOException
import java.net.MalformedURLException
import java.net.URI
import java.net.URISyntaxException
import java.net.URL
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import javax.inject.Inject

class HelpModel @Inject constructor(
  private val permissionsService: PermissionsService,
  private val systemStateService: SystemStateService,
  private val settings: Settings,
  private val browserStarter: BrowserStarter,
  private val externalSystemUrlResolver: ExternalSystemUrlResolver,
): BdModuleModel() {
  val maySeeIssuesPdfsProperty: BooleanProperty = SimpleBooleanProperty(false)
  val mayUseSearchProperty: BooleanProperty = SimpleBooleanProperty(false)
  val mayUseServiceScreenShareProperty: BooleanProperty = SimpleBooleanProperty(false)
  val isLoggedInProperty: BooleanProperty = SimpleBooleanProperty(false)
  val isInWorkerModeProperty: BooleanProperty = SimpleBooleanProperty(false)

  companion object {
    private val LOGGER = LoggerFactory.getLogger(HelpModel::class.java)
  }

  override fun startSubscriptions() {
    super.startSubscriptions()

    permissionsService
      .hasPermission(Permission.SERVICE_ERRORS)
      .onEach { withContext(javaFx) { maySeeIssuesPdfsProperty.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.GENERAL_SEARCH)
      .onEach { withContext(javaFx) { mayUseSearchProperty.value = it } }
      .launchIn(scope)
    permissionsService
      .hasPermission(Permission.SERVICE_SCREEN_SHARE)
      .onEach { withContext(javaFx) { mayUseServiceScreenShareProperty.value = it } }
      .launchIn(scope)

    systemStateService.isLoggedIn.onEach { withContext(javaFx) { isLoggedInProperty.value = it } }.launchIn(scope)
    systemStateService.isInOemWorkerMode
      .onEach { withContext(javaFx) { isInWorkerModeProperty.value = it } }
      .launchIn(scope)
  }

  fun getLanguageSetting(): BdLanguage? {
    return settings[Setting.Language]
  }

  fun getCurrentContextNow(): Context {
    return systemStateService.getCurrentContextNow()
  }

  fun showLegalNotes(path: Path) {
    try {
      val legalNotesPath = Path.of(path.toString() + '/' + HelpViewModel.LEGAL_NOTES_DOCUMENT_NAME)

      // copy legal notes file from resources to filesystem path so that it can be accessed by the browser
      val legalNotesResourceInputStream = javaClass.getResourceAsStream(
        "/licenses/" + HelpViewModel.LEGAL_NOTES_DOCUMENT_NAME)
      if (legalNotesResourceInputStream != null) {
        Files.copy(legalNotesResourceInputStream, legalNotesPath, StandardCopyOption.REPLACE_EXISTING)
        browserStarter.browseTo(legalNotesPath.toUri())
        LOGGER.info("Show HTML page '{}'", legalNotesPath)
      } else {
        LOGGER.error("Could not open HTML page, resource stream was null")
      }
    } catch (ex: IOException) {
      LOGGER.warn("Showing '" + HelpViewModel.LEGAL_NOTES_DOCUMENT_NAME + "' failed!", ex)
    }
  }

  fun showPrivacyNotes(privacyNotesURL: String) {
    try {
      browserStarter.browseTo(URI.create(privacyNotesURL))
      LOGGER.info("Show HTML page '{}'", privacyNotesURL)
    } catch (e: IOException) {
      LOGGER.error("Showing privacy notes failed!", e)
    }
  }

  fun search(searchText: String) {
    try {
      val url = URL(
        externalSystemUrlResolver.getUrl(ExternalSystemUrl.DEALER_PORTAL_SEARCH).toString() + URLEncoder.encode(
          searchText, StandardCharsets.UTF_8))
      browserStarter.browseTo(url.toURI())
    } catch (e: URISyntaxException) {
      LOGGER.error("Error opening search portal: URI Syntax malformed", e)
    } catch (e: MalformedURLException) {
      LOGGER.error("URL malformed", e)
    } catch (e: IOException) {
      LOGGER.error("Could not open browser", e)
    }
  }
}