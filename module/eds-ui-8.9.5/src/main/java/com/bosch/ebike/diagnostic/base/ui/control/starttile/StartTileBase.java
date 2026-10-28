package com.bosch.ebike.diagnostic.base.ui.control.starttile;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.paint.Paint;

public interface StartTileBase extends ControlDeactivationImpl {
   ObjectProperty<TileState> tileStateProperty();

   TileState getTileState();

   ObjectProperty<BdIcon> iconProperty();

   BdIcon getIcon();

   void setIcon(BdIcon var1);

   ObjectProperty<Paint> iconFillProperty();

   Paint getIconFill();

   void setIconFill(Paint var1);

   StringProperty headingProperty();

   String getHeading();

   void setHeading(String var1);

   StringProperty descriptionProperty();

   String getDescription();

   void setDescription(String var1);

   ObjectProperty<BdButtonProperty> btnDisabledActionProperty();

   BdButtonProperty getBtnDisabledActionProperty();

   void setBtnDisabledActionProperty(BdButtonProperty var1);
}
