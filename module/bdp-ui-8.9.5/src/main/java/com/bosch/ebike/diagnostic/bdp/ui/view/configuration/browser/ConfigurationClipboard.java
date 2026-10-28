package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TreeItem;
import javax.inject.Singleton;

@Singleton
public class ConfigurationClipboard {
   private final ObjectProperty<TreeItem<ConfigurationTreeItem>> itemProperty = new SimpleObjectProperty<>();
   private final ObservableList<ProductionConfiguration> configurations = FXCollections.observableArrayList();
   private final BooleanProperty isCutProperty = new SimpleBooleanProperty(false);
   private final BooleanExpression emptyProperty = Bindings.createBooleanBinding(
      () -> null == this.itemProperty.get() && this.configurations.isEmpty(), this.itemProperty, this.configurations
   );

   public void setItem(TreeItem<ConfigurationTreeItem> item, boolean isCut) {
      this.clear();
      if (isCut) {
         item.getValue().walk(ConfigurationTreeItem.Order.PRE_ORDER, it -> it.setCut(true));
      }

      this.itemProperty.set(item);
      this.isCutProperty.set(isCut);
   }

   public ObjectProperty<TreeItem<ConfigurationTreeItem>> itemProperty() {
      return this.itemProperty;
   }

   public TreeItem<ConfigurationTreeItem> getItem() {
      return this.itemProperty.get();
   }

   public void setConfigurations(List<ProductionConfiguration> configurations, boolean cut) {
      this.clear();
      this.configurations.addAll(configurations);
      this.isCutProperty.set(cut);
      if (cut) {
         for (ProductionConfiguration configuration : configurations) {
            configuration.isCutProperty().setValue(true);
         }
      }
   }

   public List<ProductionConfiguration> getConfigurations() {
      return this.configurations;
   }

   public void clear() {
      TreeItem<ConfigurationTreeItem> previousTreeItem = this.getItem();
      ConfigurationTreeItem previousItem = previousTreeItem != null ? previousTreeItem.getValue() : null;
      if (previousItem != null) {
         previousItem.walk(ConfigurationTreeItem.Order.PRE_ORDER, it -> it.setCut(false));
      }

      this.itemProperty.set(null);

      for (ProductionConfiguration configuration : this.configurations) {
         configuration.isCutProperty().setValue(false);
      }

      this.configurations.clear();
      this.isCutProperty.set(false);
   }

   public void remove(ConfigurationTreeItem item) {
      if (null != this.itemProperty.get() && this.itemProperty.get().getValue() == item) {
         this.itemProperty.set(null);
         if (this.isEmpty()) {
            this.isCutProperty.set(false);
         }
      }
   }

   public void remove(TreeItem<ConfigurationTreeItem> treeItem) {
      this.remove(treeItem.getValue());
   }

   public void remove(ProductionConfiguration productionConfiguration) {
      if (this.configurations.contains(productionConfiguration)) {
         productionConfiguration.isCutProperty().set(false);
         this.configurations.remove(productionConfiguration);
         if (this.isEmpty()) {
            this.isCutProperty.set(false);
         }
      }
   }

   public BooleanExpression isCutProperty() {
      return this.isCutProperty;
   }

   public boolean isCut() {
      return this.isCutProperty.get();
   }

   public BooleanExpression emptyProperty() {
      return this.emptyProperty;
   }

   public boolean isEmpty() {
      return this.emptyProperty.get();
   }
}
