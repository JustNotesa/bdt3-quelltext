package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import java.util.List;

public enum ComponentTestState {
   NOT_TESTED,
   TESTS_COMPLETE,
   TEST_RUNNING;

   public static List<ComponentTestState> getPriorityOrderedList() {
      return List.of(NOT_TESTED, TESTS_COMPLETE, TEST_RUNNING);
   }
}
