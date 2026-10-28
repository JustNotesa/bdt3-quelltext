package com.bosch.ebike.diagnostic.base.ui.control.table;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLayoutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;

public class BdTableProperty implements BdTableBase, ControlNodeImpl, ControlProperty<BdTable<?>> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlLayoutProperty layoutProperty = new ControlLayoutProperty();

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   public ControlLayoutProperty getLayoutImpl() {
      return this.layoutProperty;
   }

   public void assign(BdTable<?> control) {
      this.nodeProperty.assign(control);
      this.layoutProperty.assign(control);
   }

   public void unassign(BdTable<?> boundControl) {
      this.nodeProperty.unassign(boundControl);
      this.layoutProperty.unassign(boundControl);
   }
}
