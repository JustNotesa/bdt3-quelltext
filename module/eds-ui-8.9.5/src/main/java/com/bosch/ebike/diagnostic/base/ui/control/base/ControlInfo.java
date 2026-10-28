package com.bosch.ebike.diagnostic.base.ui.control.base;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;

public interface ControlInfo {
   ObjectProperty<Node> infoContentProperty();

   void setInfoContent(Node var1);

   Node getInfoContent();

   StringProperty infoTextProperty();

   void setInfoText(String var1);

   String getInfoText();

   ReadOnlyBooleanProperty infoProperty();

   boolean hasInfo();
}
