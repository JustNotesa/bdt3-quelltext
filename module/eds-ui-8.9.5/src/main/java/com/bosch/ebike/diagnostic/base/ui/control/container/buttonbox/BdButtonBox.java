package com.bosch.ebike.diagnostic.base.ui.control.container.buttonbox;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.List;
import java.util.function.BiFunction;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

public class BdButtonBox extends Pane implements ControlBaseImpl {
   private final ControlBaseBehavior baseBehavior;
   private static final StyleablePropertyFactory<BdButtonBox> propertyFactory = new StyleablePropertyFactory<>(Pane.getClassCssMetaData());
   private static final CssMetaData<BdButtonBox, Number> minSpacingCssMetaData = propertyFactory.createSizeCssMetaData(
      "-bd-min-spacing", s -> s.minSpacingProperty
   );
   private final StyleableDoubleProperty minSpacingProperty = new SimpleStyleableDoubleProperty(minSpacingCssMetaData, this, "minSpacingProperty", 0.0);
   private static final CssMetaData<BdButtonBox, Number> minChildWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-bd-min-child-width", s -> s.minChildWidthProperty
   );
   private final StyleableDoubleProperty minChildWidthProperty = new SimpleStyleableDoubleProperty(minChildWidthCssMetaData, this, "minChildWidthProperty", 0.0);

   @Override
   public ControlBase getBaseImpl() {
      return this.baseBehavior;
   }

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public final StyleableDoubleProperty minSpacingProperty() {
      return this.minSpacingProperty;
   }

   public final void setMinSpacing(double value) {
      this.minSpacingProperty.set(value);
   }

   public final double getMinSpacing() {
      return this.minSpacingProperty.get();
   }

   public final StyleableDoubleProperty minChildWidthProperty() {
      return this.minChildWidthProperty;
   }

   public final void setMinChildWidth(double value) {
      this.minChildWidthProperty.set(value);
   }

   public final double getMinChildWidth() {
      return this.minChildWidthProperty.get();
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   public BdButtonBox() {
      this.getStyleClass().add("bd-button-box");
      this.baseBehavior = new ControlBaseBehavior(this);
      ListenerHandle.createReadableFor(this.minSpacingProperty, this::requestLayout).readAndSubscribe();
      ListenerHandle.createReadableFor(this.minChildWidthProperty, this::requestLayout).readAndSubscribe();
   }

   public BdButtonBox(BdButton... buttons) {
      this();
      this.getChildren().addAll(buttons);
   }

   protected double computeWidth(BiFunction<Node, Double, Double> widthEvaluation, double forHeight) {
      double width = this.snapSpaceX(this.getInsets().getLeft()) + this.snapSpaceX(this.getInsets().getRight());
      if (!this.getManagedChildren().isEmpty()) {
         double forChildHeight = forHeight - this.snapSpaceY(this.getInsets().getTop()) - this.snapSpaceY(this.getInsets().getBottom());
         double maxEvaluatedChildWidth = this.getMinChildWidth();

         for (Node child : this.getManagedChildren()) {
            maxEvaluatedChildWidth = Math.max(maxEvaluatedChildWidth, widthEvaluation.apply(child, forChildHeight));
         }

         double spacing = this.snapSpaceX(this.getMinSpacing());
         width += (this.snapSpaceX(maxEvaluatedChildWidth) + spacing) * this.getManagedChildren().size() - spacing;
      }

      return width;
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      return this.computeWidth((node, forChildHeight) -> node.minWidth(forChildHeight), forHeight);
   }

   @Override
   protected double computePrefWidth(double forHeight) {
      return this.computeWidth((node, forChildHeight) -> node.prefWidth(forChildHeight), forHeight);
   }

   double evaluateChildWidth(double forWidth) {
      if (this.getManagedChildren().isEmpty()) {
         return 0.0;
      }

      double topInset = this.snapSpaceY(this.getInsets().getTop());
      double rightInset = this.snapSpaceX(this.getInsets().getRight());
      double bottomInset = this.snapSpaceY(this.getInsets().getBottom());
      double leftInset = this.snapSpaceX(this.getInsets().getLeft());
      double forChildHeight = Math.max(0.0, Math.floor(this.getHeight()) - topInset - bottomInset);
      double maxMinChildWidth = this.getMinChildWidth();
      double maxPrefChildWidth = this.getMinChildWidth();

      for (Node child : this.getManagedChildren()) {
         maxMinChildWidth = Math.max(maxMinChildWidth, child.minWidth(forChildHeight));
         maxPrefChildWidth = Math.max(maxPrefChildWidth, child.prefWidth(forChildHeight));
      }

      double maxChildrenAreaX = Math.floor(forWidth) - leftInset - rightInset;
      double minSpacingSum = this.snapSpaceX(this.getMinSpacing()) * Math.max(0, this.getManagedChildren().size() - 1);
      double maxChildWidth = (maxChildrenAreaX - minSpacingSum) / this.getManagedChildren().size();
      return Math.max(maxMinChildWidth, Math.min(maxPrefChildWidth, maxChildWidth));
   }

   double evaluateSpacing(double forWidth, double forChildWidth) {
      if (this.getManagedChildren().size() < 2) {
         return 0.0;
      }

      double leftInset = this.snapSpaceX(this.getInsets().getLeft());
      double rightInset = this.snapSpaceX(this.getInsets().getRight());
      double availableSpace = Math.floor(forWidth) - leftInset - rightInset - forChildWidth * this.getManagedChildren().size();
      return Math.max(this.getMinSpacing(), availableSpace / (this.getManagedChildren().size() - 1));
   }

   protected double computeHeight(BiFunction<Node, Double, Double> heightEvaluation, double forWidth) {
      double forChildWidth = this.evaluateChildWidth(forWidth);
      double maxChildHeight = 0.0;

      for (Node child : this.getManagedChildren()) {
         maxChildHeight = Math.max(maxChildHeight, heightEvaluation.apply(child, forChildWidth));
      }

      return this.snapSpaceY(this.getInsets().getTop()) + maxChildHeight + this.snapSpaceY(this.getInsets().getBottom());
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      return this.computeHeight((child, forChildWidth) -> child.minHeight(forChildWidth), forWidth);
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      return this.computeHeight((child, forChildWidth) -> child.prefHeight(forChildWidth), forWidth);
   }

   @Override
   protected void layoutChildren() {
      if (!this.getManagedChildren().isEmpty()) {
         double topInset = this.snapSpaceY(this.getInsets().getTop());
         double leftInset = this.snapSpaceX(this.getInsets().getLeft());
         double rightInset = this.snapSpaceX(this.getInsets().getRight());
         double childrenAreaX = this.getWidth() - leftInset - rightInset;
         double childWidth = this.evaluateChildWidth(this.getWidth());
         double childHeight = this.<Node>getManagedChildren().stream().mapToDouble(childx -> childx.minHeight(childWidth)).max().orElse(0.0);
         double spacing = this.evaluateSpacing(this.getWidth(), childWidth);
         double x = leftInset;
         if (1 == this.getManagedChildren().size()) {
            x += (childrenAreaX - childWidth) * 0.5;
         }

         for (Node child : this.getManagedChildren()) {
            child.resizeRelocate(x, topInset, childWidth, childHeight);
            x += childWidth + spacing;
         }
      }
   }
}
