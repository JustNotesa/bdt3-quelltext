package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

public class ConfigurationDragboard {
   private static ConfigurationDragboard configurationDragboard;
   private Map<String, List<ProductionConfiguration>> map;
   private ObjectProperty<ConfigurationTreeItem> onDropped = new SimpleObjectProperty<>();

   private ConfigurationDragboard() {
      this.map = new HashMap<>();
   }

   public static ConfigurationDragboard getConfigurationDragboard() {
      if (configurationDragboard == null) {
         configurationDragboard = new ConfigurationDragboard();
      }

      return configurationDragboard;
   }

   public ObjectProperty<ConfigurationTreeItem> onDroppedEvent() {
      return this.onDropped;
   }

   public void setItems(String key, ObservableList<ProductionConfiguration> items) {
      this.map.put(key, items);
   }

   public void setItems(String key, List<ProductionConfiguration> items) {
      this.map.put(key, items);
   }

   public List<ProductionConfiguration> getItems(String key) {
      return this.map.get(key);
   }

   public void clearClipboard() {
      this.map.clear();
   }
}
