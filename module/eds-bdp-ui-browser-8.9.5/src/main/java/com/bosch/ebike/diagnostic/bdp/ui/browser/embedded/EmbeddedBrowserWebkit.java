package com.bosch.ebike.diagnostic.bdp.ui.browser.embedded;

import com.bosch.ebike.diagnostic.bdp.ui.browser.EmbeddedBrowser;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView.JavaScriptConsoleLog;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ObservableValue;
import javafx.concurrent.Worker.State;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.web.PopupFeatures;
import javafx.scene.web.PromptData;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebErrorEvent;
import javafx.scene.web.WebEvent;
import javafx.scene.web.WebView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import netscape.javascript.JSObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 12\u00020\u0001:\u00011B\u001b\b\u0003\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u0019H\u0016J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u001bH\u0002J\u000e\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019J\b\u0010-\u001a\u00020\u001bH\u0002J\u0016\u0010.\u001a\u00020\u001b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001900H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0080.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00062",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserWebkit;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/EmbeddedBrowser;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "javaFx",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V",
         "_isLoadingSite",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "consoleLog",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/DiagnosticReportView$JavaScriptConsoleLog;",
         "webEngine",
         "Ljavafx/scene/web/WebEngine;",
         "getWebEngine$eds_bdp_ui_browser",
         "()Ljavafx/scene/web/WebEngine;",
         "setWebEngine$eds_bdp_ui_browser",
         "(Ljavafx/scene/web/WebEngine;)V",
         "webView",
         "Ljavafx/scene/web/WebView;",
         "getWebView",
         "()Ljavafx/scene/web/WebView;",
         "setWebView",
         "(Ljavafx/scene/web/WebView;)V",
         "whitelistedHosts",
         "",
         "",
         "browseTo",
         "",
         "browserParams",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "clear",
         "configure",
         "configureWebview",
         "executeScript",
         "",
         "script",
         "getLayout",
         "Ljavafx/scene/layout/StackPane;",
         "getWindow",
         "Lnetscape/javascript/JSObject;",
         "isLoadingSite",
         "Ljavafx/beans/property/ReadOnlyBooleanProperty;",
         "logJavaScriptMessages",
         "readHtml",
         "fileName",
         "showErrorPage",
         "whitelist",
         "hosts",
         "",
         "Companion",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserWebkit implements EmbeddedBrowser {
   @NotNull
   public static final EmbeddedBrowserWebkit.Companion Companion = new EmbeddedBrowserWebkit.Companion(null);
   @NotNull
   private final CoroutineScope scope;
   @NotNull
   private final CoroutineDispatcher javaFx;
   public WebView webView;
   public WebEngine webEngine;
   @NotNull
   private List<String> whitelistedHosts;
   @NotNull
   private final JavaScriptConsoleLog consoleLog;
   @NotNull
   private final SimpleBooleanProperty _isLoadingSite;
   private static final Logger LOGGER = LoggerFactory.getLogger(EmbeddedBrowserWebkit.class);

   @Inject
   private EmbeddedBrowserWebkit(@Named("CoroutineScope_DefaultScope") CoroutineScope scope, @Named("Dispatcher_JavaFX") CoroutineDispatcher javaFx) {
      this.scope = scope;
      this.javaFx = javaFx;
      this.whitelistedHosts = new ArrayList<>();
      this.consoleLog = new JavaScriptConsoleLog();
      this._isLoadingSite = new SimpleBooleanProperty(true);
      this.configure();
   }

   @NotNull
   public final WebView getWebView() {
      if (this.webView != null) {
         return this.webView;
      }

      Intrinsics.throwUninitializedPropertyAccessException("webView");
      return null;
   }

   public final void setWebView(@NotNull WebView $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.webView = $set$$$;
   }

   @NotNull
   public final WebEngine getWebEngine$eds_bdp_ui_browser() {
      if (this.webEngine != null) {
         return this.webEngine;
      }

      Intrinsics.throwUninitializedPropertyAccessException("webEngine");
      return null;
   }

   public final void setWebEngine$eds_bdp_ui_browser(@NotNull WebEngine $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.webEngine = $set$$$;
   }

   @NotNull
   @Override
   public StackPane getLayout() {
      Node[] var1 = new Node[]{this.getWebView()};
      return new StackPane(var1);
   }

   @Nullable
   @Override
   public Object executeScript(@NotNull String script) {
      Intrinsics.checkNotNullParameter(script, "script");
      return this.getWebEngine$eds_bdp_ui_browser().executeScript(script);
   }

   @NotNull
   @Override
   public ReadOnlyBooleanProperty isLoadingSite() {
      return this._isLoadingSite;
   }

   @Override
   public void configure() {
      this.whitelist(EmbeddedBrowser.Companion.getDefaultWhitelistedHosts());
      this.whitelist(EmbeddedBrowser.Companion.getTestingWhitelistedHosts());
      KotlinBruecke.BuildersKt_launch$default(this.scope, this.javaFx, null, new EmbeddedBrowserWebkit.configure$1(this, null), 2, null);
   }

   @Override
   public void browseTo(@NotNull EmbeddedBrowserParams browserParams) {
      Intrinsics.checkNotNullParameter(browserParams, "browserParams");
      if (browserParams.getUrl() == null) {
         this.clear();
      } else if (!Companion.isWhitelisted(browserParams.getUrl(), this.whitelistedHosts)) {
         this.showErrorPage();
         LOGGER.info("Showing errorPage due to whitelisting (original target: " + browserParams.getUrl() + ")");
      } else {
         LOGGER.debug("Setting user agent to " + browserParams.getUserAgent());
         ObjectRef<String> userAgent = new ObjectRef<>();
         String var10001 = browserParams.getUserAgent();
         if (var10001 == null) {
            var10001 = "";
         }

         userAgent.element = var10001;
         if (browserParams.getJwt() != null) {
            LOGGER.debug("Adding a valid JWT to the request to " + browserParams.getUrl());
            userAgent.element = (userAgent.element + "\n" + Companion.createAuthorizationHeader(browserParams.getJwt()));
         }

         String whitelistedUrl = browserParams.getUrl().toExternalForm();
         LOGGER.info("Navigating to " + whitelistedUrl + " with the WebKit browser (original target: " + browserParams.getUrl() + ")");
         KotlinBruecke.BuildersKt_launch$default(
            this.scope, this.javaFx, null, new EmbeddedBrowserWebkit.browseTo$1(this, userAgent, whitelistedUrl, null), 2, null
         );
      }
   }

   @Override
   public void whitelist(@NotNull List<String> hosts) {
      Intrinsics.checkNotNullParameter(hosts, "hosts");
      this.whitelistedHosts.addAll(hosts);
   }

   private final void showErrorPage() {
      String html = this.readHtml("error.html");
      KotlinBruecke.BuildersKt_launch$default(this.scope, this.javaFx, null, new EmbeddedBrowserWebkit.showErrorPage$1(this, html, null), 2, null);
   }

   @NotNull
   public final String readHtml(@NotNull String fileName) {
      Intrinsics.checkNotNullParameter(fileName, "fileName");
      InputStream var10000 = this.getClass().getClassLoader().getResourceAsStream("web/" + fileName);
      if (var10000 == null) {
         // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
         throw EmbeddedBrowserWebkit.<RuntimeException>sneakyThrow(new IOException("Could not open html resource: " + fileName));
      }

      InputStream stream = var10000;
      InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
      return TextStreamsKt.readText(reader);
   }

   private final void configureWebview() {
      this.setWebView(new WebView());
      WebEngine var10001 = this.getWebView().getEngine();
      Intrinsics.checkNotNullExpressionValue(var10001, "webView.engine");
      this.setWebEngine$eds_bdp_ui_browser(var10001);
      this.getWebView().setContextMenuEnabled(true);
      this._isLoadingSite.bind(this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().runningProperty());
      this.getWebEngine$eds_bdp_ui_browser().setCreatePopupHandler(EmbeddedBrowserWebkit::configureWebview$lambda$0);
      this.getWebEngine$eds_bdp_ui_browser().setConfirmHandler(EmbeddedBrowserWebkit::configureWebview$lambda$1);
      this.getWebEngine$eds_bdp_ui_browser().setPromptHandler(EmbeddedBrowserWebkit::configureWebview$lambda$2);
      this.getWebEngine$eds_bdp_ui_browser().setOnAlert(EmbeddedBrowserWebkit::configureWebview$lambda$3);
      this.getWebEngine$eds_bdp_ui_browser().setOnError(it -> EmbeddedBrowserWebkit.configureWebview$lambda$4(this, it));
      this.getWebEngine$eds_bdp_ui_browser().setOnStatusChanged(EmbeddedBrowserWebkit::configureWebview$lambda$5);
      this.getWebEngine$eds_bdp_ui_browser().locationProperty().addListener((var1, var2, newVal) -> EmbeddedBrowserWebkit.configureWebview$lambda$6(this, var1, var2, newVal));
      this.getWebEngine$eds_bdp_ui_browser().locationProperty().addListener(EmbeddedBrowserWebkit::configureWebview$lambda$7);
      this.getWebEngine$eds_bdp_ui_browser().documentProperty().addListener((var1, old, new_) -> EmbeddedBrowserWebkit.configureWebview$lambda$8(this, var1, old, new_));
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().stateProperty().addListener((var1, oldValue, newValue) -> EmbeddedBrowserWebkit.configureWebview$lambda$9(this, var1, oldValue, newValue));
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().stateProperty().addListener((var1, var2, var3) -> EmbeddedBrowserWebkit.configureWebview$lambda$10(this, var1, var2, var3));
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().exceptionProperty().addListener((var1, var2, new_) -> EmbeddedBrowserWebkit.configureWebview$lambda$11(this, var1, var2, new_));
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().progressProperty().addListener(EmbeddedBrowserWebkit::configureWebview$lambda$12);
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().messageProperty().addListener(EmbeddedBrowserWebkit::configureWebview$lambda$13);
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().runningProperty().addListener(EmbeddedBrowserWebkit::configureWebview$lambda$14);
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().workDoneProperty().addListener(EmbeddedBrowserWebkit::configureWebview$lambda$15);
      this.getWebEngine$eds_bdp_ui_browser().getLoadWorker().totalWorkProperty().addListener(EmbeddedBrowserWebkit::configureWebview$lambda$16);
   }

   private final void logJavaScriptMessages() {
      JSObject window = this.getWindow();
      window.setMember("java", this.consoleLog);
      this.getWebEngine$eds_bdp_ui_browser()
         .executeScript(
            "console.log = function(message) { java.log(message); }; \nconsole.info = function(message) { java.info(message); };\nconsole.warn = function(message) { java.warn(message); };\nconsole.error = function(message) { java.error(message); };\nconsole.debug = function(message) { java.debug(message); };"
         );
   }

   private final JSObject getWindow() {
      Object var10000 = this.getWebEngine$eds_bdp_ui_browser().executeScript("window");
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type netscape.javascript.JSObject");
      return (JSObject)var10000;
   }

   private final void clear() {
      KotlinBruecke.BuildersKt_launch$default(this.scope, this.javaFx, null, new EmbeddedBrowserWebkit.clear$1(this, null), 2, null);
   }

   private static final WebEngine configureWebview$lambda$0(PopupFeatures it) {
      LOGGER.debug(it.toString());
      return null;
   }

   private static final Boolean configureWebview$lambda$1(String it) {
      LOGGER.debug(it.toString());
      return false;
   }

   private static final String configureWebview$lambda$2(PromptData it) {
      LOGGER.debug(it.toString());
      return null;
   }

   private static final void configureWebview$lambda$3(WebEvent it) {
      LOGGER.debug(it.toString());
   }

   private static final void configureWebview$lambda$4(EmbeddedBrowserWebkit this$0, WebErrorEvent it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.error("WebEngine error: " + it);
      this$0.showErrorPage();
   }

   private static final void configureWebview$lambda$5(WebEvent it) {
      LOGGER.debug("WebEngine status changed: " + it);
   }

   private static final void configureWebview$lambda$6(EmbeddedBrowserWebkit this$0, ObservableValue var1, String var2, String newVal) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!Intrinsics.areEqual(newVal, "") && !Companion.isWhitelisted(newUrl(newVal), this$0.whitelistedHosts)) {
         LOGGER.warn("Prevented user from navigating to " + newVal);
         this$0.showErrorPage();
      }
   }

   private static final void configureWebview$lambda$7(ObservableValue var0, String old, String new_) {
      LOGGER.debug("Location change: " + old + " -> " + new_);
   }

   private static final void configureWebview$lambda$8(EmbeddedBrowserWebkit this$0, ObservableValue var1, Document old, Document new_) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (old == null && new_ != null && new_.getDocumentElement() != null) {
         String var9;
         Logger var10000;
         String var10001;
         label21: {
            var10000 = LOGGER;
            var10001 = this$0.getWebEngine$eds_bdp_ui_browser().getLocation();
            String var4 = new_.getDocumentElement().getTextContent();
            if (var4 != null) {
               String var6 = var4;
               byte var7 = 0;
               String var10003 = new_.getDocumentElement().getTextContent();
               int var8 = RangesKt.coerceAtMost(100, var10003 != null ? var10003.length() : 100);
               var9 = var6.substring(var7, var8);
               Intrinsics.checkNotNullExpressionValue(var9, "this as java.lang.String\u2026ing(startIndex, endIndex)");
               String var5 = var9;
               if (var5 != null) {
                  var9 = StringsKt.trim(var5).toString();
                  break label21;
               }
            }

            var9 = null;
         }

         var10000.debug("Page loaded at " + var10001 + ": " + var9);
      }
   }

   private static final void configureWebview$lambda$9(EmbeddedBrowserWebkit this$0, ObservableValue var1, State oldValue, State newValue) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (newValue == State.SUCCEEDED) {
         LOGGER.debug(
            "State change: "
               + oldValue
               + " -> "
               + newValue
               + ", document="
               + this$0.getWebEngine$eds_bdp_ui_browser().getDocument().getDocumentElement().getTextContent()
         );
      } else {
         LOGGER.debug("State change: " + oldValue + " -> " + newValue);
      }
   }

   private static final void configureWebview$lambda$10(EmbeddedBrowserWebkit this$0, ObservableValue var1, State var2, State var3) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.logJavaScriptMessages();
   }

   private static final void configureWebview$lambda$11(EmbeddedBrowserWebkit this$0, ObservableValue var1, Throwable var2, Throwable new_) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.error("WebView error: " + new_);
      this$0.showErrorPage();
   }

   private static final void configureWebview$lambda$12(ObservableValue var0, Number old, Number new_) {
      LOGGER.debug("Progress change: " + old + " -> " + new_);
   }

   private static final void configureWebview$lambda$13(ObservableValue var0, String old, String new_) {
      LOGGER.debug("Message change: " + old + " -> " + new_);
   }

   private static final void configureWebview$lambda$14(ObservableValue var0, Boolean old, Boolean new_) {
      LOGGER.debug("Running change: " + old + " -> " + new_);
   }

   private static final void configureWebview$lambda$15(ObservableValue var0, Number old, Number new_) {
      LOGGER.debug("Work done change: " + old + " -> " + new_);
   }

   private static final void configureWebview$lambda$16(ObservableValue var0, Number old, Number new_) {
      LOGGER.debug("Total work change: " + old + " -> " + new_);
   }

   public static final void access$configureWebview(EmbeddedBrowserWebkit $this) {
      $this.configureWebview();
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   private static URL newUrl(String spec) {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         return new URL(spec);
      } catch (MalformedURLException e) {
         throw EmbeddedBrowserWebkit.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001c\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserWebkit$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "createAuthorizationHeader",
            "",
            "jwt",
            "isWhitelisted",
            "",
            "url",
            "Ljava/net/URL;",
            "whitelistedHosts",
            "",
            "eds-bdp-ui-browser"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final boolean isWhitelisted(@NotNull URL url, @NotNull List<String> whitelistedHosts) {
         Intrinsics.checkNotNullParameter(url, "url");
         Intrinsics.checkNotNullParameter(whitelistedHosts, "whitelistedHosts");
         String var10000 = url.getHost();
         if (var10000 == null) {
            return false;
         }

         String host = var10000;
         var $this$any$iv = whitelistedHosts;
         int $i$f$any = 0;
         boolean var10;
         if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            var10 = false;
         } else {
            Iterator var6 = $this$any$iv.iterator();

            while (true) {
               if (!var6.hasNext()) {
                  var10 = false;
                  break;
               }

               Object element$iv = var6.next();
               String it = (String)element$iv;
               int $i$a$$any$EmbeddedBrowserWebkit$Companion$isWhitelisted$1 = 0;
               if (Intrinsics.areEqual(it, host) || KotlinBruecke.StringsKt_endsWith$default(host, "." + it, false, 2, null)) {
                  var10 = true;
                  break;
               }
            }
         }

         return var10;
      }

      @NotNull
      public final String createAuthorizationHeader(@NotNull String jwt) {
         Intrinsics.checkNotNullParameter(jwt, "jwt");
         return "Authorization: Bearer " + jwt;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "EmbeddedBrowserWebkit.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserWebkit$browseTo$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class browseTo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final EmbeddedBrowserWebkit this$0;
      final ObjectRef<String> $userAgent;
      final String $whitelistedUrl;

      browseTo$1(EmbeddedBrowserWebkit $receiver, ObjectRef $userAgent, String $whitelistedUrl, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$userAgent = $userAgent;
         this.$whitelistedUrl = $whitelistedUrl;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.this$0.getWebEngine$eds_bdp_ui_browser().setUserAgent(this.$userAgent.element);
               this.this$0.getWebEngine$eds_bdp_ui_browser().load(this.$whitelistedUrl);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new EmbeddedBrowserWebkit.browseTo$1(this.this$0, this.$userAgent, this.$whitelistedUrl, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((EmbeddedBrowserWebkit.browseTo$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "EmbeddedBrowserWebkit.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserWebkit$clear$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class clear$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final EmbeddedBrowserWebkit this$0;

      clear$1(EmbeddedBrowserWebkit $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EmbeddedBrowserWebkit.access$getLOGGER$cp().info("Clear content");
               this.this$0.getWebEngine$eds_bdp_ui_browser().loadContent("");
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new EmbeddedBrowserWebkit.clear$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((EmbeddedBrowserWebkit.clear$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "EmbeddedBrowserWebkit.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserWebkit$configure$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class configure$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final EmbeddedBrowserWebkit this$0;

      configure$1(EmbeddedBrowserWebkit $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EmbeddedBrowserWebkit.access$configureWebview(this.this$0);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new EmbeddedBrowserWebkit.configure$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((EmbeddedBrowserWebkit.configure$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "EmbeddedBrowserWebkit.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.browser.embedded.EmbeddedBrowserWebkit$showErrorPage$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class showErrorPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final EmbeddedBrowserWebkit this$0;
      final String $html;

      showErrorPage$1(EmbeddedBrowserWebkit $receiver, String $html, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$html = $html;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.this$0.getWebEngine$eds_bdp_ui_browser().loadContent(this.$html);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new EmbeddedBrowserWebkit.showErrorPage$1(this.this$0, this.$html, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((EmbeddedBrowserWebkit.showErrorPage$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
