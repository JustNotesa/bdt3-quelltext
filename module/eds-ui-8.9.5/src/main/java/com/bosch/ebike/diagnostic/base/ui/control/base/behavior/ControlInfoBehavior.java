package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class ControlInfoBehavior implements ControlInfo {
   protected static final PseudoClass PSEUDO_CLASS_INFO = PseudoClass.getPseudoClass("info");
   protected final Node control;
   protected ObjectProperty<Node> _infoContentProperty = null;
   protected StringProperty _infoTextProperty = null;
   protected BooleanProperty _infoProperty = null;

   public Node getControl() {
      return this.control;
   }

   public ControlInfoBehavior(Node control) {
      this.control = control;
   }

   @Override
   public ObjectProperty<Node> infoContentProperty() {
      if (null == this._infoContentProperty) {
         this._infoContentProperty = new SimpleObjectProperty<>(null);
         ListenerHandle.createReadableFor(this._infoContentProperty, this::updateInfo).subscribe();
      }

      return this._infoContentProperty;
   }

   @Override
   public void setInfoContent(Node content) {
      this.infoContentProperty().set(content);
   }

   @Override
   public Node getInfoContent() {
      return null != this._infoContentProperty ? this.infoContentProperty().get() : null;
   }

   @Override
   public StringProperty infoTextProperty() {
      if (null == this._infoTextProperty) {
         this._infoTextProperty = new SimpleStringProperty(null);
         ListenerHandle.createReadableFor(this._infoTextProperty, this::updateInfo).subscribe();
      }

      return this._infoTextProperty;
   }

   @Override
   public void setInfoText(String text) {
      this.infoTextProperty().set(text);
   }

   @Override
   public String getInfoText() {
      return null != this._infoTextProperty ? this.infoTextProperty().get() : null;
   }

   @Override
   public ReadOnlyBooleanProperty infoProperty() {
      if (null == this._infoProperty) {
         this._infoProperty = new SimpleBooleanProperty(this.hasInfo());
      }

      return this._infoProperty;
   }

   @Override
   public boolean hasInfo() {
      return null != this.getInfoContent() || null != this.getInfoText();
   }

   protected void updateInfo() {
      boolean hasInfo = this.hasInfo();
      if (null != this._infoProperty) {
         this._infoProperty.set(hasInfo);
      }

      this.control.pseudoClassStateChanged(PSEUDO_CLASS_INFO, hasInfo);
   }
}
