package com.bosch.ebike.diagnostic.bdp.domain.service.logexport;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.logexport.LogFileExport;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.logexport.LogFileExport.Methods.ExportLogsFiles;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Logs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ProgramData;
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileFactory;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class LogFileExportParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(LogFileExportParticipant.class);
   private static final Long MAX_ALLOWED_FILES_SIZE_NON_ZIPPED = 20000000L;
   private static final Integer NUMBER_OF_SETUP_LOGS_TO_CONSIDER = 3;
   private static final String APP_LOG_FILE_NAME_PREFIX = "e-Bike_BDP";
   private static final String SETUP_LOG_FILE_NAME_PREFIX = "Setup Log ";
   private static final String APP_LOG_FILE_NAME_POSTFIX_NON_ZIPPED = ".log";
   private static final String APP_LOG_FILE_NAME_POSTFIX_ZIPPED = ".log.zip";
   private static final String ADD_TO_LIST_FOR_LOG_FILE_EXPORT = "Add '{}' to list for log file export";
   static final Predicate<Path> CURRENT_APP_LOG_FILE_FILTER = path -> path.getFileName().toString().equals("e-Bike_BDP.log");
   static final Predicate<Path> SETTINGS_FILE_FILTER = path -> path.getFileName().toString().equals("settings.properties");
   static final Predicate<Path> OLD_APP_LOG_FILE_FILTER = path -> path.getFileName().toString().startsWith("e-Bike_BDP")
      && path.getFileName().toString().endsWith(".log.zip");
   static final Predicate<Path> SETUP_LOG_FILE_FILTER = path -> path.getFileName().toString().startsWith("Setup Log ");
   private final FileFactory fileFactory;
   private final BdFiles bdFiles;
   AtomicLong accumulatedFileSize = new AtomicLong(0L);

   @Inject
   public LogFileExportParticipant(Bus bus, FileFactory fileFactory, BdFiles bdFiles) {
      super(LogFileExport.INSTANCE, List.of());
      this.setBus(bus);
      this.fileFactory = fileFactory;
      this.bdFiles = bdFiles;
   }

   @Override
   protected void doInit() {
      this.registerMethod(ExportLogsFiles.INSTANCE, this::exportLogFiles);
   }

   private Either<ErrorResult, Unit> exportLogFiles(File file) {
      try {
         this.exportLogFilesThrows(file);
         return Either.right(Unit.INSTANCE);
      } catch (IOException ex) {
         return Either.left(new ExceptionThrown(ex));
      }
   }

   private void exportLogFilesThrows(File zipFile) throws IOException {
      Path logPath = this.getLogFilesDirectoryPath();
      Path settingsPath = this.getSettingsDirectoryPath();
      List<Path> files = this.getFilesForExport(logPath, settingsPath);
      this.zipFiles(files, zipFile);
   }

   private Path getLogFilesDirectoryPath() throws IOException {
      Either<ErrorResult, Path> either = this.bus.rpcSync(Logs.INSTANCE);
      if (either.isRight()) {
         Path path = either.getRight();
         LOGGER.debug("Log file location: '{}'", path);
         return path;
      } else {
         throw new IOException("Failed to determine log file directory path");
      }
   }

   private Path getSettingsDirectoryPath() throws IOException {
      Either<ErrorResult, Path> either = this.bus.rpcSync(ProgramData.INSTANCE);
      if (either.isRight()) {
         Path path = either.getRight();
         LOGGER.debug("Log file location: '{}'", path);
         return path;
      } else {
         throw new IOException("Failed to determine log file directory path");
      }
   }

   private List<Path> getFilesForExport(Path logDirectory, Path settingsDirectory) throws IOException {
      LOGGER.trace("Determine files for export");
      this.accumulatedFileSize.set(0L);
      List<Path> files = Stream.of(
            this.getCurrentAppLogFiles(logDirectory),
            this.getSettingsFile(settingsDirectory),
            this.getSetupLogFiles(logDirectory),
            this.getOldAppLogFiles(logDirectory)
         )
         .flatMap(s -> (Stream<? extends Path>)s)
         .collect(Collectors.toList());
      files.forEach(path -> LOGGER.debug("Add '{}' to list for log file export", path.getFileName()));
      return files;
   }

   private Stream<Path> getCurrentAppLogFiles(Path logDirectoryPath) throws IOException {
      return this.getFiles(logDirectoryPath, CURRENT_APP_LOG_FILE_FILTER);
   }

   private Stream<Path> getSettingsFile(Path settingsDirectory) throws IOException {
      return this.getFiles(settingsDirectory, SETTINGS_FILE_FILTER);
   }

   private Stream<Path> getSetupLogFiles(Path logDirectoryPath) throws IOException {
      return this.getFiles(logDirectoryPath, SETUP_LOG_FILE_FILTER)
         .sorted(Comparator.comparing(Path::getFileName).reversed())
         .limit(NUMBER_OF_SETUP_LOGS_TO_CONSIDER.intValue())
         .takeWhile(this::addingFileMaintainsMaxSizeThreshold);
   }

   private Stream<Path> getOldAppLogFiles(Path logDirectoryPath) throws IOException {
      return this.getFiles(logDirectoryPath, OLD_APP_LOG_FILE_FILTER)
         .sorted(Comparator.comparing(Path::getFileName).reversed())
         .takeWhile(this::addingFileMaintainsMaxSizeThreshold);
   }

   private Stream<Path> getFiles(Path path, Predicate<Path> filter) throws IOException {
      return Files.walk(path, 1).filter(filter);
   }

   boolean addingFileMaintainsMaxSizeThreshold(Path path) {
      long newSize = this.accumulatedFileSize.get() + this.getFileSizeSave(path);
      if (newSize < MAX_ALLOWED_FILES_SIZE_NON_ZIPPED) {
         this.accumulatedFileSize.set(newSize);
         return true;
      } else {
         return false;
      }
   }

   private long getFileSizeSave(Path path) {
      try {
         return this.bdFiles.size(path);
      } catch (IOException ex) {
         LOGGER.warn("Failed to measure size of file '{}'", path.getFileName(), ex);
         return MAX_ALLOWED_FILES_SIZE_NON_ZIPPED;
      }
   }

   private void zipFiles(List<Path> files, File zipFile) throws IOException {
      LOGGER.trace("Pack files to '{}'", zipFile.getAbsolutePath());

      try (
         FileOutputStream fos = this.fileFactory.createFileOutputStream(zipFile);
         ZipOutputStream zipOut = this.fileFactory.createZipOutputStream(fos);
      ) {
         for (Path file : files) {
            try (FileInputStream fis = this.fileFactory.createFileInputStream(file.toFile())) {
               ZipEntry zipEntry = this.fileFactory.createZipEntry(file.getFileName().toString());
               zipOut.putNextEntry(zipEntry);
               byte[] bytes = new byte[1024];

               int length;
               while ((length = fis.read(bytes)) >= 0) {
                  zipOut.write(bytes, 0, length);
               }
            }
         }
      }
   }
}
