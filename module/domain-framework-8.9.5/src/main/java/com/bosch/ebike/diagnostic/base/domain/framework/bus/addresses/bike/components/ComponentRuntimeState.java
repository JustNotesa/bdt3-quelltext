package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.google.common.collect.Ordering;
import java.util.Comparator;
import java.util.List;

public enum ComponentRuntimeState {
   MISSING,
   RECALLED,
   STOLEN,
   DEACTIVATED,
   ID_CONFLICT,
   LOCKED,
   MANIPULATED,
   UNPROGRAMMED,
   NOT_CONFIGURED,
   SAMPLE_SW,
   SAMPLE_HW,
   NOT_ACTIVATED,
   FLIGHT_MODE,
   NONE;

   private static final List<ComponentRuntimeState> PRIORITY_ORDERING = List.of(
      MISSING,
      RECALLED,
      STOLEN,
      DEACTIVATED,
      ID_CONFLICT,
      LOCKED,
      MANIPULATED,
      UNPROGRAMMED,
      NOT_CONFIGURED,
      SAMPLE_HW,
      SAMPLE_SW,
      NOT_ACTIVATED,
      FLIGHT_MODE,
      NONE
   );
   private static final Comparator<ComponentRuntimeState> PRIORITY_COMPARATOR = Ordering.explicit(PRIORITY_ORDERING);

   public static Comparator<ComponentRuntimeState> getPriorityComparator() {
      return PRIORITY_COMPARATOR;
   }

   public boolean isWrappedIn(ComponentStateWrapper wrapper) {
      return wrapper != null && wrapper.hasState(this);
   }
}
