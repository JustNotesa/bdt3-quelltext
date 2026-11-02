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
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeleteAllIssuesErrorOccurredPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DeleteAllIssuesErrorOccurredPopup.class);
   private static final PopupPriority popupPriority = PopupPriority.ERROR_DELETE_ALL_ISSUES;

   @Inject
   public DeleteAllIssuesErrorOccurredPopup(BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory, @Assisted Runnable deleteAllIssues) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BdSimplePopupViewModel vm = this.getViewModel();
      DeleteAllIssuesErrorOccurredPopup.Texts texts = propertiesFactory.createTextProperties(DeleteAllIssuesErrorOccurredPopup.Texts.class);
      vm.closeActionProperty().set(() -> {
         LOGGER.debug("Delete issues (failed): no retry requested, closing.");
         this.close(null);
      });
      vm.getIcons().add(BdIcon.DENIED);
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.titleTextProperty().bind(texts.deleteIssuesResultErrorTitle());
      vm.descriptionTextProperty().bind(texts.deleteIssuesResultErrorLabel());
      vm.addSecondaryButton(texts.deleteIssuesResultErrorCancel(), vm.closeActionProperty().get(), "btnCancel");
      vm.addPrimaryButton(texts.deleteIssuesResultErrorProceed(), () -> {
         LOGGER.info("Delete issues (failed): trying again");
         this.close(null);
         deleteAllIssues.run();
      }, "btnRetry");
   }

   public interface Provider {
      DeleteAllIssuesErrorOccurredPopup get(Runnable deleteAllIssues);
   }

   @Bundle(tag = "diagnostic", prefix = "ProblemDiagnosticView")
   private interface Texts extends TextProperties {
      StringBinding deleteIssuesResultErrorTitle();

      StringBinding deleteIssuesResultErrorLabel();

      StringBinding deleteIssuesResultErrorCancel();

      StringBinding deleteIssuesResultErrorProceed();
   }
}
