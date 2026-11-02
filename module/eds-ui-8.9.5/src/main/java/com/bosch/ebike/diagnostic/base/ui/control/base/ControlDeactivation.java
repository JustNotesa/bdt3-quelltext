package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;

public interface ControlDeactivation {
   StringProperty deactivationTextProperty();

   void setDeactivationText(String deactivationText);

   String getDeactivationText();

   ReadOnlyBooleanProperty deactivatedProperty();

   boolean isDeactivated();
}
