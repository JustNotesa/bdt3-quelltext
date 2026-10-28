package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

public enum ConfigurationMovingUserChoice {
   SKIP,
   SKIP_ALL,
   REPLACE,
   REPLACE_ALL,
   RENAME,
   RENAME_ALL;

   public boolean isSkip() {
      return SKIP == this || SKIP_ALL == this;
   }

   public boolean isForAllSelected() {
      return SKIP_ALL == this || RENAME_ALL == this || REPLACE_ALL == this;
   }
}
