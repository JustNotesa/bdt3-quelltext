package com.bosch.ebike.diagnostic.bdp.ui.view.login.boschserverdown;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.google.inject.Inject;
import javafx.scene.layout.VBox;
import javafx.stage.Window;
import javafx.stage.WindowEvent;
import org.jetbrains.annotations.NotNull;

public class BoschServerDownPopup {
   public static final String BOSCH_SERVER_DOWN_POPUP_ID = "boschServerDownPopup";
   public static final String RESET_PROXY_SETTINGS_BUTTON_ID = "btnResetProxySettings";
   private final BoschServerDownTexts boschServerDownTexts;
   private final Settings settings;

   @Inject
   public BoschServerDownPopup(BdPropertiesFactory bdPropertiesFactory, Settings settings) {
      this.boschServerDownTexts = bdPropertiesFactory.createTextProperties(BoschServerDownTexts.class);
      this.settings = settings;
   }

   public void configurePopup(BdSimplePopup popup) {
      BdSimplePopupViewModel popupViewModel = popup.getViewModel();
      popupViewModel.idProperty().set("boschServerDownPopup");
      popupViewModel.titleTextProperty().bind(this.boschServerDownTexts.txtBoschServerDownTitle());
      popupViewModel.descriptionTextProperty().bind(this.boschServerDownTexts.txtDescription());
      if (this.isProxyEnabled()) {
         VBox contentBox = this.createResetProxySettingsBox(popup);
         popup.getView().contentRegionProperty().set(contentBox);
      }

      popupViewModel.getIcons().add(BdIcon.DATA_LOSS);
      popupViewModel.iconColorProperty().set(BdColor.ERROR);
      popupViewModel.addPrimaryButton(this.boschServerDownTexts.ok(), () -> popup.close(null), "btnOk");
      popupViewModel.closeActionProperty().setValue(() -> popup.close(null));
   }

   private boolean isProxyEnabled() {
      ProxyMode proxyMode = this.settings.get(Setting.ProxyMode);
      return proxyMode != null && proxyMode != ProxyMode.DISABLE;
   }

   @NotNull
   private VBox createResetProxySettingsBox(BdSimplePopup popup) {
      VBox contentBox = new VBox();
      BdLabel resetProxySettingsText = new BdLabel();
      BdButton resetProxySettingsButton = new BdButton();
      resetProxySettingsText.getStyleClass().addAll("popup-description-text", "bd-font-weight--light");
      resetProxySettingsText.textProperty().bind(this.boschServerDownTexts.txtResetProxySettingsDescription());
      resetProxySettingsButton.setType(ButtonType.TERTIARY);
      resetProxySettingsButton.labelTextProperty().bind(this.boschServerDownTexts.txtResetProxySettingsButton());
      resetProxySettingsButton.setId("btnResetProxySettings");
      resetProxySettingsButton.setOnAction(e -> {
         this.resetProxySettings();
         Window window = popup.getView().getScene().getWindow();
         popup.close(null);
         window.fireEvent(new WindowEvent(window, WindowEvent.WINDOW_CLOSE_REQUEST));
      });
      contentBox.getChildren().addAll(resetProxySettingsText, resetProxySettingsButton);
      return contentBox;
   }

   private void resetProxySettings() {
      this.settings.put(Setting.ProxyMode, null);
      this.settings.put(Setting.ProxyAddress, null);
      this.settings.put(Setting.ProxyPort, null);
   }
}
