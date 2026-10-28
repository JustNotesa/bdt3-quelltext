package com.bosch.ebike.diagnostic.bdp.ui.view.settings;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public abstract class SubSettingsViewModel implements BdViewModel, SettingsViewModel {
   protected final BooleanProperty visible = new SimpleBooleanProperty(true);
   protected final BooleanProperty hasInvalidValuesProperty = new SimpleBooleanProperty(false);
   @Inject
   private UiParticipantMixin participant;

   public boolean isVisible() {
      return this.visible.get();
   }

   public BooleanProperty visibleProperty() {
      return this.visible;
   }

   public void setVisible(boolean visible) {
      this.visible.set(visible);
   }

   public BooleanProperty hasInvalidValuesProperty() {
      return this.hasInvalidValuesProperty;
   }

   @Override
   public void onClose() {
   }

   @Override
   public void load() {
   }

   @Override
   public void unload() {
      this.getParticipant().getAllOpenSubscriptions().forEach(this.getParticipant()::unsubscribeAll);
   }

   public UiParticipantMixin getParticipant() {
      return this.participant;
   }
}
