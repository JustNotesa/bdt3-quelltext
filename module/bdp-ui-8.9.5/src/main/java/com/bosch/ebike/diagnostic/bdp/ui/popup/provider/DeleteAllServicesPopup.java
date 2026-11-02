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
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class DeleteAllServicesPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.DELETE_ALL_SERVICES;
   public static final String DELETE_ALL_SERVICES_POPUP_ID = "deleteAllServicesPopup";

   @Inject
   DeleteAllServicesPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      DeleteAllServicesPopup.PopupTexts texts = propertiesFactory.createTextProperties(DeleteAllServicesPopup.PopupTexts.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.idProperty().set("deleteAllServicesPopup");
      viewModel.getIcons().add(BdIcon.DELETE);
      viewModel.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      viewModel.titleTextProperty().bind(texts.title());
      viewModel.descriptionTextProperty().bind(texts.description());
      viewModel.agreementTextProperty().bind(texts.consentGranted());
      viewModel.agreedProperty().set(false);
      viewModel.addPrimaryButton(texts.cancel(), () -> this.close(false), "btnCancel");
      BdButtonProperty btnConfirm = viewModel.addSecondaryButton(texts.confirm(), () -> this.close(true), "btnConfirm");
      btnConfirm.disableProperty().bind(viewModel.agreedProperty().not());
   }

   @Bundle(tag = "diagnostic", prefix = "DeleteAllServicesPopup")
   public interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding consentGranted();

      StringBinding cancel();

      StringBinding confirm();
   }

   public interface Provider {
      DeleteAllServicesPopup get(Consumer<Boolean> consumer);
   }
}
