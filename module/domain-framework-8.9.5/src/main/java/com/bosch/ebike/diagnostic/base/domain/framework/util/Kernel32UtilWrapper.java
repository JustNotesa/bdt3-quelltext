package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.google.inject.Inject;
import com.sun.jna.platform.win32.Kernel32Util;
import com.sun.jna.platform.win32.Win32Exception;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Kernel32UtilWrapper {
   private static final Logger LOGGER = LoggerFactory.getLogger(Kernel32UtilWrapper.class);
   private final SystemWrapper system;

   @Inject
   public Kernel32UtilWrapper(SystemWrapper system) {
      this.system = system;
   }

   public String getComputerName() {
      try {
         return Kernel32Util.getComputerName();
      } catch (Win32Exception ex) {
         LOGGER.warn("Failed to get computer name via 'Kernel32Util'", ex);
         return this.system.getenv().get("COMPUTERNAME");
      }
   }
}
