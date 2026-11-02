package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;

public class BpcImportFailedPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String BPC_IMPORT_FAILED_POPUP_ID = "bpcImportFailedPopup";
   private static final PopupPriority popupPriority = PopupPriority.BPC_IMPORT_FAILED;

   @Inject
   BpcImportFailedPopup(
      @Assisted Consumer<Boolean> consumer,
      @Assisted("heading") String heading,
      @Assisted("description") String description,
      BdPropertiesFactory propertiesFactory,
      BdFluentViewLoader viewLoader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("bpcImportFailedPopup");
      vm.closeActionProperty().set(() -> this.close(null));
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.titleTextProperty().set(heading);
      vm.descriptionTextProperty().set(description);
      vm.addPrimaryButton(sharedProperties.ok(), vm.closeActionProperty().get(), "btnOk");
   }

   public interface Provider {
      BpcImportFailedPopup get(Consumer<Boolean> consumer, @Assisted("heading") String heading, @Assisted("description") String description);
   }
}
