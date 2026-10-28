package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.control.ToggleGroup;

public class BdRadioButtonProperty implements ControlInfoImpl, ControlLabelImpl, ControlBaseImpl, ControlNodeImpl, ControlProperty<BdRadioButton> {
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final BooleanPropertyProperty selectedProperty = new BooleanPropertyProperty();
   private final ObjectPropertyProperty<ToggleGroup> lazyToggleGroupProperty = new ObjectPropertyProperty<>();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();

   public BooleanProperty selectedProperty() {
      return this.selectedProperty.property();
   }

   public ObjectProperty<ToggleGroup> toggleGroupProperty() {
      return this.lazyToggleGroupProperty.property();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoProperty;
   }

   public void assign(BdRadioButton control) {
      this.selectedProperty.assign(control.selectedProperty());
      this.lazyToggleGroupProperty.assign(control.toggleGroupProperty());
      this.baseProperty.assign(control);
      this.infoProperty.assign(control);
      this.labelProperty.assign(control);
      this.nodeProperty.assign(control);
   }

   public void unassign(BdRadioButton boundControl) {
      this.selectedProperty.unassign(boundControl.selectedProperty());
      this.lazyToggleGroupProperty.unassign(boundControl.toggleGroupProperty());
      this.baseProperty.unassign(boundControl);
      this.infoProperty.unassign(boundControl);
      this.labelProperty.unassign(boundControl);
      this.nodeProperty.unassign(boundControl);
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }
}
