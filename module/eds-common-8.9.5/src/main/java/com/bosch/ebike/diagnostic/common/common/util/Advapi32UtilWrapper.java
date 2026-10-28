package com.bosch.ebike.diagnostic.common.common.util;

import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinReg.HKEY;

public class Advapi32UtilWrapper {
   public boolean registryKeyExists(HKEY root, String key) {
      return Advapi32Util.registryKeyExists(root, key);
   }

   public String registryGetStringValue(HKEY root, String key, String value) {
      return Advapi32Util.registryGetStringValue(root, key, value);
   }
}
