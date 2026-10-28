package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

public class ComponentUpdateStatusTileProperty implements ComponentUpdateStatusTileBase, ControlNodeImpl, ControlProperty<ComponentUpdateStatusTile> {
   private final ObjectPropertyProperty<Image> lazyImageProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<Integer> lazyPercentProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdIcon> lazyIconProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<ComponentUpdateStatusTileBase.State> lazyStateProperty = new ObjectPropertyProperty<>();
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();

   @Override
   public ObjectProperty<Image> imageProperty() {
      return this.lazyImageProperty.property();
   }

   @Override
   public ObjectProperty<Integer> percentProperty() {
      return this.lazyPercentProperty.property();
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.lazyIconProperty.property();
   }

   @Override
   public ObjectProperty<ComponentUpdateStatusTileBase.State> stateProperty() {
      return this.lazyStateProperty.property();
   }

   public void assign(ComponentUpdateStatusTile control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.lazyImageProperty.assign(control.imageProperty());
      this.lazyPercentProperty.assign(control.percentProperty());
      this.lazyIconProperty.assign(control.iconProperty());
      this.lazyStateProperty.assign(control.stateProperty());
   }

   public void unassign(ComponentUpdateStatusTile control) {
      this.nodeProperty.unassign(control);
      this.baseProperty.unassign(control);
      this.lazyImageProperty.unassign(control.imageProperty());
      this.lazyPercentProperty.unassign(control.percentProperty());
      this.lazyIconProperty.unassign(control.iconProperty());
      this.lazyStateProperty.unassign(control.stateProperty());
   }

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseProperty;
   }
}
