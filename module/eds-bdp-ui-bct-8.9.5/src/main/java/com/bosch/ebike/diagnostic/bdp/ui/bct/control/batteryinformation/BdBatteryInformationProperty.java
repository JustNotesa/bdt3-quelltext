package com.bosch.ebike.diagnostic.bdp.ui.bct.control.batteryinformation;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;

public class BdBatteryInformationProperty implements BdBatteryInformationBase, ControlNodeImpl, ControlProperty<BdBatteryInformation> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final IntegerPropertyProperty lazyPercentProperty = new IntegerPropertyProperty();
   private final IntegerPropertyProperty lazyCapacityProperty = new IntegerPropertyProperty();
   private final BooleanPropertyProperty lazyIsGreyProperty = new BooleanPropertyProperty();

   @Override
   public IntegerProperty percentProperty() {
      return this.lazyPercentProperty.property();
   }

   @Override
   public IntegerProperty capacityProperty() {
      return this.lazyCapacityProperty.property();
   }

   @Override
   public BooleanProperty isGreyProperty() {
      return this.lazyIsGreyProperty.property();
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   public void assign(BdBatteryInformation control) {
      this.lazyPercentProperty.assign(control.percentProperty());
      this.lazyCapacityProperty.assign(control.capacityProperty());
      this.lazyIsGreyProperty.assign(control.isGreyProperty());
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
   }

   public void unassign(BdBatteryInformation control) {
      this.lazyPercentProperty.unassign(control.percentProperty());
      this.lazyCapacityProperty.unassign(control.capacityProperty());
      this.lazyIsGreyProperty.unassign(control.isGreyProperty());
      this.nodeProperty.unassign(control);
      this.baseProperty.unassign(control);
   }
}
