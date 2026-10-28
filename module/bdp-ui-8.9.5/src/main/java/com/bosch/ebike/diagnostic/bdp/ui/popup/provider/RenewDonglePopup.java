package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class RenewDonglePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.RENEW_DONGLE;

   @Inject
   public RenewDonglePopup(BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      RenewDonglePopup.Texts texts = propertiesFactory.createTextProperties(RenewDonglePopup.Texts.class);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.closeActionProperty().set(() -> this.close(null));
      viewModel.addPrimaryButton(sharedProperties.ok(), () -> this.close(null), "btnOK");
      viewModel.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      viewModel.descriptionTextProperty().bind(texts.renewDongle());
   }

   public interface Provider {
      RenewDonglePopup get();
   }

   @Bundle(tag = "diagnostic", prefix = "HsmValidation")
   private interface Texts extends TextProperties {
      StringBinding renewDongle();
   }
}
