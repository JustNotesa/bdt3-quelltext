package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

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
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeleteIssuesOnBikeConfirmation extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DeleteIssuesOnBikeConfirmation.class);
   public static final String BTN_OK = "btnOk";
   private static final PopupPriority popupPriority = PopupPriority.CONFIRM_DELETE_ISSUES;

   @Inject
   public DeleteIssuesOnBikeConfirmation(BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      DeleteIssuesOnBikeConfirmation.PopupTexts textProperties = propertiesFactory.createTextProperties(DeleteIssuesOnBikeConfirmation.PopupTexts.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.closeActionProperty().setValue(() -> {
         LOGGER.debug("Delete issues: okay, popup closed.");
         this.close(null);
      });
      viewModel.addPrimaryButton(textProperties.deleteIssuesResultOkayCancel(), viewModel.closeActionProperty().get(), "btnOk");
      viewModel.getIcons().add(BdIcon.ALERT_SUCCESS_FILLED);
      viewModel.iconColorProperty().setValue(BdColor.OK);
      viewModel.titleTextProperty().bind(textProperties.deleteIssuesResultOkayTitle());
      viewModel.descriptionTextProperty().bind(textProperties.deleteIssuesResultOkayDescription());
   }

   @Bundle(tag = "diagnostic", prefix = "ProblemDiagnosticView")
   interface PopupTexts extends TextProperties {
      StringBinding deleteIssuesResultOkayCancel();

      StringBinding deleteIssuesResultOkayTitle();

      StringBinding deleteIssuesResultOkayDescription();
   }

   public interface Provider {
      DeleteIssuesOnBikeConfirmation get();
   }
}
