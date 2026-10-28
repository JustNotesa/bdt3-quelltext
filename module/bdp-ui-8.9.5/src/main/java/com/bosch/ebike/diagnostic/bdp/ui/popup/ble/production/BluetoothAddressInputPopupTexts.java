package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.production;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ProductionBlePopup")
public interface BluetoothAddressInputPopupTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   StringBinding add();

   StringBinding notValidMacAddress();

   StringBinding multipleValue();

   StringBinding emptyValue();
}
