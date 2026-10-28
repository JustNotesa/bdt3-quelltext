package com.bosch.ebike.diagnostic.bdp.ui.view.search;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.logexport.LogFileExport.Methods.ExportLogsFiles;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.UserHome;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileFactory;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.bdp.ui.util.FileChooserFactoryFactory;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import javafx.stage.FileChooser.ExtensionFilter;
import org.apache.commons.lang3.SystemUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogFileExportHandler {
   private static final Logger LOGGER = LoggerFactory.getLogger(LogFileExportHandler.class);
   private static final String TARGET_FILE_NAME_PREFIX = "bdp_logs_";
   private static final String TARGET_FILE_NAME_TIMESTAMP_PATTERN = "yyyyMMdd-HHmm";
   private static final String TARGET_FILE_NAME_POSTFIX = ".zip";
   private final Bus bus;
   private final FileChooserFactoryFactory fileChooserFactoryFactory;
   private final Settings settings;
   private final FileFactory fileFactory;

   @Inject
   public LogFileExportHandler(Bus bus, FileChooserFactoryFactory fileChooserFactoryFactory, Settings settings, FileFactory fileFactory) {
      this.bus = bus;
      this.fileChooserFactoryFactory = fileChooserFactoryFactory;
      this.settings = settings;
      this.fileFactory = fileFactory;
   }

   public void onSaveLogFileRequested() {
      LOGGER.info("Export of log files requested");
      File directory = this.getLastChosenLogsExportPath();
      String nameSuggestion = this.getZipFileNameSuggestion();
      CustomFileChooser fileChooser = this.fileChooserFactoryFactory.createFactory(false).getFileChooserInstance();
      fileChooser.setInitialFileName(nameSuggestion);
      fileChooser.setInitialDirectory(directory);
      fileChooser.getExtensionFilters().add(new ExtensionFilter("ZIP", "*.zip"));
      File zipFile = fileChooser.showSaveDialog(null);
      if (Objects.nonNull(zipFile)) {
         this.exportLogsFiles(zipFile);
      } else {
         LOGGER.info("User quit save app log exporting dialog without action");
      }
   }

   private File getLastChosenLogsExportPath() {
      String path = this.settings.get(Setting.AppLogsExportLocation);
      if (FileTools.validateDirectoryPath(path)) {
         LOGGER.debug("Last chosen logs export path: '{}'", path);
         return this.fileFactory.createFile(path);
      }

      Either<ErrorResult, Path> homeDirEither = this.bus.rpcSync(UserHome.INSTANCE);
      if (homeDirEither.isRight()) {
         return homeDirEither.getRight().toFile();
      }

      LOGGER.error("Could not detect user home dir");
      return SystemUtils.getUserDir();
   }

   private String getZipFileNameSuggestion() {
      String suggestion = "bdp_logs_" + this.getCurrentTimeStamp() + ".zip";
      LOGGER.debug("Suggest '{}' as file name", suggestion);
      return suggestion;
   }

   private String getCurrentTimeStamp() {
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmm");
      return formatter.format(LocalDateTime.now());
   }

   private void exportLogsFiles(File zipFile) {
      this.bus.rpcSync(ExportLogsFiles.INSTANCE, zipFile).handle(this::onError, unit -> this.onSuccess(zipFile));
   }

   private void onError(ErrorResult error) {
      Object logObject = error;
      if (error instanceof ExceptionThrown) {
         logObject = ((ExceptionThrown)error).getE();
      }

      LOGGER.warn("Saving log files failed '{}'", logObject);
   }

   private void onSuccess(File zipFile) {
      this.persistChosenLogsExportPath(zipFile);
      LOGGER.info("Done exporting log files");
   }

   private void persistChosenLogsExportPath(File zipFile) {
      String directoryPath = zipFile.getParentFile().getAbsolutePath();
      LOGGER.info("Update last chosen logs export path to '{}'", directoryPath);
      this.settings.put(Setting.AppLogsExportLocation, directoryPath);
   }
}
