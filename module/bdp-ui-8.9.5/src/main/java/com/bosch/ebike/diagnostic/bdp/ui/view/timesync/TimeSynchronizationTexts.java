package com.bosch.ebike.diagnostic.bdp.ui.view.timesync;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "TimeSynchronization")
public interface TimeSynchronizationTexts extends TextProperties {
   StringBinding title();

   StringBinding descriptionPassive();

   StringBinding descriptionOngoing();

   StringBinding descriptionComplete();

   StringBinding descriptionFailed();

   StringBinding infoPassive();

   StringBinding infoOngoing();

   StringBinding buttonOk();

   StringBinding buttonStart();

   StringBinding buttonCancel();

   StringBinding buttonRetry();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding permissionNotGranted();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding disconnectBike();
}
