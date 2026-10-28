package com.bosch.ebike.diagnostic.bdp.ui.view.confirmation;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfirmationTexts")
public interface ConfirmationTexts extends TextProperties {
   StringBinding titleText();

   StringBinding mainText();

   StringBinding dontAskAgain();

   StringBinding cancel();

   StringBinding yes();
}
