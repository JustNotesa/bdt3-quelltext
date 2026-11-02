package com.bosch.ebike.diagnostic.bdp.ui.bct.view.resetbatterydatapopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class BctResetSavedDataPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String BCT_RESET_SAVED_DATA_POPUP = "bctResetSavedDataPopup";
   public static final String BCT_RESET_SAVED_DATA_POPUP_CANCEL = "bctResetSavedDataPopupCancel";
   public static final String BCT_RESET_SAVED_DATA_POPUP_OK = "bctResetSavedDataPopupOk";
   private static final PopupPriority popupPriority = PopupPriority.BCT_RESET_SAVED_DATA;

   @Inject
   public BctResetSavedDataPopup(
      @Assisted Consumer<Boolean> consumer, BdFluentViewLoader viewLoader, SharedProperties sharedProperties, BdPropertiesFactory propertiesFactory
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BctResetSavedDataPopup.PopupTexts texts = propertiesFactory.createTextProperties(BctResetSavedDataPopup.PopupTexts.class);
      this.getView().setId("bctResetSavedDataPopup");
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.closeActionProperty().set(() -> this.close(false));
      vm.titleTextProperty().bind(texts.title());
      vm.descriptionTextProperty().bind(texts.description());
      vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      vm.addPrimaryButton(sharedProperties.getTextProperty().cancel(), () -> this.close(false), "bctResetSavedDataPopupCancel");
      vm.addSecondaryButton(texts.deleteDataButton(), () -> this.close(true), "bctResetSavedDataPopupOk");
   }

   @Bundle(tag = "bct", prefix = "BctResetSavedDataPopupTexts")
   interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding deleteDataButton();
   }

   public interface Provider {
      BctResetSavedDataPopup get(Consumer<Boolean> consumer);
   }
}
