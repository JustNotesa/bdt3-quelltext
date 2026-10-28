package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.io.IOException;
import java.io.InputStream;

public class RunRegQueryProcess {
   public InputStream run(String path) {
      Process process;
      try {
         process = Runtime.getRuntime().exec(new String[]{"REG", "QUERY", path});
      } catch (IOException e) {
         return null;
      }

      return process.getInputStream();
   }
}
