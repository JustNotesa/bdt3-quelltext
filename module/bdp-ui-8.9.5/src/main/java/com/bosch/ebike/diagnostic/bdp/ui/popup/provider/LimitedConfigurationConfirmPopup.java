package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class LimitedConfigurationConfirmPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String LIMITED_CONFIGURATION_CONFIRM_POPUP_ID = "limitedConfigurationConfirmPopup";
   private static final PopupPriority popupPriority = PopupPriority.LIMITED_CONFIG_CONFIRM;

   @Inject
   LimitedConfigurationConfirmPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().idProperty().set("limitedConfigurationConfirmPopup");
      LimitedConfigurationConfirmPopup.ContainerConflictTexts containerConflictTexts = propertiesFactory.createTextProperties(
         LimitedConfigurationConfirmPopup.ContainerConflictTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.addSecondaryButton(containerConflictTexts.normalMode(), () -> this.close(false), "btnCancel");
      vm.addPrimaryButton(containerConflictTexts.limitedMode(), () -> this.close(true), "btnOk");
      vm.titleTextProperty().bind(containerConflictTexts.header());
      vm.descriptionTextProperty().bind(containerConflictTexts.description());
      vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
   }

   @Bundle(tag = "diagnostic", prefix = "ContainerConflict")
   public interface ContainerConflictTexts extends TextProperties {
      StringBinding header();

      StringBinding description();

      StringBinding normalMode();

      StringBinding limitedMode();
   }

   public interface Provider {
      LimitedConfigurationConfirmPopup get(Consumer<Boolean> consumer);
   }
}
