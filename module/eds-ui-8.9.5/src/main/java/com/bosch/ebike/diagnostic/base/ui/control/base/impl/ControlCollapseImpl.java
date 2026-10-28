package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;

public interface ControlCollapseImpl extends ControlCollapse {
   @Override
   default BooleanProperty collapseProperty() {
      return this.getCollapseImpl().collapseProperty();
   }

   @Override
   default void setCollapse(boolean collapse) {
      this.getCollapseImpl().setCollapse(collapse);
   }

   @Override
   default boolean getCollapse() {
      return this.getCollapseImpl().getCollapse();
   }

   @Override
   default ReadOnlyBooleanProperty collapsedProperty() {
      return this.getCollapseImpl().collapsedProperty();
   }

   @Override
   default boolean isCollapsed() {
      return this.getCollapseImpl().collapsedProperty().get();
   }

   ControlCollapse getCollapseImpl();
}
