package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import com.bosch.ebike.diagnostic.base.ui.control.BdHBox;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import java.util.Objects;

public class ButtonCell<T> extends BasicCell<T, ButtonCellProperties> {
   private final BdButton btnButton = new BdButton();
   private BdButtonProperty boundProperties;
   private BdHBox pnlBox;

   public ButtonCell() {
      this.btnButton.setId("btnButtonCell");
      this.pnlBox = new BdHBox();
      this.pnlBox.setId("pnlBox");
      this.pnlBox.getChildren().add(this.btnButton);
      this.pnlBox.setStyle("-fx-padding: 7 0 0 0");
      this.setGraphic(this.pnlBox);
   }

   protected void updateItem(ButtonCellProperties item, boolean empty) {
      super.updateItem(item, empty);
      this.reInitState();
      if (!empty && !Objects.isNull(item)) {
         item.buttonProperty().assign(this.btnButton);
         this.boundProperties = item.buttonProperty();
      } else {
         this.btnButton.visibleProperty().set(false);
      }
   }

   private void reInitState() {
      if (Objects.nonNull(this.boundProperties)) {
         this.boundProperties.unassign(this.btnButton);
         this.boundProperties = null;
      }
   }
}
