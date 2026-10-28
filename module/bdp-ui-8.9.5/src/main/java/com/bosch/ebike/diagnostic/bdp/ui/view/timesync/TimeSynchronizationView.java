package com.bosch.ebike.diagnostic.bdp.ui.view.timesync;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public class TimeSynchronizationView extends BdSimplePopupViewBase<TimeSynchronizationViewModel> {
   public static final String TIME_SYNCHRONIZATION_VIEW = "timeSynchronizationView";

   @Override
   protected void extend() {
      BdIconView icoInfo = new BdIconView(BdIcon.ALERT_INFO);
      icoInfo.getStyleClass().add("bd-font-size--20");
      BdLabel txtInfo = new BdLabel();
      txtInfo.getStyleClass().add("bd-font-size--16");
      this.viewModel.infoLabelProperty().assign(txtInfo);
      HBox infoContent = new HBox(icoInfo, txtInfo);
      infoContent.setAlignment(Pos.CENTER_LEFT);
      infoContent.setSpacing(15.0);
      infoContent.visibleProperty().bind(txtInfo.visibleProperty());
      infoContent.managedProperty().bind(txtInfo.managedProperty());
      this.contentRegionProperty().set(infoContent);
   }
}
