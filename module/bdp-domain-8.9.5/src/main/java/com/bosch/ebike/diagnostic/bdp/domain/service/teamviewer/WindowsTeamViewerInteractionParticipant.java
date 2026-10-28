package com.bosch.ebike.diagnostic.bdp.domain.service.teamviewer;

import com.bosch.ebike.diagnostic.base.domain.framework.util.ProcessBuilderFactory;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProcessBuilderWrapper;
import com.bosch.ebike.diagnostic.common.common.util.Advapi32UtilWrapper;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.sun.jna.platform.win32.WinReg;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class WindowsTeamViewerInteractionParticipant extends TeamViewerInteractionParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(WindowsTeamViewerInteractionParticipant.class);
   protected static final String REGISTRY_PATH_32 = "SOFTWARE\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\TeamViewer";
   protected static final String REGISTRY_PATH_64 = "SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\TeamViewer";
   protected static final String REGISTRY_KEY_ABSOLUTE_APPLICATION_PATH = "DisplayIcon";
   @Inject
   private Advapi32UtilWrapper advapi32UtilWrapper;
   @Inject
   private ProcessBuilderFactory processBuilderFactory;

   @Override
   protected boolean isToolInstalled() {
      boolean isInstalled32Bit = this.isInstalled32Bit();
      boolean isInstalled64Bit = this.isInstalled64Bit();
      boolean isInstalled = isInstalled32Bit || isInstalled64Bit;
      LOGGER.info("TeamViewer is installed: '{}'", isInstalled);
      return isInstalled;
   }

   private boolean isInstalled32Bit() {
      return this.advapi32UtilWrapper
         .registryKeyExists(WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\TeamViewer");
   }

   private boolean isInstalled64Bit() {
      return this.advapi32UtilWrapper.registryKeyExists(WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\TeamViewer");
   }

   @Override
   protected void startTool() throws TeamViewerInteractionException {
      LOGGER.info("Start TeamViewer");
      this.startTool(this.getExecutablePath());
   }

   private String getExecutablePath() {
      String applicationPath = this.getAbsoluteApplicationPath();
      LOGGER.debug("TeamViewer path is: '{}'", applicationPath);
      return applicationPath;
   }

   private String getAbsoluteApplicationPath() {
      if (this.isInstalled32Bit()) {
         return this.advapi32UtilWrapper
            .registryGetStringValue(
               WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\TeamViewer", "DisplayIcon"
            );
      } else {
         return this.isInstalled64Bit()
            ? this.advapi32UtilWrapper
               .registryGetStringValue(WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\TeamViewer", "DisplayIcon")
            : null;
      }
   }

   private void startTool(String path) throws TeamViewerInteractionException {
      try {
         ProcessBuilderWrapper builder = this.processBuilderFactory.createInstance("explorer", path);
         builder.redirectErrorStream(true);
         builder.redirectOutput(Redirect.DISCARD);
         builder.start();
      } catch (IOException ex) {
         throw new TeamViewerInteractionException("Starting TeamViewer failed!", ex);
      }
   }
}
