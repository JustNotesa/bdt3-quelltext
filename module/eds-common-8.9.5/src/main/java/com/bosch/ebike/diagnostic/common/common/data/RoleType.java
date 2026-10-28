package com.bosch.ebike.diagnostic.common.common.data;

import com.google.common.base.Strings;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum RoleType {
   SP,
   OEM,
   OEM_OFFLINE,
   IBD,
   IBD_OFFLINE,
   OEM_WORKER,
   OBC_HSM_USER,
   OBC_HSM_MANAGER,
   OBC_HSM_BLACKLIST_GETALL,
   UNKNOWN;

   private static final Logger LOGGER = LoggerFactory.getLogger(RoleType.class);

   public static RoleType fromString(String s) {
      if (Strings.isNullOrEmpty(s)) {
         return UNKNOWN;
      }

      if ("ASM".equalsIgnoreCase(s)) {
         LOGGER.info("Mapping Assembler (ASM) to OEM!");
         return OEM;
      }

      try {
         return valueOf(s.toUpperCase());
      } catch (IllegalArgumentException e) {
         return UNKNOWN;
      }
   }

   public boolean isOem() {
      return this.is(OEM, OEM_OFFLINE, OEM_WORKER);
   }

   public boolean isSp() {
      return this == SP;
   }

   public boolean isIbd() {
      return this.is(IBD, IBD_OFFLINE);
   }

   public boolean isDongle() {
      return this.isOem() || this.isSp();
   }

   public boolean is(RoleType... types) {
      return Arrays.asList(types).contains(this);
   }
}
