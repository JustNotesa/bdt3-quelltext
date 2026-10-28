package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;

public class RadioButtonCellProperties extends BasicCellProperties {
   private BdRadioButtonProperty radioButton = new BdRadioButtonProperty();

   public BdRadioButtonProperty radioButton() {
      return this.radioButton;
   }
}
