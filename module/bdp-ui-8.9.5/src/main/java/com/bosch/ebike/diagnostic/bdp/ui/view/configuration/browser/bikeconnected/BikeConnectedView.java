package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;

public class BikeConnectedView extends BdView<BikeConnectedViewModel> {
   public static final String BIKE_CONNECTED_VIEW = "bikeConnectedView";
   public static final String ICO_BIKE_STATUS = "icoBikeStatus";
   public static final String TXT_BIKE_STATUS = "txtBikeStatus";
   protected static final PseudoClass CONNECTED = PseudoClass.getPseudoClass("connected");
   protected static final PseudoClass BOOTLOADER = PseudoClass.getPseudoClass("bootloader");
   @FXML
   private BdIconView icoBikeStatus;
   @FXML
   private BdText txtBikeStatus;

   @Override
   protected void doInitialize() {
      this.setupBikeConnectedBox();
   }

   private void setupBikeConnectedBox() {
      this.txtBikeStatus.textProperty().bind(this.getViewModel().bikeStateTextProperty());
      ListenerHandle.<EConnectedState>createReadableFor(this.getViewModel().connectionStateProperty(), value -> {
         if (value == EConnectedState.APPLICATION) {
            this.txtBikeStatus.pseudoClassStateChanged(CONNECTED, true);
            this.icoBikeStatus.pseudoClassStateChanged(CONNECTED, true);
            this.txtBikeStatus.pseudoClassStateChanged(BOOTLOADER, false);
            this.icoBikeStatus.pseudoClassStateChanged(BOOTLOADER, false);
         } else if (value == EConnectedState.BOOTLOADER) {
            this.txtBikeStatus.pseudoClassStateChanged(CONNECTED, false);
            this.icoBikeStatus.pseudoClassStateChanged(CONNECTED, false);
            this.txtBikeStatus.pseudoClassStateChanged(BOOTLOADER, true);
            this.icoBikeStatus.pseudoClassStateChanged(BOOTLOADER, true);
         } else {
            this.txtBikeStatus.pseudoClassStateChanged(CONNECTED, false);
            this.icoBikeStatus.pseudoClassStateChanged(CONNECTED, false);
            this.txtBikeStatus.pseudoClassStateChanged(BOOTLOADER, false);
            this.icoBikeStatus.pseudoClassStateChanged(BOOTLOADER, false);
         }
      }).readAndSubscribe();
      this.icoBikeStatus.getStyleClass().add(this.getViewModel().bikeStateStyleProperty().get());
      ListenerHandle.<String>createFor(this.getViewModel().bikeStateStyleProperty(), (obs, prev, curr) -> {
         this.icoBikeStatus.getStyleClass().remove(prev);
         this.icoBikeStatus.getStyleClass().add(curr);
      }).subscribe();
   }
}
