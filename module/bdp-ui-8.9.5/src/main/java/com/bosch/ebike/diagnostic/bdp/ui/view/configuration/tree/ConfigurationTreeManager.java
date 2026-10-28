package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.DeleteProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.RemoveBrand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateConfigWithMove;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.FieldAndValue;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.DeletedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.util.WatchableActionRunner;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.BrandItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationMovingUserChoice;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import com.bosch.ebike.diagnostic.bdp.ui.popup.configuration.ConfigurationConfirmPopupController;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationTreeManager extends WatchableActionRunner {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationTreeManager.class);
   @Inject
   private Bus bus;
   @Inject
   private Provider<ConfigurationConfirmPopupController> popupControllerProvider;
   @Inject
   private SecurityModuleService securityModuleService;
   protected final List<Consumer<ConfigurationTreeItem>> deletionListeners = new ArrayList<>();
   public static final ErrorResult SKIPPED = new ErrorResult() {
      @Override
      public String toString() {
         return "User skipped configuration moving";
      }
   };

   public void registerOnTreeItemDeleted(Consumer<ConfigurationTreeItem> callback) {
      this.deletionListeners.add(callback);
   }

   public Map<ProductionConfiguration, Either<ErrorResult, Unit>> moveFolder(ConfigurationTreeItem folder, long targetConfigSetId, FolderItem targetFolder) {
      return this.executeAction(() -> this.doMoveFolder(folder, targetConfigSetId, targetFolder));
   }

   private Map<ProductionConfiguration, Either<ErrorResult, Unit>> doMoveFolder(
      ConfigurationTreeItem rootFolder, long targetConfigSetId, FolderItem targetFolder
   ) {
      ConfigurationSet configSet = ConfigurationSetKt.GetConfigurationSet(targetConfigSetId);
      Map<ProductionConfiguration, Either<ErrorResult, Unit>> map = new HashMap<>();
      ConfigurationConfirmPopupController popupController = this.popupControllerProvider.get();

      for (Pair<Long, ProductionConfiguration> result : rootFolder.stream(ConfigurationTreeItem.Order.PRE_ORDER)
         .flatMap(
            oldFolder -> {
               LOGGER.info("oldPath: {}", oldFolder.toDbPathString());
               Long newPathId = this.createOrGetFolderCorrespondingToMovedFolder(configSet, targetFolder, oldFolder.pathRelativeToAncestor(rootFolder));
               return oldFolder instanceof FolderItem
                  ? ((FolderItem)oldFolder).getConfigurationsCopy().stream().map(pc -> new Pair<>(newPathId, pc))
                  : Stream.empty();
            }
         )
         .toList()) {
         ProductionConfiguration configuration = result.getSecond();
         Either<ErrorResult, Unit> moveResult;
         if (configuration.getParent() != null && configuration.getParent().getRoot(2) != targetFolder.getRoot(2)) {
            moveResult = this.handleNameConflictWithConfirmation(
               popupController,
               targetFolder,
               configuration,
               () -> this.moveSingleFolderConfiguration(result.getSecond(), configSet, targetConfigSetId, result.getFirst())
            );
         } else {
            moveResult = this.moveSingleFolderConfiguration(result.getSecond(), configSet, targetConfigSetId, result.getFirst());
         }

         map.put(configuration, moveResult);
      }

      this.deleteFolderIfAllActionsWereSuccessful(rootFolder, map, popupController.areAllItemsMoved());
      return map;
   }

   <T> Either<ErrorResult, T> handleNameConflictWithConfirmation(
      ConfigurationConfirmPopupController popupController,
      FolderItem targetFolder,
      ProductionConfiguration configuration,
      Supplier<Either<ErrorResult, T>> callback
   ) {
      ProductionConfiguration alreadyExistingConfiguration = this.getAlreadyExistingConfiguration(configuration, targetFolder.getRoot(2));
      if (alreadyExistingConfiguration != null) {
         ConfigurationMovingUserChoice configurationMovingUserChoice = popupController.showPopup(configuration);
         switch (configurationMovingUserChoice) {
            case SKIP:
            case SKIP_ALL:
               return Either.left(SKIPPED);
            case REPLACE:
            case REPLACE_ALL:
               this.deleteConfiguration(alreadyExistingConfiguration).handleLeft(EitherUtils.log(LOGGER, "Error deleting configuration"));
            case RENAME:
            case RENAME_ALL:
         }
      }

      return callback.get();
   }

   Either<ErrorResult, Unit> moveSingleFolderConfiguration(
      ProductionConfiguration productionConfig, ConfigurationSet configSet, long targetConfigSetId, Long newPathId
   ) {
      ConfigurationDetails config = productionConfig.getDetails();
      ConfigurationData configData = new ConfigurationData(config);
      String newName = this.getCollisionFreeName(configSet, config);
      configData.setName(newName);
      configData.setFolderId(newPathId);
      configData.setExcludedFromProduction(
         Boolean.TRUE.equals(config.getExcludedFromProduction()) || !Objects.equals(targetConfigSetId, configData.getParentId())
      );
      configData.setParentId(targetConfigSetId);
      return this.bus.rpcSync(UpdateConfigWithMove.INSTANCE, configData).mapRight(c -> {
         config.setFolderId(newPathId);
         return Unit.INSTANCE;
      });
   }

   @Nullable
   private Long createOrGetFolderCorrespondingToMovedFolder(ConfigurationSet targetConfigSet, FolderItem targetRoot, String pathRelativeToTargetRoot) {
      String newPathStr = targetRoot.toDbPathString() + "/" + pathRelativeToTargetRoot;
      LOGGER.info("relative: {} | newPath: {}", pathRelativeToTargetRoot, newPathStr);
      return this.bus
         .rpcSync(targetConfigSet.getMethods().getFolders().getGetOrCreateAllByPath(), newPathStr)
         .mapRight(DatabaseObject::getDbId)
         .observeLeft(EitherUtils.log(LOGGER, "error getting folder"))
         .orElse(null);
   }

   public Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> copyConfigurations(
      List<ProductionConfiguration> configurations, FolderItem target, ConfigurationSet configSet
   ) {
      return this.executeAction(() -> this.doCopyConfigurations(configurations, target, configSet));
   }

   private Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> doCopyConfigurations(
      List<ProductionConfiguration> configurations, FolderItem targetFolder, ConfigurationSet configSet
   ) {
      Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> map = new HashMap<>();
      ConfigurationConfirmPopupController popupController = this.popupControllerProvider.get();

      for (ProductionConfiguration configuration : configurations) {
         Either<ErrorResult, ConfigurationData> copyResult;
         if (configuration.getParent() != null && configuration.getParent().getRoot(2) != targetFolder.getRoot(2)) {
            copyResult = this.handleNameConflictWithConfirmation(
               popupController, targetFolder, configuration, () -> this.copySingleConfiguration(configuration, targetFolder, configSet)
            );
         } else {
            copyResult = this.copySingleConfiguration(configuration, targetFolder, configSet);
         }

         map.put(configuration, copyResult);
      }

      if (!map.isEmpty()) {
         this.bus.publish(ForceRecalculationOfBrowserViewErrorsAndWarnings.INSTANCE, true);
      }

      return map;
   }

   Either<ErrorResult, ConfigurationData> copySingleConfiguration(ProductionConfiguration configuration, FolderItem target, ConfigurationSet configSet) {
      ConfigurationData copy = new ConfigurationData(configuration.getDetails());
      this.setFolderIdInRegardsToReleaseSet(target, copy);
      copy.setDbId(null);
      copy.setDbChecksum(null);
      copy.setCreated(null);
      copy.setModified(null);
      String smSerialNumber = this.securityModuleService.getSerialNumber().getValue();
      if (smSerialNumber == null) {
         LOGGER.warn("Serial number of Security Module is null");
      }

      copy.setDongleId(smSerialNumber);
      copy.setBdpVersion(this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).mapRight(Semver::toString).orElse(null));
      copy.setAssistModes(copy.getAssistModes().stream().map(AssistModeData::new).collect(Collectors.toSet()));
      copy.setItemNumbers(copy.getItemNumbers().stream().map(ItemNumber::getValue).map(ItemNumber::new).collect(Collectors.toSet()));
      String newName = this.getCollisionFreeName(configSet, copy);
      copy.setName(newName);
      copy.setExcludedFromProduction(true);
      return this.bus
         .rpcSync(configSet.getMethods().getConfigurations().getAdd(), copy)
         .observeLeft(EitherUtils.log(LOGGER, "Error copying configuration " + configuration.getDetails().getName()));
   }

   public Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> moveConfigurations(
      List<ProductionConfiguration> configurations, FolderItem folderItem, long configSetId
   ) {
      return this.executeAction(() -> this.doMoveConfigurations(configurations, folderItem, configSetId));
   }

   private Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> doMoveConfigurations(
      List<ProductionConfiguration> configurations, FolderItem targetFolder, long configSetId
   ) {
      Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> map = new HashMap<>();
      ConfigurationConfirmPopupController popupController = this.popupControllerProvider.get();

      for (ProductionConfiguration configuration : configurations) {
         ConfigurationSet configSet = new ConfigurationSet(configSetId);
         Either<ErrorResult, ConfigurationData> moveResult;
         if (configuration.getParent() != null && configuration.getParent().getRoot(2) != targetFolder.getRoot(2)) {
            moveResult = this.handleNameConflictWithConfirmation(
               popupController, targetFolder, configuration, () -> this.moveSingleConfiguration(configuration, targetFolder, configSet)
            );
         } else {
            moveResult = this.moveSingleConfiguration(configuration, targetFolder, configSet);
         }

         map.put(configuration, moveResult);
      }

      if (!configurations.isEmpty()) {
         this.bus.publish(ForceRecalculationOfBrowserViewErrorsAndWarnings.INSTANCE, true);
      }

      return map;
   }

   private Either<ErrorResult, ConfigurationData> moveSingleConfiguration(
      ProductionConfiguration configuration, FolderItem folderItem, ConfigurationSet configSet
   ) {
      long configSetId = configSet.getId();
      ConfigurationData config = new ConfigurationData(configuration.getDetails());
      String newName = this.getCollisionFreeName(ConfigurationSetKt.GetConfigurationSet(configSetId), config);
      this.setFolderIdInRegardsToReleaseSet(folderItem, config);
      config.setName(newName);
      config.setExcludedFromProduction(Boolean.TRUE.equals(config.getExcludedFromProduction()) || !Objects.equals(configSetId, config.getParentId()));
      config.setParentId(configSetId);
      return this.bus
         .rpcSync(UpdateConfigWithMove.INSTANCE, config)
         .observeLeft(EitherUtils.log(LOGGER, "Configuration could not be moved"))
         .observeRight(onSuccess -> {
            configuration.getDetails().setFolderId(folderItem.getDbId());
            configuration.getDetails().setName(newName);
         });
   }

   private ProductionConfiguration getAlreadyExistingConfiguration(ProductionConfiguration configuration, ConfigurationTreeItem releaseSetItem) {
      return releaseSetItem.getAllConfigurations()
         .filter(productionConfiguration -> Objects.equals(productionConfiguration.getDetails().getName(), configuration.getDetails().getName()))
         .findFirst()
         .orElse(null);
   }

   private String getCollisionFreeName(ConfigurationSet configSet, ConfigurationData forConfig) {
      String newName = forConfig.getName();
      int duplicateCounter = 1;

      while (
         this.bus
            .rpcSync(configSet.getMethods().getConfigurations().getGetAllByField(), new FieldAndValue<>(ConfigurationData._name, newName))
            .mapRight(it -> it.stream().anyMatch(c -> !Objects.equals(c.getDbId(), forConfig.getDbId())))
            .orElse(false)
      ) {
         newName = forConfig.getName() + "_" + ++duplicateCounter;
      }

      return newName;
   }

   private void setFolderIdInRegardsToReleaseSet(FolderItem target, ConfigurationData config) {
      if (target instanceof ReleaseSetItem) {
         config.setFolderId(null);
      } else {
         config.setFolderId(target.getDbId());
      }
   }

   public Map<ProductionConfiguration, Either<ErrorResult, Unit>> deleteConfigurations(List<ProductionConfiguration> configs) {
      Map<ProductionConfiguration, Either<ErrorResult, Unit>> result = this.executeAction(
         () -> configs.stream().collect(Collectors.toMap(Function.identity(), this::deleteConfiguration))
      );
      this.bus.publish(ForceRecalculationOfBrowserViewErrorsAndWarnings.INSTANCE, true);
      return result;
   }

   private Either<ErrorResult, Unit> deleteConfiguration(ProductionConfiguration configuration) {
      return this.deleteConfiguration(configuration.getDetails());
   }

   private Either<ErrorResult, Unit> deleteConfiguration(ConfigurationDetails configuration) {
      return this.bus
         .rpcSync(configuration.getParent().getMethods().getConfigurations().getRemove(), new ConfigurationData(configuration))
         .observeLeft(EitherUtils.log(LOGGER));
   }

   public Map<ProductionConfiguration, Either<ErrorResult, Unit>> deleteTreeItem(ConfigurationTreeItem item) {
      return this.executeAction(() -> item.stream(ConfigurationTreeItem.Order.POST_ORDER).map(this::deleteSingleTreeItem))
         .<Entry<ProductionConfiguration, Either<ErrorResult, Unit>>>flatMap(it -> it.entrySet().stream())
         .collect(Collectors.toMap(Entry::getKey, Entry::getValue));
   }

   private Map<ProductionConfiguration, Either<ErrorResult, Unit>> deleteSingleTreeItem(ConfigurationTreeItem item) {
      Map<ProductionConfiguration, Either<ErrorResult, Unit>> result;
      switch (item) {
         case BrandItem brandItem:
            BrandData brandData = new BrandData(brandItem.getName());
            brandData.setDbId(brandItem.getId());
            this.bus.rpcSync(RemoveBrand.INSTANCE, brandData).observeLeft(EitherUtils.log(LOGGER));
            result = Map.of();
            this.deletionListeners.forEach(it -> it.accept(item));
            break;
         case ReleaseSetItem releaseSetItem:
            ConfigurationSet configurationSet = ConfigurationSetKt.GetConfigurationSet(releaseSetItem.getDbId());
            Long productionContainerId = this.bus.read(configurationSet.getDataPoints().getProductionContainer());
            Long brandId = this.bus.read(configurationSet.getDataPoints().getParentId());
            Either<ErrorResult, Unit> mbError = this.bus
               .rpcSync(BrandKt.GetBrand(brandId).getMethods().getConfigurationSets().getRemoveById(), configurationSet.getId())
               .observeLeft(EitherUtils.log(LOGGER));
            result = releaseSetItem.getConfigurationsCopy().stream().collect(Collectors.toMap(Function.identity(), it -> mbError));
            mbError.handleRight(onSuccess -> this.bus.rpcSync(DeleteProductionContainer.INSTANCE, productionContainerId).observeLeft(EitherUtils.log(LOGGER)));
            this.deletionListeners.forEach(it -> it.accept(item));
            break;
         case FolderItem folderItem:
            result = this.deleteConfigurations(folderItem.getConfigurationsCopy());
            this.deleteFolderIfAllActionsWereSuccessful(item, result, true);
            this.deletionListeners.forEach(it -> it.accept(item));
            break;
         case null:
         default:
            result = Map.of();
      }

      this.bus.publish(ForceRecalculationOfBrowserViewErrorsAndWarnings.INSTANCE, true);
      return result;
   }

   private void deleteFolderIfAllActionsWereSuccessful(
      ConfigurationTreeItem rootFolder, Map<ProductionConfiguration, Either<ErrorResult, Unit>> results, boolean deleteAllItems
   ) {
      if (deleteAllItems) {
         if (results.values().stream().allMatch(r -> r.isRight() || r.getLeft() == DeletedBySomeoneElse.INSTANCE || r.getLeft() == SKIPPED)) {
            ReleaseSetItem releaseSetItem = (ReleaseSetItem)rootFolder.getRoot(2);
            rootFolder.stream(ConfigurationTreeItem.Order.POST_ORDER)
               .forEach(
                  folder -> this.bus
                     .rpcSync(
                        ConfigurationSetKt.GetConfigurationSet(releaseSetItem.getDbId()).getMethods().getFolders().getRemoveById(),
                        ((FolderItem)folder).getDbId()
                     )
                     .handleLeft(EitherUtils.log(LOGGER, "Error removing folder"))
               );
         }
      } else {
         rootFolder.stream(ConfigurationTreeItem.Order.POST_ORDER)
            .filter(folder -> folder.getAllConfigurations().findAny().isEmpty())
            .forEach(this::deleteSingleTreeItem);
      }
   }
}
