package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctnotresponsivepopup;

public enum BctNotResponsiveId {
   GENERAL("bctNotResponsivePopup"),
   EOL_MODE("bctEolModePopup"),
   MEMORY_FAULT("bctMemoryFaultPopup"),
   WATCHDOG_RESET("bctWatchdogResetPopup");

   private final String id;

   BctNotResponsiveId(String id) {
      this.id = id;
   }

   public String getId() {
      return this.id;
   }
}
