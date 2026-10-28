package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public class ControlInfoProperty implements ControlInfo, ControlProperty<ControlInfo> {
   ObjectPropertyProperty<Node> infoContentPropertyProperty = new ObjectPropertyProperty<>();
   StringPropertyProperty infoTextPropertyProperty = new StringPropertyProperty();
   BooleanProperty infoProperty = new SimpleBooleanProperty();

   @Override
   public ObjectProperty<Node> infoContentProperty() {
      return this.infoContentPropertyProperty.property();
   }

   @Override
   public void setInfoContent(Node content) {
      this.infoContentPropertyProperty.set(content);
   }

   @Override
   public Node getInfoContent() {
      return this.infoContentPropertyProperty.get();
   }

   @Override
   public StringProperty infoTextProperty() {
      return this.infoTextPropertyProperty.property();
   }

   @Override
   public void setInfoText(String text) {
      this.infoTextPropertyProperty.set(text);
   }

   @Override
   public String getInfoText() {
      return this.infoTextPropertyProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty infoProperty() {
      return this.infoProperty;
   }

   @Override
   public boolean hasInfo() {
      return this.infoProperty().get();
   }

   public void assign(ControlInfo control) {
      this.infoContentPropertyProperty.assign(control.infoContentProperty());
      this.infoTextPropertyProperty.assign(control.infoTextProperty());
      this.infoProperty.bind(control.infoProperty());
   }

   public void unassign(ControlInfo boundControl) {
      this.infoContentPropertyProperty.unassign(boundControl.infoContentProperty());
      this.infoTextPropertyProperty.unassign(boundControl.infoTextProperty());
      this.infoProperty.unbind();
   }
}
