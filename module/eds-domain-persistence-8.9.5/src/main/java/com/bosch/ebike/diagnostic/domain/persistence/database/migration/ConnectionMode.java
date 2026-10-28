package com.bosch.ebike.diagnostic.domain.persistence.database.migration;

public enum ConnectionMode {
   VALIDATE("validate"),
   CREATE("create-only");

   private final String modeName;

   ConnectionMode(String modeName) {
      this.modeName = modeName;
   }

   public String getModeName() {
      return this.modeName;
   }
}
