package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes3;

import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;

public class Bes3AssistModeTransfer {
   private final AssistMode assistMode;
   private final AssistModeAction assistModeAction;
   private final StringBinding name;
   private final StringBinding description;

   public Bes3AssistModeTransfer(AssistMode assistMode, AssistModeAction assistModeAction) {
      this.assistMode = assistMode;
      this.assistModeAction = assistModeAction;
      this.name = Bindings.createStringBinding(this.assistMode::getName);
      this.description = Bindings.createStringBinding(this.assistMode::getDescription);
   }

   public AssistMode getAssistMode() {
      return this.assistMode;
   }

   public AssistModeAction getMode() {
      return this.assistModeAction;
   }

   public StringBinding getName() {
      return this.name;
   }

   public StringBinding getDescription() {
      return this.description;
   }
}
