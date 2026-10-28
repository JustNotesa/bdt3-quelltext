package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session;

import com.google.common.base.Strings;

public enum RoleTypeUnknownReason {
   OEM_WORKER_NO_DONGLE,
   MULTIPLE_DONGLES,
   UNKNOWN;

   public static RoleTypeUnknownReason fromString(String s) {
      if (Strings.isNullOrEmpty(s)) {
         return UNKNOWN;
      }

      try {
         return valueOf(s.toUpperCase());
      } catch (IllegalArgumentException e) {
         return UNKNOWN;
      }
   }
}
