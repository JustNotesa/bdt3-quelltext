package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus;

import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlBaseImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

public interface ComponentUpdateStatusTileBase extends ControlBaseImpl {
   ObjectProperty<Image> imageProperty();

   ObjectProperty<Integer> percentProperty();

   ObjectProperty<BdIcon> iconProperty();

   ObjectProperty<ComponentUpdateStatusTileBase.State> stateProperty();

   enum State {
      PASSIVE,
      ACTIVE,
      ERROR,
      WARNING,
      SUCCESS;
   }
}
