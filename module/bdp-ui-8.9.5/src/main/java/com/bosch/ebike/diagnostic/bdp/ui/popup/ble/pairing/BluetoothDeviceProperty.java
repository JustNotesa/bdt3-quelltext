package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;

public class BluetoothDeviceProperty extends BdLabelTextProperty {
   private BluetoothDevice device;

   public void setDevice(BluetoothDevice device) {
      this.device = device;
   }

   public BluetoothDevice getDevice() {
      return this.device;
   }
}
