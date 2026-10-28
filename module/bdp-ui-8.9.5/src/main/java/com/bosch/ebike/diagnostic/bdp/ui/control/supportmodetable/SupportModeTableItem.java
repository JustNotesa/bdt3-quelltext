package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable;

public class SupportModeTableItem {
   private final boolean setting;
   private final String displayName;
   private final String completeDescription;
   private final String applicationNumber;

   public SupportModeTableItem(boolean active, String displayName, String completeDescription, String applicationNumber) {
      this.setting = active;
      this.displayName = displayName;
      this.completeDescription = completeDescription;
      this.applicationNumber = applicationNumber;
   }

   public boolean getSetting() {
      return this.setting;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getCompleteDescription() {
      return this.completeDescription;
   }

   public String getApplicationNumber() {
      return this.applicationNumber;
   }
}
