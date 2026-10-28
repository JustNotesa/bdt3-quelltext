package com.bosch.ebike.diagnostic.bdp.ui.view.startuppopups;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "StartUpPopup")
public interface StartUpPopupTexts extends TextProperties {
   StringBinding titleMultipleDongle();

   StringBinding titleUSBDongle();

   StringBinding titleOemDongleRequired();

   StringBinding titleUserAccountNotActivated();

   StringBinding textUserAccountNotUnlockedOEM();

   StringBinding textUserAccountNotUnlockedIBD();

   StringBinding textUserAccountNotUnlockedSP();

   StringBinding textMultipelDongle();

   StringBinding textUSBDongle();

   StringBinding textButtonCancel();

   StringBinding textButtonDealerPortal();

   StringBinding textButtonIDChange();

   StringBinding textOemDongleRequired();
}
