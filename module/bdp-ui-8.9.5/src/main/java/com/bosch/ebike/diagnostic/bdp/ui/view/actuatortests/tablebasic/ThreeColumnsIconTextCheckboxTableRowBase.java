package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.control.table.cells.CheckBoxCellProperties;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.IconTextCellProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import javafx.beans.binding.StringBinding;

public abstract class ThreeColumnsIconTextCheckboxTableRowBase extends ActuatorBasicTableRow {
   protected final IconTextCellProperties secondColumnProperties = new IconTextCellProperties();
   protected final CheckBoxCellProperties thirdColumnProperties = new CheckBoxCellProperties();

   protected ThreeColumnsIconTextCheckboxTableRowBase(
      StringBinding resultTextInitial, StringBinding resultTextOk, StringBinding resultTextError, BdPopupProvider bdPopupProvider
   ) {
      super(resultTextInitial, resultTextOk, resultTextError, bdPopupProvider);
   }

   public IconTextCellProperties secondColumnProperties() {
      return this.secondColumnProperties;
   }

   public CheckBoxCellProperties thirdColumnProperties() {
      return this.thirdColumnProperties;
   }
}
