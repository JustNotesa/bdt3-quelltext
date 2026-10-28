package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class ServiceDueErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.SERVICE_DUE_ERROR;

   @Inject
   ServiceDueErrorPopup(BdPropertiesFactory propertiesFactory, SharedProperties sharedProperties, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ServiceDueErrorPopup.PopupTexts texts = propertiesFactory.createTextProperties(ServiceDueErrorPopup.PopupTexts.class);
      this.getView().setId("serviceDueSetError");
      BdSimplePopupViewModel popUpViewModel = this.getViewModel();
      popUpViewModel.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      popUpViewModel.iconColorProperty().set(BdColor.ERROR);
      popUpViewModel.titleTextProperty().bind(texts.setIntervalFailedTitle());
      popUpViewModel.descriptionTextProperty().bind(texts.setIntervalFailedDescription());
      popUpViewModel.addPrimaryButton(sharedProperties.getTextProperty().ok(), () -> this.close(null), "btnOk");
      popUpViewModel.closeActionProperty().set(() -> this.close(null));
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceintervalElementViewTexts")
   public interface PopupTexts extends TextProperties {
      StringBinding setIntervalFailedTitle();

      StringBinding setIntervalFailedDescription();
   }

   public interface Provider {
      ServiceDueErrorPopup get();
   }
}
