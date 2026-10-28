package com.bosch.ebike.diagnostic.bdp.ui.util;

import com.bosch.ebike.diagnostic.common.common.util.AppUtils;
import java.io.IOException;
import javafx.application.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApplicationUtils implements AppUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationUtils.class);
   private static final ApplicationUtils INSTANCE = new ApplicationUtils();

   public static ApplicationUtils getInstance() {
      return INSTANCE;
   }

   private ApplicationUtils() {
   }

   public static void shutdownApplication(int returnCode) {
      INSTANCE.shutdown(returnCode);
   }

   @Override
   public void shutdown(int returnCode) {
      LOGGER.info("Shutdown BDP with return code '{}'", returnCode);
      Platform.exit();
      LOGGER.info("Platform is shutdown. Quitting JVM...");
      System.exit(returnCode);
   }

   @Override
   public Process exec(String command) throws IOException {
      return Runtime.getRuntime().exec(command);
   }

   @Override
   public Process exec(String[] command) throws IOException {
      return Runtime.getRuntime().exec(command);
   }

   @Override
   public Process executeAsWindowsProcess(String path) throws IOException {
      return this.exec("rundll32 SHELL32.DLL,ShellExec_RunDLL " + path);
   }
}
