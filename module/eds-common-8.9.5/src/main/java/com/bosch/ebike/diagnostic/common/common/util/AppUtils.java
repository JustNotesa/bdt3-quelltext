package com.bosch.ebike.diagnostic.common.common.util;

import java.io.IOException;

public interface AppUtils {
   void shutdown(int var1);

   Process exec(String var1) throws IOException;

   Process exec(String[] var1) throws IOException;

   Process executeAsWindowsProcess(String var1) throws IOException;
}
