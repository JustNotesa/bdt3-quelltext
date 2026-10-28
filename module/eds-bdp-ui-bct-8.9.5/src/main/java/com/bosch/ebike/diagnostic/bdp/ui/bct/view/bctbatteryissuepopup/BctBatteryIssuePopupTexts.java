package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctbatteryissuepopup;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "bct", prefix = "BctBatteryIssue")
public interface BctBatteryIssuePopupTexts extends TextProperties {
   StringBinding titleIncompatibleBatterySoftware();

   StringBinding descriptionIncompatibleBatterySoftware();

   StringBinding titleBikeDetected();

   StringBinding descriptionBikeDetected();

   StringBinding titleCommunicationToBatNotPossible();

   StringBinding descriptionCommunicationToBatNotPossible();

   StringBinding titleBatteryNotFullyCharged();

   StringBinding descriptionBatteryNotFullyCharged();
}
