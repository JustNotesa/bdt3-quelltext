package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.guide;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import javax.inject.Inject;

public class BluetoothGuidePopup extends BdJavaViewPopup<BluetoothGuideView, BluetoothGuideViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BLUETOOTH_GUIDANCE;
   public static final String BTN_BACK = "btnBack";

   @Inject
   BluetoothGuidePopup(BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      BluetoothGuidePopupTexts texts = propertiesFactory.createTextProperties(BluetoothGuidePopupTexts.class);
      this.getViewModel().closeActionProperty().set(() -> this.close(null));
      this.getViewModel().titleTextProperty().bind(texts.title());
      this.getViewModel().descriptionTextProperty().bind(texts.description());
      this.getViewModel().addPrimaryButton(texts.buttonBack(), this.getViewModel().closeActionProperty().get(), "btnBack");
   }

   public interface Provider {
      BluetoothGuidePopup get();
   }
}
