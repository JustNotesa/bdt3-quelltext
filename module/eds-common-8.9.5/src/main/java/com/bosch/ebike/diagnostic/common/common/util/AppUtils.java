package com.bosch.ebike.diagnostic.common.common.util;

import java.io.IOException;

public interface AppUtils {
   void shutdown(int returnCode);

   Process exec(String command) throws IOException;

   Process exec(String[] command) throws IOException;

   Process executeAsWindowsProcess(String path) throws IOException;
}
