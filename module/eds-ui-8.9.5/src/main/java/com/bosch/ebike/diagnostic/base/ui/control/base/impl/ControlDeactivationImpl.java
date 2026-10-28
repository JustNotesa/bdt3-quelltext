package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;

public interface ControlDeactivationImpl extends ControlDeactivation {
   @Override
   default StringProperty deactivationTextProperty() {
      return this.getDeactivationImpl().deactivationTextProperty();
   }

   @Override
   default void setDeactivationText(String text) {
      this.getDeactivationImpl().setDeactivationText(text);
   }

   @Override
   default String getDeactivationText() {
      return this.getDeactivationImpl().getDeactivationText();
   }

   @Override
   default ReadOnlyBooleanProperty deactivatedProperty() {
      return this.getDeactivationImpl().deactivatedProperty();
   }

   @Override
   default boolean isDeactivated() {
      return this.getDeactivationImpl().isDeactivated();
   }

   ControlDeactivation getDeactivationImpl();
}
