package com.bosch.ebike.diagnostic.bdp.ui.service.logentry;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.text.MessageFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogEntryUploadErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String LOG_ENTRY_UPLOAD_ERROR_POPUP_ID = "logEntryUploadErrorPopup";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_PROCEED = "btnProceed";
   private static final Logger LOGGER = LoggerFactory.getLogger(LogEntryUploadErrorPopup.class);
   private final LogEntryUploadErrorTexts textProperties;
   private static final PopupPriority popupPriority = PopupPriority.LOG_ENTRY_UPLOAD;

   @Inject
   private LogEntryUploadErrorPopup(
      BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader, @Assisted int unexportedCloudEntries, @Assisted Runnable proceedAction
   ) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.textProperties = propertiesFactory.createTextProperties(LogEntryUploadErrorTexts.class);
      this.initialize(unexportedCloudEntries, proceedAction);
   }

   private void initialize(int unexportedCloudEntries, Runnable proceedAction) {
      this.getViewModel().idProperty().set("logEntryUploadErrorPopup");
      this.getViewModel().getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      String text = MessageFormat.format(this.textProperties.mainText().getValue(), unexportedCloudEntries);
      this.getViewModel().descriptionTextProperty().set(text);
      this.getViewModel().addSecondaryButton(this.textProperties.cancel(), null, "btnCancel", () -> {
         LOGGER.info("User pressed close button on 'LogEntryUploadErrorPopup'");
         this.close(null);
      });
      this.getViewModel().addPrimaryButton(this.textProperties.proceed(), null, "btnProceed", proceedAction);
   }

   public interface Provider {
      LogEntryUploadErrorPopup get(int unexportedCloudEntries, Runnable proceedAction);
   }
}
