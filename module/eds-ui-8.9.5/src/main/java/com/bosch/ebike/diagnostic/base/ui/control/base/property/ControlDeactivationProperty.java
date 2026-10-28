package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;

public class ControlDeactivationProperty implements ControlDeactivation, ControlProperty<ControlDeactivation> {
   StringPropertyProperty deactivationTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty deactivatedProperty = new SimpleBooleanProperty(false);

   @Override
   public StringProperty deactivationTextProperty() {
      return this.deactivationTextPropertyProperty.property();
   }

   @Override
   public void setDeactivationText(String text) {
      this.deactivationTextPropertyProperty.set(text);
   }

   @Override
   public String getDeactivationText() {
      return this.deactivationTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty deactivatedProperty() {
      return this.deactivatedProperty;
   }

   @Override
   public boolean isDeactivated() {
      return this.deactivatedProperty().get();
   }

   public void assign(ControlDeactivation control) {
      this.deactivationTextPropertyProperty.assign(control.deactivationTextProperty());
      this.deactivatedProperty.bind(control.deactivatedProperty());
   }

   public void unassign(ControlDeactivation boundControl) {
      this.deactivationTextPropertyProperty.unassign(boundControl.deactivationTextProperty());
      this.deactivatedProperty.unbind();
   }
}
