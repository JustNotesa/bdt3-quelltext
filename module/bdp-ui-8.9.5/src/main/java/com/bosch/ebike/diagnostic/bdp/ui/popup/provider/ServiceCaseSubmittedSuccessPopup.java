package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;

public class ServiceCaseSubmittedSuccessPopup extends BdJavaViewPopup<ServiceCaseSubmitView, ServiceCaseSubmitViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.SUBMIT_ATTACHMENT_SUCCESS;

   @Inject
   ServiceCaseSubmittedSuccessPopup(
      @Assisted ObjectProperty<Runnable> linkActionProperty, @Assisted Consumer<Void> consumer, @Assisted String fileName, BdFluentViewLoader viewLoader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().setSubmitSuccessProperties(fileName, () -> this.close(null), linkActionProperty.get());
      this.getView().setSubmitSuccessContent();
      if (linkActionProperty.get() != null) {
         this.getView().setLinkAction(linkActionProperty.get());
      }
   }

   public interface Provider {
      ServiceCaseSubmittedSuccessPopup get(String fileName, ObjectProperty<Runnable> linkActionProperty, Consumer<Void> consumer);
   }
}
