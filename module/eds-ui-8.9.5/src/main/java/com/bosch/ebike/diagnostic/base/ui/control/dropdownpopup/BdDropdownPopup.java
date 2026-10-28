package com.bosch.ebike.diagnostic.base.ui.control.dropdownpopup;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerRunnable;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class BdDropdownPopup extends Pane {
   private final ObjectProperty<Region> textFieldToOrientAgainst = new SimpleObjectProperty<>();
   private final Runnable updatePosition = () -> {
      synchronized (this) {
         if (this.isVisible()) {
            Point2D offsets = this.calcOffsetsToMasterRegion();
            StackPane.setMargin(this, new Insets(offsets.getY(), 0.0, 0.0, offsets.getX()));
         }
      }
   };
   private final Runnable updateUpdatePositionListeners = () -> {
      Parent masterStackPane = this.getParent();
      if (masterStackPane != null) {
         for (Parent node = this.textFieldToOrientAgainst.get(); node != null && node != masterStackPane; node = node.getParent()) {
            ListenerHandle.createWeakReadableFor(node.boundsInParentProperty(), this.updatePosition).readAndSubscribe();
         }
      }
   };

   public BdDropdownPopup() {
      ListenerHandle.createWeakReadableFor(this.textFieldToOrientAgainst, this.updateUpdatePositionListeners).readAndSubscribe();
      ListenerHandle.createWeakReadableFor(this.parentProperty(), this.updateUpdatePositionListeners).readAndSubscribe();
      this.visibleProperty().addListener(new WeakReadableListenerRunnable<>(this.updatePosition));
      this.setVisible(true);
   }

   Point2D calcOffsetsToMasterRegion() {
      Region textField = this.textFieldToOrientAgainst.get();
      Parent masterStackPane = this.getParent();
      if (textField != null && masterStackPane != null) {
         Point2D offset = new Point2D(0.0, textField.getHeight());

         for (Parent nextNode = textField; nextNode != null && nextNode != masterStackPane; nextNode = nextNode.getParent()) {
            Bounds boundsInParent = nextNode.getBoundsInParent();
            Point2D additionalOffset = new Point2D(boundsInParent.getMinX(), boundsInParent.getMinY());
            offset = offset.add(additionalOffset);
         }

         return offset;
      } else {
         return new Point2D(0.0, 0.0);
      }
   }

   public Region getTextFieldToOrientAgainst() {
      return this.textFieldToOrientAgainst.get();
   }

   public ObjectProperty<Region> textFieldToOrientAgainstProperty() {
      return this.textFieldToOrientAgainst;
   }

   public void setTextFieldToOrientAgainst(Region textFieldToOrientAgainst) {
      this.textFieldToOrientAgainst.set(textFieldToOrientAgainst);
   }
}
