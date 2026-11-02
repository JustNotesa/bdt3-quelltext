package com.bosch.ebike.diagnostic.base.ui.control.button;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlCollapseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlInfoImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLabelImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;

public interface BdButtonBase extends ControlBaseImpl, ControlDeactivationImpl, ControlCollapseImpl, ControlLabelImpl, ControlInfoImpl {
   ObjectProperty<BdButtonBase.ButtonType> typeProperty();

   void setType(BdButtonBase.ButtonType type);

   BdButtonBase.ButtonType getType();

   ObjectProperty<BdIcon> iconProperty();

   void setIcon(BdIcon icon);

   BdIcon getIcon();

   ObjectProperty<BdIcon> iconRightProperty();

   void setIconRight(BdIcon iconRight);

   BdIcon getIconRight();

   ObjectProperty<Node> graphicProperty();

   void setGraphic(Node graphic);

   Node getGraphic();

   BooleanProperty preferNoEllipsisProperty();

   void setPreferNoEllipsis(boolean preferNoEllipsis);

   boolean getPreferNoEllipsis();

   IntegerProperty maxLinesProperty();

   void setMaxLines(int maxLines);

   int getMaxLines();

   ObjectProperty<EventHandler<ActionEvent>> onActionProperty();

   void setOnAction(EventHandler<ActionEvent> onAction);

   EventHandler<ActionEvent> getOnAction();

   enum ButtonType {
      PRIMARY("bd-button--primary"),
      SECONDARY("bd-button--secondary"),
      TERTIARY("bd-button--tertiary"),
      INTEGRATED("bd-button--integrated"),
      BANNER("bd-button--banner");

      String styleClass;

      public String getStyleClass() {
         return this.styleClass;
      }

      ButtonType(String styleClass) {
         this.styleClass = styleClass;
      }
   }
}
