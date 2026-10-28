package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.common.base.Strings;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileTools {
   protected static final Logger LOGGER = LoggerFactory.getLogger(FileTools.class);

   private FileTools() {
   }

   public static boolean fileExists(Path pathToFile) {
      return pathToFile != null && Files.exists(pathToFile);
   }

   public static boolean validateDirectoryPath(String path) {
      boolean logPathValid;
      try {
         logPathValid = StringUtils.isNotBlank(path) && Files.exists(Paths.get(path)) && Files.isDirectory(Paths.get(path));
      } catch (InvalidPathException e) {
         LOGGER.error("Path invalid: {}", path);
         logPathValid = false;
      }

      return logPathValid;
   }

   private static Path tryCreatePath(String p) {
      try {
         return Path.of(p);
      } catch (Exception e) {
         return null;
      }
   }

   @Nullable
   public static File getLastPathOrElseDocuments(Bus bus, String pathFromSettingsStr) {
      Path pathFromSettings = Strings.isNullOrEmpty(pathFromSettingsStr) ? null : tryCreatePath(pathFromSettingsStr);
      File fileFromSettings = pathFromSettings == null ? null : pathFromSettings.toFile();
      Path targetPath;
      if (fileFromSettings != null && validateDirectoryPath(pathFromSettingsStr) && fileFromSettings.canRead() && fileFromSettings.canWrite()) {
         targetPath = pathFromSettings;
      } else {
         targetPath = bus.rpcSync(Filesystem.Methods.Documents.INSTANCE)
            .observeLeft(EitherUtils.log(LOGGER, "Could not load documents folder as default, using user home as default instead"))
            .orElse(Path.of(System.getProperty("user.home")));
      }

      File userDirectory = targetPath.toFile();
      if (userDirectory.canRead() && userDirectory.canWrite()) {
         return userDirectory;
      }

      LOGGER.error("Can't read user directory");
      return null;
   }

   public static File createTempFileAndSetDeleteOnExit(String prefix, String suffix) throws IOException {
      File tempFile = File.createTempFile(prefix, suffix);
      tempFile.deleteOnExit();
      return tempFile;
   }

   public static void delete(Path filePath) {
      try {
         Files.delete(filePath);
      } catch (IOException e) {
         LOGGER.warn("could not delete file: {} because {}", filePath, e.getMessage());
      }
   }
}
