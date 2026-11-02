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
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class DiscardConfigurationPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.DISCARD_CONFIGURATION;
   public static final String DISCARD_CONFIGURATION_POPUP_ID = "discardConfigurationPopup";

   @Inject
   DiscardConfigurationPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      DiscardConfigurationPopup.PopupTexts texts = propertiesFactory.createTextProperties(DiscardConfigurationPopup.PopupTexts.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("discardConfigurationPopup");
      vm.closeActionProperty().set(() -> this.close(false));
      vm.descriptionTextProperty().bind(texts.discardPopupDescriptionSave());
      vm.titleTextProperty().bind(texts.discardPopupTitle());
      vm.addPrimaryButton(texts.discardPopupCancel(), () -> this.close(false), "btnCancel");
      vm.addSecondaryButton(texts.discardPopupOkay(), () -> this.close(true), "btnOk");
      vm.getIcons().add(BdIcon.DELETE);
      vm.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationBrowserView")
   interface PopupTexts extends TextProperties {
      StringBinding discardPopupTitle();

      StringBinding discardPopupDescriptionSave();

      StringBinding discardPopupCancel();

      StringBinding discardPopupOkay();
   }

   public interface Provider {
      DiscardConfigurationPopup get(Consumer<Boolean> consumer);
   }
}
