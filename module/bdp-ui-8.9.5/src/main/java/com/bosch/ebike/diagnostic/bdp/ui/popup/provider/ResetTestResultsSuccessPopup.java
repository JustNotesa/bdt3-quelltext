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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class ResetTestResultsSuccessPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.RESET_TEST_RESULTS_SUCCESS;
   public static final String RESET_TEST_RESULTS_SUCCESS = "ResetTestResultsSuccessPopup";
   public static final String BTN_OK = "btnOk";

   @Inject
   ResetTestResultsSuccessPopup(BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ResetTestResultsSuccessPopup.PopupTexts texts = propertiesFactory.createTextProperties(ResetTestResultsSuccessPopup.PopupTexts.class);
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.getViewModel().idProperty().set("ResetTestResultsSuccessPopup");
      this.getViewModel().getIcons().add(BdIcon.RESET);
      this.getViewModel().iconColorProperty().set(BdColor.BLUE_50);
      this.getViewModel().titleTextProperty().bind(texts.title());
      this.getViewModel().descriptionTextProperty().bind(texts.description());
      this.getViewModel().closeActionProperty().set(() -> this.close(null));
      this.getViewModel().addPrimaryButton(sharedTexts.ok(), () -> this.close(null), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "ResetTestResultsSuccess")
   interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();
   }

   public interface Provider {
      ResetTestResultsSuccessPopup get();
   }
}
