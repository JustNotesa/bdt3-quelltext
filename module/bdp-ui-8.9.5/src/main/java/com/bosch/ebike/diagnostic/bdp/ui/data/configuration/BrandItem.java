package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.beans.binding.StringBinding;

public class BrandItem extends ConfigurationTreeItem {
   private final List<ReleaseSetItem> items = new ArrayList<>();
   private final long id;

   public BrandItem(long id, String name) {
      super(name);
      this.id = id;
   }

   public BrandItem(long id, StringBinding nameProperty) {
      super(nameProperty);
      this.id = id;
   }

   public List<ReleaseSetItem> getReleaseSetItemsCopy() {
      synchronized (this.items) {
         return new ArrayList<>(this.items);
      }
   }

   public ReleaseSetItem getReleaseSetItem(String name) {
      for (ReleaseSetItem item : this.getReleaseSetItemsCopy()) {
         if (item.toString().equals(name)) {
            return item;
         }
      }

      return null;
   }

   public ReleaseSetItem getOrAddReleaseSetItem(String name, long configurationSetId) {
      ReleaseSetItem item = this.getReleaseSetItem(name);
      if (item == null) {
         item = new ReleaseSetItem(name, configurationSetId);
         synchronized (this.items) {
            this.items.add(item);
         }

         item.setParent(this);
      }

      return item;
   }

   public void removeChildById(long configurationSetId) {
      synchronized (this.items) {
         this.items.removeIf(it -> it.getDbId() == configurationSetId);
      }
   }

   public long getId() {
      return this.id;
   }

   @Override
   protected List<ConfigurationTreeItem> getChildrenUnmodifiable() {
      return Collections.unmodifiableList(this.getReleaseSetItemsCopy());
   }

   @Override
   public void removeChild(ConfigurationTreeItem item) {
      synchronized (this.items) {
         this.items.remove(item);
      }
   }
}
