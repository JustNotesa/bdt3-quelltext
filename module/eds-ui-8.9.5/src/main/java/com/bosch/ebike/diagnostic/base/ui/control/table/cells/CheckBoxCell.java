package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import java.util.Objects;

public class CheckBoxCell<T> extends BasicCell<T, CheckBoxCellProperties> {
   private final BdCheckbox chbCheckBox = new BdCheckbox();
   private BdCheckboxProperty boundProperties;

   public CheckBoxCell() {
      this.chbCheckBox.setId("chbCheckboxCell");
      this.setGraphic(this.chbCheckBox);
   }

   protected void updateItem(CheckBoxCellProperties item, boolean empty) {
      super.updateItem(item, empty);
      this.reInitState();
      if (!empty && !Objects.isNull(item)) {
         item.checkBox().assign(this.chbCheckBox);
         this.boundProperties = item.checkBox();
      } else {
         this.chbCheckBox.visibleProperty().set(false);
      }
   }

   private void reInitState() {
      if (Objects.nonNull(this.boundProperties)) {
         this.boundProperties.unassign(this.chbCheckBox);
         this.boundProperties = null;
      }
   }
}
