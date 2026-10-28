package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import java.util.List;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeType;

class ProgressSpinnerBikeWheel extends StackPane {
   private final Rectangle spoke1 = new Rectangle();
   private final Rectangle spoke2 = new Rectangle();
   private final Rectangle spoke3 = new Rectangle();
   public static final double DEFAULT_WHEEL_DIAMETER = 36.0;
   public static final double WHEEL_STROKE_WIDTH = 6.0;
   public static final Paint SPOKE_COLOR = BdColor.GRAY_70.get();
   public static final Paint WHEEL_COLOR = BdColor.BLUE_50.get();
   private final DoubleProperty wheelDiameterProperty = new SimpleDoubleProperty(36.0);
   private final DoubleProperty wheelStrokeWidthProperty = new SimpleDoubleProperty(6.0);
   private final Circle wheel = new Circle(36.0, Color.TRANSPARENT);
   private final Circle wheelHub = new Circle(3.6, SPOKE_COLOR);

   public ProgressSpinnerBikeWheel() {
      this.wheelStrokeWidthProperty.bind(this.wheelDiameterProperty.divide(6));
      this.wheel.radiusProperty().bind(this.wheelDiameterProperty);
      this.wheelHub.radiusProperty().bind(this.wheelDiameterProperty.divide(10));
      List.of(this.spoke1, this.spoke2, this.spoke3).forEach(spoke -> {
         spoke.setFill(SPOKE_COLOR);
         spoke.heightProperty().bind(this.wheelDiameterProperty.subtract(this.wheelStrokeWidthProperty).multiply(2));
         spoke.widthProperty().bind(this.wheelDiameterProperty.divide(18));
         spoke.setX((this.wheel.getCenterX() + spoke.getWidth()) / 2.0);
         spoke.setY((this.wheel.getCenterY() + spoke.getHeight()) / 2.0);
      });
      this.spoke1.setRotate(60.0);
      this.spoke2.setRotate(120.0);
      this.maxWidthProperty().bind(this.wheelDiameterProperty.multiply(2));
      this.maxHeightProperty().bind(this.wheelDiameterProperty.multiply(2));
      this.wheel.strokeWidthProperty().bind(this.wheelDiameterProperty.divide(6));
      this.wheel.setStroke(WHEEL_COLOR);
      this.wheel.setStrokeType(StrokeType.INSIDE);
      this.getChildren().addAll(this.spoke1, this.spoke2, this.spoke3, this.wheelHub, this.wheel);
   }

   @Override
   public void resize(double width, double height) {
      super.resize(width, height);
      this.wheelDiameterProperty.set(Math.min(width, height) / 2.0);
   }
}
