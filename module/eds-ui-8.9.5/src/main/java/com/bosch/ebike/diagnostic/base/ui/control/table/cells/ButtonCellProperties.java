package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;

public class ButtonCellProperties extends BasicCellProperties {
   private BdButtonProperty button = new BdButtonProperty();

   public BdButtonProperty buttonProperty() {
      return this.button;
   }
}
