package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.BrandItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeRootItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FilterItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserMode;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.SynchronizeDatabaseTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationTreeViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationTreeViewModel.class);
   private final Map<Configuration, String> configToFolder = new HashMap<>();
   private final Map<ConfigurationSet, ReleaseSetItem> configurationSets = new HashMap<>();
   private final Map<ConfigurationFolder, FolderItem> folders = new HashMap<>();
   private final ObjectProperty<Runnable> onModelChange = new SimpleObjectProperty<>();
   @Inject
   private ConfigurationTreeModel model;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private ProductionConfigurationHelper productionConfigurationHelper;
   @InjectTexts
   private SynchronizeDatabaseTexts synchronizeDatabaseTexts;
   @InjectTexts
   private ConfigurationBrowserViewTexts translation;
   private final AtomicInteger pausingUpdates = new AtomicInteger(0);
   private volatile boolean modelChangedDuringPause = false;

   @Override
   public void init() {
      this.model.init();
      this.getRoot().setExpanded(true);
      this.getRoot()
         .addFilterItem(new FilterItem(this.translation.listAll(), filterResult -> this.addConfigurationsFromRootItem(this.getRoot(), filterResult)));
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
      SubscribableProgress syncProgress = new SubscribableProgress();
      this.popupProvider.getConfigurationProgressSpinner(this.synchronizeDatabaseTexts, syncProgress);
      this.pauseUpdates();
      this.getRoot().getBrandsCopy().forEach(this.getRoot()::removeBrandItem);
      this.model.subscribeAndReadForBrands(this::addBrand, this::removeBrand);
      this.resumeUpdates();
      syncProgress.setCompleted(true);
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
   }

   public ConfigurationTreeRootItem getRoot() {
      return this.model.getRoot();
   }

   public void addBrand(Brand brand) {
      BrandItem brandItem = this.getRoot().getOrAddBrandItem(brand.getId(), this.model.getBrandName(brand));
      brandItem.setExpanded(true);
      Consumer<ConfigurationSet> addConfigurationSet = c -> this.addConfigurationSet(brandItem, c);
      Consumer<ConfigurationSet> removeConfigurationSet = c -> this.removeConfigurationSet(brandItem, c);
      this.model.subscribeAndReadForConfigurationSetsChanges(brand, addConfigurationSet, removeConfigurationSet);
      this.modelChanged();
   }

   public void removeBrand(Brand brand) {
      this.model.unsubscribeForConfigurationSetsChanges(brand);
      this.getRoot().removeBrandItemById(brand.getId());
      this.modelChanged();
   }

   public void addConfigurationSet(BrandItem brandItem, ConfigurationSet configurationSet) {
      ReleaseSetItem releaseSetItem = brandItem.getOrAddReleaseSetItem(this.model.getConfigurationSetName(configurationSet), configurationSet.getId());
      this.configurationSets.put(configurationSet, releaseSetItem);
      Consumer<Configuration> addConfiguration = c -> this.addConfiguration(releaseSetItem, c);
      Consumer<Configuration> removeConfiguration = c -> this.removeConfiguration(releaseSetItem, c);
      Consumer<ConfigurationFolder> addFolder = c -> this.addFolder(releaseSetItem, c);
      Consumer<ConfigurationFolder> removeFolder = c -> this.removeFolder(releaseSetItem, c);
      this.model.subscribeAndReadForFolderChanges(configurationSet, addFolder, removeFolder);
      this.model.subscribeAndReadForConfigurationChanges(configurationSet, addConfiguration, removeConfiguration);
      this.modelChanged();
   }

   public void removeConfigurationSet(BrandItem brandItem, ConfigurationSet configurationSet) {
      this.model.unsubscribeForConfigurationChanges(configurationSet);
      brandItem.removeChildById(configurationSet.getId());
      this.configurationSets.remove(configurationSet);
      this.modelChanged();
   }

   public void addFolder(ReleaseSetItem releaseSetItem, ConfigurationFolder configurationFolder) {
      String folderPath = this.model.getFolderPath(configurationFolder);
      if (!Strings.isNullOrEmpty(folderPath)) {
         String[] folderPathSegments = folderPath.split("/");
         FolderItem currentFolder = releaseSetItem;

         for (String folderName : folderPathSegments) {
            currentFolder = currentFolder.getOrAddFolderItem(null, folderName);
         }

         currentFolder.setDbId(configurationFolder.getId());
         this.folders.put(configurationFolder, currentFolder);
      }
   }

   private void removeFolder(ReleaseSetItem releaseSetItem, ConfigurationFolder configurationFolder) {
      if (releaseSetItem != null) {
         FolderItem folderItem = this.folders.remove(configurationFolder);
         if (folderItem != null) {
            folderItem.getParent().removeChild(folderItem);
         }

         this.modelChanged();
      }
   }

   public void addConfiguration(ReleaseSetItem releaseSetItem, Configuration configuration) {
      this.productionConfigurationHelper.fromConfiguration(configuration).handle(EitherUtils.log(LOGGER), productionConfiguration -> {
         String folder = this.model.getProductionConfigurationPath(productionConfiguration);
         this.configToFolder.put(configuration, folder);
         FolderItem folderItem = this.getOrCreateFolderFromFolderPath(releaseSetItem, folder);
         folderItem.removeConfigurationById(configuration.getId());
         folderItem.addConfiguration(productionConfiguration);
         this.model.recalculateCompatibility(productionConfiguration);
         this.modelChanged();
         this.model.subscribeForConfigurationModification(configuration, id -> {
            folderItem.removeConfigurationById(id);
            this.model.unsubscribeForConfigurationModification(configuration);
            ConfigurationSet newConfigSet = this.model.getConfigurationSet(configuration);
            Brand newBrand = this.model.getBrand(newConfigSet);
            BrandItem brandItem = this.getRoot().getBrandItem(this.model.getBrandName(newBrand));
            ReleaseSetItem newReleaseSetItem = brandItem.getOrAddReleaseSetItem(this.model.getConfigurationSetName(newConfigSet), newBrand.getId());
            this.addConfiguration(newReleaseSetItem, configuration);
         });
      });
   }

   private void removeConfiguration(ReleaseSetItem releaseSetItem, Configuration configuration) {
      if (releaseSetItem != null) {
         String folderName = this.configToFolder.get(configuration);
         FolderItem folderItem = this.getFolderFromFolderPath(releaseSetItem, folderName);
         if (folderItem != null) {
            folderItem.removeConfigurationById(configuration.getId());
            this.modelChanged();
         }
      }

      this.model.unsubscribeForConfigurationModification(configuration);
   }

   @Nullable
   private FolderItem getFolderFromFolderPath(@NotNull ReleaseSetItem releaseSetItem, @Nullable String path) {
      path = ConfigurationFolderKt.normalize(path);
      if (Strings.isNullOrEmpty(path)) {
         return releaseSetItem;
      }

      String[] folderItems = path.split("/");
      FolderItem item = releaseSetItem.getFolderItem(folderItems[0]);

      for (int n = 1; item != null && n < folderItems.length; n++) {
         item = item.getFolderItem(folderItems[n]);
      }

      return item;
   }

   @NotNull
   private FolderItem getOrCreateFolderFromFolderPath(@NotNull ReleaseSetItem releaseSetItem, @Nullable String path) {
      path = ConfigurationFolderKt.normalize(path);
      if (Strings.isNullOrEmpty(path)) {
         return releaseSetItem;
      }

      String[] folderItems = path.split("/");
      FolderItem item = releaseSetItem.getOrAddFolderItem(null, folderItems[0]);

      for (int n = 1; n < folderItems.length; n++) {
         item = item.getOrAddFolderItem(null, folderItems[n]);
      }

      return item;
   }

   public List<ProductionConfiguration> getConfigurationsFromItem(ConfigurationTreeItem item) {
      List<ProductionConfiguration> configurations = new ArrayList<>();
      if (item instanceof FilterItem filterItem) {
         filterItem.filter(configurations);
      } else if (item instanceof BrandItem brandItem) {
         this.addConfigurationsFromBrandItem(brandItem, configurations);
      } else if (item instanceof FolderItem folderItem) {
         this.addConfigurationsFromFolderItem(folderItem, configurations);
      }

      return configurations;
   }

   private void addConfigurationsFromRootItem(ConfigurationTreeRootItem rootItem, List<ProductionConfiguration> selected) {
      for (BrandItem brand : rootItem.getBrandsCopy()) {
         this.addConfigurationsFromBrandItem(brand, selected);
      }
   }

   private void addConfigurationsFromBrandItem(BrandItem brand, List<ProductionConfiguration> selected) {
      for (ReleaseSetItem releaseSet : brand.getReleaseSetItemsCopy()) {
         this.addConfigurationsFromFolderItem(releaseSet, selected);
      }
   }

   private void addConfigurationsFromFolderItem(FolderItem configurationSet, List<ProductionConfiguration> selected) {
      selected.addAll(configurationSet.getConfigurationsCopy());

      for (FolderItem subSet : configurationSet.getFolderItemsCopy()) {
         this.addConfigurationsFromFolderItem(subSet, selected);
      }
   }

   void excludeItemFromProduction(ConfigurationTreeItem item, boolean exclude) {
      for (ProductionConfiguration configuration : this.getConfigurationsFromItem(item)) {
         configuration.setExcludedFromProduction(exclude);
      }
   }

   public synchronized void pauseUpdates() {
      this.pausingUpdates.incrementAndGet();
   }

   public synchronized void resumeUpdates() {
      int x = this.pausingUpdates.decrementAndGet();
      if (x == 0 && this.modelChangedDuringPause) {
         this.modelChangedDuringPause = false;
         this.modelChanged();
      }
   }

   protected synchronized void modelChanged() {
      if (this.pausingUpdates.get() != 0) {
         this.modelChangedDuringPause = true;
      } else {
         if (this.onModelChange.get() != null) {
            this.onModelChange.get().run();
         }
      }
   }

   public Runnable getOnModelChange() {
      return this.onModelChange.get();
   }

   public ObjectProperty<Runnable> onModelChangeProperty() {
      return this.onModelChange;
   }

   public void setOnModelChange(Runnable onModelChange) {
      this.onModelChange.set(onModelChange);
   }

   boolean isOemWorker() {
      return RoleType.OEM_WORKER == this.model.currentRoleProperty().get();
   }

   public Either<ErrorResult, FolderItem> getOrCreateFolder(long configurationSetId, String folderPath) {
      String[] pathSegments = ConfigurationFolderKt.normalize(folderPath).split("/");
      Either<ErrorResult, FolderItem> result = Either.right(this.configurationSets.get(ConfigurationSetKt.GetConfigurationSet(configurationSetId)));

      for (String segment : pathSegments) {
         if (result.isLeft()) {
            return result;
         }

         if (!Strings.isNullOrEmpty(segment)) {
            result = result.andThen(it -> this.getOrCreateFolder(it, segment));
         }
      }

      return result;
   }

   public Either<ErrorResult, FolderItem> getOrCreateFolder(FolderItem parent, String folderName) {
      String trimmedFolderName = folderName.trim();
      String fullPath = ConfigurationFolderKt.normalize(parent.toDbPathString() + "/" + trimmedFolderName);
      ConfigurationTreeItem configSetItem = parent.getRoot(2);
      if (configSetItem instanceof FolderItem configSetFolderItem) {
         if (Strings.isNullOrEmpty(fullPath)) {
            return Either.right(configSetFolderItem);
         }

         ConfigurationSet configSet = ConfigurationSetKt.GetConfigurationSet(configSetFolderItem.getDbId());
         return this.model
            .getOrCreateFolder(configSet, fullPath)
            .observeLeft(EitherUtils.log(LOGGER, "error getting/creating folder"))
            .mapRight(it -> parent.getOrAddFolderItem(it.getDbId(), trimmedFolderName));
      } else {
         LOGGER.error("Not a folder: {} ({})", configSetItem.getClass().getSimpleName(), configSetItem);
         return Either.left(InvalidArgument.INSTANCE);
      }
   }

   public SubscribableProgress synchronizeDatabase() {
      if (this.model.settingsDatabaseUseOwnServer()) {
         CompletableFuture<Either<ErrorResult, Unit>> future = this.model.startUpdateFromDb();
         return SubscribableProgress.fromEitherFuture(future);
      } else {
         return SubscribableProgress.completed();
      }
   }

   public ConfigurationBrowserMode getBrowserMode() {
      return this.model.browserModeProperty().get();
   }

   public ObjectProperty<ConfigurationBrowserMode> browserModeProperty() {
      return this.model.browserModeProperty();
   }

   public void setBrowserMode(ConfigurationBrowserMode browserMode) {
      this.model.browserModeProperty().set(browserMode);
   }

   public void setOfflineBike(Map<Component, IdentificationData> bikeData, ConfigurationData bikeConfiguration) {
      this.model.setOfflineBike(bikeData, bikeConfiguration);
   }
}
