package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.jetbrains.annotations.NotNull;

public class ControlLayoutProperty implements ControlLayout, ControlProperty<ControlLayout> {
   protected final ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActionsProperty = new SimpleObjectProperty<>(
      Collections.synchronizedMap(new HashMap<>())
   );

   @Override
   public void addPostLayoutAction(@NotNull Runnable action, @NotNull ControlLayout.Frequency frequency) {
      this.postLayoutActionsProperty.get().put(action, frequency);
   }

   @Override
   public void removePostLayoutAction(Runnable action) {
      this.postLayoutActionsProperty.get().remove(action);
   }

   @Override
   public ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActionsProperty() {
      return this.postLayoutActionsProperty;
   }

   public void assign(ControlLayout control) {
      control.postLayoutActionsProperty().get().putAll(this.postLayoutActionsProperty.get());
      this.postLayoutActionsProperty.bindBidirectional(control.postLayoutActionsProperty());
   }

   public void unassign(ControlLayout boundControl) {
      this.postLayoutActionsProperty.unbindBidirectional(boundControl.postLayoutActionsProperty());
   }
}
