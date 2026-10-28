package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BleTileView")
public interface BleTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding connectBleDevicesSwitchDescription();

   StringBinding numberOfBleDevicesSelectionHeading();

   StringBinding maxNumberOfBleDevicesHint();

   StringBinding brcSoftwareCompatibilityError();
}
