package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildHoldingMixin;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbClientParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import java.util.List;

public class BrandParticipant extends DbClientParticipant<Brand, BrandData> {
   protected final ChildHoldingMixin<ConfigurationSet, ConfigurationSetData> configurationSets = new ChildHoldingMixin<>(this, id -> {
      ConfigurationSet configurationSetAddressBook = ConfigurationSetKt.GetConfigurationSet(id);
      return new ConfigurationSetParticipant(configurationSetAddressBook, this.getBase().getId(), this.getConfigurationSetsHolder());
   }, ConfigurationSetData.class, this.getBase().getMethods().getConfigurationSets(), this.getBase().getEvents().getConfigurationSets());

   public BrandParticipant(Brand base) {
      super(base, BrandData.class, List.of(base.getDataPoints().getName()));
   }

   private ChildHoldingMixin<ConfigurationSet, ConfigurationSetData> getConfigurationSetsHolder() {
      return this.configurationSets;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.configurationSets.bus = this.bus;
      this.configurationSets.init();
   }

   protected void loadBean(BrandData bean) {
      super.loadBean(bean);
      this.update(this.base.getDataPoints().getBrandId(), bean.getBrandId());
      this.update(this.base.getDataPoints().getName(), bean.getName());
   }

   protected BrandData createEmptyBean() {
      return new BrandData();
   }

   protected BrandData getBean() {
      BrandData brandData = (BrandData)super.getBean();
      brandData.setBrandId(this.readOwn(this.base.getDataPoints().getBrandId()));
      brandData.setName(this.readOwn(this.base.getDataPoints().getName()));
      return brandData;
   }

   @Override
   public void removeAllChildren() {
      this.configurationSets.removeAllChildren();
      this.bus.removeParticipant(this.configurationSets);
   }
}
