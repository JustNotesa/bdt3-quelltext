package com.bosch.ebike.diagnostic.base.ui.control.icon;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.DoublePropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;

public class BdIconViewProperty implements BdIconViewBase, ControlNodeImpl, ControlProperty<BdIconView> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   protected ObjectPropertyProperty<Paint> lazyFillProperty = new ObjectPropertyProperty<>();
   protected ObjectPropertyProperty<Font> lazyFontProperty = new ObjectPropertyProperty<>();
   protected ObjectPropertyProperty<BdIcon> lazyIconProperty = new ObjectPropertyProperty<>();
   protected DoublePropertyProperty lazySvgRefSizeProperty = new DoublePropertyProperty();

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ObjectProperty<Paint> fillProperty() {
      return this.lazyFillProperty.property();
   }

   @Override
   public void setFill(Paint fill) {
      this.lazyFillProperty.set(fill);
   }

   @Override
   public Paint getFill() {
      return this.lazyFillProperty.get();
   }

   @Override
   public ObjectProperty<Font> fontProperty() {
      return this.lazyFontProperty.property();
   }

   @Override
   public double getSize() {
      return this.lazyFontProperty.get().getSize();
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.lazyIconProperty.property();
   }

   @Override
   public void setIcon(BdIcon icon) {
      this.lazyIconProperty.set(icon);
   }

   @Override
   public BdIcon getIcon() {
      return this.lazyIconProperty.get();
   }

   @Override
   public DoubleProperty svgRefSizeProperty() {
      return this.lazySvgRefSizeProperty.property();
   }

   @Override
   public void setSvgRefSize(double svgRefSize) {
      this.lazySvgRefSizeProperty.set(svgRefSize);
   }

   @Override
   public double getSvgRefSize() {
      return this.lazySvgRefSizeProperty.get().doubleValue();
   }

   public void assign(BdIconView control) {
      this.nodeProperty.assign(control);
      this.lazyFillProperty.assign(control.fillProperty());
      this.lazyFontProperty.assign(control.fontProperty());
      this.lazyIconProperty.assign(control.iconProperty());
      this.lazySvgRefSizeProperty.assign(control.svgRefSizeProperty());
   }

   public void unassign(BdIconView boundControl) {
      this.nodeProperty.unassign(boundControl);
      this.lazyFillProperty.unassign(boundControl.fillProperty());
      this.lazyFontProperty.unassign(boundControl.fontProperty());
      this.lazyIconProperty.unassign(boundControl.iconProperty());
      this.lazySvgRefSizeProperty.unassign(boundControl.svgRefSizeProperty());
   }
}
