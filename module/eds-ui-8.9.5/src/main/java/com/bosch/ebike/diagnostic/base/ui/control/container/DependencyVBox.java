package com.bosch.ebike.diagnostic.base.ui.control.container;

import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.Property;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.shape.HLineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.PathElement;
import javafx.scene.shape.VLineTo;

public class DependencyVBox extends VBox {
   private static final double DEFAULT_LINE_INDENT = 10.0;
   private DoubleProperty lineIndent;
   private Path path = new Path();

   public DependencyVBox() {
      this.path.setManaged(false);
      this.getChildren().add(this.path);
      this.setLineWidth(1.0);
      this.setLineIndent(10.0);
      this.setLineColor(BdColor.GRAY_75.get());
   }

   public double getLineIndent() {
      return this.lineIndent == null ? 10.0 : this.lineIndent.get();
   }

   public DoubleProperty lineIndentProperty() {
      if (this.lineIndent == null) {
         this.lineIndent = new SimpleDoubleProperty(10.0);
         this.lineIndent.addListener(observable -> this.requestLayout());
      }

      return this.lineIndent;
   }

   public void setLineIndent(double lineIndent) {
      this.lineIndentProperty().set(lineIndent);
   }

   public Paint getLineColor() {
      return this.path.getStroke();
   }

   public Property<Paint> lineColorProperty() {
      return this.path.strokeProperty();
   }

   public void setLineColor(Paint lineColor) {
      this.path.setStroke(lineColor);
   }

   public double getLineWidth() {
      return this.path.getStrokeWidth();
   }

   public DoubleProperty lineWidthProperty() {
      return this.path.strokeWidthProperty();
   }

   public void setLineWidth(double lineWidth) {
      this.path.setStrokeWidth(lineWidth);
   }

   @Override
   protected void layoutChildren() {
      super.layoutChildren();
      this.layoutDependencyLines();
   }

   private void layoutDependencyLines() {
      List<Node> children = this.getManagedChildren();
      if (children.size() > 1) {
         double vLineX = -1.0;
         double minY = -1.0;
         double maxY = -1.0;
         List<Point2D> points = new ArrayList<>(children.size());

         for (Node node : children) {
            double centerY = node.getLayoutY() + node.getLayoutBounds().getCenterY();
            double maxX = node.getLayoutX() + node.getLayoutBounds().getMaxX();
            vLineX = Math.max(vLineX, maxX + this.getLineIndent());
            minY = minY < 0.0 ? centerY : Math.min(minY, centerY);
            maxY = Math.max(maxY, centerY);
            points.add(new Point2D(maxX, centerY));
         }

         this.updatePathElements(vLineX, minY, maxY, points);
      }
   }

   private void updatePathElements(double vLineX, double minY, double maxY, List<Point2D> points) {
      ObservableList<PathElement> elements = this.path.getElements();
      elements.clear();

      for (Point2D p : points) {
         elements.add(new MoveTo(p.getX(), p.getY()));
         elements.add(new HLineTo(vLineX));
      }

      elements.add(new MoveTo(vLineX, minY));
      elements.add(new VLineTo(maxY));
   }
}
