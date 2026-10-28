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
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class ConfigurationNameAlreadyExistsPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String BTN_OK = "btnOk";
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_NAME_EXISTS;

   @Inject
   public ConfigurationNameAlreadyExistsPopup(BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ConfigurationNameAlreadyExistsPopup.Texts textProperties = propertiesFactory.createTextProperties(ConfigurationNameAlreadyExistsPopup.Texts.class);
      TxtProperties sharedTextProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.titleTextProperty().bind(textProperties.problemSavingConfiguration());
      vm.descriptionTextProperty().bind(textProperties.duplicateName());
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.addPrimaryButton(sharedTextProperties.ok(), () -> this.close(null), "btnOk");
   }

   public interface Provider {
      ConfigurationNameAlreadyExistsPopup get();
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationOverviewView")
   public interface Texts extends TextProperties {
      StringBinding problemSavingConfiguration();

      StringBinding duplicateName();
   }
}
