package com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;

public class BdTilePolygonProperty implements BdTilePolygonBase, ControlNodeImpl, ControlProperty<BdTilePolygon> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ObjectPropertyProperty<Paint> lazyFillProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdTilePolygonBase.SizeType> lazySizeTypeProperty = new ObjectPropertyProperty<>();

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ObjectProperty<Paint> fillProperty() {
      return this.lazyFillProperty.property();
   }

   @Override
   public void setFill(Paint color) {
      this.lazyFillProperty.set(color);
   }

   @Override
   public Paint getFill() {
      return this.lazyFillProperty.get();
   }

   @Override
   public ObjectProperty<BdTilePolygonBase.SizeType> sizeTypeProperty() {
      return this.lazySizeTypeProperty.property();
   }

   @Override
   public void setSizeType(BdTilePolygonBase.SizeType sizeType) {
      this.lazySizeTypeProperty.set(sizeType);
   }

   @Override
   public BdTilePolygonBase.SizeType getSizeType() {
      return this.lazySizeTypeProperty.get();
   }

   public void assign(BdTilePolygon control) {
      this.nodeProperty.assign(control);
      this.lazyFillProperty.assign(control.fillProperty());
      this.lazySizeTypeProperty.assign(control.sizeTypeProperty());
   }

   public void unassign(BdTilePolygon control) {
      this.nodeProperty.unassign(control);
      this.lazyFillProperty.unassign(control.fillProperty());
      this.lazySizeTypeProperty.unassign(control.sizeTypeProperty());
   }
}
