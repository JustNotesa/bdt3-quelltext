package com.bosch.ebike.diagnostic.bdp.ui.view.production;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.DataPoints.IsCacheInitialized;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateFromDb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.StartTransfer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.NoValue;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.DataPoints.BrcTimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.production.InstallationMethodService;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.SynchronizeDatabaseTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout.CertificateCalloutBehaviour;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout.PcTimeCalloutBehaviour;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.abs.AbsStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.articlenumber.ArticleNumberStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.batterylocknumber.BatteryLockStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.bikeid.BikeIdStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.blepairing.BleStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.configuration.ConfigurationStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.notes.NotesStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.transfer.TransferStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionArticleNumberToConfigurationMapping;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionOemBikeModelIdToConfigurationMappingErrorTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.SettingBase;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.BikeFlashAutomatism;
import com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource;
import com.bosch.ebike.diagnostic.common.common.settings.data.KeyToProceed;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProductionStepNecessity;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.FlashInProgress;
import com.google.inject.Inject;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.input.KeyCode;
import kotlin.Pair;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionViewModel extends BdModuleViewModel implements ForceFlashController {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionViewModel.class);
   private static final String UNSUPPORTED_PRODUCTION_STEP = "Unsupported ProductionStep ";
   private final ObservableList<ProductionStepProperty> stepPropertyList = FXCollections.observableArrayList();
   protected final UiParticipantMixin mixin;
   private final BdCalloutProperty csvErrorCallout = new BdCalloutProperty(CalloutType.ERROR);
   private static final DataPoint<Boolean> DATABASE_INIT_DONE = IsCacheInitialized.INSTANCE;
   private final StringProperty locationCsvFile = new SimpleStringProperty();
   private final ProductionStepOwner productionStepOwner = new ProductionStepOwner() {
      @Override
      public void requestEnterStep(ProductionStepProperty.ProductionStep step) {
         ProductionViewModel.this.processFocusEvent(step);
      }

      @Override
      public void stepDone(ProductionStepProperty.ProductionStep step) {
         if (step != null) {
            int stepIndex = ProductionViewModel.this.getStepIndex(step);

            while (++stepIndex < ProductionViewModel.this.stepPropertyList.size()) {
               ProductionStepProperty nextStep = ProductionViewModel.this.stepPropertyList.get(stepIndex);
               if (nextStep.getState() != ProductionStepProperty.ProductionStepState.INVISIBLE) {
                  ProductionViewModel.this.focusedProductionStepProperty.set(nextStep.getStep());
                  break;
               }
            }
         }
      }

      @Override
      public void inputChanged() {
         ProductionViewModel.this.getInputChangedDispatcher().callOnThread();
      }

      @Override
      public boolean processKeyEvent(KeyCode keyCode, boolean isShiftDown) {
         return ProductionViewModel.this.processKeyEvent(keyCode, isShiftDown);
      }

      @Override
      public int compareStep(ProductionStepProperty.ProductionStep s1, ProductionStepProperty.ProductionStep s2) {
         int s1Index = this.getIndexOf(s1);
         int s2Index = this.getIndexOf(s2);
         return Integer.compare(s1Index, s2Index);
      }

      private int getIndexOf(ProductionStepProperty.ProductionStep s1) {
         return ProductionViewModel.this.stepPropertyList
            .stream()
            .filter(it -> it.getStep() == s1)
            .map(ProductionStepProperty::getIndex)
            .findFirst()
            .orElse(-1);
      }
   };
   private ProductionViewTexts translation;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private ProductionArticleNumberToConfigurationMapping productionArticleNumberToConfigurationMapping;
   @InjectTexts
   private ProductionOemBikeModelIdToConfigurationMappingErrorTexts productionOemBikeModelIdToConfigurationMappingErrorTexts;
   @Inject
   private Settings settings;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected BdPopupProvider popupProvider;
   @Inject
   protected BdFormatter formatter;
   @Inject
   protected ConfigurationStepViewModel.Factory configurationStepViewModelFactory;
   @Inject
   protected ArticleNumberStepViewModel.Factory articleNumberStepViewModelFactory;
   @Inject
   protected BikeIdStepViewModel.Factory bikeIdStepViewModelFactory;
   @Inject
   protected BatteryLockStepViewModel.Factory batteryLockStepViewModelFactory;
   @Inject
   protected NotesStepViewModel.Factory notesStepViewModelFactory;
   @Inject
   protected BleStepViewModel.Factory bleStepViewModelFactory;
   @Inject
   protected AbsStepViewModel.Factory absStepViewModelFactory;
   @Inject
   protected TransferStepViewModel.Factory transferStepViewModelFactory;
   private UiThreadDispatcherArgumentless inputChangedDispatcher;
   @Inject
   protected CertificateCalloutBehaviour certificateCalloutBehaviour;
   @Inject
   protected PcTimeCalloutBehaviour pcTimeCalloutBehaviour;
   @Inject
   private ProductionModel model;
   @Inject
   private InstallationMethodService installationMethodService;
   @Inject
   private BikeFlashService bikeFlashService;
   private final List<ProductionStepViewModel> productionSteps = new ArrayList<>();
   private ConfigurationStepViewModel configurationStepViewModel;
   private ArticleNumberStepViewModel articleNumberStepViewModel;
   private BikeIdStepViewModel bikeIdStepViewModel;
   private BatteryLockStepViewModel batteryLockStepViewModel;
   private NotesStepViewModel notesStepViewModel;
   private BleStepViewModel bleStepViewModel;
   private AbsStepViewModel absStepViewModel;
   private TransferStepViewModel transferStepViewModel;
   private final BooleanProperty inputDisabled = new SimpleBooleanProperty(false);
   private StringBinding csvLastValidEntryStringBinding;
   private StringBinding csvNotValidStringBinding;
   private StringBinding csvFileNotFoundStringBinding;
   private StringBinding csvLocationStringBinding;
   private final Consumer<ProductionStepNecessity> stepsConfigurationListener = it -> this.configureSteps();
   private final Consumer<Boolean> csvConditionsListener = it -> this.readCsvIfConditionsMetAndSetCalloutVisibility();
   private final Consumer<ConfigureSource> csvConditionsConfigureSourceListener = it -> this.readCsvIfConditionsMetAndSetCalloutVisibility();
   private final Consumer<String> productionStepListener = it -> this.updateProductionStepsListOrder();
   private final Consumer<String> configurationDbExcelFileListener = it -> {
      this.updateLocationExcelFile();
      this.readCsvIfConditionsMetAndSetCalloutVisibility();
   };
   private final ObjectProperty<ForceFlashMode> forceFlashMode = new SimpleObjectProperty<>(ForceFlashMode.NONE);
   private ProgressSpinnerTexts connectingToDatabaseTexts;
   private SynchronizeDatabaseTexts synchronizeDatabaseTexts;
   private final StringProperty transferRefusalReasonTextProperty = new SimpleStringProperty();
   private final StringProperty logEntryCalloutTextProperty = new SimpleStringProperty();
   private final ObservableList<StringExpression> configurationIssues = FXCollections.observableArrayList();
   private final ObservableList<StringExpression> configurationWarnings = FXCollections.observableArrayList();
   private final StringProperty transferWarningReasonTextProperty = new SimpleStringProperty();
   protected final ObjectProperty<ProductionStepProperty.ProductionStep> focusedProductionStepProperty = new SimpleObjectProperty<>();
   private final BooleanProperty popupInConfigurationBrowser = new SimpleBooleanProperty(false);
   private final StringProperty licenseReminderProperty = new SimpleStringProperty();
   @Inject
   private UiThreadDispatcher<Boolean> autoTransferDispatcher;

   @Inject
   public ProductionViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.PRODUCTION);
      this.mixin = new UiParticipantMixin(bus, uiExecutor);
   }

   @Override
   public void init() {
      super.init();
      this.model.init();
      this.translation = this.propertiesFactory.createTextProperties(ProductionViewTexts.class);
      this.configurationStepViewModel = this.configurationStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.articleNumberStepViewModel = this.articleNumberStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.bikeIdStepViewModel = this.bikeIdStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.batteryLockStepViewModel = this.batteryLockStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.notesStepViewModel = this.notesStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.bleStepViewModel = this.bleStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.absStepViewModel = this.absStepViewModelFactory.get(this.translation, this.productionStepOwner);
      this.transferStepViewModel = this.transferStepViewModelFactory.get(this.translation, this.productionStepOwner, this.certificateCalloutBehaviour);
      this.productionSteps
         .addAll(
            List.of(
               this.configurationStepViewModel,
               this.articleNumberStepViewModel,
               this.bikeIdStepViewModel,
               this.batteryLockStepViewModel,
               this.notesStepViewModel,
               this.bleStepViewModel,
               this.absStepViewModel,
               this.transferStepViewModel
            )
         );
      this.productionSteps.forEach(step -> {
         step.popupInConfigurationBrowserProperty().bind(this.popupInConfigurationBrowser);
         step.inputDisabledProperty().bind(this.inputDisabled);
      });
      this.transferStepViewModel.setStartTransfer(this::defaultStartTransfer);
      this.createProductionStepsList();
      this.setupAutoTransferListener();
      this.configureSteps();
      this.inputChangedDispatcher = new UiThreadDispatcherArgumentless(
         runnable -> this.taskFactory.create(() -> {}).onStartUI(runnable).execute(), this::onAnyInputChanged
      );
      ListenerHandle.createReadableFor(this.model.getBikeConnectedAndReadOut(), this.certificateCalloutBehaviour::checkDongleExpirationDate).subscribe();
      ListenerHandle.createReadableFor(this.model.getRemoteInApplication(), this::synchronizeDbOnBikeConnect).subscribe();
      ListenerHandle.createReadableFor(this.model.getBikeReadOutAndRemoteInApplication(), (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      ListenerHandle.createReadableFor(this.model.getConnectedBikeComponents(), (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      ListenerHandle.createReadableFor(this.focusedProductionStepProperty, (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      ListenerHandle.createReadableFor(this.articleNumberStepViewModel.articleNumberInputProperty(), (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      ListenerHandle.createReadableFor(this.bikeIdStepViewModel.bikeIdInputTextProperty(), (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      ListenerHandle.createReadableFor(this.batteryLockStepViewModel.batteryLockInputTextProperty(), (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      ListenerHandle.createReadableFor(this.notesStepViewModel.notesInputTextProperty(), (Runnable)this.inputChangedDispatcher::callOnThread).subscribe();
      this.initConfigurationListener();
   }

   @Override
   public void load() {
      super.load();
      this.model.startSubscriptions();
      this.model.startAutoCloseOnConnectNewBikeSubscription();
      this.productionSteps.forEach(BdViewModel::load);
      this.subscribeSettings();
      if (!this.isPopupInConfigurationBrowser()) {
         this.setForceFlashMode(ForceFlashMode.NONE);
         ListenerHandle.<SubscribableProgress>createReadableFor(this.model.getCurrentSubscribableProgress(), p -> {
            if (p == null) {
               this.setForceFlashMode(ForceFlashMode.NONE);
            }
         }).subscribe();
         this.model.setMainUseCaseToProduction();
      }

      this.certificateCalloutBehaviour.checkDongleExpirationDate();
      this.mixin.subscribeToDataPointAndRead(BrcTimeState.INSTANCE, this.pcTimeCalloutBehaviour::checkForTimeMismatch);
      this.synchronizeDb();
      this.updateLocationExcelFile();
      this.readCsvIfConditionsMetAndSetCalloutVisibility();
      if (!Boolean.TRUE.equals(this.getBus().read(DATABASE_INIT_DONE))) {
         this.showPopupUntilDbIsConnected();
      }
   }

   @Override
   public void unload() {
      super.unload();
      this.getUIExecutor().execute(() -> this.reset(true));
      this.productionSteps.forEach(BdViewModel::unload);
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.unsubscribeSettings();
      this.model.stopSubscriptions();
   }

   private void subscribeSettings() {
      this.settings.subscribe(Setting.ProductionBatteryLockNumberElement, this.stepsConfigurationListener);
      this.settings.readAndSubscribe(Setting.ProductionNotesElement, this.stepsConfigurationListener);
      this.settings.readAndSubscribe(Setting.ConfigurationDbExcelFile, this.configurationDbExcelFileListener);
      this.settings.subscribe(Setting.ExpandConfigurationSearchByArticleNumber, this.csvConditionsListener);
      this.settings.subscribe(Setting.ConfigureSource, this.csvConditionsConfigureSourceListener);
      this.settings.readAndSubscribe(Setting.ProductionStepOrder, this.productionStepListener);
   }

   private void unsubscribeSettings() {
      this.settings.unsubscribe(Setting.ProductionBatteryLockNumberElement, this.stepsConfigurationListener);
      this.settings.unsubscribe(Setting.ProductionNotesElement, this.stepsConfigurationListener);
      this.settings.unsubscribe(Setting.ConfigurationDbExcelFile, this.configurationDbExcelFileListener);
      this.settings.unsubscribe(Setting.ExpandConfigurationSearchByArticleNumber, this.csvConditionsListener);
      this.settings.unsubscribe(Setting.ConfigureSource, this.csvConditionsConfigureSourceListener);
      this.settings.unsubscribe(Setting.ProductionStepOrder, this.productionStepListener);
   }

   private void initConfigurationListener() {
      this.configurationStepViewModel.selectedConfigurationProperty().addListener((observable, oldValue, newValue) -> {
         ProductionConfiguration config = this.configurationStepViewModel.getSelectedConfiguration();
         this.updateArticleNumberStep(config);
         this.setArticleNumberForProduction(config);
         this.updateAbsStep(config);
         this.updateBleStep(config);
      });
   }

   private void setArticleNumberForProduction(ProductionConfiguration config) {
      if (!this.isPopupInConfigurationBrowser() && this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber)) {
         if (null == config) {
            this.articleNumberStepViewModel.articleNumberInputProperty().set("");
         } else {
            this.articleNumberStepViewModel.articleNumberInputProperty().set(this.configurationStepViewModel.getOemBikeModelId());
         }
      }
   }

   private void updateArticleNumberStep(ProductionConfiguration configuration) {
      this.articleNumberStepViewModel.availableByConfigurationProperty().set(this.isPopupInConfigurationBrowser());
      if (configuration == null || configuration.getDetails() == null) {
         this.articleNumberStepViewModel.articleNumbersList().clear();
      } else if (this.isPopupInConfigurationBrowser()) {
         this.articleNumberStepViewModel
            .articleNumbersList()
            .setAll(configuration.getDetails().itemNumberProperty().stream().map(ItemNumber::getValue).toList());
      } else {
         this.articleNumberStepViewModel.articleNumbersList().setAll(this.configurationStepViewModel.getOemBikeModelIdsForProduction());
      }
   }

   private void updateAbsStep(ProductionConfiguration configuration) {
      this.absStepViewModel
         .availableByConfigurationProperty()
         .set(
            configuration != null
               && configuration.getDetails() != null
               && Boolean.TRUE.equals(configuration.getDetails().absBuiltInProperty().get())
               && !this.isPopupInConfigurationBrowser()
         );
   }

   private void updateBleStep(ProductionConfiguration configuration) {
      boolean connectBleDevices = configuration != null
         && configuration.getDetails() != null
         && configuration.getDetails().connectBleDevicesProperty() != null
         && Boolean.TRUE.equals(configuration.getDetails().connectBleDevicesProperty().get())
         && !this.isPopupInConfigurationBrowser();
      short numberOfBleDevices = configuration != null
            && configuration.getDetails() != null
            && configuration.getDetails().numberOfBleDevicesProperty() != null
            && configuration.getDetails().numberOfBleDevicesProperty().get() != null
         ? configuration.getDetails().numberOfBleDevicesProperty().get()
         : 0;
      this.bleStepViewModel.availableByConfigurationProperty().set(connectBleDevices);
      this.bleStepViewModel.numberOfBleDevicesProperty().set(numberOfBleDevices);
   }

   private ProgressSpinnerTexts getConnectingToDatabaseTexts() {
      if (this.connectingToDatabaseTexts == null) {
         final ProductionViewModel.ConnectingToDatabaseTexts delegate = this.propertiesFactory
            .createTextProperties(ProductionViewModel.ConnectingToDatabaseTexts.class);
         this.connectingToDatabaseTexts = new ProgressSpinnerTexts() {
            @Override
            public StringBinding header() {
               return delegate.disabledReasonDatabaseIsInitializing();
            }

            @Override
            public StringBinding progress() {
               return delegate.disabledActionPleaseWait();
            }
         };
      }

      return this.connectingToDatabaseTexts;
   }

   protected void showPopupUntilDbIsConnected() {
      SubscribableProgress progress = new SubscribableProgress();
      UiParticipantMixin popupMixin = new UiParticipantMixin(this.getBus(), this.getUIExecutor());
      popupMixin.subscribeToDataPointAndReadFromUi(DATABASE_INIT_DONE, initDone -> {
         if (Boolean.TRUE.equals(initDone)) {
            progress.setCompleted(true);
            popupMixin.unsubscribeAllFromDataPoint(DATABASE_INIT_DONE);
         }
      });
      BdPopupControl<Void> popup = this.popupProvider.getConfigurationProgressSpinner(this.getConnectingToDatabaseTexts(), progress);
      popup.show();
   }

   private void synchronizeDb() {
      if (!this.isPopupInConfigurationBrowser() && this.settings.get(Setting.DatabaseUseOwnServer)) {
         SubscribableProgress progress = SubscribableProgress.fromEitherFuture(this.getBus().rpcAsync(UpdateFromDb.INSTANCE));
         this.getUIExecutor().execute(() -> {
            BdPopupControl<Void> popup = this.popupProvider.getConfigurationProgressSpinner(this.getSynchronizeDatabaseTexts(), progress);
            popup.show();
         });
      }
   }

   protected SynchronizeDatabaseTexts getSynchronizeDatabaseTexts() {
      if (this.synchronizeDatabaseTexts == null) {
         this.synchronizeDatabaseTexts = this.propertiesFactory.createTextProperties(SynchronizeDatabaseTexts.class);
      }

      return this.synchronizeDatabaseTexts;
   }

   private void readCsvIfConditionsMetAndSetCalloutVisibility() {
      if (this.productionArticleNumberToConfigurationMapping.isConfigSourceCsvAndSearchByArticleNumberEnabledInSettings()) {
         this.productionArticleNumberToConfigurationMapping.readCsvIfConditionsMet();
         this.setCsvErrorCalloutVisibilityBasesOnMappingStatus();
      } else {
         this.csvErrorCallout.visibleProperty().set(false);
      }
   }

   private void setCsvErrorCalloutVisibilityBasesOnMappingStatus() {
      switch (this.productionArticleNumberToConfigurationMapping.getArticleNumberToConfigurationMappingStatus()) {
         case FILE_NOT_READABLE:
         case FILE_STRUCTURE_INVALID:
            this.csvErrorCallout.visibleProperty().set(true);
            break;
         default:
            this.csvErrorCallout.visibleProperty().set(false);
      }
   }

   public BdCalloutProperty getCsvErrorCallout() {
      return this.csvErrorCallout;
   }

   public ProductionArticleNumberToConfigurationMapping getProductionArticleNumberToConfigurationMapping() {
      return this.productionArticleNumberToConfigurationMapping;
   }

   public ProductionOemBikeModelIdToConfigurationMappingErrorTexts getProductionArticleNumberToConfigurationMappingErrorTexts() {
      return this.productionOemBikeModelIdToConfigurationMappingErrorTexts;
   }

   public void setStartTransfer(Runnable startTransfer) {
      this.transferStepViewModel.setStartTransfer(startTransfer);
   }

   void defaultStartTransfer() {
      Either<ProductionConfiguration, ConfigurationItem> configItem = this.configurationStepViewModel.selectedConfigurationProperty().get();
      Either<ErrorResult, ConfigurationData> configOrError = Either.fromEither(
         configItem.mapLeft(ProductionConfiguration::getDetails).mapLeft(ConfigurationData::new).mapLeft(Either::<ErrorResult, ConfigurationData>right).mapRight(this::getConfigFromConfigItem)
      );
      Long configId = Either.fromEither(configItem.map(ProductionConfiguration::getDetails, ConfigurationItem::getId).mapLeft(DatabaseObject::getDbId));
      configOrError.handle(
         error -> this.handleErrorBeforeShowingProgress(error, configId),
         config -> {
            BikeProductionData bikeProductionData = new BikeProductionData(
               config,
               Bike.getNowAsDateDDMMYYYY(),
               this.articleNumberStepViewModel.articleNumberInputProperty().get(),
               this.bikeIdStepViewModel.bikeIdInputTextProperty().get(),
               this.notesStepViewModel.notesInputTextProperty().get(),
               this.batteryLockStepViewModel.batteryLockInputTextProperty().get(),
               false,
               false,
               this.forceFlashMode.get(),
               !this.isPopupInConfigurationBrowser(),
               this.installationMethodService.determineInstallationMethod(config)
            );
            if (!EConnectedState.isConnected(this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getConnectedState()))) {
               bikeProductionData.setBlacklistedComponentsConfiguration(Set.of(DriveUnit.INSTANCE));
            }

            if (!this.installationMethodService.isDualBatUpdatePossible()) {
               LOGGER.info("Prevent dual battery update because BRC does not support it");
               bikeProductionData.setBlacklistedComponentsFlash(Set.of(Components.INSTANCE.Battery(1)));
            }

            List<byte[]> enteredMacAddresses = this.bleStepViewModel
               .getEnteredMacAddresses()
               .stream()
               .map(ByteUtils::parseMacAddress)
               .filter(Objects::nonNull)
               .toList();
            List<Pair<BleDevice, byte[]>> existingMacAddresses = this.getExistingMacAddresses();
            List<byte[]> additionalMacAddresses = this.getAddedMacAddresses(existingMacAddresses, enteredMacAddresses);
            bikeProductionData.setBleMacAddresses(additionalMacAddresses);
            bikeProductionData.setSuperfluousBleDevices(this.getSuperfluousBleDevices(existingMacAddresses, enteredMacAddresses));
            this.getBus().rpcAsync(StartTransfer.INSTANCE, bikeProductionData, (Consumer<Either<ErrorResult, SubscribableProgress>>) result -> result.handle(error -> {
               this.handleErrorBeforeShowingProgress(error, configId);
               this.reset();
            }, p -> ListenerHandle.<SubscribableProgress>createReadableFor(this.model.getCurrentSubscribableProgress(), progress -> {
               if (progress == null) {
                  this.reset();
               }
            }).subscribe()));
         }
      );
   }

   @NotNull
   List<Pair<BleDevice, byte[]>> getExistingMacAddresses() {
      List<BleDevice> devices = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleDevices());
      return (devices != null ? devices : List.<BleDevice>of()).stream().map(device -> {
         byte[] bleAddress = this.getBus().read(device.getDataPoints().getBleAddress());
         return new Pair<>(device, bleAddress);
      }).toList();
   }

   List<byte[]> getAddedMacAddresses(List<Pair<BleDevice, byte[]>> existingMacAddresses, List<byte[]> enteredMacAddresses) {
      return enteredMacAddresses.stream()
         .filter(enteredMac -> existingMacAddresses.stream().noneMatch(devAndMac -> Arrays.equals(enteredMac, devAndMac.getSecond())))
         .toList();
   }

   @NotNull
   List<Integer> getSuperfluousBleDevices(List<Pair<BleDevice, byte[]>> existingMacAddresses, List<byte[]> enteredMacAddresses) {
      return existingMacAddresses.stream()
         .filter(devAndMac -> enteredMacAddresses.stream().noneMatch(enteredMac -> Arrays.equals(enteredMac, (byte[])devAndMac.getSecond())))
         .map(Pair::getFirst)
         .map(BleDevice::getId)
         .toList();
   }

   private Either<ErrorResult, ConfigurationData> getConfigFromConfigItem(ConfigurationItem configItem) {
      return this.getBus().rpcSync(ConfigurationKt.GetConfiguration(configItem.getId()).getMethods().getLoadFromDb());
   }

   protected void handleErrorBeforeShowingProgress(ErrorResult error, Long configId) {
      EitherUtils.log(LOGGER, error);
      if (error instanceof NoValue) {
         this.showPopupSelectedConfigWasDeletedBySomeoneElse(configId);
      } else if (error == FlashInProgress.INSTANCE) {
         LOGGER.warn("Tried to start flash while one was running, continuing...");
      } else {
         this.bikeFlashService.createErrorProgress(error).handleLeft(EitherUtils.log(LOGGER, "Error handling error!!!"));
      }
   }

   private void showPopupSelectedConfigWasDeletedBySomeoneElse(Long configId) {
      Runnable onOK = () -> {
         this.configurationStepViewModel.removeConfigurationById(configId);
         this.synchronizeDb();
         this.reset(true);
      };
      BdPopupControl<Void> popup = this.popupProvider.getConfigurationWasDeletedBySomeoneElse(onOK);
      popup.show();
   }

   public ReadOnlyStringProperty transferRefusalReasonTextProperty() {
      return this.transferRefusalReasonTextProperty;
   }

   public ReadOnlyStringProperty logEntryCalloutTextProperty() {
      return this.logEntryCalloutTextProperty;
   }

   public ReadOnlyStringProperty transferWarningReasonTextProperty() {
      return this.transferWarningReasonTextProperty;
   }

   public ReadOnlyObjectProperty<ProductionStepProperty.ProductionStep> focusedProductionStepProperty() {
      return this.focusedProductionStepProperty;
   }

   public boolean isPopupInConfigurationBrowser() {
      return this.popupInConfigurationBrowser.get();
   }

   public void setPopupInConfigurationBrowser(boolean popupInConfigurationBrowser) {
      this.popupInConfigurationBrowser.set(popupInConfigurationBrowser);
      if (popupInConfigurationBrowser) {
         this.model.stopSubscriptions();
         this.model.startSubscriptions();
      }
   }

   public StringProperty licenseReminderProperty() {
      return this.licenseReminderProperty;
   }

   public BdCalloutProperty licenceReminderCalloutProperty() {
      return this.certificateCalloutBehaviour.getCalloutProperty();
   }

   public BdCalloutProperty pcTimeCalloutProperty() {
      return this.pcTimeCalloutBehaviour.getCalloutProperty();
   }

   void onAnyInputChanged() {
      ProductionStepProperty.ProductionStep focusedProductionStep = this.focusedProductionStepProperty.get();
      List<String> allInputs = Stream.of(
            this.configurationStepViewModel.getInputs(),
            this.articleNumberStepViewModel.getInputs(),
            this.bikeIdStepViewModel.getInputs(),
            this.batteryLockStepViewModel.getInputs(),
            this.notesStepViewModel.getInputs(),
            this.absStepViewModel.getInputs(),
            this.transferStepViewModel.getInputs()
         )
         .flatMap(Collection::stream)
         .toList();
      this.configurationIssues.clear();
      this.configurationWarnings.clear();
      InputValidationResult validationResults = this.configurationStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep);
      ProductionStepProperty configurationProperty = this.getStepProperty(ProductionStepProperty.ProductionStep.CONFIGURATION);
      configurationProperty.updateStepState(focusedProductionStep);
      validationResults = validationResults.merge(this.articleNumberStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep))
         .merge(this.bikeIdStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep))
         .merge(this.batteryLockStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep))
         .merge(this.notesStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep))
         .merge(this.bleStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep))
         .merge(this.absStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep))
         .merge(this.transferStepViewModel.onAnyInputChanged(allInputs, focusedProductionStep));
      this.configurationIssues.addAll(validationResults.getErrors());
      this.configurationWarnings.addAll(validationResults.getWarnings());
      this.transferStepViewModel
         .transferPermissionProperty()
         .set(this.evaluateTransferPermission(this.transferRefusalReasonTextProperty, this.transferWarningReasonTextProperty));

      for (ProductionStepProperty.ProductionStep currStep : ProductionStepProperty.ProductionStep.values()) {
         this.getStepProperty(currStep).updateStepState(focusedProductionStep);
      }
   }

   public ObservableList<ProductionStepProperty> stepPropertyListProperty() {
      return this.stepPropertyList;
   }

   private void createProductionStepsList() {
      this.stepPropertyList.setAll(this.productionSteps.stream().map(ProductionStepViewModel::getStepProperty).toList());
      this.updateProductionStepsListOrder();
   }

   private void updateProductionStepsListOrder() {
      this.stepPropertyList.forEach(step -> step.setIndex(this.getStepIndex(step.getStep())));
      this.stepPropertyList.sort(Comparator.comparingInt(ProductionStepProperty::getIndex));
   }

   private void updateLocationExcelFile() {
      this.locationCsvFile.set(this.settings.get(Setting.ConfigurationDbExcelFile));
   }

   protected void setupAutoTransferListener() {
      this.autoTransferDispatcher.setCallback(this::startTransferIfConnected);
      this.focusedProductionStepProperty.addListener(t -> this.startTransferIfReadyForAutoTransfer());
      ListenerHandle.createReadableFor(this.model.getBikeReadOutAndRemoteInApplication(), this.autoTransferDispatcher::callOnThread).subscribe();
      ListenerHandle.<List<Diagnosable>>createReadableFor(
            this.model.getConnectedBikeComponents(), () -> this.autoTransferDispatcher.callOnThread(this.model.getBikeReadOutAndRemoteInApplication().get())
         )
         .subscribe();
   }

   private void startTransferIfConnected(boolean newValue) {
      if (newValue && !this.model.isFlashInProgress() && !this.focusAbsIfOtherFieldsValid()) {
         this.startTransferIfReadyForAutoTransfer();
      }
   }

   private boolean focusAbsIfOtherFieldsValid() {
      if (this.configurationStepViewModel.getStepProperty().isInputValid()
         && this.articleNumberStepViewModel.getStepProperty().isInputValid()
         && this.bikeIdStepViewModel.getStepProperty().isInputValid()
         && this.batteryLockStepViewModel.getStepProperty().isInputValid()
         && this.notesStepViewModel.getStepProperty().isInputValid()
         && this.bleStepViewModel.getStepProperty().isInputValid()
         && !this.absStepViewModel.getStepProperty().isInputValid()
         && ProductionStepProperty.ProductionStep.TRANSFER == this.focusedProductionStepProperty.get()) {
         this.focusedProductionStepProperty.set(ProductionStepProperty.ProductionStep.BIKE_ID);
         this.focusedProductionStepProperty.set(ProductionStepProperty.ProductionStep.ABS);
         return true;
      } else {
         return false;
      }
   }

   private void startTransferIfReadyForAutoTransfer() {
      this.onAnyInputChanged();
      if (this.isReadyForAutoTransfer()) {
         this.transferStepViewModel.startTransferIfEnabled();
      }
   }

   protected boolean isReadyForAutoTransfer() {
      boolean transferToBikeSetting = this.settings.get(Setting.ProductionTransferToBike) == BikeFlashAutomatism.AUTOMATIC;
      return Boolean.TRUE.equals(this.transferStepViewModel.transferPermissionProperty().getValue())
         && transferToBikeSetting
         && this.focusedProductionStepProperty().getValue() == ProductionStepProperty.ProductionStep.TRANSFER
         && !this.isPopupInConfigurationBrowser();
   }

   protected void configureSteps() {
      this.configureStep(Setting.ProductionBatteryLockNumberElement, ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY);
      this.configureStep(Setting.ProductionNotesElement, ProductionStepProperty.ProductionStep.NOTES);
   }

   private void configureStep(SettingBase<ProductionStepNecessity> setting, ProductionStepProperty.ProductionStep step) {
      ProductionStepNecessity settingValue = this.settings.get(setting);
      ProductionStepProperty property = this.getStepProperty(step);
      if (settingValue == ProductionStepNecessity.HIDDEN && !this.isPopupInConfigurationBrowser()) {
         property.setState(ProductionStepProperty.ProductionStepState.INVISIBLE);
      } else {
         property.setState(ProductionStepProperty.ProductionStepState.IDLE);
         property.setOptional(settingValue == ProductionStepNecessity.OPTIONAL || this.isPopupInConfigurationBrowser());
      }
   }

   @Override
   public void afterShow() {
      this.getUIExecutor().execute(() -> this.reset(true));
   }

   protected void synchronizeDbOnBikeConnect(boolean inApplication) {
      if (inApplication && !this.model.isFlashInProgress()) {
         this.synchronizeDb();
      }
   }

   public void reset() {
      this.getUIExecutor().execute(() -> this.reset(false));
   }

   protected void reset(Boolean forceReset) {
      this.productionSteps.forEach(step -> step.reset(forceReset));
   }

   private ProductionStepProperty.ProductionStep estimateNextVisibleStep(ProductionStepProperty.ProductionStep currStep) {
      int index = this.stepPropertyList.indexOf(this.getStepProperty(currStep));

      while (index < this.stepPropertyList.size() - 1) {
         ProductionStepProperty stepProperty = this.stepPropertyList.get(++index);
         if (this.stepPropertyList.get(index).getState() != ProductionStepProperty.ProductionStepState.INVISIBLE) {
            return stepProperty.getStep();
         }
      }

      return currStep;
   }

   private ProductionStepProperty.ProductionStep estimatePreviousVisibleStep(ProductionStepProperty.ProductionStep currStep) {
      int index = this.stepPropertyList.indexOf(this.getStepProperty(currStep));

      while (index > 0) {
         ProductionStepProperty stepProperty = this.stepPropertyList.get(--index);
         if (this.stepPropertyList.get(index).getState() != ProductionStepProperty.ProductionStepState.INVISIBLE) {
            return stepProperty.getStep();
         }
      }

      return currStep;
   }

   void selectPreviousVisibleStep(int stepIndex) {
      ProductionStepProperty.ProductionStep step = this.estimatePreviousVisibleStep(this.stepPropertyList.get(stepIndex).getStep());
      this.focusedProductionStepProperty.set(step);
   }

   public boolean processKeyEvent(KeyCode keyCode, boolean isShiftDown) {
      ProductionStepProperty.ProductionStep causedByStep = this.focusedProductionStepProperty.get();
      boolean consumeEvent = true;
      switch (keyCode) {
         case TAB:
            KeyToProceed keyToProceedx = this.settings.get(Setting.ProductionNextStepKey);
            if (keyToProceedx != KeyToProceed.TAB && keyToProceedx != KeyToProceed.TAB_OR_ENTER) {
               this.focusedProductionStepProperty.set(causedByStep);
            } else if (isShiftDown) {
               this.focusedProductionStepProperty.set(this.estimatePreviousVisibleStep(causedByStep));
            } else {
               this.focusedProductionStepProperty.set(this.estimateNextVisibleStep(causedByStep));
            }
            break;
         case UP:
            this.focusedProductionStepProperty.set(this.estimatePreviousVisibleStep(causedByStep));
            break;
         case DOWN:
            this.focusedProductionStepProperty.set(this.estimateNextVisibleStep(causedByStep));
            break;
         case ENTER:
            KeyToProceed keyToProceed = this.settings.get(Setting.ProductionNextStepKey);
            if (keyToProceed != KeyToProceed.ENTER && keyToProceed != KeyToProceed.TAB_OR_ENTER) {
               this.focusedProductionStepProperty.set(causedByStep);
            } else {
               this.focusedProductionStepProperty.set(this.estimateNextVisibleStep(causedByStep));
            }
            break;
         default:
            consumeEvent = false;
      }

      return consumeEvent;
   }

   public void processFocusEvent(ProductionStepProperty.ProductionStep causedByStep) {
      this.focusedProductionStepProperty.set(causedByStep);
   }

   boolean containsOnlyValidCharacters(String valueToCheck) {
      return valueToCheck == null || valueToCheck.length() == valueToCheck.getBytes(StandardCharsets.UTF_8).length;
   }

   boolean evaluateTransferPermission(StringProperty refusalReason, StringProperty warningReason) {
      boolean transferPermissionGranted = true;
      List<StringExpression> issues = this.configurationIssues;

      for (ProductionStepProperty.ProductionStep step : ProductionStepProperty.ProductionStep.values()) {
         if (this.getStepProperty(step).isInputNotUnique()) {
            issues.add(this.translation.errorSameInputs());
            transferPermissionGranted = false;
            break;
         }
      }

      if (this.getStepProperty(ProductionStepProperty.ProductionStep.NOTES).getInputInvalid()) {
         issues.add(this.translation.errorInvalidNotes());
         transferPermissionGranted = false;
      }

      if (this.getStepProperty(ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY).getInputInvalid()) {
         issues.add(this.translation.errorInvalidBatteryLockKey());
         transferPermissionGranted = false;
      }

      if (this.getStepProperty(ProductionStepProperty.ProductionStep.BIKE_ID).getInputInvalid()) {
         issues.add(this.translation.errorInvalidBikeId());
         transferPermissionGranted = false;
      }

      if (this.getStepProperty(ProductionStepProperty.ProductionStep.ABS).getInputInvalid()) {
         transferPermissionGranted = false;
      }

      if (this.getStepProperty(ProductionStepProperty.ProductionStep.BLE).getInputInvalid()) {
         transferPermissionGranted = false;
      }

      boolean transferStepFocused = ProductionStepProperty.ProductionStep.TRANSFER == this.focusedProductionStepProperty.get();
      if (!this.model.getBikeReadOutAndRemoteInApplication().get()) {
         if (transferStepFocused) {
            issues.add(this.translation.errorNoBikeConnected());
         }

         transferPermissionGranted = false;
      }

      transferPermissionGranted = this.isAnyInputInvalid(transferPermissionGranted, issues, transferStepFocused);
      this.createBindingForStringPropertyWithContentOfList(issues, refusalReason);
      this.createBindingForStringPropertyWithContentOfList(this.configurationWarnings, warningReason);
      LOGGER.info("Transfer permission granted: {}", transferPermissionGranted);
      return transferPermissionGranted;
   }

   private void createBindingForStringPropertyWithContentOfList(List<StringExpression> list, StringProperty toBeBound) {
      this.getUIExecutor().execute(() -> {
         toBeBound.unbind();
         if (!list.isEmpty()) {
            StringExpression summary = list.get(0);

            for (int i = 1; i < list.size(); i++) {
               summary = Bindings.concat(summary, "\n", list.get(i));
            }

            toBeBound.bind(summary);
         } else {
            toBeBound.set("");
         }
      });
   }

   private boolean isAnyInputInvalid(boolean transferPermissionGranted, List<StringExpression> issues, boolean transferStepFocused) {
      if (!this.getStepProperty(ProductionStepProperty.ProductionStep.CONFIGURATION).isInputValid()
         || !this.getStepProperty(ProductionStepProperty.ProductionStep.ARTICLE_NUMBER).isInputValid()
         || !this.getStepProperty(ProductionStepProperty.ProductionStep.BIKE_ID).isInputValid()
         || !this.getStepProperty(ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY).isInputValid()
         || !this.getStepProperty(ProductionStepProperty.ProductionStep.NOTES).isInputValid()
         || !this.getStepProperty(ProductionStepProperty.ProductionStep.BLE).isInputValid()
         || !this.getStepProperty(ProductionStepProperty.ProductionStep.ABS).isInputValid()) {
         if (transferStepFocused) {
            issues.add(this.translation.errorIncompleteData());
         }

         transferPermissionGranted = false;
      }

      return transferPermissionGranted;
   }

   public ProductionStepProperty getStepProperty(ProductionStepProperty.ProductionStep step) {
      for (ProductionStepProperty stepProperty : this.stepPropertyList) {
         if (stepProperty.getStep() == step) {
            return stepProperty;
         }
      }

      throw new IllegalArgumentException("Unsupported ProductionStep " + step);
   }

   private int getStepIndex(ProductionStepProperty.ProductionStep step) {
      return switch (step) {
         case CONFIGURATION, ARTICLE_NUMBER, BIKE_ID, BLE, ABS, TRANSFER -> step.getDefaultIndex();
         case BATTERY_LOCK_KEY, NOTES -> this.getStepIndexFromSettings(step);
         default -> throw new IllegalArgumentException("Unsupported ProductionStep " + step);
      };
   }

   private int getStepIndexFromSettings(ProductionStepProperty.ProductionStep step) {
      String orderString = this.settings.get(Setting.ProductionStepOrder);
      if (StringUtils.isEmpty(orderString)) {
         return step.getDefaultIndex();
      }

      String[] order = orderString.split(",");
      if (step != ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY && step != ProductionStepProperty.ProductionStep.NOTES) {
         return step.getDefaultIndex();
      }

      int index = ArrayUtils.indexOf(order, step.name());
      return index >= 0 && index <= 1 ? index + 3 : step.getDefaultIndex();
   }

   public StringBinding getCsvLocationStringBinding() {
      if (this.csvLocationStringBinding == null) {
         this.csvLocationStringBinding = Bindings.createStringBinding(
            () -> MessageFormat.format(this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtCsvLocation().get(), this.locationCsvFile.get()),
            this.locationCsvFile,
            this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtCsvLocation()
         );
      }

      return this.csvLocationStringBinding;
   }

   public StringBinding getCsvFileNotFoundStringBinding() {
      if (this.csvFileNotFoundStringBinding == null) {
         this.csvFileNotFoundStringBinding = Bindings.createStringBinding(
            () -> this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtCsvFileNotFound().concat(System.lineSeparator()).get(),
            this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtCsvFileNotFound()
         );
      }

      return this.csvFileNotFoundStringBinding;
   }

   public StringBinding getCsvNotValidStringBinding() {
      if (this.csvNotValidStringBinding == null) {
         this.csvNotValidStringBinding = Bindings.createStringBinding(
            () -> this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtCsvFileInvalid().concat(System.lineSeparator()).get(),
            this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtCsvFileInvalid()
         );
      }

      return this.csvNotValidStringBinding;
   }

   public StringBinding getCsvLastValidEntryStringBinding() {
      if (this.csvLastValidEntryStringBinding == null) {
         this.csvLastValidEntryStringBinding = Bindings.createStringBinding(
            () -> MessageFormat.format(
                  this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtLastValidOemBikeModelId().get(),
                  this.productionArticleNumberToConfigurationMapping.lastValidOEMArticleNoProperty().get()
               )
               .concat(System.lineSeparator()),
            this.productionArticleNumberToConfigurationMapping.lastValidOEMArticleNoProperty(),
            this.productionOemBikeModelIdToConfigurationMappingErrorTexts.txtLastValidOemBikeModelId()
         );
      }

      return this.csvLastValidEntryStringBinding;
   }

   public StringBinding getCheckSubsequentEntriesStringBinding() {
      return this.getProductionArticleNumberToConfigurationMappingErrorTexts().txtCheckSubsequentEntries();
   }

   public boolean isConfigureWithoutContainer() {
      return this.configurationStepViewModel.isConfigureWithoutContainer();
   }

   public void setConfigureWithoutContainer(boolean configureWithoutContainer) {
      this.configurationStepViewModel.setConfigureWithoutContainer(configureWithoutContainer);
   }

   public BooleanProperty inputDisabledProperty() {
      return this.inputDisabled;
   }

   public void setIgnoreBduConfiguration(boolean ignore) {
      ProductionStepProperty bikeIdProperty = this.getStepProperty(ProductionStepProperty.ProductionStep.BIKE_ID);
      ProductionStepProperty batteryLockKeyProperty = this.getStepProperty(ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY);
      ProductionStepProperty notesProperty = this.getStepProperty(ProductionStepProperty.ProductionStep.NOTES);
      if (this.isPopupInConfigurationBrowser() && ignore) {
         bikeIdProperty.setOptional(true);
         batteryLockKeyProperty.setOptional(true);
         notesProperty.setOptional(true);
         this.inputDisabled.set(true);
         this.focusedProductionStepProperty.set(ProductionStepProperty.ProductionStep.TRANSFER);
      } else {
         this.inputDisabled.set(false);
         bikeIdProperty.setOptional(false);
         this.configureStep(Setting.ProductionBatteryLockNumberElement, ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY);
         this.configureStep(Setting.ProductionNotesElement, ProductionStepProperty.ProductionStep.NOTES);
         if (this.getStepProperty(ProductionStepProperty.ProductionStep.ARTICLE_NUMBER).stateProperty().get()
            != ProductionStepProperty.ProductionStepState.INVISIBLE) {
            this.focusedProductionStepProperty.set(ProductionStepProperty.ProductionStep.ARTICLE_NUMBER);
         } else {
            this.focusedProductionStepProperty.set(ProductionStepProperty.ProductionStep.BIKE_ID);
         }
      }
   }

   boolean isProductionViewInSmallResolution() {
      return this.settings.get(Setting.ProductionViewSmallResolution);
   }

   public UiThreadDispatcherArgumentless getInputChangedDispatcher() {
      return this.inputChangedDispatcher;
   }

   public ProductionStepOwner asProductionStepOwner() {
      return this.productionStepOwner;
   }

   public ConfigurationStepViewModel getConfigurationStepViewModel() {
      return this.configurationStepViewModel;
   }

   public ArticleNumberStepViewModel getArticleNumberStepViewModel() {
      return this.articleNumberStepViewModel;
   }

   public BikeIdStepViewModel getBikeIdStepViewModel() {
      return this.bikeIdStepViewModel;
   }

   public StringProperty bikeIdInputTextProperty() {
      return this.bikeIdStepViewModel.bikeIdInputTextProperty();
   }

   public StringProperty articleNumberInputProperty() {
      return this.articleNumberStepViewModel.articleNumberInputProperty();
   }

   public BatteryLockStepViewModel getBatteryLockStepViewModel() {
      return this.batteryLockStepViewModel;
   }

   public StringProperty batteryLockInputTextProperty() {
      return this.batteryLockStepViewModel.batteryLockInputTextProperty();
   }

   public NotesStepViewModel getNotesStepViewModel() {
      return this.notesStepViewModel;
   }

   public BleStepViewModel getBleStepViewModel() {
      return this.bleStepViewModel;
   }

   public AbsStepViewModel getAbsStepViewModel() {
      return this.absStepViewModel;
   }

   public StringProperty notesInputTextProperty() {
      return this.notesStepViewModel.notesInputTextProperty();
   }

   public TransferStepViewModel getTransferStepViewModel() {
      return this.transferStepViewModel;
   }

   public ForceFlashMode getForceFlashMode() {
      return this.forceFlashMode.get();
   }

   public ObjectProperty<ForceFlashMode> forceFlashModeProperty() {
      return this.forceFlashMode;
   }

   @Override
   public void setForceFlashMode(@NotNull ForceFlashMode forceFlashMode) {
      this.forceFlashMode.set(forceFlashMode);
   }

   @Bundle(tag = "control", prefix = "StartTile")
   private interface ConnectingToDatabaseTexts extends TextProperties {
      StringBinding disabledReasonDatabaseIsInitializing();

      StringBinding disabledActionPleaseWait();
   }
}
