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

public class DiscardServicesPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String DISCARD_SERVICES_POPUP_ID = "discardServicesPopup";
   private static final PopupPriority popupPriority = PopupPriority.DISCARD_SERVICES;

   @Inject
   DiscardServicesPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      DiscardServicesPopup.PopupTexts popupText = propertiesFactory.createTextProperties(DiscardServicesPopup.PopupTexts.class);
      viewModel.idProperty().set("discardServicesPopup");
      viewModel.getIcons().add(BdIcon.DELETE);
      viewModel.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      viewModel.titleTextProperty().bind(popupText.title());
      viewModel.descriptionTextProperty().bind(popupText.description());
      viewModel.addPrimaryButton(popupText.cancel(), () -> this.close(false), "btnCancel");
      viewModel.addSecondaryButton(popupText.discard(), () -> this.close(true), "btnDiscard");
   }

   @Bundle(tag = "diagnostic", prefix = "DiscardServicesPopup")
   public interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding cancel();

      StringBinding discard();
   }

   public interface Provider {
      DiscardServicesPopup get(Consumer<Boolean> consumer);
   }
}
