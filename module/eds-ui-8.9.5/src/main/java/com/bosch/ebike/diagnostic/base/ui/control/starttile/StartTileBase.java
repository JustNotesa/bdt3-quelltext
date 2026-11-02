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

   void setIcon(BdIcon icon);

   ObjectProperty<Paint> iconFillProperty();

   Paint getIconFill();

   void setIconFill(Paint fill);

   StringProperty headingProperty();

   String getHeading();

   void setHeading(String heading);

   StringProperty descriptionProperty();

   String getDescription();

   void setDescription(String description);

   ObjectProperty<BdButtonProperty> btnDisabledActionProperty();

   BdButtonProperty getBtnDisabledActionProperty();

   void setBtnDisabledActionProperty(BdButtonProperty bdButtonProperty);
}
