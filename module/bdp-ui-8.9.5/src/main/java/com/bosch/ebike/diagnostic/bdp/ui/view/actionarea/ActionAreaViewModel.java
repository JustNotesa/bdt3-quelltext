package com.bosch.ebike.diagnostic.bdp.ui.view.actionarea;

import com.bosch.ebike.diagnostic.base.ui.property.ActionTileProperty;
import de.saxsys.mvvmfx.ViewModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ActionAreaViewModel implements ViewModel {
   private ObservableList<ActionTileProperty> actionTileProperties = FXCollections.observableArrayList();

   public ObservableList<ActionTileProperty> actionTileProperties() {
      return this.actionTileProperties;
   }
}
