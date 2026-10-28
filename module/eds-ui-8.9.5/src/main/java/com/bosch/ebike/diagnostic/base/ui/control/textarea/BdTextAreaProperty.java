package com.bosch.ebike.diagnostic.base.ui.control.textarea;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInputProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlValidationProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;

public class BdTextAreaProperty implements BdTextAreaBase, ControlNodeImpl, ControlProperty<BdTextArea> {
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlInputProperty inputProperty = new ControlInputProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlValidationProperty validationProperty = new ControlValidationProperty();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();
   private final StringPropertyProperty textProperty = new StringPropertyProperty();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final BooleanPropertyProperty editable = new BooleanPropertyProperty();

   @Override
   public BooleanProperty editableProperty() {
      return this.editable.property();
   }

   @Override
   public StringProperty textProperty() {
      return this.textProperty.property();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoProperty;
   }

   @Override
   public ControlInput getInputImpl() {
      return this.inputProperty;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public ControlValidation getValidationImpl() {
      return this.validationProperty;
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationProperty;
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   public void assign(BdTextArea control) {
      this.editable.assign(control.editableProperty());
      this.textProperty.assign(control.textProperty());
      this.baseProperty.assign(control);
      this.infoProperty.assign(control);
      this.inputProperty.assign(control);
      this.labelProperty.assign(control);
      this.validationProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.nodeProperty.assign(control);
   }

   public void unassign(BdTextArea boundControl) {
      this.editable.unassign(boundControl.editableProperty());
      this.textProperty.unassign(boundControl.textProperty());
      this.baseProperty.unassign(boundControl);
      this.infoProperty.unassign(boundControl);
      this.inputProperty.unassign(boundControl);
      this.labelProperty.unassign(boundControl);
      this.validationProperty.unassign(boundControl);
      this.deactivationProperty.unassign(boundControl);
      this.nodeProperty.unassign(boundControl);
   }
}
