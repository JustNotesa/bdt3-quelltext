package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.RunningDownloadInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.RunningOrCompletedDownload;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class CloseToolConfirmationPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.MISSING_BES2_TOOL;
   public static final String CLOSE_TOOL_CONFIRMATION_POPUP_ID = "closeToolConfirmationPopup";

   @Inject
   CloseToolConfirmationPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader, Bus bus) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      RunningDownloadInfo runningDownloadInfo = bus.read(RunningOrCompletedDownload.INSTANCE);
      CloseToolConfirmationPopup.PopupTexts texts = propertiesFactory.createTextProperties(CloseToolConfirmationPopup.PopupTexts.class);
      CloseToolConfirmationPopup.ButtonTexts sharedTexts = propertiesFactory.createTextProperties(CloseToolConfirmationPopup.ButtonTexts.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("closeToolConfirmationPopup");
      vm.getIcons().add(BdIcon.QUESTION_FRAME);
      vm.titleTextProperty().bind(texts.title());
      if (runningDownloadInfo != null && !runningDownloadInfo.getSubscribableProgress().isCompleted()) {
         vm.descriptionTextProperty().bind(texts.updateRunningDescription());
      } else {
         vm.descriptionTextProperty().bind(texts.description());
      }

      vm.addPrimaryButton(sharedTexts.yes(), () -> this.close(true), "btnYes");
      vm.addSecondaryButton(sharedTexts.no(), () -> this.close(false), "btnNo");
   }

   @Bundle(tag = "shared", prefix = "SharedProperties")
   interface ButtonTexts extends TextProperties {
      StringBinding yes();

      StringBinding no();
   }

   @Bundle(tag = "diagnostic", prefix = "CloseToolConfirmation")
   public interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding updateRunningDescription();
   }

   public interface Provider {
      CloseToolConfirmationPopup get(Consumer<Boolean> consumer);
   }
}
