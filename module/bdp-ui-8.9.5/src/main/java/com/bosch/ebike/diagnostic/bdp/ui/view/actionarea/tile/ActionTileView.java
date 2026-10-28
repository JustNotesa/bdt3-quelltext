package com.bosch.ebike.diagnostic.bdp.ui.view.actionarea.tile;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.ActionTileProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class ActionTileView extends BdView<ActionTileViewModel> {
   @FXML
   private HBox actionTile;
   @FXML
   private BdButton actionButton;
   ChangeListenerHandle<BdIcon> changeListenerHandle;

   @Override
   protected void doInitialize() {
      this.viewModel.actionTileProperty().addListener((observable, oldValue, newValue) -> this.onActionTilePropertyChanged(oldValue, newValue));
      this.actionButton.setOnAction(event -> this.viewModel.onActionButtonAction());
   }

   public void onActionTilePropertyChanged(ActionTileProperty oldValue, ActionTileProperty newValue) {
      if (oldValue != null && this.changeListenerHandle != null) {
         this.changeListenerHandle.unsubscribe();
      }

      if (newValue != null) {
         if (newValue.iconProperty().get() != null) {
            this.actionButton.iconProperty().setValue(newValue.iconProperty().get());
         }

         this.changeListenerHandle = ListenerHandle.createFor(newValue.iconProperty(), (obs, prev, curr) -> {
            if (prev != null) {
               this.actionButton.setIcon(null);
            }

            if (curr != null) {
               this.actionButton.iconProperty().setValue(BdIcon.valueOf(curr.name()));
            }
         });
         this.changeListenerHandle.subscribe();
         newValue.assign(this.actionButton);
         this.actionTile.disableProperty().bind(newValue.disableProperty());
      }
   }
}
