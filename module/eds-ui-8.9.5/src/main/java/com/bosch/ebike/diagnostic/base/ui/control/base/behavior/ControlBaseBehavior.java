package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Node;

public class ControlBaseBehavior implements ControlBase {
   protected final Node control;
   protected ObjectProperty<BdBackgroundType> backgroundTypeProperty = new SimpleObjectProperty<>(BdBackgroundType.PRIMARY);

   public ControlBaseBehavior(Node control) {
      this.control = control;
      control.getStyleClass().add(this.backgroundTypeProperty.get().getStyleClass());
      ListenerHandle.<BdBackgroundType>createFor(this.backgroundTypeProperty, (prev, curr) -> {
         if (prev != null) {
            control.getStyleClass().remove(prev.getStyleClass());
         }

         if (curr != null) {
            control.getStyleClass().add(curr.getStyleClass());
         }
      }).subscribe();
   }

   public Node getControl() {
      return this.control;
   }

   @Override
   public ObjectProperty<BdBackgroundType> backgroundTypeProperty() {
      return this.backgroundTypeProperty;
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }
}
