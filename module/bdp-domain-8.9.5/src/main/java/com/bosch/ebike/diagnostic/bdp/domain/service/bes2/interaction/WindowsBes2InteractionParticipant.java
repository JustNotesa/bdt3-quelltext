package com.bosch.ebike.diagnostic.bdp.domain.service.bes2.interaction;

import com.google.inject.Singleton;
import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinReg;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;
import java.nio.file.Paths;
import java.util.Properties;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class WindowsBes2InteractionParticipant extends Bes2InteractionParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(WindowsBes2InteractionParticipant.class);
   private static final String PROCESS_NAME = "javaw.exe";
   private static final String PROPERTY_FILE_PATH = System.getenv("DART2_HOME") + "/logs/.lock";
   private static final String PROPERTY_KEY_PID = "pid";
   private static final String REGISTRY_PATH = "SOFTWARE\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\{5A71D203-4F1E-4D9D-8EB4-0C652328D7FB}_is1";
   private static final String REGISTRY_KEY_INSTALLATION_PATH = "InstallLocation";
   private static final String TASKLIST_EXECUTABLE_PATH = System.getenv("windir") + "\\system32\\tasklist.exe";
   private static final String BES2_TOOL_EXECUTABLE_NAME = "Bosch DiagnosticTool";

   @Override
   public boolean isToolInstalled() {
      boolean isInstalled = Advapi32Util.registryKeyExists(
         WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\{5A71D203-4F1E-4D9D-8EB4-0C652328D7FB}_is1"
      );
      LOGGER.info("BES2 tool is installed: '{}'", isInstalled);
      return isInstalled;
   }

   @Override
   public boolean isToolRunning() throws Bes2InteractionException {
      boolean isRunning = Paths.get(PROPERTY_FILE_PATH).toFile().exists() && this.isToolRunning(PROPERTY_FILE_PATH);
      LOGGER.info("BES2 tool is running: '{}'", isRunning);
      return isRunning;
   }

   private boolean isToolRunning(String existingPropertyFilePath) throws Bes2InteractionException {
      LOGGER.trace("BES2 tool property file does exist");

      try (InputStream inputStream = new FileInputStream(existingPropertyFilePath)) {
         Properties properties = new Properties();
         properties.load(inputStream);
         String pid = properties.getProperty("pid");
         LOGGER.debug("BES2 tool PID is='{}'", pid);
         return StringUtils.isNotBlank(pid) && this.isProcessActive(pid);
      } catch (IOException ex) {
         throw new Bes2InteractionException("Failed streaming '" + existingPropertyFilePath + "'.", ex);
      }
   }

   boolean isProcessActive(String pid) throws Bes2InteractionException {
      Process taskList = this.getTaskListProcessReference();
      boolean isProcessActive = this.isProcessActive(pid, taskList);
      LOGGER.debug("isProcessActive='{}'", isProcessActive);
      return isProcessActive;
   }

   private boolean isProcessActive(String pid, Process taskList) throws Bes2InteractionException {
      try (BufferedReader input = new BufferedReader(new InputStreamReader(taskList.getInputStream()))) {
         return input.lines().anyMatch(process -> process.startsWith("javaw.exe") && process.contains(pid));
      } catch (IOException ex) {
         throw new Bes2InteractionException("Iterating task list failed!", ex);
      }
   }

   private Process getTaskListProcessReference() throws Bes2InteractionException {
      try {
         return Runtime.getRuntime().exec(TASKLIST_EXECUTABLE_PATH);
      } catch (IOException ex) {
         throw new Bes2InteractionException("Accessing task list application failed!", ex);
      }
   }

   @Override
   public void startToolPrivate() throws Bes2InteractionException {
      LOGGER.info("Start BES2 tool");
      String path = this.getExecutablePath();
      if (StringUtils.isNotBlank(path)) {
         this.startToolAction(path);
      } else {
         throw new Bes2InteractionException("BES2 tool must be installed before starting!");
      }
   }

   private String getExecutablePath() {
      LOGGER.trace("Determine BES2 tool path");
      String result = null;
      String installationPath = this.getInstallationPath();
      String executableName = this.getExecutableName();
      if (StringUtils.isNotBlank(installationPath) && StringUtils.isNotBlank(executableName)) {
         result = installationPath + executableName + ".exe";
      }

      LOGGER.debug("BES2 tool path is: '{}'", result);
      return result;
   }

   private String getInstallationPath() {
      return Advapi32Util.registryGetStringValue(
         WinReg.HKEY_LOCAL_MACHINE,
         "SOFTWARE\\WOW6432Node\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\{5A71D203-4F1E-4D9D-8EB4-0C652328D7FB}_is1",
         "InstallLocation"
      );
   }

   String getExecutableName() {
      return "Bosch DiagnosticTool";
   }

   private void startToolAction(String path) throws Bes2InteractionException {
      try {
         ProcessBuilder builder = new ProcessBuilder(path);
         builder.redirectErrorStream(true);
         builder.redirectOutput(Redirect.DISCARD);
         builder.start();
      } catch (IOException ex) {
         throw new Bes2InteractionException("Starting BES2 tool failed!", ex);
      }
   }
}
