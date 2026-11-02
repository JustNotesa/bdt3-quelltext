package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class DeleteBleDevice extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String DELETE_BLE_DEVICE_POPUP_ID = "deleteBleDevicePopup";
   public static final String BTN_OK = "btnOk";
   public static final String BTN_CANCEL = "btnCancel";
   private static final PopupPriority popupPriority = PopupPriority.DELETE_BLE_DEVICE;

   @Inject
   DeleteBleDevice(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), loader);
      DeleteBleDevice.PopupTexts texts = propertiesFactory.createTextProperties(DeleteBleDevice.PopupTexts.class);
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.getView().setId("deleteBleDevicePopup");
      this.getViewModel().closeActionProperty().set(() -> this.close(false));
      this.getViewModel().getIcons().add(BdIcon.BLUETOOTH);
      this.getViewModel().iconColorProperty().set(BdColor.BLUE_50);
      this.getViewModel().titleTextProperty().bind(texts.title());
      this.getViewModel().descriptionTextProperty().bind(texts.description());
      this.getViewModel().addPrimaryButton(sharedTexts.cancel(), this.getViewModel().closeActionProperty().get(), "btnCancel");
      this.getViewModel().addSecondaryButton(texts.btnDelete(), () -> this.close(true), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "DeleteBleDevice")
   interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding btnDelete();
   }

   public interface Provider {
      DeleteBleDevice get(Consumer<Boolean> consumer);
   }
}
