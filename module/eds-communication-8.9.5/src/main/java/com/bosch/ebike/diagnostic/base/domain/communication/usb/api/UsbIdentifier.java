package com.bosch.ebike.diagnostic.base.domain.communication.usb.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UsbIdentifier {
   public static final short BOSCH_VID = 4236;
   protected static final List<Integer> brcApplicationPids = List.of(448, 452, 454, 462);
   protected static final Map<Integer, String> brcBootloaderPidToProductCode = Map.of(447, "BRC3600", 451, "BRC3100", 453, "BRC3800", 461, "BRC3200");
   private static final List<Integer> bctApplicationPids = List.of(457);

   private UsbIdentifier() {
   }

   public static List<Integer> getBrcApplicationPids() {
      return brcApplicationPids;
   }

   public static List<Integer> getBrcBootloaderPids() {
      return new ArrayList<>(brcBootloaderPidToProductCode.keySet());
   }

   public static Map<Integer, String> getBrcBootloaderPidToProductCode() {
      return brcBootloaderPidToProductCode;
   }

   public static List<Integer> getBctApplicationPids() {
      return bctApplicationPids;
   }
}
