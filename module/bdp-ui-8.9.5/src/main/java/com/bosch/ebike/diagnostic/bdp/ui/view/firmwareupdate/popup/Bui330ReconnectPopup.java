package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.popup;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;

public class Bui330ReconnectPopup {
   public static final String BUI330_RECONNECT_POPUP_ID = "Bui330ReconnectPopup";
   private final Bui330ReconnectTexts texts;

   @Inject
   public Bui330ReconnectPopup(BdPropertiesFactory bdPropertiesFactory) {
      this.texts = bdPropertiesFactory.createTextProperties(Bui330ReconnectTexts.class);
   }

   public void configurePopup(BdSimplePopup popup) {
      BdSimplePopupViewModel popupViewModel = popup.getViewModel();
      popupViewModel.idProperty().set("Bui330ReconnectPopup");
      popupViewModel.titleTextProperty().bind(this.texts.title());
      popupViewModel.descriptionTextProperty().bind(this.texts.description());
      popupViewModel.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      popupViewModel.iconColorProperty().set(BdColor.WARNING);
      popupViewModel.addPrimaryButton(this.texts.ok(), () -> popup.close(null), "btnOk");
      popupViewModel.closeActionProperty().setValue(() -> popup.close(null));
   }
}
