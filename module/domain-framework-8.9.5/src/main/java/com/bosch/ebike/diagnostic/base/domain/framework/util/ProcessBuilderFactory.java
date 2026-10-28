package com.bosch.ebike.diagnostic.base.domain.framework.util;

public class ProcessBuilderFactory {
   public ProcessBuilderWrapper createInstance(String... command) {
      return new ProcessBuilderWrapper(command);
   }
}
