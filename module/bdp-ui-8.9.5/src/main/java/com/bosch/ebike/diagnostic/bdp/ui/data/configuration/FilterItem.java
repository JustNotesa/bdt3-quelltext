package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class FilterItem extends ConfigurationTreeItem {
   private Consumer<List<ProductionConfiguration>> filter;

   public FilterItem(StringBinding nameBinding, Consumer<List<ProductionConfiguration>> filter) {
      super(nameBinding);
      this.filter = filter;
   }

   public void filter(List<ProductionConfiguration> result) {
      this.filter.accept(result);
   }

   @Override
   protected List<ConfigurationTreeItem> getChildrenUnmodifiable() {
      return List.of();
   }

   @Override
   public void removeChild(ConfigurationTreeItem item) {
   }
}
