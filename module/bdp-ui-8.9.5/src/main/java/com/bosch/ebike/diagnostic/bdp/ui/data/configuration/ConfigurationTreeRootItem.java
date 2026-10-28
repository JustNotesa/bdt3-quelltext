package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ConfigurationTreeRootItem extends ConfigurationTreeItem {
   private final ObservableList<BrandItem> brands = FXCollections.observableArrayList(new ArrayList<>());
   private final ObservableList<FilterItem> filters = FXCollections.observableArrayList(new ArrayList<>());
   private final ObservableList<ConfigurationTreeItem> children = FXCollections.observableArrayList(new ArrayList<>());

   public ConfigurationTreeRootItem(String name) {
      super(name);
      this.installBrandsListListener();
      this.installFiltersListListener();
      this.installChildrenListListener();
   }

   private void installChildrenListListener() {
      ListenerHandle.<ConfigurationTreeItem>createReadableFor(this.children, added -> {
         added.setParent(this);
         if (added instanceof FilterItem && !this.filters.contains(added)) {
            this.addFilterItem((FilterItem)added);
         }

         if (added instanceof BrandItem && !this.brands.contains(added)) {
            this.addBrandItem((BrandItem)added);
         }
      }, removed -> {
         removed.setParent(null);
         if (removed instanceof FilterItem) {
            this.filters.remove(removed);
         }

         if (removed instanceof BrandItem) {
            this.brands.remove(removed);
         }
      }).subscribe();
   }

   private void installFiltersListListener() {
      ListenerHandle.<FilterItem>createReadableFor(this.filters, added -> {
         if (!this.children.contains(added)) {
            this.children.add(added);
         }
      }, this::removeChild).subscribe();
   }

   private void installBrandsListListener() {
      ListenerHandle.<BrandItem>createReadableFor(this.brands, added -> {
         if (!this.children.contains(added)) {
            this.children.add(added);
         }
      }, this::removeChild).subscribe();
   }

   public ConfigurationTreeRootItem(StringBinding nameProperty) {
      super(nameProperty);
   }

   public List<FilterItem> getFilters() {
      return this.filters;
   }

   public void addFilterItem(FilterItem filter) {
      this.filters.add(filter);
   }

   public void removeFilterItem(FilterItem filter) {
      this.filters.remove(filter);
   }

   public List<BrandItem> getBrandsCopy() {
      synchronized (this.brands) {
         return new ArrayList<>(this.brands);
      }
   }

   public void addBrandItem(BrandItem brand) {
      synchronized (this.brands) {
         this.brands.add(brand);
      }
   }

   public void removeBrandItem(BrandItem brand) {
      synchronized (this.brands) {
         this.brands.remove(brand);
      }
   }

   public BrandItem getBrandItem(String name) {
      for (BrandItem brandItem : this.getBrandsCopy()) {
         if (brandItem.nameProperty().get().matches(name)) {
            return brandItem;
         }
      }

      return null;
   }

   public void removeBrandItemById(long id) {
      synchronized (this.brands) {
         List<BrandItem> brandsToDelete = new ArrayList<>();
         this.brands.stream().filter(b -> b.getId() == id).forEach(brandsToDelete::add);
         brandsToDelete.forEach(this::removeBrandItem);
      }
   }

   @Override
   protected List<ConfigurationTreeItem> getChildrenUnmodifiable() {
      return Collections.unmodifiableList(this.getBrandsCopy());
   }

   @Override
   public void removeChild(ConfigurationTreeItem item) {
      this.children.remove(item);
   }

   public BrandItem getOrAddBrandItem(long brandId, String name) {
      BrandItem item = this.getBrandItem(name);
      if (item == null) {
         item = new BrandItem(brandId, name);
         synchronized (this.brands) {
            this.brands.add(item);
         }

         item.setParent(this);
      }

      return item;
   }

   @Override
   public String toPathString() {
      return null;
   }
}
