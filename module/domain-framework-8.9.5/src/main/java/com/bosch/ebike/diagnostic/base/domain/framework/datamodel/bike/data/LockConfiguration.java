package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

public class LockConfiguration {
   private boolean isLockFeatureEnabled;
   private int lockTokenFreshnessCounter;

   public LockConfiguration(boolean isLockFeatureEnabled, int lockTokenFreshnessCounter) {
      this.isLockFeatureEnabled = isLockFeatureEnabled;
      this.lockTokenFreshnessCounter = lockTokenFreshnessCounter;
   }

   public boolean isLockFeatureEnabled() {
      return this.isLockFeatureEnabled;
   }

   public int getLockTokenFreshnessCounter() {
      return this.lockTokenFreshnessCounter;
   }
}
