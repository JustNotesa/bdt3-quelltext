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
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class ResetServiceInspectionResultsPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String RESET_SERVICE_INSPECTION_RESULTS_POPUP_ID = "resetInspectionServiceResultsPopup";
   public static final String BTN_OK = "btnOk";
   public static final String BTN_CANCEL = "btnCancel";
   private static final PopupPriority popupPriority = PopupPriority.RESET_TEST_RESULTS;

   @Inject
   ResetServiceInspectionResultsPopup(@Assisted Consumer<Boolean> consumer, BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ResetServiceInspectionResultsPopup.PopupTexts texts = propertiesFactory.createTextProperties(ResetServiceInspectionResultsPopup.PopupTexts.class);
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      this.getViewModel().idProperty().set("resetInspectionServiceResultsPopup");
      this.getViewModel().closeActionProperty().set(() -> this.close(false));
      this.getViewModel().getIcons().add(BdIcon.RESET);
      this.getViewModel().iconColorProperty().set(BdColor.BLUE_50);
      this.getViewModel().titleTextProperty().bind(texts.title());
      this.getViewModel().descriptionTextProperty().bind(texts.description());
      this.getViewModel().addPrimaryButton(sharedTexts.cancel(), this.getViewModel().closeActionProperty().get(), "btnCancel");
      this.getViewModel().addSecondaryButton(texts.btnResetServiceInspection(), () -> this.close(true), "btnOk");
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceInspectionView")
   interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding btnResetServiceInspection();
   }

   public interface Provider {
      ResetServiceInspectionResultsPopup get(Consumer<Boolean> consumer);
   }
}
