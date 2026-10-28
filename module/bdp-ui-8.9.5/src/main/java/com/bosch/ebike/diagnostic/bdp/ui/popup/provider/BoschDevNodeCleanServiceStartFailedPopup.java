package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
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

public class BoschDevNodeCleanServiceStartFailedPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BOSCH_DEV_NODE_CLEANER;
   public static final String BOSCH_DEV_NODE_CLEAN_SERVICE_START_FAILED = "devNodeCleanServiceStartFailed";

   @Inject
   private BoschDevNodeCleanServiceStartFailedPopup(BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory) {
      super(it -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BoschDevNodeCleanServiceStartFailedPopup.Texts texts = propertiesFactory.createTextProperties(BoschDevNodeCleanServiceStartFailedPopup.Texts.class);
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      this.getView().setId("devNodeCleanServiceStartFailed");
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.iconColorProperty().set(BdColor.RED);
      vm.titleTextProperty().bind(texts.title());
      vm.descriptionTextProperty().bind(texts.descriptionStartFailed());
      vm.addButton(ButtonType.PRIMARY, sharedProperties.ok(), null, "btnDismiss", () -> this.close(null));
   }

   @Bundle(tag = "diagnostic", prefix = "BoschDevNodeCleanService")
   private interface Texts extends TextProperties {
      StringBinding title();

      StringBinding descriptionStartFailed();
   }
}
