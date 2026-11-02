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
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;

public class DuplicateConfigurationPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.DUPLICATE_CONFIGURATION;
   public static final String DUPLICATE_CONFIGURATION_POPUP_ID = "duplicateConfigurationPopup";

   @Inject
   DuplicateConfigurationPopup(@Assisted String name, @Assisted Runnable action, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      DuplicateConfigurationPopup.PopupTexts texts = propertiesFactory.createTextProperties(DuplicateConfigurationPopup.PopupTexts.class);
      DuplicateConfigurationPopup.ButtonTexts sharedTexts = propertiesFactory.createTextProperties(DuplicateConfigurationPopup.ButtonTexts.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("duplicateConfigurationPopup");
      vm.titleTextProperty().bind(texts.duplicateConfigurationPopupTitle());
      vm.descriptionTextProperty().bind(Bindings.concat(texts.duplicateConfigurationPopupDescription(), " ", name));
      vm.closeActionProperty().set(() -> {
         action.run();
         this.close(null);
      });
      vm.addPrimaryButton(sharedTexts.ok(), vm.closeActionProperty().get(), "btnCancel");
      vm.getIcons().add(BdIcon.DOCUMENT_COPY);
      vm.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
   }

   @Bundle(tag = "shared", prefix = "SharedProperties")
   interface ButtonTexts extends TextProperties {
      StringBinding ok();
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationBrowserView")
   interface PopupTexts extends TextProperties {
      StringBinding duplicateConfigurationPopupTitle();

      StringBinding duplicateConfigurationPopupDescription();
   }

   public interface Provider {
      DuplicateConfigurationPopup get(String name, Runnable action);
   }
}
