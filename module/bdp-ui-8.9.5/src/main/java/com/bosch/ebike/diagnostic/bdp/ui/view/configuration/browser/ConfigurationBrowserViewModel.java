package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.DeletedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.NoValue;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UpdatedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.BrcClockState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelSearchTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.domain.service.production.InstallationMethodService;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerSingleIconProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.BrandItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationEditInitialAction;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FilterItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.difference.DifferenceDecision;
import com.bosch.ebike.diagnostic.bdp.ui.data.errordialog.ErrorDialogType;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout.CertificateCalloutBehaviour;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout.PcTimeCalloutBehaviour;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.AssistModeDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.ConfigurationComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.export.ConfigurationImporterExporter;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.ConfigurationOverviewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.ConfigurationOverviewViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.LimitedViewInfo;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeViewInjections;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.ContainerImportManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.exception.ContainerParsingException;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ArticleNumberMappingProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Tracker;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import java.io.File;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.ObjectExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableBooleanValue;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.MultipleSelectionModel;
import javafx.stage.Window;
import javafx.stage.FileChooser.ExtensionFilter;
import javax.inject.Named;
import kotlin.Unit;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationBrowserViewModel extends BdModuleViewModel implements ForceFlashController {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationBrowserViewModel.class);
   public static final String BPC_EXTENSION = "*.bpc";
   private ReadableChangeListenerHandle<BrcClockState> brcClockStateListenerHandle;
   private final ProgressSpinnerSingleIconProperty progressSpinnerProperty = new ProgressSpinnerSingleIconProperty();
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   protected ConfigurationComparer configurationComparer;
   @Inject
   protected BulkOperationUiInteraction bulkOperationUiInteraction;
   @Inject
   protected ConfigurationClipboard clipboard;
   @Inject
   private ConfigurationImporterExporter configurationImporterExporter;
   @InjectTexts
   private ConfigurationBrowserViewModel.DeleteConfigurationTexts deleteConfigurationTexts;
   @InjectTexts
   private ConfigurationBrowserViewModel.ExportConfigurationTexts exportConfigurationTexts;
   @InjectTexts
   private ConfigurationBrowserViewModel.ImportConfigurationTexts importConfigurationTexts;
   @InjectTexts
   private ConfigurationBrowserViewModel.BulkChangeTexts bulkChangeTexts;
   @InjectTexts
   private SynchronizeDatabaseTexts synchronizeDatabaseTexts;
   @InjectTexts
   private ConfigurationBrowserViewModel.ConfigurationTexts configurationTexts;
   private ConfigurationBrowserViewTexts translation;
   @Inject
   protected ConfigurationTreeViewInjections configurationTreeInjections;
   @Inject
   protected LanguageWrapper languageWrapper;
   @Inject
   protected Settings settings;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected BdFormatter formatter;
   @Inject
   protected CertificateCalloutBehaviour certificateCalloutBehaviour;
   @Inject
   protected PcTimeCalloutBehaviour pcTimeCalloutBehaviour;
   @Inject
   protected ProductionConfigurationHelper productionConfigurationHelper;
   @Inject
   @Named("ContainerImportManager")
   protected ContainerImportManager containerImportManager;
   @Inject
   protected UiThreadDispatcher<ObservableList<ProductionConfiguration>> filteredConfigurationUpdater;
   @Inject
   protected ConfigurationTreeViewModel treeViewModel;
   @Inject
   private ConfigurationBrowserModel model;
   @Inject
   private ConfigurationBrowserPermissionModel permissionModel;
   @Inject
   private InstallationMethodService installationMethodService;
   private final BdLabelSearchTextProperty nameFilterProperty = new BdLabelSearchTextProperty();
   private final BdSwitchProperty compatibleOnly = new BdSwitchProperty(false);
   private final ListProperty<ProductionConfiguration> availableConfigurations = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ObservableList<ProductionConfiguration> filteredConfigurations = FXCollections.observableArrayList();
   private final ListProperty<ProductionConfiguration> selectedConfigurations = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ObjectExpression<ProductionConfiguration> selectedConfiguration = Bindings.createObjectBinding(
      () -> this.selectedConfigurations.size() == 1 ? this.selectedConfigurations.get(0) : null, this.selectedConfigurations
   );
   private final StringProperty titleText = new SimpleStringProperty();
   private final ObjectProperty<ConfigurationTreeItem> selectedConfigurationTreeItem = new SimpleObjectProperty<>();
   private final BooleanProperty disableNewConfiguration = new SimpleBooleanProperty(true);
   private MultipleSelectionModel<ProductionConfiguration> tableSelectionModel;
   private BdButtonProperty transferToBikeButtonProperty = new BdButtonProperty();
   private final StringProperty licenseReminderProperty = new SimpleStringProperty();
   protected final ObjectProperty<ProductionConfiguration.ContainerCompatibility> selectedContainerCompatibility = new SimpleObjectProperty<>();

   @Inject
   public ConfigurationBrowserViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.CONFIGURATION_BROWSER);
   }

   @Override
   public void init() {
      super.init();
      this.brcClockStateListenerHandle = ListenerHandle.createReadableFor(
         this.model.brcClockStateProperty(), state -> this.pcTimeCalloutBehaviour.checkForTimeMismatch(state)
      );
      ListenerHandle.<Boolean>createReadableFor(
            this.model.bikeConnectedAndReadOutProperty(), isBikeConnectedAndReadout -> this.certificateCalloutBehaviour.checkDongleExpirationDate()
         )
         .readAndSubscribe();
      this.selectedConfiguration.addListener((obs, old, newValue) -> {
         if (newValue != null) {
            this.selectedContainerCompatibility.bind(newValue.containerCompatibilityProperty());
         } else {
            this.selectedContainerCompatibility.unbind();
            this.selectedContainerCompatibility.set(null);
         }
      });
      this.filteredConfigurationUpdater.setCallback(this.filteredConfigurations::setAll);
      this.translation = this.propertiesFactory.createTextProperties(ConfigurationBrowserViewTexts.class);
      ListenerHandle.createReadableFor(this.selectedConfigurationTreeItem, this::handleSelectedConfigurationTreeItemChange).subscribe();
      // Bytecode: ListenerHandle.createReadableFor(ObservableValue, Runnable)
      ListenerHandle.createReadableFor((ObservableValue<ObservableList<ProductionConfiguration>>) this.availableConfigurations, this::updateFilteredConfigurations).subscribe();
      this.nameFilterProperty.cancelButtonProperty().noTraversableFocus().set(true);
      ListenerHandle.createReadableFor(this.nameFilterProperty.textProperty(), this::updateFilteredConfigurations).subscribe();
      ListenerHandle.createReadableFor(this.compatibleOnly.selectedProperty(), this::updateFilteredConfigurations).subscribe();
      ListenerHandle.createReadableFor(this.browserModeProperty(), this::updateConfigurationMode).subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.model.bikeConnectedProperty(), () -> {
         if (this.compatibleOnlyProperty().selectedProperty().get()) {
            this.updateFilteredConfigurations();
         }
      }).subscribe();
      this.treeViewModel.init();
      this.initTransferToBikeButtonProperty();
      this.initConfigDbInitializationProgressSpinner();
      this.getActionBarControl().setServiceIntervalManagedAndVisible(false);
      this.getActionBarControl().setManagedAndVisible(true);
   }

   private void initTransferToBikeButtonProperty() {
      BooleanBinding isBtnWriteVisible = this.isConfigManagementMode().and(this.model.getMayTransferConfigurationToBike());
      this.transferToBikeButtonProperty.visibleProperty().bind(isBtnWriteVisible);
      this.transferToBikeButtonProperty.managedProperty().bind(this.transferToBikeButtonProperty.visibleProperty());
      this.transferToBikeButtonProperty.disableProperty().bind(this.selectedConfigurationCanBeTransferedToBike().not());
      ListenerHandle.createReadableFor(this.permissionModel.isDongleConnected(), this::updateTransferButtonState).readAndSubscribe();
   }

   private void updateTransferButtonState(Boolean isDongleConnected) {
      if (Boolean.TRUE.equals(isDongleConnected)) {
         this.transferToBikeButtonProperty.deactivationTextProperty().unbind();
         this.transferToBikeButtonProperty.deactivationTextProperty().set(null);
      } else {
         this.transferToBikeButtonProperty.deactivationTextProperty().bind(this.configurationTexts.hintNoDongleConnected());
      }
   }

   private void initConfigDbInitializationProgressSpinner() {
      this.progressSpinnerProperty.isSpinningProperty().set(true);
      this.model.isCacheInitializedProgress().subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            this.progressSpinnerProperty.isSpinningProperty().set(false);
         }
      });
   }

   @Override
   public void load() {
      super.load();
      this.permissionModel.startSubscriptions();
      this.treeViewModel.load();
      this.model.startSubscriptions();
      this.brcClockStateListenerHandle.readAndSubscribe();
      if (this.getBrowserMode() == ConfigurationBrowserMode.CONFIG_MANAGEMENT) {
         this.titleText.unbind();
         this.titleText.bind(this.translation.titleManagement());
         this.taskFactory.create(() -> this.model.writeMainUseCaseDataPoint(MainUseCase.LOAD_CONFIGURATION_FROM_BIKE)).execute();
      }

      this.synchronizeDatabaseAndShowPopup();
      this.certificateCalloutBehaviour.checkDongleExpirationDate();
   }

   @Override
   public void unload() {
      super.unload();
      this.permissionModel.stopSubscriptions();
      this.model.stopSubscriptions();
      this.brcClockStateListenerHandle.unsubscribe();
      this.treeViewModel.unload();
   }

   public void synchronizeDatabaseAndShowPopup() {
      if (this.settings.get(Setting.DatabaseUseOwnServer)) {
         CompletableFuture<Either<ErrorResult, Unit>> future = this.model.updateDatabase();
         SubscribableProgress progress = SubscribableProgress.fromEitherFuture(future);
         progress.subscribeAndReadCompleted(done -> {
            if (Boolean.TRUE.equals(done)) {
               this.treeViewModel.getOnModelChange().run();
            }
         });
         BdPopupControl<Void> popup = this.popupProvider.getConfigurationProgressSpinner(this.synchronizeDatabaseTexts, progress);
         popup.show();
      }
   }

   private void updateConfigurationMode() {
      this.titleText.unbind();
      this.titleText
         .bind(this.getBrowserMode() == ConfigurationBrowserMode.CONFIG_MANAGEMENT ? this.translation.titleManagement() : this.translation.titleSelection());
   }

   private void handleSelectedConfigurationTreeItemChange(ConfigurationTreeItem item) {
      this.disableNewConfigurationProperty().set(item == null || item instanceof FilterItem || item instanceof BrandItem);
   }

   private void updateFilteredConfigurations() {
      ObservableList<ProductionConfiguration> filteredConfigs = FXCollections.observableList(new ArrayList<>());
      String nameFilter = StringUtils.isNotBlank(this.nameFilterProperty.textProperty().get()) ? this.nameFilterProperty.textProperty().get() : "";
      String normedNameFilter = nameFilter.toLowerCase();
      boolean notOnlyCompatibles = !this.compatibleOnly.selectedProperty().get();
      ArticleNumberMappingProvider.ArticleNumberToConfigurationIdMapper articleNumberToConfigurationIdMapper = this.model
         .getArticleNumberToConfigurationIdMapper(this.availableConfigurations);
      Map<Long, String> configIdsMappedToArticleNumber = articleNumberToConfigurationIdMapper.map(nameFilter);

      for (ProductionConfiguration configuration : this.availableConfigurations) {
         ConfigurationDetails details = configuration.getDetails();
         boolean isProductionMode = this.getBrowserMode() == ConfigurationBrowserMode.PRODUCTION && Boolean.TRUE.equals(details.getExcludedFromProduction());
         boolean isRemoteConfigChange = this.getBrowserMode() == ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE
            && configuration.getContainerCompatibility() == ProductionConfiguration.ContainerCompatibility.INVALID;
         if (!isProductionMode && !isRemoteConfigChange) {
            this.extendFilteredConfigs(filteredConfigs, normedNameFilter, notOnlyCompatibles, configIdsMappedToArticleNumber, configuration, details);
         }
      }

      this.filteredConfigurationUpdater.callOnThread(filteredConfigs);
   }

   private void extendFilteredConfigs(
      ObservableList<ProductionConfiguration> filteredConfigs,
      String normedNameFilter,
      boolean notOnlyCompatibles,
      Map<Long, String> configIdsMappedToArticleNumber,
      ProductionConfiguration configuration,
      ConfigurationDetails details
   ) {
      if (notOnlyCompatibles || Boolean.TRUE.equals(details.isValid())) {
         String normedName = details.getName().toLowerCase();
         boolean matchesName = normedName.contains(normedNameFilter);
         boolean matchesArticleNumber = false;
         if (!matchesName) {
            matchesArticleNumber = configIdsMappedToArticleNumber.containsKey(configuration.getDetails().getDbId());
         }

         if (matchesName || matchesArticleNumber) {
            filteredConfigs.add(configuration);
         }
      }
   }

   public BdLabelSearchTextProperty nameFilterProperty() {
      return this.nameFilterProperty;
   }

   ObservableList<ProductionConfiguration> filteredConfigurationsProperty() {
      return this.filteredConfigurations;
   }

   ListProperty<ProductionConfiguration> availableConfigurationsProperty() {
      return this.availableConfigurations;
   }

   ListProperty<ProductionConfiguration> selectedConfigurationsProperty() {
      return this.selectedConfigurations;
   }

   BdSwitchProperty compatibleOnlyProperty() {
      return this.compatibleOnly;
   }

   public ObjectExpression<ProductionConfiguration> selectedConfigurationExpression() {
      return this.selectedConfiguration;
   }

   ReadOnlyBooleanProperty bikeConnectedProperty() {
      return this.model.bikeConnectedProperty();
   }

   StringProperty titleTextProperty() {
      return this.titleText;
   }

   ConfigurationTreeViewModel getConfigurationTreeViewModel() {
      return this.treeViewModel;
   }

   ObjectProperty<ConfigurationTreeItem> selectedConfigurationTreeItemProperty() {
      return this.selectedConfigurationTreeItem;
   }

   BooleanProperty disableNewConfigurationProperty() {
      return this.disableNewConfiguration;
   }

   public void onConfigurationOverviewPopupDone(ConfigurationEditResult result) {
      if (result instanceof ConfigurationEditResult.Discard discard) {
         this.onConfigurationOverviewPopupDoneDiscard(discard.getConfig());
      } else if (result instanceof ConfigurationEditResult.SaveConfig saveConfig) {
         this.onConfigurationOverviewPopupDoneSave(saveConfig);
      } else if (result instanceof ConfigurationEditResult.TransferConfigToBike transferConfigToBike) {
         this.onConfigurationOverviewPopupDoneTransfer(transferConfigToBike);
      } else if (result instanceof ConfigurationEditResult.DuplicateConfig duplicateConfig) {
         this.onDuplicateConfiguration(duplicateConfig.getConfig());
      }

      if (result != null && result.shouldClose()) {
         result.getPopup().close(null);
      }
   }

   private void onConfigurationOverviewPopupDoneDiscard(ConfigurationOverviewViewModel model) {
      Long dbId = model.getTileViewModel().getWrapper().getDbId();
      this.filteredConfigurations
         .stream()
         .filter(it -> Objects.equals(it.getDetails().getDbId(), dbId))
         .findFirst()
         .ifPresent(configToSelect -> this.tableSelectionModel.select(configToSelect));
      if (model.getTileViewModel().getWrapper().getModelWrapper().isDirty() && !model.getTileViewModel().isLimitedViewActive()) {
         BdPopupControl<Boolean> popup = this.createDiscardConfigurationPopup(model);
         popup.show();
      }
   }

   @NotNull
   protected BdPopupControl<Boolean> createDiscardConfigurationPopup(ConfigurationOverviewViewModel model) {
      return this.popupProvider.getDiscardConfiguration(result -> {
         if (Boolean.FALSE.equals(result)) {
            ConfigurationDetails configData = model.extractConfiguration();
            this.createEditConfigPopupAndShow(configData, ConfigurationEditInitialAction.EDIT_UNSAVED_CONFIG, model.getTileViewModel().isLimitedViewActive());
         }
      });
   }

   public void createEditConfigPopupAndShow(ConfigurationDetails configData, ConfigurationEditInitialAction initialAction, boolean limitedViewActive) {
      ProductionContainerData productionContainerData = this.getProductionContainerData(configData).observeLeft(EitherUtils.log(LOGGER)).orElse(null);
      LimitedViewInfo limitedViewInfo;
      if (limitedViewActive) {
         limitedViewInfo = new LimitedViewInfo(this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getProductCode()));
      } else {
         limitedViewInfo = null;
      }

      BdPopupControl<ConfigurationEditResult> popup = this.popupProvider
         .getConfigurationOverview(this::onConfigurationOverviewPopupDone, configData, productionContainerData, initialAction, limitedViewInfo);
      popup.show();
   }

   @NotNull
   private BdPopupControl<Void> createDuplicateConfigurationPopup(ConfigurationOverviewViewModel model, ConfigurationData copy) {
      return this.popupProvider.getDuplicateConfiguration(copy.getName(), () -> {
         TileOverviewViewModel tileViewModel = model.getTileViewModel();
         tileViewModel.setItemNumbers(copy.getItemNumbers());
         tileViewModel.setConfigurationDetails(ConfigurationDetails.lift(copy));
      });
   }

   private void onConfigurationOverviewPopupDoneTransfer(ConfigurationEditResult.TransferConfigToBike result) {
      ConfigurationOverviewViewModel config = result.getConfig();
      this.onConfigurationOverviewPopupDoneTransfer(result.getPopup(), config.extractConfiguration(), config.getTileViewModel().isLimitedViewActive());
   }

   public void onConfigurationOverviewPopupDoneTransfer(
      @Nullable ConfigurationOverviewPopup overviewPopupOrNull, ConfigurationDetails configurationDetails, boolean editWithoutContainer
   ) {
      Tracker<BdPopupControl<BikeProductionData>> popupTracker = new Tracker<>();
      ChangeListener<Boolean> onBikeDisconnect = (observable, oldValue, newValue) -> {
         if (!Boolean.TRUE.equals(newValue)) {
            popupTracker.getValue().close(null);
         }
      };
      BdPopupControl<BikeProductionData> popup = this.popupProvider.getProduction(configContainerData -> {
         if (configContainerData != null) {
            this.checkIfSelectedConfigIsUpToDateAndStartUpdate(overviewPopupOrNull, configContainerData);
         }

         this.model.bikeConnectedProperty().removeListener(onBikeDisconnect);
      }, this.model, configurationDetails, editWithoutContainer);
      popupTracker.setValue(popup);
      this.model.bikeConnectedProperty().addListener(onBikeDisconnect);
      popup.show();
   }

   protected void checkIfSelectedConfigIsUpToDateAndStartUpdate(
      @Nullable ConfigurationOverviewPopup overviewPopupOrNull, BikeProductionData configContainerData
   ) {
      ConfigurationDetails actualConfig = new ConfigurationDetails(configContainerData.getConfigurationData());
      ConfigurationDetails oldConfig = this.getOldConfig(actualConfig);
      CompletableFuture<Either<ErrorResult, ConfigurationData>> currentConfigFuture;
      if (actualConfig.getDbId() != null && actualConfig.getDbId() >= 0L) {
         currentConfigFuture = this.model.loadConfigurationDataFromDB(actualConfig);
      } else {
         currentConfigFuture = CompletableFuture.completedFuture(Either.right(actualConfig));
      }

      currentConfigFuture.whenComplete((r, ex) -> r.andThen(newConfig -> {
         Timestamp actualModified = actualConfig.getModified();
         Timestamp newModified = newConfig.getModified();
         if (actualModified != null && newModified != null && newModified.after(actualModified)) {
            return Either.left(new UpdatedBySomeoneElse(newConfig));
         }

         if (!this.installationMethodService.isDualBatUpdatePossible()) {
            LOGGER.info("Prevent dual battery update because BRC does not support it");
            configContainerData.setBlacklistedComponentsFlash(Set.of(Components.INSTANCE.Battery(1)));
         }

         return this.model.startProductionContainerFlash(configContainerData);
      }).handleLeft(e -> this.handleErrorsWithConflicts(overviewPopupOrNull, oldConfig, actualConfig, e)));
   }

   protected ConfigurationDetails getOldConfig(ConfigurationDetails actualConfig) {
      return actualConfig.getDbId() != null && actualConfig.getDbId() >= 0L
         ? this.model.getConfigurationData(actualConfig).mapRight(ConfigurationDetails::new).observeLeft(e -> {
            LOGGER.error("This should never happen!", new Exception());
            EitherUtils.log(LOGGER, e);
            throw new IllegalStateException();
         }).orElse(null)
         : actualConfig;
   }

   private void onDuplicateConfiguration(ConfigurationOverviewViewModel viewModel) {
      ConfigurationDetails details = viewModel.extractConfiguration();
      ProductionConfiguration productionConfig = new ProductionConfiguration(details);
      String folderPath = this.model.getFolderPath(details);
      this.getConfigurationTreeViewModel()
         .getOrCreateFolder(details.getParentId(), folderPath)
         .handle(
            EitherUtils.log(LOGGER, "error creating folder"),
            target -> {
               ConfigurationSet configSet = details.getParent();
               Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> copies = this.getConfigurationTreeInjections()
                  .getConfigurationTreeManager()
                  .copyConfigurations(List.of(productionConfig), target, configSet);
               copies.get(productionConfig)
                  .handle(
                     error -> {
                        if (error != ConfigurationTreeManager.SKIPPED) {
                           this.bulkOperationUiInteraction
                              .showRetryPopup(
                                 List.of(), this.getTranslation().copyFailure(), () -> {}, this.bulkOperationUiInteraction.getTranslation().pleaseTryAgain()
                              );
                        }
                     },
                     copy -> this.showDuplicateConfigPopup(viewModel, copy)
                  );
            }
         );
   }

   private void showDuplicateConfigPopup(ConfigurationOverviewViewModel model, ConfigurationData copy) {
      BdPopupControl<Void> popup = this.createDuplicateConfigurationPopup(model, copy);
      popup.show();
   }

   protected void onConfigurationOverviewPopupDoneSave(ConfigurationEditResult.SaveConfig result) {
      ConfigurationOverviewViewModel config = result.getConfig();
      ConfigurationDetails userConfig = config.extractConfiguration();
      userConfig.setBdpVersion(this.model.getBdpVersion().observeLeft(EitherUtils.log(LOGGER)).mapRight(Object::toString).orElse(null));
      String smSerialNumber = this.model.getSmSerialNumber();
      if (smSerialNumber == null) {
         LOGGER.warn("Sm serial number is null.");
      }

      userConfig.setDongleId(smSerialNumber);
      if (userConfig.getDbId() == null) {
         this.model
            .addConfigurationData(userConfig)
            .mapRight(ConfigurationDetails::new)
            .handle(e -> this.handleErrors(result.getPopup(), userConfig, e), config.getTileViewModel()::setConfigurationDetails);
      } else {
         ConfigurationDetails oldConfig = this.getOldConfig(userConfig);
         Long oldParentId = oldConfig.getParentId();
         Long newParentId = userConfig.getParentId();
         ConfigurationData data = new ConfigurationData(userConfig);
         Either<ErrorResult, ConfigurationData> modificationResult;
         if (!Objects.equals(oldParentId, newParentId)) {
            modificationResult = this.model.updateConfigWithMove(data);
         } else {
            modificationResult = this.model.setBean(data, data);
         }

         modificationResult.mapRight(ConfigurationDetails::new)
            .handle(e -> this.handleErrorsWithConflicts(result.getPopup(), oldConfig, userConfig, e), config.getTileViewModel()::setConfigurationDetails);
      }
   }

   private void handleErrorsWithConflicts(ConfigurationOverviewPopup oldPopup, ConfigurationDetails oldConfig, ConfigurationDetails userConfig, ErrorResult e) {
      if (e instanceof UpdatedBySomeoneElse) {
         ConfigurationData newValue = (ConfigurationData)((UpdatedBySomeoneElse)e).getNewValue();
         this.showModifiedBySomeoneElsePopup(oldPopup, oldConfig, userConfig, ConfigurationDetails.lift(newValue));
      } else if (e != DeletedBySomeoneElse.INSTANCE && e != NoValue.INSTANCE) {
         this.handleErrors(oldPopup, userConfig, e);
      } else {
         if (e == NoValue.INSTANCE) {
            this.synchronizeDatabaseAndShowPopup();
         }

         this.showDeletedBySomeoneElsePopup(oldPopup, oldConfig, userConfig);
      }
   }

   private void handleErrors(ConfigurationOverviewPopup oldPopup, ConfigurationDetails userConfig, ErrorResult e) {
      this.showOtherErrorPopup(oldPopup, userConfig, e);
      EitherUtils.log(LOGGER, e);
   }

   private void showDeletedBySomeoneElsePopup(ConfigurationOverviewPopup oldPopup, ConfigurationDetails oldValue, ConfigurationDetails ownValue) {
      this.model.setFolderFromId(oldValue);
      this.model.setFolderFromId(ownValue);
      ObservableList<DataComparer.BdDetailChanged<?>> ownDiff = this.configurationComparer.compare(oldValue, ownValue);
      BdPopupControl<DifferenceDecision> popup = this.popupProvider
         .getConfigurationChanged(
            ownDiff,
            List.of(),
            decision -> {
               if (decision != DifferenceDecision.KEEP_NEW) {
                  ConfigurationDetails toShow = ownValue;
                  toShow.setItemNumbers(toShow.getItemNumbers().stream().map(ItemNumber::new).collect(Collectors.toSet()));
                  toShow.setAssistModes(toShow.getAssistModes().stream().map(AssistModeData::new).collect(Collectors.toSet()));
                  toShow.setDbId(null);
                  this.model
                     .addConfiguration(toShow)
                     .mapRight(ConfigurationDetails::new)
                     .handle(
                        e -> this.handleErrorsWithConflicts(oldPopup, oldValue, toShow, e),
                        c -> this.createEditConfigPopupAndShow(c, ConfigurationEditInitialAction.EDIT_EXISTING_CONFIG, false)
                     );
               }
            }
         );
      popup.show();
      if (oldPopup != null) {
         oldPopup.close(null);
      }
   }

   private void showModifiedBySomeoneElsePopup(
      @Nullable ConfigurationOverviewPopup oldPopup, ConfigurationDetails oldValue, ConfigurationDetails ownValue, ConfigurationDetails newValue
   ) {
      this.model.setFolderFromId(oldValue);
      this.model.setFolderFromId(ownValue);
      this.model.setFolderFromId(newValue);
      ObservableList<DataComparer.BdDetailChanged<?>> ownDiff = this.configurationComparer.compare(oldValue, ownValue);
      ObservableList<DataComparer.BdDetailChanged<?>> newDiff = this.configurationComparer.compare(oldValue, newValue);
      BdPopupControl<DifferenceDecision> popup = this.popupProvider
         .getConfigurationChanged(
            ownDiff,
            newDiff,
            decision -> {
               ConfigurationDetails toShow;
               Either<ErrorResult, ConfigurationData> updateResult;
               if (decision == DifferenceDecision.KEEP_NEW) {
                  toShow = newValue;
                  updateResult = Either.right(newValue);
               } else {
                  toShow = ownValue;
                  toShow.setModified(newValue.getModified());
                  updateResult = this.model.setBean(toShow, new ConfigurationData(ownValue));
               }

               updateResult.handle(
                  e -> this.handleErrorsWithConflicts(oldPopup, oldValue, toShow, e),
                  c -> this.createEditConfigPopupAndShow(ConfigurationDetails.lift(c), ConfigurationEditInitialAction.EDIT_EXISTING_CONFIG, false)
               );
            }
         );
      popup.show();
      if (oldPopup != null) {
         oldPopup.close(null);
      }
   }

   private void showOtherErrorPopup(ConfigurationOverviewPopup oldPopup, ConfigurationDetails userConfig, ErrorResult e) {
      this.bulkOperationUiInteraction
         .showOtherErrorPopup(
            e, this.translation.otherFailure(), () -> this.createEditConfigPopupAndShow(userConfig, ConfigurationEditInitialAction.EDIT_EXISTING_CONFIG, false)
         );
      if (oldPopup != null) {
         oldPopup.close(null);
      }
   }

   public void importBpc(File file) {
      try {
         List<ImportContainer> imports = this.containerImportManager.parseLocalContainers(List.of(file));
         SubscribableProgress progress = this.containerImportManager.importContainers(new HashSet<>(imports));
         progress.subscribeAndReadAborted(ex -> {
            if (ex != null) {
               String description;
               if (ContainerImportManager.bdpVersionToLow == ex) {
                  description = this.getTranslation().incompatibleBdpVersion().getValue();
               } else if (ZipFileHelper.TooManyZipFileEntries == ex) {
                  description = this.getTranslation().containerContainsTooManyConfigurationsForImport().getValue();
               } else {
                  description = this.getTranslation().importFailureDescription().getValue();
               }

               this.popupProvider.getBpcImportFailed(result -> {}, this.getTranslation().importFailureHeader().getValue(), description).show();
            }
         });
         this.popupProvider.getConfigurationProgressSpinner(this.importConfigurationTexts, progress).show();
      } catch (ContainerParsingException e) {
         LOGGER.error(e.getMessage(), e);
      }
   }

   public ConfigurationDetails getConfigToEdit() {
      return ConfigurationDetails.lift(this.selectedConfiguration.get().getDetails());
   }

   public void onLoadFromBike() {
      this.taskFactory.create(this::readConfigAndShowEditor).execute();
   }

   private void readConfigAndShowEditor() {
      this.model.readOemConfigurationFromBike().handle(EitherUtils.log(LOGGER), c -> {
         c.setItemNumbers(Set.of());
         c.setExcludedFromProduction(true);
         ConfigurationDetails details = ConfigurationDetails.lift(c);
         ConfigurationTreeItem selectedTreeItem = this.selectedConfigurationTreeItemProperty().get();
         if (selectedTreeItem instanceof FolderItem) {
            if (!(selectedTreeItem instanceof ReleaseSetItem)) {
               details.setFolderId(((FolderItem)selectedTreeItem).getDbId());
            }

            ConfigurationTreeItem releaseSetItem = selectedTreeItem.getRoot(2);
            if (releaseSetItem instanceof ReleaseSetItem) {
               details.setParentId(((ReleaseSetItem)releaseSetItem).getDbId());
            }
         }

         this.showConfigurationOverviewPopup(details);
      });
   }

   protected void showConfigurationOverviewPopup(ConfigurationDetails details) {
      ProductionConfiguration prodConfig = new ProductionConfiguration(details);
      this.productionConfigurationHelper.evaluateContainerCompatibility(prodConfig, false);
      ProductionContainerData productionContainer = this.getProductionContainerData(details).observeLeft(EitherUtils.log(LOGGER)).orElse(null);
      boolean versionsDontMatch = productionContainer == null || !this.model.doVersionsMatch(productionContainer.getDbId());
      boolean noBikeIdConflict = !Boolean.TRUE.equals(this.model.isIdConflictPresent());
      UUID bikeIdBdu = this.model.getBikeIdFromBdu();
      UUID bikeIdBrc = this.model.getBikeIdFromBrc();
      boolean bikeUnconfigured = bikeIdBdu == null
         || bikeIdBrc == null
         || bikeIdBdu.getLeastSignificantBits() == 0L && bikeIdBdu.getMostSignificantBits() == 0L
         || bikeIdBrc.getLeastSignificantBits() == 0L && bikeIdBrc.getMostSignificantBits() == 0L;
      boolean allIssuesAreWarnings = prodConfig.getContainerCompatibilityIssues()
         .stream()
         .allMatch(it -> it.getSeverity() != CompatibilityIssue.Severity.ERROR);
      if ((!allIssuesAreWarnings || versionsDontMatch) && noBikeIdConflict && !bikeUnconfigured) {
         this.showLimitedConfigurationPopup(productionContainer, details);
      } else {
         BdPopupControl<ConfigurationEditResult> popup = this.popupProvider
            .getConfigurationOverview(this::onConfigurationOverviewPopupDone, details, productionContainer, ConfigurationEditInitialAction.NEW_CONFIG, null);
         popup.show();
      }
   }

   protected void showLimitedConfigurationPopup(ProductionContainerData productionContainer, ConfigurationDetails details) {
      this.popupProvider
         .getLimitedConfigurationConfirm(
            limitedMode -> {
               if (Boolean.TRUE.equals(limitedMode)) {
                  details.setParentId(null);
                  this.popupProvider
                     .getConfigurationOverview(
                        this::onConfigurationOverviewPopupDone,
                        details,
                        productionContainer,
                        ConfigurationEditInitialAction.NEW_CONFIG,
                        new LimitedViewInfo(this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getProductCode()))
                     )
                     .show();
               } else {
                  this.popupProvider
                     .getConfigurationOverview(
                        this::onConfigurationOverviewPopupDone, details, productionContainer, ConfigurationEditInitialAction.NEW_CONFIG, null
                     )
                     .show();
               }
            }
         )
         .show();
   }

   @Nullable
   private ConfigurationSet getConfigurationSet(ConfigurationTreeItem selectedTreeItem) {
      return selectedTreeItem.getRoot(2) instanceof ReleaseSetItem releaseSetItem ? ConfigurationSetKt.GetConfigurationSet(releaseSetItem.getDbId()) : null;
   }

   @Nullable
   private ProductionContainerData getProductionContainer(ConfigurationTreeItem selectedTreeItem) {
      ConfigurationSet configSet = this.getConfigurationSet(selectedTreeItem);
      return configSet != null ? this.model.getProductionContainerData(configSet).observeLeft(EitherUtils.log(LOGGER)).orElse(null) : null;
   }

   public BooleanExpression selectedConfigurationCanBeTransferedToBike() {
      Set<ProductionConfiguration.ContainerCompatibility> allowedCompatibilities = Set.of(
         ProductionConfiguration.ContainerCompatibility.COMPATIBLE,
         ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_WARNINGS,
         ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_INFOS
      );
      return this.bikeConnectedProperty().and(Bindings.createBooleanBinding(() -> {
         ProductionConfiguration.ContainerCompatibility selectedCompatibility = this.selectedContainerCompatibility.get();
         return selectedCompatibility != null && allowedCompatibilities.contains(selectedCompatibility);
      }, this.selectedContainerCompatibility));
   }

   public void deleteTreeItem(ConfigurationTreeItem item) {
      if (!(item instanceof BrandItem brandItem && brandItem.getReleaseSetItemsCopy().isEmpty()) && !(item instanceof FolderItem)) {
         this.popupProvider.getErrorDialog(new ErrorDialogType.DeleteBrand()).show();
      } else {
         Consumer<Boolean> consumer = confirmed -> {
            if (Boolean.TRUE.equals(confirmed)) {
               SubscribableProgress progress = new SubscribableProgress();
               BdPopupControl<Void> progressPopup = this.popupProvider.getConfigurationProgressSpinner(this.deleteConfigurationTexts, progress);
               progressPopup.show();
               this.taskFactory
                  .create(
                     () -> {
                        Map<ProductionConfiguration, Either<ErrorResult, Unit>> results = this.getConfigurationTreeInjections()
                           .getConfigurationTreeManager()
                           .deleteTreeItem(item);
                        this.bulkOperationUiInteraction
                           .showRetryPopup(
                              results,
                              this.deleteConfigurationTexts.failure(),
                              this::synchronizeDatabaseAndShowPopup,
                              this.bulkOperationUiInteraction.getTranslation().startingDatabaseSynchronisation(),
                              e -> !(e instanceof DeletedBySomeoneElse)
                           );
                        progress.setCompleted(true);
                     }
                  )
                  .execute();
            }
         };
         this.popupProvider.getContainerDeleteViewPopup(item, consumer, this.getExportActionConsumer(item)).show();
      }
   }

   protected Consumer<Window> getExportActionConsumer(ConfigurationTreeItem item) {
      return window -> {
         this.configurationImporterExporter.fileActionProperty().set(file -> this.exportTreeItem(item, file));
         this.configurationImporterExporter.setOwnerWindow(window);
         this.configurationImporterExporter.setExtensionFilters(List.of(new ExtensionFilter(this.translation.bikeProductionContainer().get(), "*.bpc")));
         this.configurationImporterExporter.setInitialExportFilenameAndDirectory(item);
         this.configurationImporterExporter.export();
      };
   }

   public void releaseSelectedForProduction(Stream<ProductionConfiguration> selectedItems) {
      this.changeReleasedForProduction(selectedItems, true);
   }

   public void retractSelectedForProduction(Stream<ProductionConfiguration> selectedItems) {
      this.changeReleasedForProduction(selectedItems, false);
   }

   protected void changeReleasedForProduction(Stream<ProductionConfiguration> selectedItems, boolean shouldBeReleased) {
      this.taskFactory
         .create(
            () -> {
               SubscribableProgress progress = new SubscribableProgress();
               BdPopupControl<Void> progressPopup = this.popupProvider.getConfigurationProgressSpinner(this.bulkChangeTexts, progress);
               progressPopup.show();
               Map<ProductionConfiguration, Either<ErrorResult, Unit>> results = this.getConfigurationTreeInjections()
                  .getConfigurationTreeManager()
                  .executeAction(() -> selectedItems.collect(Collectors.toMap(Function.identity(), p -> {
                     ConfigurationDetails config = p.getDetails();
                     config.setExcludedFromProduction(!shouldBeReleased);
                     return this.model.setBean(config, new ConfigurationData(config)).discard();
                  })));
               this.bulkOperationUiInteraction
                  .showRetryPopup(
                     results,
                     this.bulkChangeTexts.failure(),
                     this::synchronizeDatabaseAndShowPopup,
                     this.bulkOperationUiInteraction.getTranslation().startingDatabaseSynchronisation(),
                     e -> !(e instanceof DeletedBySomeoneElse)
                  );
               progress.setCompleted(true);
            }
         )
         .execute();
   }

   public void exportTreeItem(ConfigurationTreeItem item, File file) {
      this.exportConfigurations(
         this.getConfigurationSet(item),
         item.stream(ConfigurationTreeItem.Order.PRE_ORDER)
            .filter(FolderItem.class::isInstance)
            .map(FolderItem.class::cast)
            .map(FolderItem::getConfigurationsCopy)
            .flatMap(Collection::stream)
            .toList(),
         file
      );
   }

   public void showProductionContainerDetails() {
      ProductionContainerData productionContainer = this.getProductionContainer(this.selectedConfigurationTreeItem.get());
      if (productionContainer != null) {
         this.popupProvider.getProductionContainerDetailsViewPopup(productionContainer, this.getAbsConfig(productionContainer)).show();
      }
   }

   @Nullable
   AbsConfigData getAbsConfig(ProductionContainerData productionContainer) {
      return this.model.getAbsConfig(productionContainer).observeLeft(EitherUtils.log(LOGGER, "Error getting abs config data")).orElse(null);
   }

   public void exportConfigurations(ConfigurationSet parent, List<ProductionConfiguration> configs, File file) {
      if (parent != null && configs != null) {
         List<ConfigurationDetails> configurations = configs.stream().map(ProductionConfiguration::getDetails).collect(Collectors.toList());
         Long productionContainerId = this.model.getProductionContainerId(parent);
         SubscribableProgress progress = new SubscribableProgress();
         BdPopupControl<Void> popup = this.popupProvider.getConfigurationProgressSpinner(this.exportConfigurationTexts, progress);
         this.model.exportConfigurations(file, productionContainerId, configurations, it -> {
            it.handleLeft(this::showExportErrorPopup);
            progress.setCompleted(true);
         });
         popup.show();
      }
   }

   private void showExportErrorPopup(ErrorResult e) {
      EitherUtils.log(LOGGER, e);
      StringBuilder messageBuilder = new StringBuilder();
      StringExpression errorDescription = Bindings.concat(
         this.translation.exportFailureDescription(), "\n", messageBuilder.toString(), "\n", this.bulkOperationUiInteraction.getTranslation().pleaseTryAgain()
      );
      if (e instanceof ExceptionThrown) {
         Throwable exception = ((ExceptionThrown)e).getE();

         do {
            if (exception.getMessage() != null) {
               messageBuilder.append(exception.getMessage());
               messageBuilder.append("\n");
            }

            exception = exception.getCause();
         } while (exception != null && exception != exception.getCause());
      } else if (ZipFileHelper.TooManyZipFileEntries == e) {
         errorDescription = this.translation.containerContainsTooManyConfigurationsForExport();
      } else {
         messageBuilder.append(e.toString());
      }

      this.popupProvider.getConfigurationExportError(result -> {}, this.getTranslation().exportFailureHeader(), errorDescription).show();
   }

   public void deleteConfigurations(List<ProductionConfiguration> configs) {
      BdPopupControl<List<ProductionConfiguration>> popup = this.popupProvider.getConfigurationDeletePopup(configs, this::onDeleteOfListOfConfigurations);
      popup.show();
   }

   private void onDeleteOfListOfConfigurations(List<ProductionConfiguration> configs) {
      if (!configs.isEmpty()) {
         SubscribableProgress progress = new SubscribableProgress();
         BdPopupControl<Void> progressPopup = this.popupProvider.getConfigurationProgressSpinner(this.deleteConfigurationTexts, progress);
         progressPopup.show();
         this.taskFactory
            .create(
               () -> {
                  Map<ProductionConfiguration, Either<ErrorResult, Unit>> results = this.getConfigurationTreeInjections()
                     .getConfigurationTreeManager()
                     .deleteConfigurations(configs);
                  this.bulkOperationUiInteraction
                     .showRetryPopup(
                        results,
                        this.deleteConfigurationTexts.failure(),
                        this::synchronizeDatabaseAndShowPopup,
                        this.bulkOperationUiInteraction.getTranslation().startingDatabaseSynchronisation(),
                        e -> !(e instanceof DeletedBySomeoneElse)
                     );
                  progress.setCompleted(true);
               }
            )
            .execute();
      }
   }

   public Either<ErrorResult, ConfigurationDetails> newConfiguration() {
      ConfigurationTreeItem selectedConfigurationTree = this.selectedConfigurationTreeItem.get();
      Long folderId;
      if (selectedConfigurationTree instanceof ReleaseSetItem) {
         folderId = null;
      } else if (selectedConfigurationTree instanceof FolderItem folderItem) {
         folderId = folderItem.getDbId();
      } else {
         if (selectedConfigurationTree != null) {
            LOGGER.error("should be a folder: {}", selectedConfigurationTree);
            return Either.left(new ErrorMessage("selected tree item is not a folder"));
         }

         folderId = null;
      }

      ConfigurationDetails details = new ConfigurationDetails();
      details.setFolderId(folderId);
      if (selectedConfigurationTree != null) {
         details.setParentId(((ReleaseSetItem)selectedConfigurationTree.getRoot(2)).getDbId());
      }

      details.setAbsBuiltIn(false);
      details.setAssistModesConfigurableIbd(true);
      details.setLightAttached(false);
      details.setLightStatus(BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF);
      details.setLightConfigurableIbd(false);
      details.setMaxGearTransmissionRatio(null);
      details.setSpeedSource(SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED);
      details.setSecondSpeedSource(SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED);
      details.setLowPowerPortStatus(PowerPortStatus.DEACTIVATED);
      details.setHighPowerPortStatus(PowerPortStatus.DEACTIVATED);
      details.setLowPowerPortConfigurableIbd(true);
      details.setHighPowerPortConfigurableIbd(true);
      details.setItemNumbers(new HashSet<>());
      details.setExcludedFromProduction(true);
      details.setConnectBleDevices(false);
      this.model
         .getProductionContainerData(details.getParent())
         .handle(
            EitherUtils.log(LOGGER),
            p -> {
               Set<AssistMode> assistModes = p.getApplications().getAssistModes();
               details.setAssistModes(
                  assistModes.stream().map(it -> new AssistModeDetails(this.languageWrapper.selectedLanguageProperty(), it)).collect(Collectors.toSet())
               );
            }
         );
      return Either.right(details);
   }

   private Either<ErrorResult, ProductionContainerData> getProductionContainerData(ConfigurationDetails forConfig) {
      return this.model.getProductionContainerData(forConfig.getParent());
   }

   @Override
   public void setForceFlashMode(@NotNull ForceFlashMode forceFlashMode) {
      this.model.setForceFlashMode(forceFlashMode);
   }

   public ConfigurationTreeViewInjections getConfigurationTreeInjections() {
      return this.configurationTreeInjections;
   }

   public ConfigurationClipboard getClipboard() {
      return this.clipboard;
   }

   public ReadOnlyBooleanProperty useRemoteDatabaseProperty() {
      return this.model.useRemoteDatabaseProperty();
   }

   public StringProperty licenseReminderProperty() {
      return this.licenseReminderProperty;
   }

   public BdCalloutProperty licenseReminderCalloutProperty() {
      return this.certificateCalloutBehaviour.getCalloutProperty();
   }

   public BdCalloutProperty pcTimeCalloutProperty() {
      return this.pcTimeCalloutBehaviour.getCalloutProperty();
   }

   public ConfigurationBrowserViewTexts getTranslation() {
      return this.translation;
   }

   public void setTableSelectionModel(MultipleSelectionModel<ProductionConfiguration> tableSelectionModel) {
      this.tableSelectionModel = tableSelectionModel;
   }

   public MultipleSelectionModel<ProductionConfiguration> getTableSelectionModel() {
      return this.tableSelectionModel;
   }

   public ConfigurationBrowserMode getBrowserMode() {
      return this.model.browserModeProperty().get();
   }

   public ObjectProperty<ConfigurationBrowserMode> browserModeProperty() {
      return this.model.browserModeProperty();
   }

   public void setBrowserMode(ConfigurationBrowserMode browserMode) {
      this.model.browserModeProperty().set(browserMode);
      this.treeViewModel.setBrowserMode(browserMode);
   }

   public void setOfflineBike(Map<Component, IdentificationData> bikeData, ConfigurationData bikeConfiguration) {
      this.treeViewModel.setOfflineBike(bikeData, bikeConfiguration);
   }

   public ObservableBooleanValue bikeConnectedBoxVisible() {
      return this.browserModeProperty().isNotEqualTo(ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE);
   }

   public ProgressSpinnerSingleIconProperty getProgressSpinnerProperty() {
      return this.progressSpinnerProperty;
   }

   BooleanExpression getMayTransferConfigurationToBike() {
      return this.model.getMayTransferConfigurationToBike();
   }

   BooleanExpression isDongleConnected() {
      return this.model.isDongleConnected();
   }

   public BdButtonProperty getTransferToBikeButtonProperty() {
      return this.transferToBikeButtonProperty;
   }

   public BooleanBinding isConfigManagementMode() {
      return this.browserModeProperty().isEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT);
   }

   @Bundle(tag = "diagnostic", prefix = "BulkChange")
   public interface BulkChangeTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();

      StringBinding failure();
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationBrowserView")
   public interface ConfigurationTexts extends TextProperties {
      StringBinding hintNoDongleConnected();
   }

   @Bundle(tag = "diagnostic", prefix = "DeleteConfigurations")
   public interface DeleteConfigurationTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();

      StringBinding failure();
   }

   @Bundle(tag = "diagnostic", prefix = "ExportConfigurations")
   public interface ExportConfigurationTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();
   }

   @Bundle(tag = "diagnostic", prefix = "ImportConfigurations")
   public interface ImportConfigurationTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();
   }
}
