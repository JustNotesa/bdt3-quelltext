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

public class ResetServiceInspectionResultsSuccessPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.RESET_TEST_RESULTS_SUCCESS;
   public static final String RESET_SERVICE_INSPECTION_RESULTS_SUCCESS = "ResetServiceInspectionResultsSuccessPopup";
   public static final String BTN_OK = "btnOk";

   @Inject
   ResetServiceInspectionResultsSuccessPopup(BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ResetServiceInspectionResultsSuccessPopup.PopupTexts texts = propertiesFactory.createTextProperties(
         ResetServiceInspectionResultsSuccessPopup.PopupTexts.class
      );
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.getViewModel().idProperty().set("ResetServiceInspectionResultsSuccessPopup");
      this.getViewModel().getIcons().add(BdIcon.RESET);
      this.getViewModel().iconColorProperty().set(BdColor.BLUE_50);
      this.getViewModel().titleTextProperty().bind(texts.successTitle());
      this.getViewModel().descriptionTextProperty().bind(texts.successDescription());
      this.getViewModel().closeActionProperty().set(() -> this.close(null));
      this.getViewModel().addPrimaryButton(sharedTexts.ok(), () -> this.close(null), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceInspectionView")
   interface PopupTexts extends TextProperties {
      StringBinding successTitle();

      StringBinding successDescription();
   }

   public interface Provider {
      ResetServiceInspectionResultsSuccessPopup get();
   }
}
