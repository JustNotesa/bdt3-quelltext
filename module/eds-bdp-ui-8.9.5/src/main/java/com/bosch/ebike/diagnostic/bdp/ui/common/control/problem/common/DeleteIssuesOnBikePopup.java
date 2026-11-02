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
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeleteIssuesOnBikePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DeleteIssuesOnBikePopup.class);
   public static final String BTN_OK = "btnOk";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String DELETE_ISSUES_ON_BIKE_POPUP_ID = "deleteIssuesOnBikePopup";
   private static final PopupPriority popupPriority = PopupPriority.DELETE_ISSUES;

   @Inject
   DeleteIssuesOnBikePopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), loader);
      DeleteIssuesOnBikePopup.PopupTexts texts = propertiesFactory.createTextProperties(DeleteIssuesOnBikePopup.PopupTexts.class);
      this.getViewModel().idProperty().set("deleteIssuesOnBikePopup");
      this.getViewModel().closeActionProperty().set(() -> this.close(false));
      this.getViewModel().getIcons().add(BdIcon.DELETE);
      this.getViewModel().iconColorProperty().set(BdColor.DARK_BLUE_TO_LIGHT_BLUE);
      this.getViewModel().titleTextProperty().bind(texts.deleteIssuesConfirmationTitle());
      this.getViewModel().descriptionTextProperty().bind(texts.deleteIssuesConfirmationLabel());
      this.getViewModel().addPrimaryButton(texts.deleteIssuesConfirmationCancel(), () -> {
         LOGGER.info("Delete issues: cancel pressed.");
         this.close(false);
      }, "btnCancel");
      this.getViewModel().addSecondaryButton(texts.deleteIssuesConfirmationProceed(), () -> this.close(true), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "ProblemDiagnosticView")
   interface PopupTexts extends TextProperties {
      StringBinding deleteIssuesConfirmationTitle();

      StringBinding deleteIssuesConfirmationLabel();

      StringBinding deleteIssuesConfirmationCancel();

      StringBinding deleteIssuesConfirmationProceed();
   }

   public interface Provider {
      DeleteIssuesOnBikePopup get(Consumer<Boolean> consumer);
   }
}
