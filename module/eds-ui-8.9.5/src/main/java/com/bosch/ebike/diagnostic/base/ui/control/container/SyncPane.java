package com.bosch.ebike.diagnostic.base.ui.control.container;

import java.util.List;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableDoubleProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableDoubleProperty;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

public class SyncPane extends Pane {
   private static final StyleablePropertyFactory<SyncPane> propertyFactory = new StyleablePropertyFactory<>(Pane.getClassCssMetaData());
   protected static final Pos DEFAULT_ALIGNMENT = Pos.TOP_LEFT;
   private static final CssMetaData<SyncPane, Pos> alignmentCssMetaData = propertyFactory.createEnumCssMetaData(
      Pos.class, "-fx-alignment", s -> s.alignmentProperty
   );
   private final StyleableObjectProperty<Pos> alignmentProperty = new SimpleStyleableObjectProperty<>(
      alignmentCssMetaData, this, "alignmentProperty", DEFAULT_ALIGNMENT
   );
   protected static final Orientation DEFAULT_ORIENTATION = Orientation.HORIZONTAL;
   private static final CssMetaData<SyncPane, Orientation> orientationCssMetaData = propertyFactory.createEnumCssMetaData(
      Orientation.class, "-fx-orientation", s -> s.orientationProperty
   );
   private final StyleableObjectProperty<Orientation> orientationProperty = new SimpleStyleableObjectProperty<>(
      orientationCssMetaData, this, "orientationProperty", DEFAULT_ORIENTATION
   );
   protected static final SyncPane.WrappingConcept DEFAULT_WRAPPING_CONCEPT = SyncPane.WrappingConcept.FLOW;
   private static final CssMetaData<SyncPane, SyncPane.WrappingConcept> wrappingConceptCssMetaData = propertyFactory.createEnumCssMetaData(
      SyncPane.WrappingConcept.class, "-fx-wrapping-concept", s -> s.wrappingConceptProperty
   );
   private final StyleableObjectProperty<SyncPane.WrappingConcept> wrappingConceptProperty = new SimpleStyleableObjectProperty<>(
      wrappingConceptCssMetaData, this, "wrappingConceptProperty", DEFAULT_WRAPPING_CONCEPT
   );
   protected static final SyncPane.ResizeConcept DEFAULT_RESIZE_CONCEPT = SyncPane.ResizeConcept.RAMPING;
   private static final CssMetaData<SyncPane, SyncPane.ResizeConcept> resizeConceptCssMetaData = propertyFactory.createEnumCssMetaData(
      SyncPane.ResizeConcept.class, "-fx-resize-concept", s -> s.resizeConceptProperty
   );
   private final StyleableObjectProperty<SyncPane.ResizeConcept> resizeConceptProperty = new SimpleStyleableObjectProperty<>(
      resizeConceptCssMetaData, this, "resizeConceptProperty", DEFAULT_RESIZE_CONCEPT
   );
   protected static final double DEFAULT_HGAP = 0.0;
   private static final CssMetaData<SyncPane, Number> hgapCssMetaData = propertyFactory.createSizeCssMetaData("-fx-hgap", s -> s.hgapProperty);
   private final StyleableDoubleProperty hgapProperty = new SimpleStyleableDoubleProperty(hgapCssMetaData, this, "hgapProperty", 0.0);
   protected static final double DEFAULT_VGAP = 0.0;
   private static final CssMetaData<SyncPane, Number> vgapCssMetaData = propertyFactory.createSizeCssMetaData("-fx-vgap", s -> s.vgapProperty);
   private final StyleableDoubleProperty vgapProperty = new SimpleStyleableDoubleProperty(vgapCssMetaData, this, "vgapProperty", 0.0);
   protected static final double DEFAULT_CHILD_MIN_WIDTH = -1.0;
   private static final CssMetaData<SyncPane, Number> childMinWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-child-min-width", s -> s.childMinWidthProperty
   );
   private final StyleableDoubleProperty childMinWidthProperty = new SimpleStyleableDoubleProperty(
      childMinWidthCssMetaData, this, "childMinWidthProperty", -1.0
   );
   protected static final double DEFAULT_CHILD_MIN_HEIGHT = -1.0;
   private static final CssMetaData<SyncPane, Number> childMinHeightCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-child-min-height", s -> s.childMinHeightProperty
   );
   private final StyleableDoubleProperty childMinHeightProperty = new SimpleStyleableDoubleProperty(
      childMinHeightCssMetaData, this, "childMinHeightProperty", -1.0
   );
   protected static final double DEFAULT_CHILD_MAX_WIDTH = -1.0;
   private static final CssMetaData<SyncPane, Number> childMaxWidthCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-child-max-width", s -> s.childMaxWidthProperty
   );
   private final StyleableDoubleProperty childMaxWidthProperty = new SimpleStyleableDoubleProperty(
      childMaxWidthCssMetaData, this, "childMaxWidthProperty", -1.0
   );
   protected static final double DEFAULT_CHILD_MAX_HEIGHT = -1.0;
   private static final CssMetaData<SyncPane, Number> childMaxHeightCssMetaData = propertyFactory.createSizeCssMetaData(
      "-fx-child-max-height", s -> s.childMaxHeightProperty
   );
   private final StyleableDoubleProperty childMaxHeightProperty = new SimpleStyleableDoubleProperty(
      childMaxHeightCssMetaData, this, "childMaxHeightProperty", -1.0
   );

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public SyncPane() {
      this.alignmentProperty().addListener(c -> this.requestLayout());
      this.orientationProperty().addListener(c -> this.requestLayout());
      this.wrappingConceptProperty().addListener(c -> this.requestLayout());
      this.hgapProperty().addListener(c -> this.requestLayout());
      this.vgapProperty().addListener(c -> this.requestLayout());
      this.childMinWidthProperty().addListener(c -> this.requestLayout());
      this.childMinHeightProperty().addListener(c -> this.requestLayout());
      this.childMaxWidthProperty().addListener(c -> this.requestLayout());
      this.childMaxHeightProperty().addListener(c -> this.requestLayout());
   }

   public final StyleableObjectProperty<Pos> alignmentProperty() {
      return this.alignmentProperty;
   }

   public final Pos getAlignment() {
      return this.alignmentProperty.get();
   }

   public final void setAlignment(Pos alignment) {
      this.alignmentProperty.set(alignment);
   }

   public final StyleableObjectProperty<Orientation> orientationProperty() {
      return this.orientationProperty;
   }

   public final Orientation getOrientation() {
      return this.orientationProperty.get();
   }

   public final void setOrientation(Orientation orient) {
      this.orientationProperty.set(orient);
   }

   public final StyleableObjectProperty<SyncPane.WrappingConcept> wrappingConceptProperty() {
      return this.wrappingConceptProperty;
   }

   public final SyncPane.WrappingConcept getWrappingConcept() {
      return this.wrappingConceptProperty.get();
   }

   public final void setWrappingConcept(SyncPane.WrappingConcept wrappingConcept) {
      this.wrappingConceptProperty.set(wrappingConcept);
   }

   public final StyleableObjectProperty<SyncPane.ResizeConcept> resizeConceptProperty() {
      return this.resizeConceptProperty;
   }

   public final SyncPane.ResizeConcept getResizeConcept() {
      return this.resizeConceptProperty.get();
   }

   public final void setResizeConcept(SyncPane.ResizeConcept resizeConcept) {
      this.resizeConceptProperty.set(resizeConcept);
   }

   public final StyleableDoubleProperty hgapProperty() {
      return this.hgapProperty;
   }

   public final double getHgap() {
      return this.hgapProperty.get();
   }

   public final void setHgap(double hgap) {
      this.hgapProperty.set(hgap);
   }

   public final StyleableDoubleProperty vgapProperty() {
      return this.vgapProperty;
   }

   public final double getVgap() {
      return this.vgapProperty.get();
   }

   public final void setVgap(double vgap) {
      this.vgapProperty.set(vgap);
   }

   public final StyleableDoubleProperty childMinWidthProperty() {
      return this.childMinWidthProperty;
   }

   public final double getChildMinWidth() {
      return this.childMinWidthProperty.get();
   }

   public final void setChildMinWidth(double childMinWidth) {
      this.childMinWidthProperty.set(childMinWidth);
   }

   public final StyleableDoubleProperty childMinHeightProperty() {
      return this.childMinHeightProperty;
   }

   public final double getChildMinHeight() {
      return this.childMinHeightProperty.get();
   }

   public final void setChildMinHeight(double childMinHeight) {
      this.childMinHeightProperty.set(childMinHeight);
   }

   public final StyleableDoubleProperty childMaxWidthProperty() {
      return this.childMaxWidthProperty;
   }

   public final double getChildMaxWidth() {
      return this.childMaxWidthProperty.get();
   }

   public final void setChildMaxWidth(double childMaxWidth) {
      this.childMaxWidthProperty.set(childMaxWidth);
   }

   public final StyleableDoubleProperty childMaxHeightProperty() {
      return this.childMaxHeightProperty;
   }

   public final double getChildMaxHeight() {
      return this.childMaxHeightProperty.get();
   }

   public final void setChildMaxHeight(double childMaxHeight) {
      this.childMaxHeightProperty.set(childMaxHeight);
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      double minChildWidth = this.computeMinChildWidth(forHeight);
      return this.snappedLeftInset() + minChildWidth + this.snappedRightInset();
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      SyncPane.LayoutData data = this.estimateLayoutData(forWidth);
      if (null != data) {
         return data.minHeight;
      } else {
         return -1.0 != this.getChildMinHeight() ? this.getChildMinHeight() : 0.0;
      }
   }

   protected double computeMinChildWidth(double forChildHeight) {
      double minChildWidth = this.getChildMinWidth();

      for (Node childNode : this.getChildren()) {
         double childMinWidth = childNode.minWidth(forChildHeight);
         if (-1.0 != minChildWidth) {
            minChildWidth = Math.max(minChildWidth, childMinWidth);
         } else {
            minChildWidth = childMinWidth;
         }
      }

      return -1.0 != minChildWidth ? minChildWidth : 0.0;
   }

   protected double computeMaxChildWidth(double forChildHeight) {
      double maxChildWidth = this.getChildMaxWidth();

      for (Node childNode : this.getChildren()) {
         double childMaxWidth = childNode.maxWidth(forChildHeight);
         if (-1.0 != maxChildWidth) {
            maxChildWidth = Math.min(maxChildWidth, childMaxWidth);
         } else {
            maxChildWidth = childMaxWidth;
         }
      }

      return -1.0 != maxChildWidth ? maxChildWidth : 0.0;
   }

   protected double computeMinChildHeight(double forChildWidth) {
      double minChildHeight = this.getChildMinHeight();

      for (Node childNode : this.getChildren()) {
         double childMinHeight = childNode.minHeight(forChildWidth);
         if (-1.0 != minChildHeight) {
            minChildHeight = Math.max(minChildHeight, childMinHeight);
         } else {
            minChildHeight = childMinHeight;
         }
      }

      return -1.0 != minChildHeight ? minChildHeight : 0.0;
   }

   protected double computeMaxChildHeight(double forChildWidth) {
      Double maxChildHeight = this.getChildMaxHeight();

      for (Node childNode : this.getChildren()) {
         double childMaxHeight = childNode.maxHeight(forChildWidth);
         if (-1.0 != maxChildHeight) {
            maxChildHeight = Math.min(maxChildHeight, childMaxHeight);
         } else {
            maxChildHeight = childMaxHeight;
         }
      }

      return -1.0 != maxChildHeight ? maxChildHeight : 0.0;
   }

   protected void synchronizeChildren() {
   }

   @Override
   protected void layoutChildren() {
      SyncPane.LayoutData data = this.estimateLayoutData(this.getWidth());
      this.layoutChildren(data);
   }

   protected SyncPane.LayoutData estimateLayoutData(double forWidth) {
      List<Node> managedChildren = this.getManagedChildren();
      int children = managedChildren == null ? 0 : this.getManagedChildren().size();
      if (0 == children) {
         return null;
      }

      this.synchronizeChildren();
      double hgap = this.getHgap();
      double vgap = this.getVgap();
      double minChildWidth = this.computeMinChildWidth(-1.0);
      double maxChildWidth = this.computeMaxChildWidth(-1.0);
      double childWidth = Math.max(minChildWidth, maxChildWidth);
      double minChildHeight = this.computeMinChildHeight(childWidth);
      double maxChildHeight = this.computeMaxChildHeight(childWidth);
      double childHeight = Math.max(minChildHeight, maxChildHeight);
      double contentWidth = forWidth - this.snappedLeftInset() - this.snappedRightInset();
      SyncPane.LayoutData data = new SyncPane.LayoutData();
      SyncPane.WrappingConcept currWrappingConcept = this.wrappingConceptProperty.get();
      this.calculateWrappingConceptCompact(children, data, currWrappingConcept);
      this.calculateWrappingConceptUniform(children, data, currWrappingConcept);
      if (SyncPane.WrappingConcept.COMPACT == currWrappingConcept || SyncPane.WrappingConcept.UNIFORM == currWrappingConcept) {
         double fittingChildWidth = (contentWidth + hgap) / data.cols - hgap;
         if (fittingChildWidth < childWidth) {
            if (minChildWidth <= fittingChildWidth) {
               childWidth = this.calculateChildWithBasedOnResizeConcept(minChildWidth, childWidth, fittingChildWidth);
            } else {
               currWrappingConcept = SyncPane.WrappingConcept.FLOW;
            }
         }
      }

      if (SyncPane.WrappingConcept.FLOW == currWrappingConcept) {
         int uncroppedCols = (int)Math.floor((contentWidth + hgap) / (minChildWidth + hgap));
         data.cols = Math.max(1, Math.min(children, uncroppedCols));
         data.rows = (int)Math.ceil((double)children / data.cols);
         double fittingChildWidth = (contentWidth + hgap) / data.cols - hgap;
         childWidth = Math.max(minChildWidth, Math.min(fittingChildWidth, maxChildWidth));
      }

      data.minWidth = this.snappedLeftInset() + minChildWidth + this.snappedRightInset();
      data.minHeight = this.snappedTopInset() + (data.rows * (minChildHeight + vgap) - vgap) + this.snappedBottomInset();
      data.childWidth = childWidth;
      data.minChildHeight = minChildHeight;
      data.maxChildHeight = childHeight;
      data.hgap = hgap;
      data.vgap = vgap;
      return data;
   }

   private double calculateChildWithBasedOnResizeConcept(double minChildWidth, double childWidth, double fittingChildWidth) {
      if (SyncPane.ResizeConcept.RAMPING == this.getResizeConcept()) {
         childWidth = fittingChildWidth;
      } else if (SyncPane.ResizeConcept.TOGGLE == this.getResizeConcept()) {
         childWidth = minChildWidth;
      }

      return childWidth;
   }

   private void calculateWrappingConceptUniform(int children, SyncPane.LayoutData data, SyncPane.WrappingConcept currWrappingConcept) {
      if (SyncPane.WrappingConcept.UNIFORM == currWrappingConcept) {
         data.cols = (int)Math.ceil(Math.sqrt(children));
         data.rows = (int)Math.ceil((double)children / data.cols);
      }
   }

   private void calculateWrappingConceptCompact(int children, SyncPane.LayoutData data, SyncPane.WrappingConcept currWrappingConcept) {
      if (SyncPane.WrappingConcept.COMPACT == currWrappingConcept) {
         data.rows = (int)Math.floor(Math.sqrt(children));
         data.cols = (int)Math.ceil((double)children / data.rows);
      }
   }

   protected void layoutChildren(SyncPane.LayoutData data) {
      if (null != data) {
         this.setMinWidth(data.minWidth);
         this.setMinHeight(data.minHeight);
         double contentWidth = this.getWidth() - this.snappedLeftInset() - this.snappedRightInset();
         double contentHeight = this.getHeight() - this.snappedTopInset() - this.snappedBottomInset();
         double childHeight = data.maxChildHeight;
         double fittingChildHeight = (contentHeight + data.vgap) / data.rows - data.vgap;
         if (fittingChildHeight < data.maxChildHeight) {
            childHeight = this.calculateChildWithBasedOnResizeConcept(data.minChildHeight, childHeight, Math.max(data.minChildHeight, fittingChildHeight));
         }

         double w = data.cols * (data.childWidth + data.hgap) - data.hgap;
         double h = data.rows * (childHeight + data.vgap) - data.vgap;
         double x = this.snappedLeftInset();
         switch (this.getAlignment().getHpos()) {
            case CENTER:
               x = this.snappedLeftInset() + (contentWidth - w) * 0.5;
               break;
            case RIGHT:
               x = this.getWidth() - this.snappedRightInset() - w;
         }

         double y = this.snappedTopInset();
         switch (this.getAlignment().getVpos()) {
            case CENTER:
               y = this.snappedTopInset() + Math.max(0.0, contentHeight - h) * 0.5;
               break;
            case BOTTOM:
               y = this.getHeight() - this.snappedTopInset() - h;
         }

         int currCol = 0;
         double posX = x;
         double posY = y;
         double stepX = data.childWidth + data.hgap;
         double stepY = childHeight + data.vgap;

         for (Node currChild : this.getManagedChildren()) {
            currChild.resizeRelocate(posX, posY, data.childWidth, childHeight);
            posX += stepX;
            if (++currCol == data.cols) {
               currCol = 0;
               posX = x;
               posY += stepY;
            }
         }
      }
   }

   static final class LayoutData {
      int cols = 0;
      int rows = 0;
      double minWidth = 0.0;
      double minHeight = 0.0;
      double childWidth = 0.0;
      double minChildHeight = 0.0;
      double maxChildHeight = 0.0;
      double hgap = 0.0;
      double vgap = 0.0;
   }

   public enum ResizeConcept {
      RAMPING,
      TOGGLE;
   }

   public enum WrappingConcept {
      FLOW,
      UNIFORM,
      COMPACT;
   }
}
