package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class LogLocationView extends BdSimplePopupViewBase<LogLocationViewModel> {
   public static final String LOG_LOCATION_VIEW = "logLocationView";
   public static final String TXT_LOG_DIRECTORY_LABEL = "txtLogDirectoryLabel";
   public static final String BTN_STORE = "btnStore";

   @Override
   protected void extend() {
      this.setId("logLocationView");
      this.contentRegionProperty().set(this.createContent());
   }

   private VBox createContent() {
      VBox vbox = new VBox();
      vbox.setSpacing(5.0);
      BdLabelText labeledTextBox = new BdLabelText();
      labeledTextBox.prefWidthProperty().bind(vbox.widthProperty());
      this.viewModel.getLogLocationTextBoxProperty().assign(labeledTextBox);
      HBox infoHBox = new HBox();
      infoHBox.setSpacing(5.0);
      BdIconView infoIcon = new BdIconView(BdIcon.INFO_I);
      infoIcon.getStyleClass().add("bd-font-size--18");
      BdLabel infoLabel = new BdLabel();
      infoLabel.getStyleClass().add("bd-font-size--14");
      infoLabel.textProperty().bind(this.viewModel.getTextProperties().locationNotFoundNotice());
      infoHBox.getChildren().addAll(infoIcon, infoLabel);
      vbox.getChildren().addAll(labeledTextBox, infoHBox);
      return vbox;
   }
}
