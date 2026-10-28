package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.Region;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdPopup<T> implements Comparable<BdPopup<?>> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdPopup.class);
   private static final AtomicInteger idGenerator = new AtomicInteger();
   private final int id;
   private final LongProperty timestampProperty = new SimpleLongProperty(0L);
   private final int context;
   private final int priority;
   private Consumer<T> onDone;
   private Parent rootView;
   private final DoubleProperty prefWidthProperty = new SimpleDoubleProperty();
   private final DoubleProperty prefHeightProperty = new SimpleDoubleProperty();
   private final ObjectProperty<Pos> alignmentProperty = new SimpleObjectProperty<>(Pos.CENTER);
   private final BooleanProperty fullScreenProperty = new SimpleBooleanProperty(false);
   private boolean isDarkenAndBlurEffectVisible = true;
   private BdPopupManager popupManager;
   private String name = null;
   private final ObjectProperty<Node> initialFocusedNode = new SimpleObjectProperty<>();

   int getId() {
      return this.id;
   }

   protected LongProperty timestampProperty() {
      return this.timestampProperty;
   }

   protected long getTimestamp() {
      return this.timestampProperty.get();
   }

   protected void updateTimestamp() {
      this.timestampProperty.set(System.currentTimeMillis());
   }

   public int getContext() {
      return this.context;
   }

   public int getPriority() {
      return this.priority;
   }

   public Parent getRootView() {
      return this.rootView;
   }

   public DoubleProperty prefWidthProperty() {
      return this.prefWidthProperty;
   }

   public DoubleProperty prefHeightProperty() {
      return this.prefHeightProperty;
   }

   public double getPrefHeight() {
      return this.prefHeightProperty.get();
   }

   public double prefHeight(double forWidth) {
      double prefHeight = this.getPrefHeight();
      if (0.0 >= prefHeight) {
         prefHeight = Math.max(this.rootView.minHeight(forWidth), this.rootView.prefHeight(forWidth));
      }

      return prefHeight;
   }

   public ObjectProperty<Pos> alignmentProperty() {
      return this.alignmentProperty;
   }

   public void setAlignment(Pos pos) {
      this.alignmentProperty.set(pos);
   }

   public Pos getAlignment() {
      return this.alignmentProperty.get();
   }

   public BooleanProperty getFullScreenProperty() {
      return this.fullScreenProperty;
   }

   public void setDarkenAndBlurEffectVisible(boolean value) {
      this.isDarkenAndBlurEffectVisible = value;
   }

   public boolean isDarkenAndBlurEffectVisible() {
      return this.isDarkenAndBlurEffectVisible;
   }

   public void setPopupManager(BdPopupManager popupManager) {
      this.popupManager = popupManager;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   public BdPopup(int context, int priority, Consumer<T> onDone, Parent rootView, Pos alignment) {
      this.id = idGenerator.incrementAndGet();
      this.context = context;
      this.priority = priority;
      this.updateTimestamp();
      this.setOnDone(onDone);
      if (rootView != null) {
         this.setRootView(rootView);
      }

      this.alignmentProperty.set(alignment);
   }

   public BdPopup(int context, int priority, Consumer<T> onDone, Parent rootView) {
      this(context, priority, onDone, rootView, Pos.CENTER);
   }

   public BdPopup(Parent rootView, int context, int priority) {
      this(context, priority, null, rootView, Pos.CENTER);
   }

   protected BdPopup(int context, int priority) {
      this(context, priority, null, null);
   }

   protected void setRootView(Parent rootView) {
      Objects.requireNonNull(rootView);
      this.rootView = rootView;
      if (rootView instanceof Region rootRegion) {
         this.prefWidthProperty.bind(rootRegion.prefWidthProperty());
         this.prefHeightProperty.bind(rootRegion.prefHeightProperty());
      }
   }

   public void setOnDone(Consumer<T> onDone) {
      this.onDone = onDone;
   }

   public Consumer<T> getOnDone() {
      return this.onDone;
   }

   public BdPopup<T> setPrefWidth(double prefWidth) {
      if (0.0 == prefWidth) {
         if (!this.prefWidthProperty.isBound() && this.rootView instanceof Region) {
            this.prefWidthProperty.bind(((Region)this.rootView).prefWidthProperty());
         }
      } else {
         if (this.prefWidthProperty.isBound()) {
            this.prefWidthProperty.unbind();
         }

         this.prefWidthProperty.set(prefWidth);
      }

      return this;
   }

   public BdPopup<T> setPrefHeight(double prefHeight) {
      if (0.0 == prefHeight) {
         if (!this.prefHeightProperty.isBound() && this.rootView instanceof Region) {
            this.prefHeightProperty.bind(((Region)this.rootView).prefHeightProperty());
         }
      } else {
         if (this.prefHeightProperty.isBound()) {
            this.prefHeightProperty.unbind();
         }

         this.prefHeightProperty.set(prefHeight);
      }

      return this;
   }

   public BdPopup<T> setPrefSize(double prefWidth, double prefHeight) {
      this.setPrefWidth(prefWidth);
      this.setPrefHeight(prefHeight);
      return this;
   }

   public void popupDone(T result) {
      if (this.popupManager != null) {
         LOGGER.trace("popupDone: calling hide popup (id {}) in the manager", this.getId());
         this.popupManager.hidePopup(this);
      } else {
         LOGGER.trace("popupDone: no manager defined, will not try to hide the popup with id {}", this.getId());
      }

      if (this.onDone != null) {
         LOGGER.trace("popupDone: informing listener");
         this.onDone.accept(result);
      }
   }

   public Node getInitialFocusedNode() {
      return this.initialFocusedNode.get();
   }

   public ObjectProperty<Node> initialFocusedNodeProperty() {
      return this.initialFocusedNode;
   }

   public void setInitialFocusedNode(Node initialFocusedNode) {
      this.initialFocusedNode.set(initialFocusedNode);
   }

   @Override
   public String toString() {
      String str = "Popup"
         + (this.getName() != null ? "\" " + this.getName() + "\"" : "")
         + " with id "
         + this.getId()
         + ", context "
         + this.getContext()
         + " and priority "
         + this.getPriority();
      if (this.getRootView() != null && this.getRootView().getId() != null && !this.getRootView().getId().isEmpty()) {
         str = str + " (with root view id " + this.getRootView().getId() + ")";
      } else if (this.getRootView() != null) {
         str = str + " (with root view (without id) " + this.getRootView().toString() + ")";
      }

      return str;
   }

   @Override
   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else {
         return !(obj instanceof BdPopup<?> popup) ? false : this.getId() == popup.getId();
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() + 31 * this.getId();
   }

   public int compareTo(BdPopup<?> currentPopup) {
      int comparison = Integer.compare(this.getContext(), currentPopup.getContext());
      if (comparison == 0) {
         comparison = Integer.compare(this.getPriority(), currentPopup.getPriority());
         if (comparison == 0) {
            return Long.compare(this.getTimestamp(), currentPopup.getTimestamp());
         }
      }

      return comparison;
   }
}
