package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.jetbrains.annotations.NotNull;

public abstract class ConfigurationTreeItem {
   private final StringProperty nameProperty = new SimpleStringProperty();
   private final ObjectProperty<ConfigurationTreeItem> parentProperty = new SimpleObjectProperty<>();
   private final BooleanProperty renameMode = new SimpleBooleanProperty();
   private final BooleanProperty cut = new SimpleBooleanProperty();
   private final BooleanProperty expanded = new SimpleBooleanProperty(false);
   private final ObjectProperty<ConfigurationTreeCellActions> cellActions = new SimpleObjectProperty<>();

   public StringProperty nameProperty() {
      return this.nameProperty;
   }

   public String getName() {
      return this.nameProperty.get();
   }

   public void setName(String name) {
      this.nameProperty.set(name);
   }

   public ObjectProperty<ConfigurationTreeItem> parentProperty() {
      return this.parentProperty;
   }

   public ConfigurationTreeItem getParent() {
      return this.parentProperty.get();
   }

   public void setParent(ConfigurationTreeItem parent) {
      this.parentProperty.set(parent);
   }

   public boolean isRenameMode() {
      return this.renameMode.get();
   }

   public BooleanProperty renameModeProperty() {
      return this.renameMode;
   }

   public void setRenameMode(boolean renameMode) {
      this.renameMode.set(renameMode);
   }

   public boolean getCut() {
      return this.cut.get();
   }

   public BooleanProperty cutProperty() {
      return this.cut;
   }

   public void setCut(boolean cut) {
      this.cut.set(cut);
   }

   public boolean isExpanded() {
      return this.expanded.get();
   }

   public BooleanProperty expandedProperty() {
      return this.expanded;
   }

   public void setExpanded(boolean expanded) {
      this.expanded.set(expanded);
   }

   public ObjectProperty<ConfigurationTreeCellActions> cellActionsProperty() {
      return this.cellActions;
   }

   public void setCellActions(ConfigurationTreeCellActions cellActions) {
      this.cellActions.set(cellActions);
   }

   public ConfigurationTreeCellActions getCellActions() {
      return this.cellActions.get();
   }

   public ConfigurationTreeItem(String name) {
      this.nameProperty.set(name);
   }

   public ConfigurationTreeItem(StringBinding name) {
      this.nameProperty.bind(name);
   }

   @Override
   public String toString() {
      return this.nameProperty.get();
   }

   public String toPathString() {
      String result = this.nameProperty().get();
      if (this.getParent() != null) {
         String parentPath = this.getParent().toPathString();
         if (parentPath != null) {
            result = parentPath + "/" + result;
         }
      }

      return result;
   }

   public String toDbPathString() {
      String result = this.nameProperty().get();
      if (this.getParent() != null) {
         String parentPath = this.getParent().toDbPathString();
         if (parentPath != null) {
            result = parentPath + "/" + result;
         }
      }

      return result;
   }

   public String toNodeId() {
      String result = this.nameProperty().get().replace(" ", "_");
      if (this.getParent() != null) {
         String parentPath = this.getParent().toNodeId();
         result = parentPath + result;
      }

      return result;
   }

   public String pathRelativeToAncestor(ConfigurationTreeItem ancestor) {
      return ConfigurationFolderKt.normalize(this.toDbPathString().substring(ancestor.toDbPathString().length()));
   }

   public String getDisplayPathRelativeToAncestor(ConfigurationTreeItem ancestor) {
      String result = "";
      if (this != ancestor) {
         result = this.nameProperty().get();

         for (ConfigurationTreeItem item = this; item != null; result = item.getName() + "/" + result) {
            item = item.getParent();
            if (item == null || item.getName() == null || item == ancestor || item instanceof ConfigurationTreeRootItem) {
               break;
            }
         }
      }

      return result;
   }

   public ConfigurationTreeItem getRoot(int layersBelow) {
      return this.getDepth() <= layersBelow ? this : this.getParent().getRoot(layersBelow);
   }

   private int getDepth() {
      return this.getParent() == null ? 0 : this.getParent().getDepth() + 1;
   }

   public void walk(@NotNull ConfigurationTreeItem.Order order, Consumer<ConfigurationTreeItem> visitor) {
      this.stream(order).forEach(visitor);
   }

   public Stream<ConfigurationTreeItem> stream(@NotNull ConfigurationTreeItem.Order order) {
      Stream<ConfigurationTreeItem> selfStream = Stream.of(this);
      Stream<ConfigurationTreeItem> childStream = this.getChildrenUnmodifiable().stream().flatMap(it -> it.stream(order));
      return order == ConfigurationTreeItem.Order.PRE_ORDER ? Stream.concat(selfStream, childStream) : Stream.concat(childStream, selfStream);
   }

   public Stream<ProductionConfiguration> getAllConfigurations() {
      return this.stream(ConfigurationTreeItem.Order.PRE_ORDER)
         .filter(FolderItem.class::isInstance)
         .map(FolderItem.class::cast)
         .map(FolderItem::getConfigurationsCopy)
         .flatMap(Collection::stream);
   }

   protected abstract List<ConfigurationTreeItem> getChildrenUnmodifiable();

   public abstract void removeChild(ConfigurationTreeItem child);

   public boolean isParentOf(ConfigurationTreeItem item) {
      while (item != null) {
         item = item.getParent();
         if (this.equals(item)) {
            return true;
         }
      }

      return false;
   }

   public enum Order {
      PRE_ORDER,
      POST_ORDER;
   }
}
