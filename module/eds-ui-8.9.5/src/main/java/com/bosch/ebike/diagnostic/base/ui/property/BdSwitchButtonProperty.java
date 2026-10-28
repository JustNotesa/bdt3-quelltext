package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitchbutton.BdSwitchButton;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitchbutton.BdSwitchButtonBase;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BdSwitchButtonProperty implements BdSwitchButtonBase, ControlProperty<BdSwitchButton> {
   private final BooleanPropertyProperty selected = new BooleanPropertyProperty();
   private final ObjectPropertyProperty<BdIcon> offIcon = new ObjectPropertyProperty<>();
   private final ObjectPropertyProperty<BdIcon> onIcon = new ObjectPropertyProperty<>();
   private final StringProperty offTooltip = new SimpleStringProperty();
   private final StringProperty onTooltip = new SimpleStringProperty();

   @Override
   public BooleanProperty selectedProperty() {
      return this.selected.property();
   }

   @Override
   public ObjectProperty<BdIcon> offIconProperty() {
      return this.offIcon.property();
   }

   @Override
   public ObjectProperty<BdIcon> onIconProperty() {
      return this.onIcon.property();
   }

   @Override
   public StringProperty offTooltipProperty() {
      return this.offTooltip;
   }

   @Override
   public StringProperty onTooltipProperty() {
      return this.onTooltip;
   }

   public void assign(BdSwitchButton control) {
      this.selected.assign(control.selectedProperty());
      this.offIcon.assign(control.offIconProperty());
      this.onIcon.assign(control.onIconProperty());
      control.offTooltipProperty().bind(this.offTooltip);
      control.onTooltipProperty().bind(this.onTooltip);
   }

   public void unassign(BdSwitchButton control) {
      this.selected.unassign(control.selectedProperty());
      this.offIcon.unassign(control.offIconProperty());
      this.onIcon.unassign(control.onIconProperty());
      control.offTooltipProperty().unbind();
      control.onTooltipProperty().unbind();
   }
}
