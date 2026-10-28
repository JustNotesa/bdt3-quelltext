package com.bosch.ebike.diagnostic.base.ui.control.bdswitchbutton;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;

public interface BdSwitchButtonBase {
   default boolean getSelected() {
      return this.selectedProperty().get();
   }

   BooleanProperty selectedProperty();

   default void setSelected(boolean selected) {
      this.selectedProperty().set(selected);
   }

   default BdIcon getOffIcon() {
      return this.offIconProperty().get();
   }

   ObjectProperty<BdIcon> offIconProperty();

   default void setOffIcon(BdIcon offIcon) {
      this.offIconProperty().set(offIcon);
   }

   default BdIcon getOnIcon() {
      return this.onIconProperty().get();
   }

   ObjectProperty<BdIcon> onIconProperty();

   default void setOnIcon(BdIcon onIcon) {
      this.onIconProperty().set(onIcon);
   }

   default String getOffTooltip() {
      return this.offTooltipProperty().get();
   }

   StringProperty offTooltipProperty();

   default void setOffTooltip(String offTooltip) {
      this.offTooltipProperty().set(offTooltip);
   }

   default String getOnTooltip() {
      return this.onTooltipProperty().get();
   }

   StringProperty onTooltipProperty();

   default void setOnTooltip(String onTooltip) {
      this.onTooltipProperty().set(onTooltip);
   }
}
