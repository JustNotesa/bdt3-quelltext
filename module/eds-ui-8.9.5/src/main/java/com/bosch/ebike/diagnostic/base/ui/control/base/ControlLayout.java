package com.bosch.ebike.diagnostic.base.ui.control.base;

import java.util.Map;
import javafx.beans.property.ObjectProperty;
import org.jetbrains.annotations.NotNull;

public interface ControlLayout {
   ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActionsProperty();

   void addPostLayoutAction(@NotNull Runnable var1, @NotNull ControlLayout.Frequency var2);

   void removePostLayoutAction(Runnable var1);

   enum Frequency {
      ONCE,
      ALWAYS;
   }
}
