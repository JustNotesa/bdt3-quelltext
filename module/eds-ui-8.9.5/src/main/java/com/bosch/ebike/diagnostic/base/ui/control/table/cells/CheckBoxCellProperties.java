package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;

public class CheckBoxCellProperties extends BasicCellProperties {
   private BdCheckboxProperty checkBox = new BdCheckboxProperty();

   public BdCheckboxProperty checkBox() {
      return this.checkBox;
   }
}
