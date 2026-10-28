package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class ControlDeactivationBehavior implements ControlDeactivation {
   protected static final PseudoClass PSEUDO_CLASS_DEACTIVATED = PseudoClass.getPseudoClass("deactivated");
   protected final Node control;
   protected final Node disableNode;
   protected StringProperty _deactivationTextProperty = null;
   protected BooleanProperty _deactivatedProperty = null;

   public Node getControl() {
      return this.control;
   }

   public ControlDeactivationBehavior(Node control, Node disableNode) {
      this.control = control;
      this.disableNode = disableNode;
   }

   @Override
   public StringProperty deactivationTextProperty() {
      if (null == this._deactivationTextProperty) {
         this._deactivationTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._deactivationTextProperty, this::updateDeactivation).subscribe();
      }

      return this._deactivationTextProperty;
   }

   @Override
   public void setDeactivationText(String text) {
      this.deactivationTextProperty().set(text);
   }

   @Override
   public String getDeactivationText() {
      return null != this._deactivationTextProperty ? this.deactivationTextProperty().get() : null;
   }

   @Override
   public ReadOnlyBooleanProperty deactivatedProperty() {
      if (null == this._deactivatedProperty) {
         this._deactivatedProperty = new SimpleBooleanProperty(this.isDeactivated());
      }

      return this._deactivatedProperty;
   }

   @Override
   public boolean isDeactivated() {
      return null != this.getDeactivationText();
   }

   protected void updateDeactivation() {
      boolean isDeactivated = this.isDeactivated();
      if (null != this._deactivatedProperty) {
         this._deactivatedProperty.set(isDeactivated);
      }

      this.disableNode.setDisable(isDeactivated);
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_DEACTIVATED, isDeactivated);
   }
}
