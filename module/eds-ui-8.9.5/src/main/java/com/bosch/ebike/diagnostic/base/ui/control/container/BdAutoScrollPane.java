package com.bosch.ebike.diagnostic.base.ui.control.container;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.List;
import java.util.function.Function;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.HPos;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.layout.Region;
import org.jetbrains.annotations.NotNull;

public class BdAutoScrollPane extends Region {
   private static final StyleablePropertyFactory<BdAutoScrollPane> propertyFactory = new StyleablePropertyFactory<>(Region.getClassCssMetaData());
   protected static final Pos DEFAULT_ALIGNMENT = Pos.CENTER;
   private static final CssMetaData<BdAutoScrollPane, Pos> alignmentCssMetaData = propertyFactory.createEnumCssMetaData(
      Pos.class, "-fx-alignment", s -> s.alignmentProperty
   );
   private final StyleableObjectProperty<Pos> alignmentProperty = new SimpleStyleableObjectProperty<>(
      alignmentCssMetaData, this, "alignmentProperty", DEFAULT_ALIGNMENT
   );
   protected final ObjectProperty<Node> contentProperty = new SimpleObjectProperty<>();
   private final BdStackPane sizeWrapper = new BdStackPane();
   private final BdScrollPane scrollPane = new BdScrollPane();
   protected DoubleProperty explicitWidthProperty = new SimpleDoubleProperty(-1.0);
   protected DoubleProperty explicitHeightProperty = new SimpleDoubleProperty(-1.0);

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public final StyleableObjectProperty<Pos> alignmentProperty() {
      return this.alignmentProperty;
   }

   public final void setAlignment(Pos alignment) {
      this.alignmentProperty.set(alignment);
   }

   public final Pos getAlignment() {
      return this.alignmentProperty.get();
   }

   public ObjectProperty<Node> contentProperty() {
      return this.contentProperty;
   }

   public BdAutoScrollPane() {
      this.scrollPane.setContent(this.sizeWrapper);
      this.getChildren().add(this.scrollPane);
      ListenerHandle.<Node>createFor(this.contentProperty, (obs, prev, curr) -> {
         if (prev != null) {
            this.sizeWrapper.getChildren().remove(prev);
         }

         if (curr != null) {
            this.sizeWrapper.getChildren().add(curr);
         }
      }).subscribe();
      Runnable updateLayout = () -> {
         this.requestLayout();
         this.requestParentLayout();
      };
      ListenerHandle.<Number>createReadableFor(this.explicitWidthProperty, explicitWidth -> {
         this.sizeWrapper.setPrefWidth((Double)explicitWidth != -1.0 ? this.viewport2ChildWidth((Double)explicitWidth) : (Double)explicitWidth);
         updateLayout.run();
      }).subscribe();
      ListenerHandle.<Number>createReadableFor(this.explicitHeightProperty, explicitHeight -> {
         this.sizeWrapper.setPrefHeight((Double)explicitHeight != -1.0 ? this.viewport2ChildHeight((Double)explicitHeight) : (Double)explicitHeight);
         updateLayout.run();
      }).subscribe();
   }

   public BdAutoScrollPane(Node content) {
      this();
      this.contentProperty().set(content);
   }

   @Override
   public Orientation getContentBias() {
      return this.scrollPane.getContentBias();
   }

   public DoubleProperty explicitWidthProperty() {
      return this.explicitWidthProperty;
   }

   public DoubleProperty explicitHeightProperty() {
      return this.explicitHeightProperty;
   }

   protected double getHorInsets() {
      return this.snappedLeftInset() + this.snappedRightInset();
   }

   protected double getVerInsets() {
      return this.snappedTopInset() + this.snappedBottomInset();
   }

   protected double child2ViewportWidth(double childWidth) {
      return childWidth != -1.0 ? childWidth + this.getHorInsets() + 14.0 : childWidth;
   }

   protected double viewport2ChildWidth(double vpWidth) {
      return vpWidth != -1.0 ? vpWidth - this.getHorInsets() - 14.0 : vpWidth;
   }

   protected double child2ViewportHeight(double childHeight) {
      return childHeight != -1.0 ? childHeight + this.getVerInsets() + 14.0 : childHeight;
   }

   protected double viewport2ChildHeight(double vpHeight) {
      return vpHeight != -1.0 ? vpHeight - this.getVerInsets() - 14.0 : vpHeight;
   }

   protected double computeViewportWidth(@NotNull Function<Double, Double> childWidthFunc, double forViewportHeight) {
      return this.child2ViewportWidth(childWidthFunc.apply(this.viewport2ChildHeight(forViewportHeight)));
   }

   protected double computeViewportHeight(@NotNull Function<Double, Double> childHeightFunc, double forViewportWidth) {
      return this.child2ViewportHeight(childHeightFunc.apply(this.viewport2ChildWidth(forViewportWidth)));
   }

