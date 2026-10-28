package com.bosch.ebike.diagnostic.bdp.ui.service;

public class ServiceInitializationStatus {
   protected boolean isServiceInitializationDone = false;

   public boolean isServiceInitializationDone() {
      return this.isServiceInitializationDone;
   }

   public void setServiceInitializationDone(boolean serviceInitializationDone) {
      this.isServiceInitializationDone = serviceInitializationDone;
   }
}
