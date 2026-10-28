package com.bosch.ebike.diagnostic.bdp.ui.view.actionarea.tile;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.property.ActionTileProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActionTileViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActionTileViewModel.class);
   private ObjectProperty<ActionTileProperty> actionTileProperty;

   public ObjectProperty<ActionTileProperty> actionTileProperty() {
      if (this.actionTileProperty == null) {
         this.actionTileProperty = new SimpleObjectProperty<>();
      }

      return this.actionTileProperty;
   }

   public void onActionButtonAction() {
      if (this.actionTileProperty().get() != null) {
         ActionTileProperty action = this.actionTileProperty.get();
         String title = action.labelTextProperty().get();

         try {
            action.handlerProperty().get().run();
            LOGGER.info("title: {}", action.labelTextProperty().get());
         } catch (Exception ex) {
            LOGGER.error("Error calling handler for action tile {}: {}", title, ex);
         }
      }
   }
}