   @Override
   public double computeMinWidth(double forHeight) {
      return this.computeViewportWidth(this.scrollPane::minWidth, forHeight);
   }

   @Override
   public double computeMinHeight(double forWidth) {
      return this.computeViewportHeight(this.scrollPane::minHeight, forWidth);
   }

   @Override
   public double computePrefWidth(double forHeight) {
      return this.computeViewportWidth(this.scrollPane::prefWidth, forHeight);
   }

   @Override
   public double computePrefHeight(double forWidth) {
      return this.computeViewportHeight(this.scrollPane::prefHeight, forWidth);
   }

   @Override
   public double computeMaxWidth(double forHeight) {
      return this.computeViewportWidth(this.scrollPane::maxWidth, forHeight);
   }

   @Override
   public double computeMaxHeight(double forWidth) {
      return this.computeViewportHeight(this.scrollPane::maxHeight, forWidth);
   }

   @Override
   protected void layoutChildren() {
      this.scrollPane.setFitToWidth(this.getContentBias() == Orientation.HORIZONTAL);
      this.scrollPane.setFitToHeight(this.getContentBias() == Orientation.VERTICAL);
      double viewportWidth = 0.0;
      double viewportHeight = 0.0;
      double width = this.widthProperty().get();
      double height = this.heightProperty().get();
      if (this.getContentBias() != Orientation.VERTICAL) {
         double minWidth = this.computeMinWidth(-1.0);
         double prefWidth = this.computePrefWidth(-1.0);
         double maxWidth = this.computeMaxWidth(-1.0);
         viewportWidth = Math.min(prefWidth, maxWidth);
         viewportWidth = Math.max(minWidth, viewportWidth);
         viewportWidth = Math.min(viewportWidth, width);
      }

      if (this.getContentBias() != Orientation.HORIZONTAL) {
         double minHeight = this.computeMinHeight(-1.0);
         double prefHeight = this.computePrefHeight(-1.0);
         double maxHeight = this.computeMaxHeight(-1.0);
         viewportHeight = Math.min(prefHeight, maxHeight);
         viewportHeight = Math.max(minHeight, prefHeight);
         viewportHeight = Math.min(prefHeight, height);
      }

      if (this.getContentBias() == Orientation.VERTICAL) {
         double minWidth = this.computeMinWidth(viewportHeight);
         double prefWidth = this.computePrefWidth(viewportHeight);
         double maxWidth = this.computeMaxWidth(viewportHeight);
         viewportWidth = Math.min(prefWidth, maxWidth);
         viewportWidth = Math.max(minWidth, viewportWidth);
         viewportWidth = Math.min(viewportWidth, width);
      }

      if (this.getContentBias() == Orientation.HORIZONTAL) {
         double minHeight = this.computeMinHeight(viewportWidth);
         double prefHeight = this.computePrefHeight(viewportWidth);
         double maxHeight = this.computeMaxHeight(viewportWidth);
         viewportHeight = Math.min(prefHeight, maxHeight);
         viewportHeight = Math.max(minHeight, prefHeight);
         viewportHeight = Math.min(prefHeight, height);
      }

      double childHeight = this.viewport2ChildHeight(viewportHeight);
      double minChildWidth = this.scrollPane.computeMinWidth(childHeight, ScrollBarPolicy.NEVER);
      double minViewportWidth = this.child2ViewportWidth(minChildWidth);
      boolean needsHorScrollBar = viewportWidth < minViewportWidth;
      double childWidth = this.viewport2ChildWidth(viewportWidth);
      double minChildHeight = this.scrollPane.computeMinHeight(childWidth, ScrollBarPolicy.NEVER);
      double minViewportHeight = this.child2ViewportHeight(minChildHeight);
      boolean needsVerScrollBar = viewportHeight < minViewportHeight;
      if (needsVerScrollBar) {
         childWidth = viewportWidth;
      }

      if (needsHorScrollBar) {
         childHeight = viewportHeight;
      }

      double left;
      if (this.getAlignment().getHpos() == HPos.LEFT) {
         left = this.snappedLeftInset() + (viewportWidth - childWidth) * 0.5;
      } else if (this.getAlignment().getHpos() == HPos.CENTER) {
         left = (width - childWidth) * 0.5;
      } else {
         left = width - this.snappedRightInset() - (viewportWidth + childWidth) * 0.5;
      }

      double top;
      if (this.getAlignment().getVpos() == VPos.TOP) {
         top = this.snappedTopInset() + (viewportHeight - childHeight) * 0.5;
      } else if (this.getAlignment().getVpos() == VPos.CENTER) {
         top = (height - childHeight) * 0.5;
      } else {
         top = height - this.snappedBottomInset() - (viewportHeight + childHeight) * 0.5;
      }

      this.scrollPane.resizeRelocate(left, top, childWidth, childHeight);
      this.scrollPane.layout();
   }
}
