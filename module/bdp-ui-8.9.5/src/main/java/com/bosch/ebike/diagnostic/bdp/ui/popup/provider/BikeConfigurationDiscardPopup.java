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
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class BikeConfigurationDiscardPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String SIMPLE_POPUP_CANCEL_BUTTON_ID = "cancelButton";
   public static final String SIMPLE_POPUP_OKAY_BUTTON_ID = "okayButton";
   private static final PopupPriority popupPriority = PopupPriority.DISCARD_BIKE_CONFIGURATION;

   @Inject
   BikeConfigurationDiscardPopup(@Assisted Runnable discardAction, BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      BikeConfigurationDiscardPopup.PopupTexts texts = propertiesFactory.createTextProperties(BikeConfigurationDiscardPopup.PopupTexts.class);
      BdSimplePopupViewModel popupViewModel = this.getViewModel();
      popupViewModel.titleTextProperty().bind(texts.discardPopupTitle());
      popupViewModel.descriptionTextProperty().bind(texts.discardPopupDescriptionSave());
      popupViewModel.getIcons().add(BdIcon.DELETE);
      popupViewModel.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      popupViewModel.addPrimaryButton(texts.discardPopupCancel(), () -> this.close(null), "cancelButton");
      popupViewModel.addSecondaryButton(texts.discardPopupOkay(), () -> {
         discardAction.run();
         this.close(null);
      }, "okayButton");
   }

   @Bundle(tag = "diagnostic", prefix = "BikeConfigurationView")
   public interface PopupTexts extends TextProperties {
      StringBinding discardPopupTitle();

      StringBinding discardPopupDescriptionSave();

      StringBinding discardPopupCancel();

      StringBinding discardPopupOkay();
   }

   public interface Provider {
      BikeConfigurationDiscardPopup get(Runnable discardAction);
   }
}
