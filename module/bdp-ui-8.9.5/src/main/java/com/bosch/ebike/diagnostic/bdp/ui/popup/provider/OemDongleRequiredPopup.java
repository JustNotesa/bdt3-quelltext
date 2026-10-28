package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.startuppopups.StartUpPopupTexts;
import com.google.inject.Inject;

public class OemDongleRequiredPopup {
   public static final String OEM_DONGLE_REQUIRED_POPUP = "oemDongleRequiredView";
   public static final String BTN_LOGOUT = "btnLogout";
   private final StartUpPopupTexts texts;

   @Inject
   OemDongleRequiredPopup(BdPropertiesFactory propertiesFactory) {
      this.texts = propertiesFactory.createTextProperties(StartUpPopupTexts.class);
   }

   void setupPopupForOemDongleRequired(BdSimplePopup popup) {
      popup.getView().setId("oemDongleRequiredView");
      popup.getViewModel().getIcons().add(BdIcon.USB_STICK);
      popup.getViewModel().iconColorProperty().set(BdColor.RED_TO_FUCHSIA);
      popup.getViewModel().titleTextProperty().bind(this.texts.titleOemDongleRequired());
      popup.getViewModel().descriptionTextProperty().bind(this.texts.textOemDongleRequired());
   }
}
