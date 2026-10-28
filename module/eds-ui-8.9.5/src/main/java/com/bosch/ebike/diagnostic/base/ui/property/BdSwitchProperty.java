package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitchBase;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import javafx.beans.property.BooleanProperty;

public class BdSwitchProperty implements BdSwitchBase, ControlNodeImpl, ControlProperty<BdSwitch> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private BooleanPropertyProperty selectedProperty = new BooleanPropertyProperty();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();

   public BdSwitchProperty(Boolean selected) {
      this.selectedProperty().set(selected);
   }

   public BdSwitchProperty() {
      this.selectedProperty().set(false);
   }

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   public ControlLabelProperty getLabelImpl() {
      return this.labelProperty;
   }

   public ControlInfoProperty getInfoImpl() {
      return this.infoProperty;
   }

   public BooleanProperty selectedProperty() {
      return this.selectedProperty.property();
   }

   public ControlDeactivationProperty getDeactivationImpl() {
      return this.deactivationProperty;
   }

   public void assign(BdSwitch control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.labelProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.infoProperty.assign(control);
      this.selectedProperty.assign(control.selectedProperty());
   }

   public void unassign(BdSwitch boundControl) {
      this.nodeProperty.unassign(boundControl);
      this.baseProperty.unassign(boundControl);
      this.labelProperty.unassign(boundControl);
      this.deactivationProperty.unassign(boundControl);
      this.infoProperty.unassign(boundControl);
      this.selectedProperty.unassign(boundControl.selectedProperty());
   }
}
