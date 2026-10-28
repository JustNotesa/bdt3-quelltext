package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;

public class ProcessBuilderWrapper {
   private final ProcessBuilder processBuilder;

   public ProcessBuilderWrapper(String... command) {
      this.processBuilder = new ProcessBuilder(command);
   }

   public ProcessBuilder redirectErrorStream(boolean redirectErrorStream) {
      return this.processBuilder.redirectErrorStream(redirectErrorStream);
   }

   public ProcessBuilder redirectOutput(Redirect destination) {
      return this.processBuilder.redirectOutput(destination);
   }

   public Process start() throws IOException {
      return this.processBuilder.start();
   }
}
