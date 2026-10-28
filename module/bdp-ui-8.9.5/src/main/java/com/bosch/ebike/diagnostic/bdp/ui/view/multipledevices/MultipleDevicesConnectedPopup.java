package com.bosch.ebike.diagnostic.bdp.ui.view.multipledevices;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class MultipleDevicesConnectedPopup {
   public static final String MULTIPLE_DEVICES_POPUP = "multipleDevicesView";
   private final MultipleDevicesConnectedPopupTexts texts;

   @Inject
   MultipleDevicesConnectedPopup(BdPropertiesFactory propertiesFactory) {
      this.texts = propertiesFactory.createTextProperties(MultipleDevicesConnectedPopupTexts.class);
   }

   public void setupSimplePopupForMultipleDevices(BdSimplePopup popup, MultipleDevicesConnected multipleDevicesConnected) {
      popup.getView().setId("multipleDevicesView");
      switch (multipleDevicesConnected) {
         case TWO_BIKES:
            this.configurePopupIconAndText(popup, BdIcon.BIKE_WITH_USB_ICON, BdIcon.BIKE_WITH_USB_ICON, this.texts.twoBikes());
            break;
         case BIKE_AND_BCT:
            this.configurePopupIconAndText(popup, BdIcon.BIKE_WITH_USB_ICON, BdIcon.BCT_WITH_USB_ICON, this.texts.bikeAndBct());
            break;
         case TWO_BCT:
            this.configurePopupIconAndText(popup, BdIcon.BCT_WITH_USB_ICON, BdIcon.BCT_WITH_USB_ICON, this.texts.twoBct());
      }

      popup.getViewModel().iconColorProperty().set(BdColor.RED_TO_FUCHSIA);
   }

   private void configurePopupIconAndText(BdSimplePopup popup, BdIcon firstIcon, BdIcon secondIcon, StringBinding texts) {
      popup.getViewModel().getIcons().add(firstIcon);
      popup.getViewModel().getIcons().add(secondIcon);
      popup.getViewModel().descriptionTextProperty().bind(texts);
   }
}
