package com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Polygon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdTilePolygon extends StackPane implements BdTilePolygonBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdTilePolygon.class);
   private static final double X1_FACTOR = 0.88;
   protected final Polygon polygon = new Polygon();
   private final ObjectProperty<BdTilePolygonBase.SizeType> sizeTypeProperty = new SimpleObjectProperty<>();

   @Override
   public ObjectProperty<Paint> fillProperty() {
      return this.polygon.fillProperty();
   }

   @Override
   public void setFill(Paint color) {
      this.polygon.setFill(color);
   }

   @Override
   public Paint getFill() {
      return this.polygon.getFill();
   }

   @Override
   public ObjectProperty<BdTilePolygonBase.SizeType> sizeTypeProperty() {
      return this.sizeTypeProperty;
   }

   @Override
   public void setSizeType(BdTilePolygonBase.SizeType sizeType) {
      this.sizeTypeProperty.set(sizeType);
   }

   @Override
   public BdTilePolygonBase.SizeType getSizeType() {
      return this.sizeTypeProperty.get();
   }

   public BdTilePolygon() {
      this.getChildren().add(this.polygon);
      ListenerHandle.createReadableFor(this.sizeTypeProperty, this::requestLayout).subscribe();
   }

   public Double intersectionX(Double atY) {
      if (atY != null && this.polygon.getPoints().size() == 8) {
         Double x1 = this.polygon.getPoints().get(0);
         Double y1 = this.polygon.getPoints().get(1);
         Double x4 = this.polygon.getPoints().get(6);
         Double y4 = this.polygon.getPoints().get(7);
         return x4 + (atY - y4) * ((x1 - x4) / (y1 - y4));
      } else {
         return null;
      }
   }

   public void preventIntersectionByManageMaxWidthOf(Region region) {
      region.maxWidthProperty().bind(Bindings.createDoubleBinding(() -> {
         double atPolyY = this.sceneToLocal(region.localToScene(0.0, region.getLayoutBounds().getMaxY())).getY();
         Double polyX = this.intersectionX(atPolyY);
         return polyX != null ? region.sceneToLocal(this.localToScene(polyX, atPolyY)).getX() : -1.0;
      }, this.layoutBoundsProperty(), region.layoutBoundsProperty()));
   }

   @Override
   protected void layoutChildren() {
      if (this.sizeTypeProperty.get() == null) {
         this.polygon.getPoints().clear();
         LOGGER.error("Choose BdPolygon size type...");
      } else {
         double width = this.getWidth() - this.getInsets().getLeft() - this.getInsets().getRight();
         double height = this.getHeight() - this.getInsets().getTop() - this.getInsets().getBottom();
         double x1 = this.getInsets().getLeft() + width * 0.88;
         double x23 = this.getInsets().getLeft() + width;
         double x4 = this.getInsets().getLeft() + width * this.sizeTypeProperty.get().getX4Factor();
         double y12 = this.getInsets().getTop();
         double y34 = this.getInsets().getTop() + height;
         this.polygon.getPoints().setAll(x1, y12, x23, y12, x23, y34, x4, y34);
      }
   }
}
