package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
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

public class EnterServicesPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String ENTER_SERVICES_POPUP_ID = "enterServicesPopup";
   private static final PopupPriority popupPriority = PopupPriority.ENTER_SERVICES;

   @Inject
   EnterServicesPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      EnterServicesPopup.PopupTexts popupText = propertiesFactory.createTextProperties(EnterServicesPopup.PopupTexts.class);
      viewModel.idProperty().set("enterServicesPopup");
      viewModel.getIcons().add(BdIcon.BOOK_SERVICE_WRENCH_ADD);
      viewModel.iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      viewModel.titleTextProperty().bind(popupText.title());
      viewModel.descriptionTextProperty().bind(popupText.description());
      BdCheckbox chbConsentGranted = new BdCheckbox();
      chbConsentGranted.selectedProperty().set(true);
      chbConsentGranted.labelTextProperty().bind(popupText.consentGranted());
      this.getView().contentRegionProperty().set(chbConsentGranted);
      viewModel.agreementTextProperty().bind(popupText.correctnessAssured());
      viewModel.agreedProperty().set(false);
      viewModel.addSecondaryButton(popupText.cancel(), () -> this.close(false), "btnCancel");
      BdButtonProperty btnConfirm = viewModel.addPrimaryButton(popupText.confirm(), () -> this.close(true), "btnConfirm");
      btnConfirm.disableProperty().bind(viewModel.agreedProperty().not().or(chbConsentGranted.selectedProperty().not()));
   }

   @Bundle(tag = "diagnostic", prefix = "EnterServicesPopup")
   public interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding consentGranted();

      StringBinding correctnessAssured();

      StringBinding cancel();

      StringBinding confirm();
   }

   public interface Provider {
      EnterServicesPopup get(Consumer<Boolean> consumer);
   }
}
