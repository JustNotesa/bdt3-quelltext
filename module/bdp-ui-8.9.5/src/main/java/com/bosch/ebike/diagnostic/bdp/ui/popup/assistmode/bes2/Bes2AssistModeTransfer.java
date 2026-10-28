package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;

public class Bes2AssistModeTransfer {
   private final Bes2DuApplication assistMode;
   private final AssistModeAction assistModeAction;
   private final StringBinding applicationName;
   private final StringBinding description;

   public Bes2AssistModeTransfer(Bes2DuApplication assistMode, AssistModeAction assistModeAction) {
      this.assistMode = assistMode;
      this.assistModeAction = assistModeAction;
      this.applicationName = Bindings.createStringBinding(this.assistMode::getBikeModel);
      this.description = Bindings.createStringBinding(this.assistMode::getLocalizedReleaseNotes);
   }

   public Bes2DuApplication getAssistMode() {
      return this.assistMode;
   }

   public AssistModeAction getMode() {
      return this.assistModeAction;
   }

   public StringBinding getApplicationName() {
      return this.applicationName;
   }

   public StringBinding getDescription() {
      return this.description;
   }
}
