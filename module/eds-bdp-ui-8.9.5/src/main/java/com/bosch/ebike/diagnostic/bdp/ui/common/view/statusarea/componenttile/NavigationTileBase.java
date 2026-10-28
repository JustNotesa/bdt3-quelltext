package com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.componenttile;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import javafx.scene.Node;
import javafx.scene.layout.HBox;

public interface NavigationTileBase {
   double MAX_HEIGHT = 65.0;
   double MIN_HEIGHT = 48.0;
   String ICONSIZE_PREFERRED_HEIGHT = "bd-font-size--30";
   String ICONSIZE_MIN_HEIGHT = "bd-font-size--24";
   String STYLECLASS_NAVIGATIONTILE_CONNECTED = "connected-state";
   String STYLECLASS_NAVIGATIONTILE_ACTIVE = "active-state";

   default void setPreferedLayoutHeightMode(boolean preferredHeight, BdLabel subTitle, HBox panNavigationTileView) {
      if (preferredHeight) {
         this.switchLayoutToPreferredHeight(subTitle, panNavigationTileView);
      } else {
         this.switchLayoutToMinHeight(subTitle, panNavigationTileView);
      }
   }

   default void switchLayoutToPreferredHeight(BdLabel subTitle, HBox panNavigationTileView) {
      panNavigationTileView.setMinHeight(65.0);
      panNavigationTileView.setPrefHeight(65.0);
      panNavigationTileView.setMaxHeight(65.0);
      subTitle.setManaged(true);
      subTitle.setVisible(true);
   }

   default void switchLayoutToMinHeight(BdLabel subTitle, HBox panNavigationTileView) {
      panNavigationTileView.setPrefHeight(48.0);
      panNavigationTileView.setMaxHeight(48.0);
      panNavigationTileView.setMinHeight(48.0);
      subTitle.setManaged(false);
      subTitle.setVisible(false);
   }

   default void setPreferredIconHeightMode(boolean preferredHeight, BdIconView icoState) {
      if (preferredHeight) {
         this.switchIconSize("bd-font-size--30", "bd-font-size--24", icoState);
      } else {
         this.switchIconSize("bd-font-size--24", "bd-font-size--30", icoState);
      }
   }

   default void switchIconSize(String addedStyleClass, String removeStyleClass, BdIconView icoState) {
      icoState.getStyleClass().add(addedStyleClass);
      icoState.getStyleClass().remove(removeStyleClass);
   }

   default void setDeactivated(boolean deactivate, Node panNavigationTileView) {
      if (deactivate) {
         panNavigationTileView.getStyleClass().remove("active-state");
      } else {
         panNavigationTileView.getStyleClass().add("active-state");
      }
   }

   default void setConnected(boolean connect, Node panNavigationTileView) {
      if (connect) {
         panNavigationTileView.getStyleClass().add("connected-state");
      } else {
         panNavigationTileView.getStyleClass().remove("connected-state");
      }
   }

   default void changeIconStyleClass(String oldValue, String newValue, BdIconView icoState) {
      if (oldValue != null) {
         icoState.getStyleClass().remove(oldValue);
      }

      if (newValue != null) {
         icoState.getStyleClass().add(newValue);
      }
   }
}
