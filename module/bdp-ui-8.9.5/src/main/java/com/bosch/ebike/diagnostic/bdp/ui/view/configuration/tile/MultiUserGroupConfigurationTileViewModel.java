package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public abstract class MultiUserGroupConfigurationTileViewModel {
   protected BooleanProperty isOemModeProperty = new SimpleBooleanProperty(true);
   protected BooleanProperty isServicePartnerModeProperty = new SimpleBooleanProperty(false);
   protected BooleanProperty isIbdModeProperty = new SimpleBooleanProperty(false);

   public BooleanProperty isOemModeProperty() {
      return this.isOemModeProperty;
   }

   public BooleanProperty isServicePartnerModeProperty() {
      return this.isServicePartnerModeProperty;
   }

   public BooleanProperty isIbdModeProperty() {
      return this.isIbdModeProperty;
   }
}
