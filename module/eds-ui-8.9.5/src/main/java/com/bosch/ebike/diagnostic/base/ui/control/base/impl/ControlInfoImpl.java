package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public interface ControlInfoImpl extends ControlInfo {
   @Override
   default ObjectProperty<Node> infoContentProperty() {
      return this.getInfoImpl().infoContentProperty();
   }

   @Override
   default void setInfoContent(Node content) {
      this.getInfoImpl().setInfoContent(content);
   }

   @Override
   default Node getInfoContent() {
      return this.getInfoImpl().getInfoContent();
   }

   @Override
   default StringProperty infoTextProperty() {
      return this.getInfoImpl().infoTextProperty();
   }

   @Override
   default void setInfoText(String text) {
      this.getInfoImpl().setInfoText(text);
   }

   @Override
   default String getInfoText() {
      return this.getInfoImpl().getInfoText();
   }

   @Override
   default ReadOnlyBooleanProperty infoProperty() {
      return this.getInfoImpl().infoProperty();
   }

   @Override
   default boolean hasInfo() {
      return this.getInfoImpl().hasInfo();
   }

   ControlInfo getInfoImpl();
}
