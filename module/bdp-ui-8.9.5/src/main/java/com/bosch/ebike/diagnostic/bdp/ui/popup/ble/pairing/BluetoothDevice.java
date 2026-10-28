package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing;

import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralProfileEnumType.BleCentralPeripheralProfileEnum;
import java.util.Arrays;
import java.util.StringJoiner;
import org.apache.pdfbox.util.Hex;

public class BluetoothDevice {
   private final String name;
   private final byte[] address;
   private final int signalStrength;
   private final BleCentralPeripheralProfileEnum peripheralProfile;
   private final int bleCentralPeripheralId;

   public BluetoothDevice(byte[] address) {
      this(address, BleCentralPeripheralProfileEnum.UNRECOGNIZED, "", 0, -1);
   }

   public BluetoothDevice(byte[] address, String name) {
      this(address, BleCentralPeripheralProfileEnum.UNRECOGNIZED, name, 0, -1);
   }

   public BluetoothDevice(byte[] address, BleCentralPeripheralProfileEnum peripheralProfile, String name) {
      this(address, peripheralProfile, name, 0, -1);
   }

   public BluetoothDevice(byte[] address, BleCentralPeripheralProfileEnum peripheralProfile, String name, int signalStrength, int bleCentralPeripheralId) {
      this.address = address;
      this.peripheralProfile = peripheralProfile;
      this.name = name;
      this.signalStrength = signalStrength;
      this.bleCentralPeripheralId = bleCentralPeripheralId;
   }

   public String getName() {
      return this.name;
   }

   public byte[] getAddress() {
      return this.address;
   }

   public int getSignalStrength() {
      return this.signalStrength;
   }

   public int getBleCentralPeripheralId() {
      return this.bleCentralPeripheralId;
   }

   public BleCentralPeripheralProfileEnum getPeripheralProfile() {
      return this.peripheralProfile;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof BluetoothDevice other) ? false : Arrays.equals(other.address, this.address);
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.address);
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", BluetoothDevice.class.getSimpleName() + "[", "]")
         .add("address='" + Hex.getString(this.address) + "'")
         .add("peripheralProfile='" + this.peripheralProfile + "'")
         .add("name='" + this.name + "'")
         .add("signalStrength='" + this.signalStrength + "'")
         .add("id='" + this.bleCentralPeripheralId + "'")
         .toString();
   }
}
