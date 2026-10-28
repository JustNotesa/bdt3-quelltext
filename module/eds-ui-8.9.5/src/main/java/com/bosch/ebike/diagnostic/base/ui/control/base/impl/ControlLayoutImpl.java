package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import java.util.Map;
import javafx.beans.property.ObjectProperty;
import org.jetbrains.annotations.NotNull;

public interface ControlLayoutImpl extends ControlLayout {
   @Override
   default void addPostLayoutAction(@NotNull Runnable action, @NotNull ControlLayout.Frequency frequency) {
      this.getLayoutImpl().addPostLayoutAction(action, frequency);
   }

   @Override
   default void removePostLayoutAction(Runnable action) {
      this.getLayoutImpl().removePostLayoutAction(action);
   }

   @Override
   default ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActionsProperty() {
      return this.getLayoutImpl().postLayoutActionsProperty();
   }

   ControlLayout getLayoutImpl();
}
