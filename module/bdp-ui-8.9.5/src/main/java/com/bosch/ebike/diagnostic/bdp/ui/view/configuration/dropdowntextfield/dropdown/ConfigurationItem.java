package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import java.util.Objects;

public class ConfigurationItem {
   private final Long id;
   private final String brand;
   private final String containerName;
   private final String name;

   public static ConfigurationItem make(Bus bus, long configurationId) {
      return make(bus, ConfigurationKt.GetConfiguration(configurationId));
   }

   public static ConfigurationItem make(Bus bus, Configuration configuration) {
      Long configurationSetId = bus.read(configuration.getDataPoints().getParentId());
      ConfigurationSet configSet = configurationSetId == null ? null : ConfigurationSetKt.GetConfigurationSet(configurationSetId);
      Long brandId = configSet == null ? null : bus.read(configSet.getDataPoints().getParentId());
      String brandName = brandId == null ? null : bus.read(BrandKt.GetBrand(brandId).getDataPoints().getName());
      String configSetName = configSet == null ? null : bus.read(configSet.getDataPoints().getName());
      String name = bus.read(configuration.getDataPoints().getName());
      return new ConfigurationItem(configuration.getId(), brandName, configSetName, name);
   }

   public ConfigurationItem(Long id, String brand, String containerName, String name) {
      this.id = id;
      this.brand = brand;
      this.containerName = containerName;
      this.name = name;
   }

   public Long getId() {
      return this.id;
   }

   public String getBrand() {
      return this.brand;
   }

   public String getContainerName() {
      return this.containerName;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         ConfigurationItem that = (ConfigurationItem)o;
         return Objects.equals(this.getId(), that.getId()) && Objects.equals(this.getName(), that.getName());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getId(), this.getName());
   }
}
