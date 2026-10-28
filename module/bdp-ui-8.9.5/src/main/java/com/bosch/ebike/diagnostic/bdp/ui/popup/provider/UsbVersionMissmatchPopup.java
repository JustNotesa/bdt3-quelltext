package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupImageProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import javax.inject.Inject;

public class UsbVersionMissmatchPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String USB_VERSION_MISSMATCH_POPUP_ID = "usbVersionMissmatchPopup";
   private static final PopupPriority popupPriority = PopupPriority.USB_MISSMATCH;

   @Inject
   UsbVersionMissmatchPopup(BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      UsbVersionMissmatchPopup.UsbVersionTexts texts = propertiesFactory.createTextProperties(UsbVersionMissmatchPopup.UsbVersionTexts.class);
      this.getViewModel().idProperty().set("usbVersionMissmatchPopup");
      this.getViewModel().getImages().add(new BdSimplePopupImageProperty(new Image("/images/bdp/app_icon.png"), true, 128.0));
      this.getViewModel().titleTextProperty().bind(texts.incompatibleBikeHeader());
      this.getViewModel().descriptionTextProperty().bind(texts.incompatibleBikeDescription());
   }

   public interface Provider {
      UsbVersionMissmatchPopup get();
   }

   @Bundle(tag = "diagnostic", prefix = "UsbVersion")
   public interface UsbVersionTexts extends TextProperties {
      StringBinding incompatibleBikeHeader();

      StringBinding incompatibleBikeDescription();
   }
}
