package com.bosch.ebike.diagnostic.base.ui.control.callout;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.ObjectProperty;

public class BdCalloutProperty implements BdCalloutBase, ControlNodeImpl, ControlProperty<BdCallout> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ObjectPropertyProperty<BdCalloutBase.CalloutType> lazyTypeProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdIcon> lazyCustomIconProperty = new ObjectPropertyProperty<>();

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   public ControlBaseProperty getBaseImpl() {
      return this.baseProperty;
   }

   public ControlLabelProperty getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public ObjectProperty<BdCalloutBase.CalloutType> typeProperty() {
      return this.lazyTypeProperty.property();
   }

   @Override
   public void setType(BdCalloutBase.CalloutType type) {
      this.lazyTypeProperty.set(type);
   }

   @Override
   public BdCalloutBase.CalloutType getType() {
      return this.lazyTypeProperty.get();
   }

   @Override
   public ObjectProperty<BdIcon> customIconProperty() {
      return this.lazyCustomIconProperty.property();
   }

   @Override
   public void setCustomIcon(BdIcon icon) {
      this.lazyCustomIconProperty.set(icon);
   }

   @Override
   public BdIcon getCustomIcon() {
      return this.lazyCustomIconProperty.get();
   }

   public BdCalloutProperty() {
   }

   public BdCalloutProperty(BdCalloutBase.CalloutType calloutType) {
      this();
      this.setType(calloutType);
   }

   public void assign(BdCallout control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.labelProperty.assign(control);
      this.lazyTypeProperty.assign(control.typeProperty());
      this.lazyCustomIconProperty.assign(control.customIconProperty());
   }

   public void unassign(BdCallout control) {
      this.nodeProperty.unassign(control);
      this.baseProperty.unassign(control);
      this.labelProperty.unassign(control);
      this.lazyTypeProperty.unassign(control.typeProperty());
      this.lazyCustomIconProperty.unassign(control.customIconProperty());
   }
}
