package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.Map;

public class SystemWrapper {
   public Map<String, String> getenv() {
      return System.getenv();
   }
}
