/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.browser.embedded

import com.bosch.ebike.diagnostic.bdp.ui.browser.EmbeddedBrowser
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView.JavaScriptConsoleLog
import com.bosch.ebike.diagnostic.bdp.ui.common.service.CoroutineUiBindings
import com.bosch.ebike.diagnostic.common.common.service.CoroutineBindings
import com.google.inject.Inject
import com.google.inject.name.Named
import javafx.application.Platform
import javafx.beans.property.ReadOnlyBooleanProperty
import javafx.beans.property.SimpleBooleanProperty
import javafx.concurrent.Worker
import javafx.scene.layout.StackPane
import javafx.scene.web.WebEngine
import javafx.scene.web.WebView
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import netscape.javascript.JSObject
import org.slf4j.LoggerFactory
import java.io.IOException
import java.io.InputStreamReader
import java.net.URL
import java.nio.charset.StandardCharsets


class EmbeddedBrowserWebkit @Inject private constructor(
  @Named(CoroutineBindings.SCOPE)
  private val scope: CoroutineScope,
  @Named(CoroutineUiBindings.DP_JAVAFX)
  private val javaFx: CoroutineDispatcher,
): EmbeddedBrowser {
  lateinit var webView: WebView

  internal lateinit var webEngine: WebEngine
  private var whitelistedHosts: MutableList<String> = mutableListOf()
  private val consoleLog = JavaScriptConsoleLog()
  private val _isLoadingSite = SimpleBooleanProperty(true)

  companion object {
    private val LOGGER = LoggerFactory.getLogger(EmbeddedBrowserWebkit::class.java)

    fun isWhitelisted(url: URL, whitelistedHosts: List<String>): Boolean {
      val host = url.host ?: return false
      return whitelistedHosts.any { it == host || host.endsWith(".$it") }
    }

    fun createAuthorizationHeader(jwt: String): String = "Authorization: Bearer $jwt"
  }

  init {
    configure()
  }

  override fun getLayout() = StackPane(webView)

  override fun executeScript(script: String): Any? = webEngine.executeScript(script)

  override fun isLoadingSite(): ReadOnlyBooleanProperty = _isLoadingSite

  override fun configure() {
    whitelist(EmbeddedBrowser.defaultWhitelistedHosts)
    whitelist(EmbeddedBrowser.testingWhitelistedHosts)

    scope.launch(javaFx) {
      configureWebview()
    }
  }

  override fun browseTo(browserParams: EmbeddedBrowserParams) {
    if (browserParams.url == null) {
      clear()
      return
    }

    if (!isWhitelisted(browserParams.url, whitelistedHosts)) {
      showErrorPage()
      LOGGER.info("Showing errorPage due to whitelisting (original target: ${browserParams.url})")
      return
    }

    LOGGER.debug("Setting user agent to ${browserParams.userAgent}")
    var userAgent = browserParams.userAgent ?: ""

    if (browserParams.jwt != null) {
      // hacky, but there apparently exists no better way to set headers in WebKit
      LOGGER.debug("Adding a valid JWT to the request to ${browserParams.url}")
      userAgent += "\n" + createAuthorizationHeader(browserParams.jwt)
    }

    val whitelistedUrl = browserParams.url.toExternalForm()
    LOGGER.info("Navigating to $whitelistedUrl with the WebKit browser (original target: ${browserParams.url})")

    scope.launch(javaFx) {
      webEngine.userAgent = userAgent
      webEngine.load(whitelistedUrl)
    }
  }

  override fun whitelist(hosts: List<String>) {
    whitelistedHosts.addAll(hosts)
  }

  private fun showErrorPage() {
    val html = readHtml("error.html")
    scope.launch(javaFx) { webEngine.loadContent(html) }
  }

  fun readHtml(fileName: String): String {
    val stream = this.javaClass.classLoader.getResourceAsStream("web/$fileName") ?: throw IOException(
      "Could not open html resource: $fileName")
    val reader = InputStreamReader(stream, StandardCharsets.UTF_8)
    return reader.readText()
  }

  private fun configureWebview() {
    webView = WebView()
    webEngine = webView.engine

    webView.isContextMenuEnabled = true

    _isLoadingSite.bind(webEngine.loadWorker.runningProperty())

    // suppressing popups via callback, see https://docs.oracle.com/javase/8/javafx/embedded-browser-tutorial/overview.htm#JFXWV135
    webEngine.setCreatePopupHandler { LOGGER.debug(it.toString()); null }
    webEngine.setConfirmHandler { LOGGER.debug(it.toString()); false }
    webEngine.setPromptHandler { LOGGER.debug(it.toString()); null }
    webEngine.setOnAlert { LOGGER.debug(it.toString()) }
    webEngine.setOnError {
      LOGGER.error("WebEngine error: $it")
      showErrorPage()
    }
    webEngine.setOnStatusChanged { LOGGER.debug("WebEngine status changed: $it") }

    // activate whitelisting for navigating in browser through links
    webEngine.locationProperty().addListener { _, _, newVal ->
      if (newVal != "" && !isWhitelisted(URL(newVal), whitelistedHosts)) {
        LOGGER.warn("Prevented user from navigating to $newVal")
        showErrorPage()
      }
    }

    webEngine.locationProperty().addListener { _, old, new -> LOGGER.debug("Location change: $old -> $new") }
    webEngine.documentProperty().addListener { _, old, new ->
      // display the beginning of the HTML content we loaded
      if (old == null && new != null && new.documentElement != null) {
        LOGGER.debug("Page loaded at ${webEngine.location}: ${
          new.documentElement.textContent
            ?.substring(0, 100.coerceAtMost(new.documentElement.textContent?.length ?: 100))
            ?.trim()
        }")
      }
    }

    webEngine.loadWorker.stateProperty().addListener { _, oldValue, newValue ->
      if (newValue == Worker.State.SUCCEEDED) {
        LOGGER.debug("State change: $oldValue -> $newValue, document=${webEngine.document.documentElement.textContent}")
      } else {
        LOGGER.debug("State change: $oldValue -> $newValue")
      }
    }
    webEngine.loadWorker.stateProperty().addListener { _, _, _ -> logJavaScriptMessages() }
    webEngine.loadWorker.exceptionProperty().addListener { _, _, new ->
      LOGGER.error("WebView error: $new")
      showErrorPage()
    }
    webEngine.loadWorker.progressProperty().addListener { _, old, new -> LOGGER.debug("Progress change: $old -> $new") }
    webEngine.loadWorker.messageProperty().addListener { _, old, new -> LOGGER.debug("Message change: $old -> $new") }
    webEngine.loadWorker.runningProperty().addListener { _, old, new -> LOGGER.debug("Running change: $old -> $new") }
    webEngine.loadWorker
      .workDoneProperty()
      .addListener { _, old, new -> LOGGER.debug("Work done change: $old -> $new") }
    webEngine.loadWorker
      .totalWorkProperty()
      .addListener { _, old, new -> LOGGER.debug("Total work change: $old -> $new") }
  }

  private fun logJavaScriptMessages() {
    val window = getWindow()
    window.setMember("java", consoleLog)
    webEngine.executeScript("""
            console.log = function(message) { java.log(message); }; 
            console.info = function(message) { java.info(message); };
            console.warn = function(message) { java.warn(message); };
            console.error = function(message) { java.error(message); };
            console.debug = function(message) { java.debug(message); };
          """.trimIndent())
  }

  private fun getWindow(): JSObject {
    return webEngine.executeScript("window") as JSObject
  }

  private fun clear() {
    scope.launch(javaFx) {
      LOGGER.info("Clear content")
      webEngine.loadContent("")
    }
  }
}