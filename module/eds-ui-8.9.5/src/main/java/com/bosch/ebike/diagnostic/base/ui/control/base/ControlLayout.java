package com.bosch.ebike.diagnostic.base.ui.control.base;

import java.util.Map;
import javafx.beans.property.ObjectProperty;
import org.jetbrains.annotations.NotNull;

public interface ControlLayout {
   ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActionsProperty();

   void addPostLayoutAction(@NotNull Runnable action, @NotNull ControlLayout.Frequency frequency);

   void removePostLayoutAction(Runnable action);

   enum Frequency {
      ONCE,
      ALWAYS;
   }
}
