package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class ControlLabelBehavior implements ControlLabel {
   protected static final PseudoClass PSEUDO_CLASS_LABEL = PseudoClass.getPseudoClass("label");
   protected static final PseudoClass PSEUDO_CLASS_ASTERISK = PseudoClass.getPseudoClass("asterisk");
   protected final Node control;
   protected StringProperty _labelTextProperty = null;
   protected BooleanProperty _labelProperty = null;
   protected StringProperty _asteriskTextProperty = null;
   protected BooleanProperty _asteriskProperty = null;

   public ControlLabelBehavior(Node control) {
      this.control = control;
   }

   public Node getControl() {
      return this.control;
   }

   @Override
   public StringProperty labelTextProperty() {
      if (null == this._labelTextProperty) {
         this._labelTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._labelTextProperty, this::onLabelTextChanged).subscribe();
      }

      return this._labelTextProperty;
   }

   @Override
   public void setLabelText(String labelText) {
      this.labelTextProperty().set(labelText);
   }

   @Override
   public String getLabelText() {
      return null != this._labelTextProperty ? this.labelTextProperty().get() : null;
   }

   protected void onLabelTextChanged() {
      boolean hasLabel = this.hasLabel();
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_LABEL, hasLabel);
      if (null != this._labelProperty) {
         this._labelProperty.set(hasLabel);
      }
   }

   @Override
   public ReadOnlyBooleanProperty labelProperty() {
      if (null == this._labelProperty) {
         this._labelProperty = new SimpleBooleanProperty(this.hasLabel());
      }

      return this._labelProperty;
   }

   @Override
   public boolean hasLabel() {
      return null != this.getLabelText();
   }

   @Override
   public StringProperty asteriskTextProperty() {
      if (null == this._asteriskTextProperty) {
         this._asteriskTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._asteriskTextProperty, this::onAsteriskTextChanged).subscribe();
      }

      return this._asteriskTextProperty;
   }

   @Override
   public void setAsteriskText(String asteriskText) {
      this.asteriskTextProperty().set(asteriskText);
   }

   @Override
   public String getAsteriskText() {
      return null != this._asteriskTextProperty ? this.asteriskTextProperty().get() : null;
   }

   protected void onAsteriskTextChanged() {
      boolean hasAsterisk = this.hasAsterisk();
      this.control.pseudoClassStateChanged(PSEUDO_CLASS_ASTERISK, hasAsterisk);
      if (null != this._asteriskProperty) {
         this._asteriskProperty.set(hasAsterisk);
      }
   }

   @Override
   public ReadOnlyBooleanProperty asteriskProperty() {
      if (null == this._asteriskProperty) {
         this._asteriskProperty = new SimpleBooleanProperty(this.hasAsterisk());
      }

      return this._asteriskProperty;
   }

   @Override
   public boolean hasAsterisk() {
      return null != this.getAsteriskText();
   }
}
