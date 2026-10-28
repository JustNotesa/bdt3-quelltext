package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import java.util.Objects;

public class RadioButtonCell<T> extends BasicCell<T, RadioButtonCellProperties> {
   private final BdRadioButton radioButton = new BdRadioButton();
   private BdRadioButtonProperty boundProperties;

   public RadioButtonCell() {
      this.setGraphic(this.radioButton);
   }

   protected void updateItem(RadioButtonCellProperties item, boolean empty) {
      super.updateItem(item, empty);
      this.reInitState();
      if (!empty && !Objects.isNull(item)) {
         this.radioButton.visibleProperty().set(true);
         item.radioButton().assign(this.radioButton);
         this.boundProperties = item.radioButton();
      } else {
         this.radioButton.visibleProperty().set(false);
      }
   }

   private void reInitState() {
      if (Objects.nonNull(this.boundProperties)) {
         this.boundProperties.unassign(this.radioButton);
         this.boundProperties = null;
      }
   }
}
