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
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class ServiceChargePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.SERVICE_CHARGE_STATE;

   @Inject
   ServiceChargePopup(@Assisted String viewId, BdPropertiesFactory propertiesFactory, BdFluentViewLoader loader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ServiceChargePopup.PopupTexts texts = propertiesFactory.createTextProperties(ServiceChargePopup.PopupTexts.class);
      this.getView().setId(viewId);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.getIcons().add(BdIcon.BATTERY_LOADING);
      vm.iconColorProperty().set(BdColor.FUCHSIA_TO_VIOLET);
      vm.descriptionTextProperty().bind(texts.infoTextLabelPart());
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceCharge")
   interface PopupTexts extends TextProperties {
      StringBinding infoTextLabelPart();
   }

   public interface Provider {
      ServiceChargePopup get(String viewId);
   }
}
