package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet.ConfigurationSetDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildHoldingMixin;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.GetOrCreateArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetOrCreate;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.List;

public class ConfigurationSetParticipant extends DbChildClientParticipant<ConfigurationSet, ConfigurationSetData> {
   protected final ChildHoldingMixin<Configuration, ConfigurationData> configurations = new ChildHoldingMixin<>(this, id -> {
      Configuration configurationAddressBook = ConfigurationKt.GetConfiguration(id);
      return new ConfigurationParticipant(configurationAddressBook, this.getBase().getId(), this.getConfigurationsHolder());
   }, ConfigurationData.class, this.getBase().getMethods().getConfigurations(), this.getBase().getEvents().getConfigurations());
   protected final ChildHoldingMixin<ConfigurationFolder, ConfigurationFolderData> folders = new ChildHoldingMixin<>(this, id -> {
      ConfigurationFolder folderAddressBook = ConfigurationFolderKt.GetConfigurationFolder(id);
      return new ConfigurationFolderParticipant(folderAddressBook, this.getBase().getId(), this.getFoldersHolder());
   }, ConfigurationFolderData.class, this.getBase().getMethods().getFolders(), this.getBase().getEvents().getFolders());

   public ConfigurationSetParticipant(ConfigurationSet base, Long parentId, ChildHoldingMixin<ConfigurationSet, ConfigurationSetData> parent) {
      super(
         base,
         ConfigurationSetData.class,
         parent,
         parentId,
         List.of(
            base.getDataPoints().getName(),
            base.getDataPoints().getReleaseSetId(),
            base.getDataPoints().getProductionContainer(),
            base.getDataPoints().getGrantForProduction()
         )
      );
   }

   private ChildHoldingMixin<Configuration, ConfigurationData> getConfigurationsHolder() {
      return this.configurations;
   }

   private ChildHoldingMixin<ConfigurationFolder, ConfigurationFolderData> getFoldersHolder() {
      return this.folders;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.folders.bus = this.bus;
      this.folders.init();
      this.configurations.bus = this.bus;
      this.configurations.init();
      this.registerMethod(this.getBase().getMethods().getFolders().getGetOrCreateSingleByPath(), this::getOrCreateSingleByPath);
      this.registerMethod(this.getBase().getMethods().getFolders().getGetOrCreateAllByPath(), this::getOrCreateAllByPath);
   }

   @Override
   public void removeAllChildren() {
      this.configurations.removeAllChildren();
      this.bus.removeParticipant(this.configurations);
      this.folders.removeAllChildren();
      this.bus.removeParticipant(this.folders);
   }

   protected void loadBean(ConfigurationSetData configurationSetData) {
      super.loadBean(configurationSetData);
      ConfigurationSetDataPoints dataPoints = this.base.getDataPoints();
      this.update(dataPoints.getName(), configurationSetData.getName());
      this.update(dataPoints.getReleaseSetId(), configurationSetData.getReleaseSetId());
      this.update(dataPoints.getProductionContainer(), configurationSetData.getProductionContainer());
      this.update(dataPoints.getGrantForProduction(), configurationSetData.getGrantForProduction());
   }

   protected ConfigurationSetData createEmptyBean() {
      return new ConfigurationSetData();
   }

   protected ConfigurationSetData getBean() {
      ConfigurationSetData configurationSetData = (ConfigurationSetData)super.getBean();
      ConfigurationSetDataPoints dataPoints = this.base.getDataPoints();
      configurationSetData.setName(this.readOwn(dataPoints.getName()));
      configurationSetData.setReleaseSetId(this.readOwn(dataPoints.getReleaseSetId()));
      configurationSetData.setProductionContainer(this.readOwn(dataPoints.getProductionContainer()));
      configurationSetData.setGrantForProduction(this.readOwn(dataPoints.getGrantForProduction()));
      return configurationSetData;
   }

   private Either<ErrorResult, ConfigurationFolderData> getOrCreateSingleByPath(String path) {
      return this.bus
         .rpcSync(
            new GetOrCreate<>(ConfigurationFolderData.class),
            new GetOrCreateArgs<>(this.folders.getFieldFilter(ConfigurationFolderData._path, ConfigurationFolderKt.normalize(path)), () -> {
               ConfigurationFolderData result = new ConfigurationFolderData();
               result.setPath(ConfigurationFolderKt.normalize(path));
               result.setParentId(this.base.getId());
               return result;
            }, false)
         )
         .mapRight(result -> {
            Boolean alreadyExists = result.getFirst();
            ConfigurationFolderData folderData = result.getSecond();
            if (!alreadyExists) {
               this.folders.loadChild(folderData);
            }

            return folderData;
         });
   }

   private Either<ErrorResult, ConfigurationFolderData> getOrCreateAllByPath(String path) {
      String[] segments = ConfigurationFolderKt.normalize(path).split("/");
      StringBuilder currentPath = new StringBuilder();
      Either<ErrorResult, ConfigurationFolderData> result = this.getOrCreateSingleByPath(currentPath.toString());

      for (String segment : segments) {
         currentPath.append('/');
         currentPath.append(segment);
         String currentPathStr = currentPath.toString();
         result = result.sequence(() -> this.getOrCreateSingleByPath(currentPathStr));
      }

      return result;
   }
}
