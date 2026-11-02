package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;

public interface ControlLabel {
   StringProperty labelTextProperty();

   void setLabelText(String labelText);

   String getLabelText();

   ReadOnlyBooleanProperty labelProperty();

   boolean hasLabel();

   StringProperty asteriskTextProperty();

   void setAsteriskText(String asteriskText);

   String getAsteriskText();

   ReadOnlyBooleanProperty asteriskProperty();

   boolean hasAsterisk();
}
