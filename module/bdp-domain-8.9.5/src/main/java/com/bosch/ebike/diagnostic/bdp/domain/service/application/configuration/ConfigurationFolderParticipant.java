package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildHoldingMixin;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class ConfigurationFolderParticipant extends DbChildClientParticipant<ConfigurationFolder, ConfigurationFolderData> {
   public ConfigurationFolderParticipant(
      ConfigurationFolder base, @NotNull Long parentId, ChildHoldingMixin<ConfigurationFolder, ConfigurationFolderData> parent
   ) {
      super(base, ConfigurationFolderData.class, parent, parentId, List.of(base.getDataPoints().getPath()));
   }

   protected void loadBean(ConfigurationFolderData bean) {
      super.loadBean(bean);
      this.update(this.base.getDataPoints().getPath(), bean.getPath());
   }

   protected ConfigurationFolderData createEmptyBean() {
      return new ConfigurationFolderData();
   }

   protected ConfigurationFolderData getBean() {
      ConfigurationFolderData configurationFolderData = (ConfigurationFolderData)super.getBean();
      configurationFolderData.setPath(this.readOwn(this.base.getDataPoints().getPath()));
      return configurationFolderData;
   }

   @Override
   public void removeAllChildren() {
   }
}
