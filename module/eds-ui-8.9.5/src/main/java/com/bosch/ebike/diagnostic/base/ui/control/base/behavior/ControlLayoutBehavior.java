package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Parent;
import javafx.scene.Scene;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ControlLayoutBehavior implements ControlLayout {
   private static final Logger LOGGER = LoggerFactory.getLogger(ControlLayoutBehavior.class);
   protected final Parent control;
   protected final ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActions = new SimpleObjectProperty<>(
      Collections.synchronizedMap(new HashMap<>())
   );

   public ControlLayoutBehavior(Parent control) {
      this.control = control;
   }

   public Parent getControl() {
      return this.control;
   }

   @Override
   public ObjectProperty<Map<Runnable, ControlLayout.Frequency>> postLayoutActionsProperty() {
      return this.postLayoutActions;
   }

   @Override
   public void addPostLayoutAction(@NotNull Runnable action, @NotNull ControlLayout.Frequency frequency) {
      synchronized ((Map)this.postLayoutActions.get()) {
         this.postLayoutActions.get().put(action, frequency);
      }
   }

   @Override
   public void removePostLayoutAction(Runnable action) {
      synchronized ((Map)this.postLayoutActions.get()) {
         this.postLayoutActions.get().remove(action);
      }
   }

   public void performPostLayoutChildren() {
      if (!this.control.isNeedsLayout()) {
         final Scene scene = this.control.getScene();
         if (scene != null) {
            scene.addPostLayoutPulseListener(new Runnable() {
               @Override
               public void run() {
                  List<Runnable> runnables = new ArrayList<>();
                  synchronized ((Map)ControlLayoutBehavior.this.postLayoutActions.get()) {
                     runnables.addAll(ControlLayoutBehavior.this.postLayoutActions.get().keySet());
                     ControlLayoutBehavior.this.postLayoutActions.get().values().removeIf(value -> value.equals(ControlLayout.Frequency.ONCE));
                  }

                  runnables.forEach(Runnable::run);
                  scene.removePostLayoutPulseListener(this);
               }
            });
         } else {
            LOGGER.warn("Unable to queue requested post layout action");
         }
      }
   }
}
