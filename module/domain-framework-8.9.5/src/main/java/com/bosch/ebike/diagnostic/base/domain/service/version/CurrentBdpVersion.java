package com.bosch.ebike.diagnostic.base.domain.service.version;

public class CurrentBdpVersion {
   private CurrentBdpVersion() {
   }

   public static String getBdpVersion() {
      return CurrentBdpVersion.class.getPackage().getImplementationVersion();
   }
}
