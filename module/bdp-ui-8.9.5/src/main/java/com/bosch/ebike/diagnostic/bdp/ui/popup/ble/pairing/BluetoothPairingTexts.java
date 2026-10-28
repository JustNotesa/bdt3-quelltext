package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BluetoothPairing")
public interface BluetoothPairingTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   StringBinding hintDuplicate();

   StringBinding bookmarkedDevices();

   StringBinding scanDevices();

   StringBinding scanFilter();

   StringBinding addSelection();

   StringBinding noDevicesFound();

   StringBinding hintDuplicateType();
}
