package com.bosch.ebike.diagnostic.base.ui.control.container;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLayoutBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLayoutImpl;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.DoubleUnaryOperator;
import javafx.application.Platform;
import javafx.beans.binding.ObjectExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.input.ScrollEvent;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdScrollPane extends ScrollPane implements ControlBaseImpl, ControlLayoutImpl {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BdScrollPane.class);
   public static final double SCROLL_BAR_SIZE = 14.0;
   public static final double DEFAULT_MIN_WIDTH = 36.0;
   public static final double DEFAULT_MIN_HEIGHT = 36.0;
   private final EventHandler<ScrollEvent> scrollEventHandler = event -> {
      double overhangY = this.getContent().getBoundsInLocal().getHeight() - this.getViewportBounds().getHeight();
      double vvalue = this.getVvalue();
      double deltaY = event.getDeltaY() / overhangY;
      this.setVvalue(vvalue - deltaY);
   };
   private Map<Orientation, ObjectProperty<ScrollBar>> scrollBarProperties = new EnumMap<>(Orientation.class);
   private final ControlBaseBehavior baseData = new ControlBaseBehavior(this);
   private final ControlLayoutBehavior layoutData = new ControlLayoutBehavior(this);

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public ControlLayout getLayoutImpl() {
      return this.layoutData;
   }

   public BdScrollPane() {
      Runnable warnOnImproperUse = () -> {
         if (this.fitToWidthProperty().get() && this.fitToHeightProperty().get()) {
            LOGGER.warn("Do not enable both fitToWidth and fitToHeight property simultaneously, to prevent visibility of scroll bars to behave incorrect");
         }
      };
      ListenerHandle.createReadableFor(this.fitToWidthProperty(), warnOnImproperUse).subscribe();
      ListenerHandle.createReadableFor(this.fitToHeightProperty(), warnOnImproperUse).subscribe();
      Runnable updateLayout = () -> {
         this.requestLayout();
         this.requestParentLayout();
      };
      ListenerHandle.createReadableFor(this.hbarPolicyProperty(), updateLayout).subscribe();
      ListenerHandle.createReadableFor(this.vbarPolicyProperty(), updateLayout).subscribe();
      ListenerHandle.<Node, Boolean>createReadableFor(this.contentProperty(), node -> ((Parent)node).needsLayoutProperty(), needsLayout -> {
         if (Boolean.TRUE.equals(needsLayout)) {
            Platform.runLater(updateLayout);
         }
      }).readAndSubscribe();
      ListenerHandle.<Node>createReadableFor(this.contentProperty(), content -> {
         if (content != null) {
            content.addEventHandler(ScrollEvent.SCROLL, this.scrollEventHandler);
            BdListenerUtils.onceValueChanged(this.contentProperty(), () -> content.addEventHandler(ScrollEvent.SCROLL, this.scrollEventHandler));
         }
      }).readAndSubscribe();
   }

   public BdScrollPane(Node contentNode) {
      this();
      this.setContent(contentNode);
   }

   public ScrollBar getScrollBar(Orientation orientation) throws BdScrollPane.LayoutException {
      for (Node node : this.lookupAll(".scroll-bar")) {
         if (node instanceof ScrollBar scrollBar && scrollBar.getParent() == this && scrollBar.getOrientation().equals(orientation)) {
            return scrollBar;
         }
      }

      throw new BdScrollPane.LayoutException("unable to extract scroll bar");
   }

   public ObjectExpression<ScrollBar> scrollBarProperty(Orientation orientation) {
      return this.scrollBarProperties.computeIfAbsent(orientation, key -> {
         final SimpleObjectProperty<ScrollBar> scrollBarProperty = new SimpleObjectProperty<>();
         this.scrollBarProperties.put(orientation, scrollBarProperty);
         Runnable setupScrollBarProperty = new Runnable() {
            @Override
            public void run() {
               try {
                  ScrollBar scrollBar = BdScrollPane.this.getScrollBar(orientation);
                  if (scrollBar != null) {
                     scrollBarProperty.set(scrollBar);
                     BdScrollPane.this.removePostLayoutAction(this);
                  }
               } catch (BdScrollPane.LayoutException layoutException) {
               }
            }
         };
         this.addPostLayoutAction(setupScrollBarProperty, ControlLayout.Frequency.ALWAYS);
         return scrollBarProperty;
      });
   }

   @Override
   public Orientation getContentBias() {
      return this.getContent() != null ? this.getContent().getContentBias() : null;
   }

   double clampSize(double min, double pref, double max) {
      return Math.max(min, Math.min(pref, max));
   }

   protected double computeWidth(@NotNull DoubleUnaryOperator contentWidthFunc, double forHeight) {
      double forContentHeight = forHeight != -1.0 ? forHeight - this.snappedTopInset() - this.snappedBottomInset() : forHeight;
      double contentWidth = contentWidthFunc.applyAsDouble(forContentHeight);
      return this.snappedLeftInset() + contentWidth + this.snappedRightInset();
   }

   protected double computeHeight(@NotNull DoubleUnaryOperator contentHeightFunc, double forWidth) {
      double forContentWidth = forWidth != -1.0 ? forWidth - this.snappedLeftInset() - this.snappedRightInset() : forWidth;
      double contentHeight = contentHeightFunc.applyAsDouble(forContentWidth);
      return this.snappedTopInset() + contentHeight + this.snappedBottomInset();
   }

   public double computeMinWidth(double forHeight, ScrollBarPolicy hbarPolicy) {
      return this.getContent() != null && hbarPolicy == ScrollBarPolicy.NEVER ? this.computeWidth(this.getContent()::minWidth, forHeight) : 36.0;
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      return this.computeMinWidth(forHeight, this.getHbarPolicy());
   }

   public double computeMinHeight(double forWidth, ScrollBarPolicy vbarPolicy) {
      return this.getContent() != null && vbarPolicy == ScrollBarPolicy.NEVER ? this.computeHeight(this.getContent()::minHeight, forWidth) : 36.0;
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      return this.computeMinHeight(forWidth, this.getVbarPolicy());
   }

   @Override
   protected double computePrefWidth(double forHeight) {
      double prefWidth = 36.0;
      if (this.getContent() != null) {
         double minWidth = this.computeWidth(this.getContent()::minWidth, forHeight);
         prefWidth = this.computeWidth(this.getContent()::prefWidth, forHeight);
         double maxWidth = this.computeWidth(this.getContent()::maxWidth, forHeight);
         prefWidth = this.clampSize(minWidth, prefWidth, maxWidth);
      }

      return prefWidth;
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      double prefHeight = 36.0;
      if (this.getContent() != null) {
         double minHeight = this.computeHeight(this.getContent()::minHeight, forWidth);
         prefHeight = this.computeHeight(this.getContent()::prefHeight, forWidth);
         double maxHeight = this.computeHeight(this.getContent()::maxHeight, forWidth);
         prefHeight = this.clampSize(minHeight, prefHeight, maxHeight);
      }

      return prefHeight;
   }

   @Override
   protected double computeMaxWidth(double forHeight) {
      return this.getContent() != null ? this.computeWidth(this.getContent()::maxWidth, forHeight) : Double.MAX_VALUE;
   }

   @Override
   protected double computeMaxHeight(double forWidth) {
      return this.getContent() != null ? this.computeHeight(this.getContent()::maxHeight, forWidth) : Double.MAX_VALUE;
   }

   @Override
   protected void layoutChildren() {
      super.layoutChildren();
      this.layoutData.performPostLayoutChildren();
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }

   public static class LayoutException extends Exception {
      private static final long serialVersionUID = -2748740094961673390L;

      private LayoutException(String message) {
         super(message);
      }
   }
}
