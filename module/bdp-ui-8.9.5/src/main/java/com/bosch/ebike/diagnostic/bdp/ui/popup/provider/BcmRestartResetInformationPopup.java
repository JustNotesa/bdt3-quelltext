package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.google.inject.Inject;

public class BcmRestartResetInformationPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority POPUP_PRIORITY = PopupPriority.BCM_BIKE_RESTART_INFO;

   @Inject
   BcmRestartResetInformationPopup(
      BdPropertiesFactory propertiesFactory, BdFluentViewLoader viewLoader, AssistanceInfoPopupTemplate assistanceInfoPopupTemplate
   ) {
      super(null, POPUP_PRIORITY.getContext(), POPUP_PRIORITY.getPriority(), viewLoader);
      assistanceInfoPopupTemplate.doPopup(this, BcmRestartResetInformationPopup.BcmRestartResetInformationPopupTexts.class);
   }

   @Bundle(tag = "diagnostic", prefix = "BcmRestartResetInformationPopupTexts")
   public interface BcmRestartResetInformationPopupTexts extends AssistanceInfoPopupTemplate.AssistanceInfoPopupTexts {
   }

   public interface Provider {
      BcmRestartResetInformationPopup get();
   }
}
