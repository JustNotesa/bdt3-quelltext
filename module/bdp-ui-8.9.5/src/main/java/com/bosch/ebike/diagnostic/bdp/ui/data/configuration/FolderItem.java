package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javafx.scene.control.TreeItem;

public class FolderItem extends ConfigurationTreeItem {
   private final List<FolderItem> folders = new ArrayList<>();
   private final Map<Long, ProductionConfiguration> configurations = new LinkedHashMap<>();
   private Long dbId;

   public static List<TreeItem<ConfigurationTreeItem>> getChildFoldersWithName(TreeItem<ConfigurationTreeItem> parent, String name) {
      return parent.getChildren().stream().filter(item -> item.getValue().nameProperty().get().equals(name)).collect(Collectors.toList());
   }

   public static String getCollisionFreeName(TreeItem<ConfigurationTreeItem> parent, String folderName) {
      String collisionFreeName = folderName;

      for (int i = 2; 0 < getChildFoldersWithName(parent, collisionFreeName).size(); i++) {
         collisionFreeName = folderName + " (" + i + ")";
      }

      return collisionFreeName;
   }

   public FolderItem(Long dbId, String name) {
      super(ConfigurationFolderKt.normalize(name));
      this.dbId = dbId;
   }

   public Long getDbId() {
      return this.dbId;
   }

   public void setDbId(Long dbId) {
      this.dbId = dbId;
   }

   public void addFolderItem(FolderItem item) {
      FolderItem existingFolder = this.getFolderItem(item.toString());
      if (existingFolder != null) {
         for (FolderItem folder : item.getFolderItemsCopy()) {
            existingFolder.addFolderItem(folder);
            folder.setParent(existingFolder);
         }

         for (ProductionConfiguration configuration : item.getConfigurationsCopy()) {
            existingFolder.addConfiguration(configuration);
            configuration.setParent(existingFolder);
         }
      } else {
         synchronized (this.folders) {
            this.folders.add(item);
            item.getAllConfigurations().forEach(this::notifyConfigurationAdded);
         }

         item.setParent(this);
      }
   }

   public void removeFolderItem(FolderItem item) {
      boolean removed;
      synchronized (this.folders) {
         removed = this.folders.remove(item);
      }

      if (removed) {
         item.setParent(null);
         item.getAllConfigurations().forEach(this::notifyConfigurationRemoved);
      }
   }

   public FolderItem getFolderItem(String name) {
      for (FolderItem item : this.getFolderItemsCopy()) {
         if (item.toString().equals(name)) {
            return item;
         }
      }

      return null;
   }

   public FolderItem getOrAddFolderItem(Long dbId, String name) {
      FolderItem item = this.getFolderItem(name);
      if (item == null) {
         item = new FolderItem(dbId, name);
         synchronized (this.folders) {
            this.folders.add(item);
         }

         item.setParent(this);
      }

      return item;
   }

   @Override
   public void removeChild(ConfigurationTreeItem item) {
      if (item instanceof FolderItem) {
         this.removeFolderItem((FolderItem)item);
      }
   }

   public List<FolderItem> getFolderItemsCopy() {
      synchronized (this.folders) {
         return new ArrayList<>(this.folders);
      }
   }

   public void addConfiguration(ProductionConfiguration item) {
      synchronized (this.configurations) {
         this.configurations.put(item.getDetails().getDbId(), item);
      }

      item.setParent(this);
      this.notifyConfigurationAdded(item);
   }

   public void removeConfiguration(ProductionConfiguration item) {
      this.removeConfigurationById(item.getDetails().getDbId());
   }

   public void removeConfigurationById(long id) {
      synchronized (this.configurations) {
         ProductionConfiguration config = this.configurations.remove(id);
         if (config != null) {
            config.setParent(null);
            this.notifyConfigurationRemoved(config);
         }
      }
   }

   public List<ProductionConfiguration> getConfigurationsCopy() {
      synchronized (this.configurations) {
         return new ArrayList<>(this.configurations.values());
      }
   }

   public boolean isExcludedFromProduction() {
      for (ProductionConfiguration configuration : this.getConfigurationsCopy()) {
         Boolean excludedFromProduction = configuration.isExcludedFromProduction();
         if (null == excludedFromProduction || !excludedFromProduction) {
            return false;
         }
      }

      for (FolderItem folder : this.getFolderItemsCopy()) {
         if (!folder.isExcludedFromProduction()) {
            return false;
         }
      }

      return true;
   }

   @Override
   protected List<ConfigurationTreeItem> getChildrenUnmodifiable() {
      return Collections.unmodifiableList(this.getFolderItemsCopy());
   }

   protected void notifyConfigurationAdded(ProductionConfiguration config) {
      ConfigurationTreeItem parent = this.getParent();
      if (parent instanceof FolderItem) {
         ((FolderItem)parent).notifyConfigurationAdded(config);
      }
   }

   protected void notifyConfigurationRemoved(ProductionConfiguration config) {
      ConfigurationTreeItem parent = this.getParent();
      if (parent instanceof FolderItem) {
         ((FolderItem)parent).notifyConfigurationRemoved(config);
      }
   }
}
