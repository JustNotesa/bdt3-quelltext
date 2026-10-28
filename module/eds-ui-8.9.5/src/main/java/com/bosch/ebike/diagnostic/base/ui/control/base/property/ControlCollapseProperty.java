package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class ControlCollapseProperty implements ControlCollapse, ControlProperty<ControlCollapse> {
   BooleanPropertyProperty collapsePropertyProperty = new BooleanPropertyProperty();
   BooleanProperty collapsedProperty = new SimpleBooleanProperty(false);

   @Override
   public BooleanProperty collapseProperty() {
      return this.collapsePropertyProperty.property();
   }

   @Override
   public void setCollapse(boolean collapse) {
      this.collapsePropertyProperty.set(collapse);
   }

   @Override
   public boolean getCollapse() {
      return this.collapsePropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty collapsedProperty() {
      return this.collapsedProperty;
   }

   @Override
   public boolean isCollapsed() {
      return this.collapsedProperty().get();
   }

   public void assign(ControlCollapse control) {
      this.collapsePropertyProperty.assign(control.collapseProperty());
      this.collapsedProperty.bind(control.collapsedProperty());
   }

   public void unassign(ControlCollapse boundControl) {
      this.collapsePropertyProperty.unassign(boundControl.collapseProperty());
      this.collapsedProperty.unbind();
   }
}
