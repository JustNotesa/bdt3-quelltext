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
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class BoschDevNodeCleanServiceStartingPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BOSCH_DEV_NODE_CLEANER;
   public static final String BOSCH_DEV_NODE_CLEAN_SERVICE_STARTING = "devNodeCleanServiceStarting";

   @Inject
   private BoschDevNodeCleanServiceStartingPopup(BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory) {
      super(it -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BoschDevNodeCleanServiceStartingPopup.Texts texts = propertiesFactory.createTextProperties(BoschDevNodeCleanServiceStartingPopup.Texts.class);
      this.getView().setId("devNodeCleanServiceStarting");
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.getIcons().add(BdIcon.REFRESH);
      vm.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      vm.titleTextProperty().bind(texts.title());
      vm.descriptionTextProperty().bind(texts.descriptionStarting());
      vm.addButton(ButtonType.PRIMARY, texts.btnDismiss(), null, "btnDismiss", () -> this.close(null));
   }

   @Bundle(tag = "diagnostic", prefix = "BoschDevNodeCleanService")
   private interface Texts extends TextProperties {
      StringBinding title();

      StringBinding descriptionStarting();

      StringBinding btnDismiss();
   }
}
