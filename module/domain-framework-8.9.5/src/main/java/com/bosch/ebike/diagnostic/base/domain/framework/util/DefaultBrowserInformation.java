package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultBrowserInformation {
   private static final Logger LOGGER = LoggerFactory.getLogger(DefaultBrowserInformation.class);
   public static final String REG_KEY_USERCHOICE = "HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\FileExts\\.html\\UserChoice";
   RunRegQueryProcess runRegQueryProcess;

   public DefaultBrowserInformation(RunRegQueryProcess runRegQueryProcess) {
      this.runRegQueryProcess = runRegQueryProcess;
   }

   public String readRegistryKey(String path, String key) {
      InputStream inputStream = this.runRegQueryProcess.run(path);
      if (inputStream == null) {
         return null;
      }

      Scanner kb = new Scanner(inputStream);

      while (kb.hasNextLine()) {
         String[] line = kb.nextLine().trim().split(" {4}");
         if (line.length != 0 && line[0].matches(key)) {
            kb.close();
            return line[line.length - 1];
         }
      }

      kb.close();
      return null;
   }

   private String getFirefoxOrInternetExplorerWithVersion(String path, String key, String versionPath) {
      File file = Path.of(new File(path).getParent(), versionPath).toFile();

      String line;
      try (BufferedReader br = new BufferedReader(new FileReader(file))) {
         while ((line = br.readLine()) != null) {
            line = line.chars().filter(x -> x > 0 && x < 255).mapToObj(i -> (char)i + "").collect(Collectors.joining());
            if (line.startsWith("Version=")) {
               return key + " " + line.split("=")[1];
            }
         }
      } catch (IOException e) {
         LOGGER.warn("getDefaultBrowser->getFirefoxOrInternetExplorerWithVersion: Reading {} failed with: {}", versionPath, e.toString());
         return key + " " + versionPath + "?";
      }

      LOGGER.warn("getDefaultBrowser->getFirefoxOrInternetExplorerWithVersion: Missing key 'Version' in {}", versionPath);
      return key + " Version?";
   }

   private String getChromeOrEdgeWithVersion(String path, String key) {
      try (Stream<Path> paths = Files.list(new File(new File(path).getParent()).toPath())) {
         List<Path> filteredPaths = paths.filter(entry -> StringUtils.isNumeric(entry.getFileName().toString().substring(0, 1))).toList();
         if (filteredPaths.isEmpty()) {
            LOGGER.warn("getDefaultBrowser->getChromeOrEdgeWithVersion: No directory with version number!");
            return key + " ?";
         } else {
            return key + " " + filteredPaths.get(0).getFileName().toString();
         }
      } catch (IOException e) {
         LOGGER.warn("getDefaultBrowser->getChromeOrEdgeWithVersion: Reading Chrome/Edge directory failed with exception: {}", e.toString());
         return key + " ?";
      }
   }

   public String getDefaultBrowser() {
      String progId = this.readRegistryKey("HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\FileExts\\.html\\UserChoice", "ProgId");
      if (progId == null) {
         progId = this.readRegistryKey("HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\FileExts\\.html\\UserChoice", "ProgID");
      }

      if (progId == null) {
         LOGGER.warn(
            "getDefaultBrowser: Unable to find key 'ProgId' @ {}",
            "HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\FileExts\\.html\\UserChoice"
         );
         return "ProgId?";
      } else {
         String openCommand = this.readRegistryKey("HKEY_CLASSES_ROOT\\" + progId + "\\shell\\open\\command", "\\(.*\\)");
         if (openCommand == null) {
            LOGGER.warn("getDefaultBrowser: Unable to find Default key @ HKEY_CLASSES_ROOT\\\\{}\\\\shell\\open\\command", progId);
            return "OpenCommand?";
         } else {
            String[] openCommandSplit = openCommand.split("\"");
            if (openCommandSplit.length < 2) {
               return openCommand;
            } else {
               String path = openCommandSplit[1];
               String pathLowerCase = path.toLowerCase();
               if (pathLowerCase.contains("firefox")) {
                  return this.getFirefoxOrInternetExplorerWithVersion(path, "Firefox", "application.ini");
               } else if (pathLowerCase.contains("msedge")) {
                  return this.getChromeOrEdgeWithVersion(path, "MSEdge");
               } else if (pathLowerCase.contains("chrome")) {
                  return this.getChromeOrEdgeWithVersion(path, "Chrome");
               } else {
                  return pathLowerCase.contains("iexplore")
                     ? this.getFirefoxOrInternetExplorerWithVersion(path, "InternetExplorer", "SIGNUP\\install.ins")
                     : path;
               }
            }
         }
      }
   }
}
