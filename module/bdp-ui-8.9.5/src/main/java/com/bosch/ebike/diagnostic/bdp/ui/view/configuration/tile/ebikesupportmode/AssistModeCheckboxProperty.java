package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class AssistModeCheckboxProperty extends BdCheckboxProperty {
   private final BooleanProperty isDefault = new SimpleBooleanProperty();

   public BooleanProperty isDefaultProperty() {
      return this.isDefault;
   }
}
