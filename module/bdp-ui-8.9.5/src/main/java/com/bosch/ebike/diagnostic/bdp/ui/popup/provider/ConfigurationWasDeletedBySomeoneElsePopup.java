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
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;

public class ConfigurationWasDeletedBySomeoneElsePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String BTN_OK = "btnOk";
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_REMOTE_DELETE;

   @Inject
   public ConfigurationWasDeletedBySomeoneElsePopup(@Assisted Runnable onOk, BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ConfigurationWasDeletedBySomeoneElsePopup.Texts textProperties = propertiesFactory.createTextProperties(
         ConfigurationWasDeletedBySomeoneElsePopup.Texts.class
      );
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.titleTextProperty().bind(textProperties.transferCancelled());
      vm.descriptionTextProperty().bind(textProperties.selectedConfigurationWasDeleted());
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      BdButtonProperty button = vm.addPrimaryButton(sharedProperties.ok(), () -> {
         this.close(null);
         onOk.run();
      }, "btnOk");
      this.getPopup().setInitialFocusedNode(this.getView().getButtonMap().get(button));
   }

   public interface Provider {
      ConfigurationWasDeletedBySomeoneElsePopup get(Runnable onOk);
   }

   @Bundle(tag = "diagnostic", prefix = "ProductionView")
   public interface Texts extends TextProperties {
      StringBinding transferCancelled();

      StringBinding selectedConfigurationWasDeleted();
   }
}
