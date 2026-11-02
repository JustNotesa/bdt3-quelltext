package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;

public class ServiceCaseSubmittingPopup extends BdJavaViewPopup<ServiceCaseSubmitView, ServiceCaseSubmitViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.SUBMIT_ATTACHMENT;

   @Inject
   ServiceCaseSubmittingPopup(@Assisted String fileName, @Assisted Consumer<Boolean> consumer, BdFluentViewLoader viewLoader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().setSubmittingProperties(fileName, () -> this.close(true), () -> this.close(false));
      this.getView().setSubmittingContent();
   }

   public interface Provider {
      ServiceCaseSubmittingPopup get(String fileName, Consumer<Boolean> consumer);
   }
}
