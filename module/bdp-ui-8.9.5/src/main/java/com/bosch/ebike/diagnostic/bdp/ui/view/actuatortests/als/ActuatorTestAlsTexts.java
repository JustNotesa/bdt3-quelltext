package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTestAls")
public interface ActuatorTestAlsTexts extends TextProperties, ActuatorTestBasicViewModelTexts {
   StringBinding descriptionRemote();

   StringBinding descriptionRemoteBRC3100();

   StringBinding descriptionRemoteBRC3800();

   StringBinding silaOnDisabledStartTestButton();
}
