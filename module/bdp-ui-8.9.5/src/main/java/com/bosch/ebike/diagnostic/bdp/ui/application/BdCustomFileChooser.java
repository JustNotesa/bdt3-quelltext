package com.bosch.ebike.diagnostic.bdp.ui.application;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.bdp.ui.util.FileChooserFactoryFactory;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.SettingBase;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.io.File;
import javafx.stage.FileChooser.ExtensionFilter;

public class BdCustomFileChooser {
   @Inject
   Settings settings;
   @Inject
   FileChooserFactoryFactory fileChooserFactoryFactory;

   public File saveIbdToOemRemoteConfigurationFile() {
      return this.showRemoteConfigurationFileChooser(
         "remoteConfigChangeIbdToOem", Setting.RemoteConfigChangeIbdLastSelectedDirectory, BdCustomFileChooser.Option.SAVE
      );
   }

   public File loadIbdToOemRemoteConfigurationFile() {
      return this.showRemoteConfigurationFileChooser(
         "remoteConfigChangeIbdToOem", Setting.RemoteConfigChangeOemLastSelectedDirectory, BdCustomFileChooser.Option.OPEN
      );
   }

   public File saveOemToIbdRemoteConfigurationFile() {
      return this.showRemoteConfigurationFileChooser(
         "remoteConfigChangeOemToIbd", Setting.RemoteConfigChangeOemLastSelectedDirectory, BdCustomFileChooser.Option.SAVE
      );
   }

   public File loadOemToIbdRemoteConfigurationFile() {
      return this.showRemoteConfigurationFileChooser(
         "remoteConfigChangeOemToIbd", Setting.RemoteConfigChangeIbdLastSelectedDirectory, BdCustomFileChooser.Option.OPEN
      );
   }

   private File showRemoteConfigurationFileChooser(String initialFileName, SettingBase<String> key, BdCustomFileChooser.Option option) {
      CustomFileChooser customFileChooser = this.fileChooserFactoryFactory.createFactory(false).getFileChooserInstance();
      customFileChooser.setInitialDirectory(this.getLastSelectedDirectory(key));
      customFileChooser.setInitialFileName(initialFileName);
      ExtensionFilter ext = new ExtensionFilter("json file", "*.json");
      customFileChooser.getExtensionFilters().setAll(ext);
      File file = option == BdCustomFileChooser.Option.OPEN ? customFileChooser.showOpenDialog(null) : customFileChooser.showSaveDialog(null);
      if (file != null) {
         this.saveSelectedPathToSettings(key, file);
      }

      return file;
   }

   private File getLastSelectedDirectory(SettingBase<String> key) {
      String lastSelectedPath = this.settings.get(key);
      return FileTools.validateDirectoryPath(lastSelectedPath) ? new File(lastSelectedPath) : null;
   }

   private void saveSelectedPathToSettings(SettingBase<String> key, File file) {
      File parent = file.getParentFile();
      if (parent != null) {
         this.settings.put(key, parent.getAbsolutePath());
      }
   }

   private enum Option {
      OPEN,
      SAVE;
   }
}
