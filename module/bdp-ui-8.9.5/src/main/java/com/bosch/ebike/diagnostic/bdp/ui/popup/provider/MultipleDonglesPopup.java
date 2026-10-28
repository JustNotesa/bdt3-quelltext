package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.startuppopups.StartUpPopupTexts;
import com.google.inject.Inject;

public class MultipleDonglesPopup {
   public static final String MULTIPLE_DONGLES_POPUP = "multipleDongleView";
   private final StartUpPopupTexts texts;

   @Inject
   MultipleDonglesPopup(BdPropertiesFactory propertiesFactory) {
      this.texts = propertiesFactory.createTextProperties(StartUpPopupTexts.class);
   }

   void setupSimplePopupForMultipleDongles(BdSimplePopup popup) {
      popup.getView().setId("multipleDongleView");
      popup.getViewModel().getIcons().add(BdIcon.USB_STICK);
      popup.getViewModel().getIcons().add(BdIcon.USB_STICK);
      popup.getViewModel().iconColorProperty().set(BdColor.RED_TO_FUCHSIA);
      popup.getViewModel().titleTextProperty().bind(this.texts.titleMultipleDongle());
      popup.getViewModel().descriptionTextProperty().bind(this.texts.textMultipelDongle());
   }
}
