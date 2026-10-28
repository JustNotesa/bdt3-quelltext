package com.bosch.ebike.diagnostic.bdp.ui.common.control.webview;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.concurrent.Worker.State;
import javafx.event.Event;
import javafx.geometry.Dimension2D;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ScrollBar;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdWebView extends BdStackPane implements BdBrowser {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdWebView.class);
   static final double DETAULT_MIN_SIZE = 50.0;
   final StringProperty styleSheet = new SimpleStringProperty();
   final BooleanProperty autoZoom = new SimpleBooleanProperty(false);
   final DoubleProperty maxAutoZoom = new SimpleDoubleProperty(1.0);
   final ObjectProperty<State> workerStateProperty = new SimpleObjectProperty<>();
   private List<Runnable> onPageLoadedActions = new ArrayList<>();
   final WebView webView;
   final BdBrowserLayout layout;

   public BdWebView() {
      this.setAlignment(Pos.TOP_CENTER);
      this.layout = new BdBrowserLayout(this);
      this.layout.addOnUpdateAction(() -> {
         this.requestLayout();
         this.requestParentLayout();
      });
      this.webView = new WebView();
      this.getChildren().add(this.webView);
      ListenerHandle.createReadableFor(this.styleSheetProperty(), this::loadStyleSheet).subscribe();
      ListenerHandle.createReadableFor(this.webView.getEngine().getLoadWorker().stateProperty(), this::handleWorkerState).readAndSubscribe();
      ListenerHandle.<Number>createReadableFor(this.minWidthProperty(), minWidth -> {
         if (Objects.equals(Double.NEGATIVE_INFINITY, minWidth)) {
            this.suppressScrollBar(Orientation.HORIZONTAL);
         }
      }).readAndSubscribe();
      ListenerHandle.<Number>createReadableFor(this.minHeightProperty(), minHeight -> {
         if (Objects.equals(Double.NEGATIVE_INFINITY, minHeight)) {
            this.suppressScrollBar(Orientation.VERTICAL);
         }
      }).readAndSubscribe();
      this.webView.setOnDragDone(Event::consume);
      this.webView.setOnDragDropped(Event::consume);
      this.webView.setOnDragEntered(Event::consume);
      this.webView.setOnDragExited(Event::consume);
      this.webView.setOnDragOver(Event::consume);
      this.webView.setContextMenuEnabled(false);
   }

   public void suppressScrollBar(Orientation orientation) {
      ListenerHandle.<Node>createReadableFor(this.webView.getChildrenUnmodifiable(), added -> {
         if (added instanceof ScrollBar scrollBar && scrollBar.getOrientation().equals(orientation)) {
            added.setVisible(false);
         }
      }, removed -> {}).readAndSubscribe();
   }

   public StringProperty styleSheetProperty() {
      return this.styleSheet;
   }

   public BooleanProperty autoZoom() {
      return this.autoZoom;
   }

   public void setAutoZoom(boolean autoZoom) {
      this.autoZoom.set(autoZoom);
   }

   public boolean getAutoZoom() {
      return this.autoZoom.get();
   }

   public DoubleProperty maxAutoZoom() {
      return this.maxAutoZoom;
   }

   public void setMaxAutoZoom(double maxAutoZoom) {
      this.maxAutoZoom.set(maxAutoZoom);
   }

   public double getMaxAutoZoom() {
      return this.maxAutoZoom.get();
   }

   @Override
   public Either<ErrorMessage, Object> executeScript(String js) {
      try {
         return Either.right(this.webView.getEngine().executeScript(js));
      } catch (JSException e) {
         return Either.left(new ErrorMessage(e.getMessage()));
      }
   }

   @Override
   public <T> Either<ErrorMessage, T> requestObjectJs(String js, Class<T> clazz) {
      try {
         Object value = this.webView.getEngine().executeScript(js);
         return clazz.isInstance(value)
            ? Either.right((T)value)
            : Either.left(new ErrorMessage("Unexpected JS 'object' return type: " + value.getClass().getName()));
      } catch (JSException e) {
         return Either.left(new ErrorMessage(e.getMessage()));
      }
   }

   @Override
   public Either<ErrorMessage, Double> requestRawSizeJs(String js) {
      return this.workerStateProperty.get() != State.SUCCEEDED
         ? Either.left(new ErrorMessage("Invalid worker state: " + this.workerStateProperty.get()))
         : this.requestObjectJs(js, Number.class).mapRight(Number::doubleValue);
   }

   @Override
   public Either<ErrorMessage, Boolean> requestFlagJs(String js) {
      return this.workerStateProperty.get() != State.SUCCEEDED
         ? Either.left(new ErrorMessage("Invalid worker state: " + this.workerStateProperty.get()))
         : this.requestObjectJs(js, Boolean.class);
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      if (!this.getAutoZoom()) {
         Either<ErrorMessage, Double> minWidthResult = this.layout.computeMinWidth();
         if (minWidthResult.isRight()) {
            return minWidthResult.getRight();
         }
      }

      return this.getInsets().getLeft() + 50.0 + this.getInsets().getRight();
   }

   @Override
   protected double computePrefWidth(double forHeight) {
      return this.layout.computePrefWidth().orElse(super.computePrefWidth(forHeight));
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      return this.getInsets().getTop() + 50.0 + this.getInsets().getBottom();
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      double forWidthJs = forWidth - this.getInsets().getLeft() - this.getInsets().getRight();
      return this.layout.predictHeight(forWidthJs, this.getAutoZoom(), this.getMaxAutoZoom()).orElse(super.computePrefHeight(forWidth));
   }

   @Override
   protected void layoutChildren() {
      double forMaxWidthJs = this.getWidth() - this.getInsets().getLeft() - this.getInsets().getRight();
      double forMaxHeightJs = this.getHeight() - this.getInsets().getTop() - this.getInsets().getBottom();
      BdBrowserLayout.LayoutData predictedWebViewLayout = this.layout
         .computeLayout(forMaxWidthJs, this.getAutoZoom(), this.getMaxAutoZoom())
         .orElse(new BdBrowserLayout.LayoutData(new Dimension2D(forMaxWidthJs, forMaxHeightJs), 1.0));
      double webViewZoom = predictedWebViewLayout.forZoomFactor();
      double zoomedWebViewWidth = Math.min(predictedWebViewLayout.dimension().getWidth(), forMaxWidthJs);
      double zoomedWebViewHeight = Math.min(predictedWebViewLayout.dimension().getHeight(), forMaxHeightJs);
      this.webView.setZoom(webViewZoom);
      this.webView.setMinWidth(zoomedWebViewWidth);
      this.webView.setMinHeight(zoomedWebViewHeight);
      this.webView.setPrefWidth(zoomedWebViewWidth);
      this.webView.setPrefHeight(zoomedWebViewHeight);
      this.webView.setMaxWidth(zoomedWebViewWidth);
      this.webView.setMaxHeight(zoomedWebViewHeight);
      super.layoutChildren();
   }

   public void loadUrl(URL url) {
      this.webView.getEngine().load(url != null ? url.toString() : null);
   }

   public void loadContent(String content) {
      this.webView.getEngine().loadContent(content);
   }

   public Either<ErrorMessage, String> getHtmlContent() {
      return BdBrowserUtils.documentToString(this);
   }

   void handleWorkerState(State state) {
      if (state == State.SUCCEEDED) {
         this.layout.reset();
         BdBrowserUtils.registerLogger(this).ifPresent(errorMessage -> LOGGER.error("Could not register logger: {}", errorMessage.getMsg()));
         BdBrowserUtils.registerOnLoadedCallback(this)
            .ifPresent(errorMessage -> LOGGER.error("Could not register 'onLoaded' callback: {}", errorMessage.getMsg()));
         BdBrowserUtils.registerOnResizedCallback(this)
            .ifPresent(errorMessage -> LOGGER.error("Could not register 'onResized' callback: {}", errorMessage.getMsg()));
         BdBrowserUtils.wrapHtmlContent(this).ifPresent(errorMessage -> LOGGER.error("Could not wrap HTML content: {}", errorMessage.getMsg()));
         this.workerStateProperty.set(state);
         LOGGER.info("Execute {} onPageLoaded actions", this.onPageLoadedActions.size());
         this.onPageLoadedActions.forEach(Runnable::run);
      } else {
         this.workerStateProperty.set(state);
      }
   }

   public void loadStyleSheet(String styleSheetUrl) {
      if (styleSheetUrl != null) {
         this.webView.getEngine().setUserStyleSheetLocation(styleSheetUrl);
         this.applyCss();
      }
   }

   @Override
   public void onResized() {
      this.layout.updateFittingDocDimensionHistoryJs();
   }

   @Override
   public void onLoaded() {
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   public void addOnPageLoadedAction(Runnable action) {
      this.onPageLoadedActions.add(action);
   }

   public WebEngine getEngine() {
      return this.webView.getEngine();
   }
}
