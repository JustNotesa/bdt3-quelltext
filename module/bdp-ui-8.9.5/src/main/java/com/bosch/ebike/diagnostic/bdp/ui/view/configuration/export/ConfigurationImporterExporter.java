package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.export;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.stage.Window;
import javafx.stage.FileChooser.ExtensionFilter;
import javax.inject.Inject;
import javax.swing.filechooser.FileSystemView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationImporterExporter {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationImporterExporter.class);
   private final ObjectProperty<Consumer<File>> fileAction = new SimpleObjectProperty<>();
   private final CustomFileChooser fileChooser = FileChooserFactory.createFactory(false).getFileChooserInstance();
   private Window ownerWindow = null;
   @Inject
   private Settings settings;

   public void setOwnerWindow(Window ownerWindow) {
      this.ownerWindow = ownerWindow;
   }

   public ObjectProperty<Consumer<File>> fileActionProperty() {
      return this.fileAction;
   }

   private void saveSelectedPathToSettings(File file) {
      File parent = file.getParentFile();
      if (parent != null) {
         this.settings.put(Setting.LastConfigurationImportExportPath, parent.getAbsolutePath());
      } else {
         LOGGER.info("Could not save last configuration path to settings");
      }
   }

   public void export() {
      this.checkInitialDirectory();
      File file = this.fileChooser.showSaveDialog(this.ownerWindow);
      if (file != null && this.fileAction.get() != null) {
         this.fileAction.get().accept(file);
         this.saveSelectedPathToSettings(file);
      }
   }

   public void doImport() {
      String lastImpExpPath = this.settings.get(Setting.LastConfigurationImportExportPath);
      if (FileTools.validateDirectoryPath(lastImpExpPath)) {
         this.fileChooser.setInitialDirectory(new File(lastImpExpPath));
      }

      this.checkInitialDirectory();
      File file = this.fileChooser.showOpenDialog(this.ownerWindow);
      if (file != null && this.fileAction.get() != null) {
         this.fileAction.get().accept(file);
         this.saveSelectedPathToSettings(file);
      }
   }

   public void setExtensionFilters(List<ExtensionFilter> filters) {
      this.fileChooser.getExtensionFilters().setAll(filters);
   }

   private void setInitialFileName(String filename) {
      this.fileChooser.initialFileNameProperty().set(filename);
   }

   private void checkInitialDirectory() {
      File initialDirectory = this.fileChooser.getInitialDirectory();
      if (initialDirectory != null && !initialDirectory.exists()) {
         try {
            this.setInitialDirectory(this.getUserDirectory());
         } catch (IOException e) {
            this.setInitialDirectory(null);
         }
      }
   }

   private void setInitialDirectory(File defaultDirectory) {
      try {
         this.fileChooser.initialDirectoryProperty().set(defaultDirectory);
      } catch (Exception e) {
         LOGGER.error("Error accessing directory {}", defaultDirectory, e);
      }
   }

   private File getUserDirectory() throws IOException {
      File userDirectory = FileSystemView.getFileSystemView().getDefaultDirectory();
      if (!userDirectory.canRead()) {
         LOGGER.error("Can't read user directory");
         throw new IOException("Can't read user directory");
      } else {
         return userDirectory;
      }
   }

   private File getLastSelectedOrUserDirectory() throws IOException {
      String lastImpExpPath = this.settings.get(Setting.LastConfigurationImportExportPath);
      return FileTools.validateDirectoryPath(lastImpExpPath) ? new File(lastImpExpPath) : this.getUserDirectory();
   }

   private ConfigurationTreeItem getBrandItem(ConfigurationTreeItem selectedTreeItem) {
      return selectedTreeItem.getRoot(1);
   }

   private ConfigurationTreeItem getReleaseSetItem(ConfigurationTreeItem selectedTreeItem) {
      return selectedTreeItem.getRoot(2);
   }

   private String getDefaultFileName(ConfigurationTreeItem configurationItem) {
      String releasetName = this.getReleaseSetItem(configurationItem).getName();
      String brandName = this.getBrandItem(configurationItem).getName();
      DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMddkkmmss");
      String timeString = LocalDateTime.now().format(dateTimeFormatter);
      return brandName + "_" + releasetName + "_" + timeString;
   }

   public void setInitialExportFilenameAndDirectory(ConfigurationTreeItem configurationItem) {
      this.setInitialFileName(this.getDefaultFileName(configurationItem));

      try {
         this.setInitialDirectory(this.getLastSelectedOrUserDirectory());
      } catch (IOException e) {
         LOGGER.error("Can't read user director");
      }
   }
}
