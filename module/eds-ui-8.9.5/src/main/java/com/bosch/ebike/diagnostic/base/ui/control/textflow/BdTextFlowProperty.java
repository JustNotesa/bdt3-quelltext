package com.bosch.ebike.diagnostic.base.ui.control.textflow;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.ObjectProperty;
import javafx.collections.ObservableList;

public class BdTextFlowProperty implements BdTextFlowBase, ControlNodeImpl, ControlProperty<BdTextFlow> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private ObjectPropertyProperty<ObservableList<BdStylableText>> lazyTextPartsProperty = new ObjectPropertyProperty<>();

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ObjectProperty<ObservableList<BdStylableText>> textPartsProperty() {
      return this.lazyTextPartsProperty.property();
   }

   public void assign(BdTextFlow control) {
      this.lazyTextPartsProperty.assign(control.textPartsProperty());
      this.nodeProperty.assign(control);
   }

   public void unassign(BdTextFlow boundControl) {
      this.lazyTextPartsProperty.unassign(boundControl.textPartsProperty());
      this.nodeProperty.unassign(boundControl);
   }
}
