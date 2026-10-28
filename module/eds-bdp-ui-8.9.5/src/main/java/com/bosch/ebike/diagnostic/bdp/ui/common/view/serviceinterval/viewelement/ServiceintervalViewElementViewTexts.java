package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ServiceintervalElementViewTexts")
public interface ServiceintervalViewElementViewTexts extends TextProperties {
   StringBinding serviceInterval();

   StringBinding days();

   StringBinding kilometers();

   StringBinding editInterval();

   StringBinding expired();

   StringBinding invalid();

   StringBinding intervalNotSet();

   StringBinding miles();
}
