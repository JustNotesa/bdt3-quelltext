package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class ReleaseSetItem extends FolderItem {
   private final Map<String, Set<ProductionConfiguration>> itemNumberReverseMap = new HashMap<>();

   public ReleaseSetItem(String name, long configurationSetId) {
      super(configurationSetId, name);
   }

   @Override
   public String toDbPathString() {
      return "";
   }

   private Set<ProductionConfiguration> getByItemNumber(String itemNumber) {
      return this.itemNumberReverseMap.computeIfAbsent(itemNumber, it -> new HashSet<>());
   }

   @Override
   protected void notifyConfigurationAdded(ProductionConfiguration config) {
      super.notifyConfigurationAdded(config);
      config.hasDuplicateItemNumberProperty().set(false);
      config.getAssignedItemNumbers().stream().map(itemNumber -> {
         Set<ProductionConfiguration> configs = this.getByItemNumber(itemNumber.getValue());
         configs.add(config);
         return configs;
      }).filter(it -> it.size() > 1).flatMap(Collection::stream).forEach(c -> c.hasDuplicateItemNumberProperty().set(true));
   }

   @Override
   protected void notifyConfigurationRemoved(ProductionConfiguration config) {
      super.notifyConfigurationRemoved(config);
      Set<ProductionConfiguration> toReEvaluate = this.itemNumberReverseMap
         .values()
         .stream()
         .peek(configs -> configs.removeIf(it -> it == config || Objects.equals(it.getDetails().getDbId(), config.getDetails().getDbId())))
         .filter(it -> it.size() == 1)
         .flatMap(Collection::stream)
         .collect(Collectors.toSet());
      toReEvaluate.stream()
         .filter(c -> c.getAssignedItemNumbers().stream().allMatch(itemNumber -> this.getByItemNumber(itemNumber.getValue()).size() <= 1))
         .forEach(c -> c.hasDuplicateItemNumberProperty().set(false));
   }
}
