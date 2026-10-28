package com.bosch.ebike.diagnostic.base.ui.control.button;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlBaseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlCollapseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlDeactivationProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;

public class BdButtonProperty implements BdButtonBase, ControlNodeImpl, ControlProperty<BdButton> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlBaseProperty baseProperty = new ControlBaseProperty();
   private final ControlCollapseProperty collapseProperty = new ControlCollapseProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final ControlDeactivationProperty deactivationProperty = new ControlDeactivationProperty();
   private final ObjectPropertyProperty<BdButtonBase.ButtonType> lazyTypeProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdIcon> lazyIconProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdIcon> lazyIconRightProperty = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<Node> lazyGraphicProperty = new ObjectPropertyProperty<>();
   private final BooleanPropertyProperty lazyPreferNoEllipsisProperty = new BooleanPropertyProperty();
   private final IntegerPropertyProperty lazyMaxLinesProperty = new IntegerPropertyProperty();
   private final ObjectPropertyProperty<EventHandler<ActionEvent>> lazyOnActionProperty = new ObjectPropertyProperty<>();

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   public ControlBaseProperty getBaseImpl() {
      return this.baseProperty;
   }

   public ControlCollapseProperty getCollapseImpl() {
      return this.collapseProperty;
   }

   public ControlInfoProperty getInfoImpl() {
      return this.infoProperty;
   }

   public ControlLabelProperty getLabelImpl() {
      return this.labelProperty;
   }

   public ControlDeactivationProperty getDeactivationImpl() {
      return this.deactivationProperty;
   }

   @Override
   public ObjectProperty<BdButtonBase.ButtonType> typeProperty() {
      return this.lazyTypeProperty.property();
   }

   @Override
   public void setType(BdButtonBase.ButtonType type) {
      this.lazyTypeProperty.set(type);
   }

   @Override
   public BdButtonBase.ButtonType getType() {
      return this.lazyTypeProperty.get();
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.lazyIconProperty.property();
   }

   @Override
   public void setIcon(BdIcon icon) {
      this.lazyIconProperty.set(icon);
   }

   @Override
   public BdIcon getIcon() {
      return this.lazyIconProperty.get();
   }

   @Override
   public ObjectProperty<BdIcon> iconRightProperty() {
      return this.lazyIconRightProperty.property();
   }

   @Override
   public void setIconRight(BdIcon icon) {
      this.lazyIconRightProperty.set(icon);
   }

   @Override
   public BdIcon getIconRight() {
      return this.lazyIconRightProperty.get();
   }

   @Override
   public ObjectProperty<Node> graphicProperty() {
      return this.lazyGraphicProperty.property();
   }

   @Override
   public void setGraphic(Node graphic) {
      this.lazyGraphicProperty.set(graphic);
   }

   @Override
   public Node getGraphic() {
      return this.lazyGraphicProperty.get();
   }

   @Override
   public BooleanProperty preferNoEllipsisProperty() {
      return this.lazyPreferNoEllipsisProperty.property();
   }

   @Override
   public void setPreferNoEllipsis(boolean value) {
      this.lazyPreferNoEllipsisProperty.set(value);
   }

   @Override
   public boolean getPreferNoEllipsis() {
      return this.lazyPreferNoEllipsisProperty.get();
   }

   @Override
   public IntegerProperty maxLinesProperty() {
      return this.lazyMaxLinesProperty.property();
   }

   @Override
   public void setMaxLines(int maxLines) {
      this.lazyMaxLinesProperty.set(maxLines);
   }

   @Override
   public int getMaxLines() {
      return (Integer)this.lazyMaxLinesProperty.get();
   }

   @Override
   public ObjectProperty<EventHandler<ActionEvent>> onActionProperty() {
      return this.lazyOnActionProperty.property();
   }

   @Override
   public void setOnAction(EventHandler<ActionEvent> onActionHandler) {
      this.lazyOnActionProperty.set(onActionHandler);
   }

   @Override
   public EventHandler<ActionEvent> getOnAction() {
      return this.lazyOnActionProperty.get();
   }

   public void assign(BdButton control) {
      this.nodeProperty.assign(control);
      this.baseProperty.assign(control);
      this.collapseProperty.assign(control);
      this.infoProperty.assign(control);
      this.labelProperty.assign(control);
      this.deactivationProperty.assign(control);
      this.lazyTypeProperty.assign(control.typeProperty());
      this.lazyIconProperty.assign(control.iconProperty());
      this.lazyIconRightProperty.assign(control.iconRightProperty());
      this.lazyPreferNoEllipsisProperty.assign(control.preferNoEllipsisProperty());
      this.lazyMaxLinesProperty.assign(control.maxLinesProperty());
      this.lazyOnActionProperty.assign(control.onActionProperty());
   }

   public void unassign(BdButton control) {
      this.nodeProperty.unassign(control);
      this.baseProperty.unassign(control);
      this.collapseProperty.unassign(control);
      this.infoProperty.unassign(control);
      this.labelProperty.unassign(control);
      this.deactivationProperty.unassign(control);
      this.lazyTypeProperty.unassign(control.typeProperty());
      this.lazyIconProperty.unassign(control.iconProperty());
      this.lazyIconRightProperty.unassign(control.iconRightProperty());
      this.lazyPreferNoEllipsisProperty.unassign(control.preferNoEllipsisProperty());
      this.lazyMaxLinesProperty.unassign(control.maxLinesProperty());
      this.lazyOnActionProperty.unassign(control.onActionProperty());
   }
}
