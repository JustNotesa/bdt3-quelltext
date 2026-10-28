package com.bosch.ebike.diagnostic.common.common.container;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileAccessor {
   private static final Logger LOGGER = LoggerFactory.getLogger(FileAccessor.class);

   private FileAccessor() {
   }

   public static Optional<File> getFirstFileByExtension(Path path, String extension) {
      if (path != null && extension != null && !extension.isEmpty()) {
         File directory = path.toFile();
         if (directory.exists() && directory.canRead()) {
            File[] files = directory.listFiles();
            if (files == null) {
               return Optional.empty();
            }

            ArrayList<File> list = Arrays.stream(files)
               .filter(f -> f.getName().endsWith(extension))
               .sorted(Comparator.comparingLong(File::lastModified).reversed())
               .collect(Collectors.toCollection(ArrayList::new));
            return list.stream().findFirst();
         } else {
            LOGGER.error("Directory doesn't exist or is not readable: {}", directory.getName());
            return Optional.empty();
         }
      } else {
         LOGGER.error("Empty directoryName or extension");
         return Optional.empty();
      }
   }
}
