package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.SizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.SizeProperties.Dimension;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.SizeProperties.Type;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerBike;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.webview.BdWebView;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.BdpJsonValidator;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.JsonSchemaValidator;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.JavaFXUIThreadCallbackExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.concurrent.Worker.State;
import javafx.geometry.Pos;
import javafx.scene.web.WebEngine;
import kotlin.Pair;
import netscape.javascript.JSException;
import netscape.javascript.JSObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiagnosticReportView extends BdStackPane {
   private final WebEngine webEngine;
   String jsonData = "";
   private String fontFamily = "";
   final BdWebView bdWebView;
   final UIExecutor uiExecutor;
   final List<Runnable> onPageLoadedActions = new ArrayList<>();
   private final ProgressSpinnerBike progressSpinnerBike = new ProgressSpinnerBike();
   final BooleanProperty viewIsLoaded = new SimpleBooleanProperty(false);
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticReportView.class);
   private static final JsonSchemaValidator schemaValidator = new JsonSchemaValidator();
   private final DiagnosticReportView.JavaScriptConsoleLog consoleLog = new DiagnosticReportView.JavaScriptConsoleLog();
   private ChangeListener<State> stateChangeListener;

   static <T> Pair<Object, CompletableFuture<T>> promiseToFuture(WebEngine webEngine, JSObject promise) {
      LOGGER.debug("converting promise to future: {}", promise);
      CompletableFuture<T> result = new CompletableFuture<>();
      DiagnosticReportView.PromiseCallbacks<T> callbacks = new DiagnosticReportView.PromiseCallbacks<>(result);
      promise.call("then", new Object[]{callbacks.createCallback(webEngine, "onComplete")});
      promise.call("catch", new Object[]{callbacks.createCallback(webEngine, "onError")});
      LOGGER.debug("callbacks registered. promise: {} | future: {}", promise, result);
      return new Pair<>(callbacks, result);
   }

   @Inject
   public DiagnosticReportView(BdWebView webView, UIExecutor uiExecutor) {
      this.setAlignment(Pos.CENTER);
      this.bdWebView = webView;
      this.webEngine = webView.getEngine();
      this.bdWebView.setAutoZoom(true);
      this.bdWebView.setMaxAutoZoom(1.9);
      this.bdWebView.addOnPageLoadedAction(this::onDomUpdated);
      this.uiExecutor = uiExecutor;
      SizeProperties.bindInsetCompensatedSizeTypeProperty(this.bdWebView, this, Dimension.WIDTH, Type.MIN);
      SizeProperties.bindInsetCompensatedSizeTypeProperty(this.bdWebView, this, Dimension.HEIGHT, Type.MIN);
      this.addOnPageLoadedAction(() -> uiExecutor.execute(() -> {
         this.getChildren().add(webView);
         this.applyCss();
      }), true);
      this.webEngine
         .getLoadWorker()
         .stateProperty()
         .addListener(
            (observable, oldValue, newValue) -> {
               JSObject window = this.getWindow();
               window.setMember("java", this.consoleLog);
               this.webEngine
                  .executeScript(
                     "console.log = function(message) { java.log(message); };console.info = function(message) { java.info(message); };console.warn = function(message) { java.warn(message); };console.error = function(message) { java.error(message); };console.debug = function(message) { java.debug(message); };"
                  );
            }
         );
   }

   public DiagnosticReportView() {
      this(new BdWebView(), new JavaFXUIThreadCallbackExecutor() {});
   }

   private void showLoadingIcon() {
      this.progressSpinnerBike.setSpinning(true);
      if (!this.getChildren().contains(this.progressSpinnerBike)) {
         this.getChildren().add(this.progressSpinnerBike);
      }

      this.addOnPageLoadedAction(() -> {
         this.progressSpinnerBike.setSpinning(false);
         this.uiExecutor.execute(() -> {
            this.getChildren().remove(this.progressSpinnerBike);
            this.viewIsLoaded.set(true);
         });
      }, true);
   }

   private JSObject getWindow() {
      return (JSObject)this.webEngine.executeScript("window");
   }

   public void addOnPageLoadedAction(Runnable action) {
      this.addOnPageLoadedAction(action, true);
   }

   private void addOnPageLoadedAction(final Runnable action, final boolean runOnce) {
      this.onPageLoadedActions.add(new Runnable() {
         @Override
         public void run() {
            action.run();
            if (runOnce) {
               DiagnosticReportView.this.onPageLoadedActions.remove(this);
            }
         }
      });
   }

   public WebEngine getWebEngine() {
      return this.webEngine;
   }

   public void buildLayoutFromJsonData(String jsonData) {
      if (jsonData != null) {
         if (this.jsonData.equals(jsonData)) {
            if (this.viewIsLoaded.get()) {
               LOGGER.debug("No change to jsonData. Nothing to do");
               this.onDomUpdated();
               return;
            }

            LOGGER.debug("No change of jsonData, but page was not loaded yet. ");
         } else {
            LOGGER.debug("Received new json data");
            this.jsonData = jsonData;
         }

         JsonNode mappedJson = this.getMappedJson(jsonData);
         String newFontFamily = mappedJson.get("fontfamily").asText();
         this.installStateChangeListener(mappedJson, newFontFamily);
         if (!this.viewIsLoaded.get()) {
            State workerState = this.webEngine.getLoadWorker().getState();
            if (workerState == State.SUCCEEDED) {
               LOGGER.debug("Restarting loading of base page. Worker was succeeded but view was not loaded.");
               this.loadWebPage(newFontFamily);
            } else if (workerState == State.CANCELLED) {
               LOGGER.debug("Restarting loading of base page. Worker was previously cancelled.");
               this.loadWebPage(newFontFamily);
            } else if (workerState != State.READY) {
               LOGGER.debug("Load worker still running. Waiting.");
            } else {
               LOGGER.debug("Start loading of base page");
               this.loadWebPage(newFontFamily);
            }
         } else if (!newFontFamily.equals(this.fontFamily)) {
            LOGGER.debug("Font family changed. Load new base page.");
            this.loadWebPage(newFontFamily);
         } else {
            LOGGER.debug("Page was loaded. Forward json to build new report.");
            this.forwardJsonDataToWebEngine(mappedJson);
         }
      }
   }

   private void installStateChangeListener(JsonNode mappedJson, String newFontFamily) {
      if (this.stateChangeListener != null) {
         this.webEngine.getLoadWorker().stateProperty().removeListener(this.stateChangeListener);
      }

      this.stateChangeListener = this.getStateChangeListener(mappedJson, newFontFamily);
      this.webEngine.getLoadWorker().stateProperty().addListener(this.stateChangeListener);
   }

   private ChangeListener<State> getStateChangeListener(JsonNode mappedJson, String newFontFamily) {
      return (observable, oldValue, newValue) -> {
         if (newValue == State.SUCCEEDED) {
            if (this.webEngine.getDocument() != null) {
               LOGGER.debug("Finished loading of base page. Forward json to build report.");
               this.forwardJsonDataToWebEngine(mappedJson);
            } else {
               LOGGER.debug("Load worker was finished but there was no document. Retry loading base page.");
               this.loadWebPage(newFontFamily);
            }
         }
      };
   }

   public ReportUserInputFormData[] getReportUserInput() {
      if (!this.isViewIsLoaded()) {
         return new ReportUserInputFormData[0];
      }

      try {
         String userInputJson = (String)this.webEngine.executeScript("document.api.getContactInfo()");
         return new ObjectMapper().readValue(userInputJson, ReportUserInputFormData[].class);
      } catch (JsonProcessingException e) {
         LOGGER.error("Error deserializing user input from dealer/manufacturer report", e);
      } catch (JSException e) {
         LOGGER.error("Error executing JavaScript command: document.api.getContactInfo()", e);
      }

      return new ReportUserInputFormData[0];
   }

   private void loadWebPage(String fontFamily) {
      this.fontFamily = fontFamily;
      this.viewIsLoaded.set(false);
      this.showLoadingIcon();
      LOGGER.debug("Loading WebPage for font family {}", fontFamily);
      URL indexUrl = this.getClass().getResource("/web/index.html");
      switch (fontFamily) {
         case "CHINESE":
            indexUrl = this.getClass().getResource("/web/index_chs.html");
            break;
         case "TAIWANESE":
            indexUrl = this.getClass().getResource("/web/index_cht.html");
            break;
         case "JAPANESE":
            indexUrl = this.getClass().getResource("/web/index_jp.html");
            break;
         case "KOREAN":
            indexUrl = this.getClass().getResource("/web/index_ko.html");
         case "DEFAULT":
      }

      this.webEngine.load(indexUrl.toString());
   }

   private JsonNode getMappedJson(String jsonData) {
      try {
         schemaValidator.validateAgainstSchema(jsonData);
         JsonNode jsonTree = new ObjectMapper().readTree(jsonData);
         BdpJsonValidator.validateReport(jsonTree);
         return jsonTree;
      } catch (IOException e) {
         throw new IllegalArgumentException("Given json could not be parsed.", e);
      }
   }

   private void forwardJsonDataToWebEngine(JsonNode mappedJson) {
      LOGGER.debug("Forwarding Json to WebEngine");
      String escapedData = mappedJson.toString().replaceAll("\\\\", "\\\\\\\\").replaceAll("'", "\\\\'");
      this.webEngine.executeScript("document.api.buildLayoutFromJsonData( '" + escapedData + "' );");
   }

   private void onDomUpdated() {
      LOGGER.debug("Executing onPageLoadedCallback");
      Platform.runLater(() -> {
         ArrayList<Runnable> actions = new ArrayList<>(this.onPageLoadedActions);
         actions.forEach(Runnable::run);
      });
   }

   public Pair<Object, CompletableFuture<Void>> printToPdf(String size, String margins, Path destinationPath) {
      LOGGER.debug("Request to PrintTo PDF");
      String PDF_DATA_URL_PREFIX = "data:application/pdf;filename=generated.pdf;base64,";
      Pair<Object, CompletableFuture<String>> refAndFuture = promiseToFuture(
         this.webEngine, (JSObject)this.webEngine.executeScript("document.api.printToPdf(" + size + ", " + margins + ");")
      );
      Object obj = refAndFuture.getFirst();
      CompletableFuture<String> future = refAndFuture.getSecond();
      CompletableFuture<Void> result = future.thenCompose(
         dataUrl -> {
            LOGGER.debug("Finished api call printToPdf");
            if (!dataUrl.startsWith("data:application/pdf;filename=generated.pdf;base64,")) {
               int exampleLength = Math.min(dataUrl.length(), 50);
               String example = dataUrl.substring(0, exampleLength);
               throw new RuntimeException("Unexpected PDF data url: " + example + "...");
            }

            LOGGER.debug("Start Writing to Pdf File");
            InputStream encodedStream = new ByteArrayInputStream(
               dataUrl.getBytes(StandardCharsets.US_ASCII), "data:application/pdf;filename=generated.pdf;base64,".length(), dataUrl.length()
            );
            InputStream decodedStream = Base64.getDecoder().wrap(encodedStream);

            long count;
            try {
               count = Files.copy(decodedStream, destinationPath, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
               return CompletableFuture.failedFuture(e);
            }

            LOGGER.debug("Wrote {} bytes to PDF {}", count, destinationPath);
            return CompletableFuture.completedFuture(null);
         }
      );
      return new Pair<>(obj, result);
   }

   boolean isViewIsLoaded() {
      return this.viewIsLoaded.get();
   }

   public ReadOnlyBooleanProperty viewIsLoadedProperty() {
      return this.viewIsLoaded;
   }

   public static class JavaScriptConsoleLog {
      private static final String WEB_VIEW_CONSOLE = "#webView.console#: {}";

      public void log(Object text) {
         DiagnosticReportView.LOGGER.info("#webView.console#: {}", text);
      }

      public void info(Object text) {
         DiagnosticReportView.LOGGER.info("#webView.console#: {}", text);
      }

      public void warn(Object text) {
         DiagnosticReportView.LOGGER.warn("#webView.console#: {}", text);
      }

      public void error(Object text) {
         DiagnosticReportView.LOGGER.error("#webView.console#: {}", text);
      }

      public void debug(Object text) {
         DiagnosticReportView.LOGGER.debug("#webView.console#: {}", text);
      }
   }

   public static class PromiseCallbacks<T> {
      final CompletableFuture<T> future;

      PromiseCallbacks(CompletableFuture<T> future) {
         this.future = future;
      }

      public void onComplete(T value) {
         DiagnosticReportView.LOGGER.debug("onComplete: {}", value);
         this.future.complete(value);
      }

      public void onError(Object e) {
         DiagnosticReportView.LOGGER.debug("onError: {}", e);
         this.future.completeExceptionally(new RuntimeException(e.toString()));
      }

      JSObject createCallback(WebEngine webEngine, String callbackName) {
         JSObject function = (JSObject)webEngine.executeScript(
            "(function(it) {try { this.cb." + callbackName + "(it)} catch(e) {console.log(e); console.log(e.stack); this.cb.onError(e)}})"
         );
         JSObject thisHolder = (JSObject)webEngine.executeScript("({ })");
         thisHolder.setMember("cb", this);
         return (JSObject)function.call("bind", new Object[]{thisHolder});
      }
   }
}
