package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;

public interface ControlCollapse {
   BooleanProperty collapseProperty();

   void setCollapse(boolean var1);

   boolean getCollapse();

   ReadOnlyBooleanProperty collapsedProperty();

   boolean isCollapsed();
}
