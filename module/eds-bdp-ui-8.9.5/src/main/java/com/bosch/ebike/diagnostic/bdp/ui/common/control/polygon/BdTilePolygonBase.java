package com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon;

import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;

public interface BdTilePolygonBase {
   ObjectProperty<Paint> fillProperty();

   void setFill(Paint color);

   Paint getFill();

   ObjectProperty<BdTilePolygonBase.SizeType> sizeTypeProperty();

   void setSizeType(BdTilePolygonBase.SizeType sizeType);

   BdTilePolygonBase.SizeType getSizeType();

   enum SizeType {
      SMALL(0.7),
      BIG(0.4);

      double x4Factor;

      SizeType(double x4Factor) {
         this.x4Factor = x4Factor;
      }

      public double getX4Factor() {
         return this.x4Factor;
      }
   }
}
