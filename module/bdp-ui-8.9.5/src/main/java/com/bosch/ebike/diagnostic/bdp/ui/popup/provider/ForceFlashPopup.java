package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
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
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;

public class ForceFlashPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.FORCE_FLASH;
   public static final String FORCE_FLASH_VIEW = "forceFlashView";
   public static final String BTN_OK = "btnOk";
   private final ForceFlashPopup.ForceFlashPopupTexts texts;
   private final TxtProperties sharedTexts;

   @Inject
   ForceFlashPopup(@Assisted boolean isBootloaderForceUpdate, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.texts = propertiesFactory.createTextProperties(ForceFlashPopup.ForceFlashPopupTexts.class);
      this.sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.configureBasicForceFlash();
      if (isBootloaderForceUpdate) {
         this.getViewModel().descriptionTextProperty().bind(this.texts.forceFlashBlSetDetails());
      } else {
         this.getViewModel().descriptionTextProperty().bind(this.texts.forceFlashSetDetails());
      }
   }

   @NotNull
   private void configureBasicForceFlash() {
      this.getView().setId("forceFlashView");
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.closeActionProperty().set(() -> this.close(null));
      vm.getIcons().add(BdIcon.CLOUD_DOWNLOAD);
      vm.iconColorProperty().set(BdColor.WARNING);
      vm.titleTextProperty().bind(this.texts.forceFlashSet());
      BdButtonProperty bdButtonProperty = vm.addPrimaryButton(this.sharedTexts.ok(), vm.closeActionProperty().get(), "btnOk");
      this.getPopup().initialFocusedNodeProperty().set(this.getView().getButtonMap().get(bdButtonProperty));
   }

   @Bundle(tag = "diagnostic", prefix = "BdApplicationViewPopups")
   public interface ForceFlashPopupTexts extends TextProperties {
      StringBinding forceFlashSet();

      StringBinding forceFlashSetDetails();

      StringBinding forceFlashBlSetDetails();
   }

   public interface Provider {
      ForceFlashPopup get(boolean isBootloaderForceUpdate);
   }
}
