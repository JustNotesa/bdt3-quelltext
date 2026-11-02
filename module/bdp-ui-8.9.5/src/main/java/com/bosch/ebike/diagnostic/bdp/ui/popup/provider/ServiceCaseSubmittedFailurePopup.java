package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;

public class ServiceCaseSubmittedFailurePopup extends BdJavaViewPopup<ServiceCaseSubmitView, ServiceCaseSubmitViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.SUBMIT_ATTACHMENT_FAILED;

   @Inject
   ServiceCaseSubmittedFailurePopup(@Assisted String fileName, @Assisted Consumer<Boolean> consumer, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().setSubmitFailureProperties(fileName, () -> this.close(false), () -> this.close(true));
      this.getView().setSubmitFailureContent();
   }

   public interface Provider {
      ServiceCaseSubmittedFailurePopup get(String fileName, Consumer<Boolean> consumer);
   }
}
