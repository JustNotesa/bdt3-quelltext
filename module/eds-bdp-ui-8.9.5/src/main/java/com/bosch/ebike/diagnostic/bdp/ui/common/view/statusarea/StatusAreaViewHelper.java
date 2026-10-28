package com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.layout.Region;

public class StatusAreaViewHelper {
   private static final int ADDITIONAL_MARGIN = 10;
   private BooleanProperty preferredLayoutHeigthModeProperty = new SimpleBooleanProperty(true);
   private BooleanProperty preferredIconHeigthModeProperty = new SimpleBooleanProperty(true);
   private Region tilesContainer;
   private Region tilesContainerParent;

   private void calculateOptimalTilesHeight() {
      if (this.preferredLayoutHeigthModeProperty.get()) {
         this.switchToSmallModeIfAllowed();
      } else {
         this.preferredLayoutHeigthModeProperty.set(true);
         if (!this.switchToSmallModeAllowed()) {
            this.preferredIconHeigthModeProperty.set(true);
         } else {
            this.switchToSmallSize();
         }
      }
   }

   private void switchToSmallModeIfAllowed() {
      if (this.switchToSmallModeAllowed()) {
         this.switchToSmallSize();
      }
   }

   private boolean switchToSmallModeAllowed() {
      return this.tilesContainer.prefHeight(this.tilesContainer.getPrefWidth()) + 10.0 > this.tilesContainerParent.heightProperty().get();
   }

   public BooleanProperty getPreferredLayoutHeigthModeProperty() {
      return this.preferredLayoutHeigthModeProperty;
   }

   public void init(Region tilesContainer, Region tilesContainerParent) {
      this.tilesContainer = tilesContainer;
      this.tilesContainerParent = tilesContainerParent;
      this.createListenerFor(tilesContainer);
      this.createListenerFor(tilesContainerParent);
   }

   private void createListenerFor(Region region) {
      ListenerHandle.createReadableFor(region.heightProperty(), this::calculateOptimalTilesHeight).readAndSubscribe();
   }

   private void switchToSmallSize() {
      this.preferredLayoutHeigthModeProperty.set(false);
      this.preferredIconHeigthModeProperty.set(false);
   }

   public BooleanProperty getPreferredIconHeigthModeProperty() {
      return this.preferredIconHeigthModeProperty;
   }
}
