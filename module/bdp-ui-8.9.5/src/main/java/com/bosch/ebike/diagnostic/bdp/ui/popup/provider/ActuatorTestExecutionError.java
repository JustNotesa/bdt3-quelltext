package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class ActuatorTestExecutionError extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String BTN_OK = "btnOk";
   private static final PopupPriority popupPriority = PopupPriority.ACTUATOR_TEST_EXECUTION_ERROR;

   @Inject
   public ActuatorTestExecutionError(BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      ActuatorTestExecutionError.PopupTexts textProperties = propertiesFactory.createTextProperties(ActuatorTestExecutionError.PopupTexts.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.closeActionProperty().setValue(() -> this.close(null));
      viewModel.addPrimaryButton(textProperties.generalWarningPopupButtonTextTestCouldNotStart(), viewModel.closeActionProperty().get(), "btnOk");
      viewModel.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      viewModel.titleTextProperty().bind(textProperties.generalWarningPopupTitleTestCouldNotStart());
      viewModel.descriptionTextProperty().bind(textProperties.generalWarningPopupTextTestCouldNotStart());
   }

   @Bundle(tag = "diagnostic", prefix = "ActuatorTestBasic")
   public interface PopupTexts extends TextProperties {
      StringBinding generalWarningPopupTitleTestCouldNotStart();

      StringBinding generalWarningPopupTextTestCouldNotStart();

      StringBinding generalWarningPopupButtonTextTestCouldNotStart();
   }

   public interface Provider {
      ActuatorTestExecutionError get();
   }
}
