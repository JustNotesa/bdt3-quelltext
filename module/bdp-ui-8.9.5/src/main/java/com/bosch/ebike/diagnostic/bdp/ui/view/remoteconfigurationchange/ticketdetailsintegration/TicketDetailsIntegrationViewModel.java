package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegration;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Methods.BuildConfigurationContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Methods.BuildConfigurationContainerForBackup;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.WithResource;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.GetAllBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.ComponentId;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.IbdToOemPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemRejectRequestArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemToIbdPayload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemUploadConfigurationArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.OemRejectRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.Methods.OemUploadConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.CollectFilesForTransferArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.CollectFilesForTransfer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.configuration.RemoteBikeConfigurationService;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.DetailFilters;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailsSharedSystemDetailsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup.ConfigurationBrowserPopupConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.RootController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.AbsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ConfigurationDetailsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ConfigurationDetailsWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSpeedSourcesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSupportModesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitTransmissionRatioController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.GeneralOemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemDriveUnitMultiPurposePortController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemDriveUnitPowerPortsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemSystemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ProductionDataController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.LightController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.SystemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.ConfigurationComparer;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data.ProductionDataTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketinformation.RequestDetailsTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress.SubscribableProgressChain;
import com.bosch.ebike.diagnostic.service.bes3.container.util.ConfigurationUtils;
import com.google.common.base.Strings;
import com.google.common.primitives.Bytes;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.Files;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import org.apache.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TicketDetailsIntegrationViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(TicketDetailsIntegrationViewModel.class);
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_UPLOAD_CHANGES = "btnUploadChanges";
   public static final String BTN_CHOOSE_CONFIG = "btnChooseConfig";
   public static final String BTN_REJECT_REQUEST = "btnRejectRequest";
   public static final String BTN_DISCARD_CHANGES = "btnDiscardChanges";
   public static final String POPUP_REQUEST_REJECT_ERROR = "popupRequestRejectError";
   private Runnable closeCommand = () -> {};
   protected final BooleanProperty uploadButtonEnabled = new SimpleBooleanProperty(false);
   private final ListProperty<StringExpression> bikeCompatibilityErrors = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ListProperty<StringExpression> bikeCompatibilityWarnings = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final BdButtonProperty closeButton = new BdButtonProperty();
   private final BdButtonProperty uploadChangesButton = new BdButtonProperty();
   private final BdButtonProperty chooseConfigButton = new BdButtonProperty();
   private final BdButtonProperty rejectRequestButton = new BdButtonProperty();
   private final BdButtonProperty discardChangesButton = new BdButtonProperty();
   protected final RootController<ConfigurationDetails, ConfigurationDetailsWrapper> tileHolderMixin = new RootController<ConfigurationDetails, ConfigurationDetailsWrapper>(
      
   ) {
      protected ConfigurationDetailsWrapper newWrapper() {
         return new ConfigurationDetailsWrapper();
      }

      protected ConfigurationDetails newModel() {
         return new ConfigurationDetails();
      }

      @Override
      protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
         return List.of(
            TicketDetailsIntegrationViewModel.this.productionDataController,
            TicketDetailsIntegrationViewModel.this.generalOemController,
            TicketDetailsIntegrationViewModel.this.driveUnitController,
            TicketDetailsIntegrationViewModel.this.lightTileHolder,
            TicketDetailsIntegrationViewModel.this.systemTileHolder,
            TicketDetailsIntegrationViewModel.this.oemSystemController,
            TicketDetailsIntegrationViewModel.this.absController,
            TicketDetailsIntegrationViewModel.this.driveUnitSupportModesController
         );
      }

      @Override
      public void initBindings() {
         super.initBindings();
         this.getChildren().forEach(it -> {
            if (it instanceof ConfigurationDetailsController) {
               ((ConfigurationDetailsController)it).setRemoteConfigChangeVariant(true);
            }
         });
      }

      public ConfigurationDetails extractConfiguration() {
         ConfigurationDetails model = (ConfigurationDetails)super.extractConfiguration();
         ConfigurationDetails originalModel = ((ConfigurationDetailsWrapper)super.getWrapper()).getModelWrapper().get();
         if (originalModel != null) {
            model.setItemNumbers(originalModel.getItemNumbers());
         }

         model.setParentId(((ConfigurationDetailsWrapper)super.getWrapper()).parentIdProperty().getValue());
         model.setAssistModes(
            TicketDetailsIntegrationViewModel.this.driveUnitSupportModesController
               .getCompatibleAssistModes()
               .map(AssistModeData::new)
               .collect(Collectors.toSet())
         );
         if (model.getItemNumbers() == null) {
            model.setItemNumbers(new HashSet<>());
         }

         TicketDetailsIntegrationViewModel.this.generalOemController.getAddedItemNumbers().forEach(it -> model.getItemNumbers().add(it));
         TicketDetailsIntegrationViewModel.this.generalOemController
            .getRemovedItemNumbers()
            .forEach(it -> model.getItemNumbers().removeIf(item -> item.equals(it)));
         return model;
      }
   };
   private final ConfigurationDetailsController driveUnitController = new ConfigurationDetailsController() {
      @Override
      protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
         return List.of(
            TicketDetailsIntegrationViewModel.this.duPowerPortsController,
            TicketDetailsIntegrationViewModel.this.duMultiPurposePortsController,
            TicketDetailsIntegrationViewModel.this.duTransmissionRatioController,
            TicketDetailsIntegrationViewModel.this.duSpeedSourcesController
         );
      }
   };
   private final StringProperty changeRequestId = new SimpleStringProperty();
   private AbsController absController;
   private ProductionDataController productionDataController;
   private GeneralOemController generalOemController;
   private OemDriveUnitPowerPortsController duPowerPortsController;
   private OemDriveUnitMultiPurposePortController duMultiPurposePortsController;
   private DriveUnitTransmissionRatioController duTransmissionRatioController;
   private DriveUnitSpeedSourcesController duSpeedSourcesController;
   private LightController<ConfigurationDetails, ConfigurationDetailsWrapper> lightTileHolder;
   private SystemController<ConfigurationDetails, ConfigurationDetailsWrapper> systemTileHolder;
   private OemSystemController oemSystemController;
   private DriveUnitSupportModesController driveUnitSupportModesController;
   private final TicketDetailsIntegrationViewTexts textProperties;
   private final BdDetailsSharedSystemDetailsTexts sharedSystemDetailsTexts;
   @Inject
   private ConfigurationComparer configurationDetailsComparer;
   @Inject
   private ConfigurationDetailsI18n configDetailsI18n;
   @Inject
   protected ProductionConfigurationHelper productionConfigurationHelper;
   @Inject
   private RequestDetailsTileViewModel requestDetailsTileViewModel;
   @Inject
   private ProductionDataTileViewModel productionDataTileViewModel;
   @Inject
   private AbsTileViewModel absTileViewModel;
   @Inject
   private DriveUnitTileViewModel driveUnitTileViewModel;
   @Inject
   private GeneralOemTileViewModel generalOemTileViewModel;
   @Inject
   private LightTileViewModel lightTileViewModel;
   @Inject
   private SystemTileViewModel systemTileViewModel;
   @Inject
   private DriveUnitSupportModeTileViewModel driveUnitSupportModeTileViewModel;
   @Inject
   private RemoteSupportModeTileViewModel remoteSupportModeTileViewModel;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private AbsController.Factory absTileHolderFactory;
   @Inject
   private ProductionDataController.Factory productionDataControllerFactory;
   @Inject
   private OemDriveUnitPowerPortsController.Factory duPowerPortsControllerFactory;
   @Inject
   private OemDriveUnitMultiPurposePortController.Factory duMultiPurposePortsControllerFactory;
   @Inject
   private DriveUnitTransmissionRatioController.Factory duTransmissionRatioControllerFactory;
   @Inject
   private DriveUnitSpeedSourcesController.Factory duSpeedSourcesControllerFactory;
   @Inject
   protected GeneralOemController.Factory generalOemTileHolderFactory;
   @Inject
   protected LightController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper> lightTileHolderFactory;
   @Inject
   protected SystemController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper> systemTileHolderFactory;
   @Inject
   private OemSystemController.Factory oemSystemControllerFactory;
   @Inject
   protected DriveUnitSupportModesController.Factory supportModeTileHolderFactory;
   @Inject
   private Settings settings;
   protected IbdToOemPayload viewedPayload;
   private final ButtonActionTileTextProperties buttonTextProperties;
   private BdPopupControl<Boolean> uploadChangeViewPopup;

   @Inject
   public TicketDetailsIntegrationViewModel(BdPropertiesFactory propertiesFactory, Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.TICKET_DETAILS);
      this.textProperties = propertiesFactory.createTextProperties(TicketDetailsIntegrationViewTexts.class);
      this.sharedSystemDetailsTexts = propertiesFactory.createTextProperties(BdDetailsSharedSystemDetailsTexts.class);
      this.buttonTextProperties = propertiesFactory.createTextProperties(ButtonActionTileTextProperties.class);
   }

   @Override
   public void init() {
      super.init();
      this.setAbsTileViewModelInController(this.absTileViewModel);
      this.generalOemTileViewModel.isRemoteConfigChangeProperty().set(true);
      this.setGeneralOemTileViewModelInController(this.generalOemTileViewModel);
      this.setProductionDataTileViewModelInController(this.productionDataTileViewModel);
      this.setDriveUnitTileViewModel(this.driveUnitTileViewModel);
      this.setLightTileViewModelInHolder(this.lightTileViewModel);
      this.setSystemTileViewModelInHolder(this.systemTileViewModel);
      this.setSupportModeTileViewModels(this.driveUnitSupportModeTileViewModel, this.remoteSupportModeTileViewModel);
      this.tileHolderMixin.initBindings();
      this.tileHolderMixin.spRoleProperty().bind(this.generalOemTileViewModel().isServicePartnerModeProperty());
      this.configureViewModels();
      this.initButtons();
      this.bindCompatibilityIssues();
   }

   private void configureViewModels() {
      this.generalOemController.getModel().partNumberRegionVisibilityProperty().set(false);
   }

   private void initButtons() {
      this.initButtonEnableProperties();
   }

   public void onUploadButtonPressed() {
      this.showSafetyParameterConfirmationPopup(shouldContinue -> {
         if (Boolean.TRUE.equals(shouldContinue)) {
            this.uploadChangeViewPopup = this.popupProvider.getUploadChangeViewPopup(successfullyUploaded -> {
               if (Boolean.TRUE.equals(successfullyUploaded)) {
                  this.onCloseButtonClicked();
               }
            }, this.changeRequestId.get() == null ? "" : this.changeRequestId.get(), this.createConfigurationChangeList(), () -> {
               this.calculateChecksums();
               return this.startUpload();
            });
            this.uploadChangeViewPopup.show();
         }
      });
   }

   @Nullable
   private String getBduProductCode(IbdToOemPayload payload) {
      IdentificationData bduId = payload.getComponentIdentifications().get(ComponentId.BDU);
      return bduId != null ? bduId.getProductCode() : null;
   }

   private ObservableList<DataComparer.BdDetailChanged<?>> createConfigurationChangeList() {
      ConfigurationDetails originalModel = ConfigurationDetails.lift(this.viewedPayload.getBikeProductionData().getConfigurationData());
      ConfigurationDetails modifiedModel = this.extractConfiguration();
      Predicate<Detail<?>> blacklistFilter = DetailFilters.getRemoteConfigChangeBlacklistFilter();
      boolean hasMpp = Bike.hasMultiPurposePort(this.getBduProductCode(this.viewedPayload));
      Predicate<Detail<?>> powerPortFilter = DetailFilters.getRemoteConfigChangePowerPortFilter(hasMpp);
      return this.manualComparison(this.configurationDetailsComparer.compare(blacklistFilter.and(powerPortFilter), originalModel, modifiedModel), modifiedModel)
         .sorted(Comparator.comparing(detail -> detail.getOldBdDetail().keyProperty().get(), String.CASE_INSENSITIVE_ORDER));
   }

   private ObservableList<DataComparer.BdDetailChanged<?>> manualComparison(
      ObservableList<DataComparer.BdDetailChanged<?>> changes, ConfigurationDetails modifiedModel
   ) {
      String newBrandId = this.getBrandId(modifiedModel);
      String oldBrandId = this.viewedPayload.getBrandId();
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.configDetailsI18n.getTranslation().brand(), oldBrandId, newBrandId);
      String oldBatteryLockKey = this.viewedPayload.getBikeProductionData().getBatteryKeyLockNumber();
      String newBatteryLockKey = this.productionDataTileViewModel.batteryKeyLockNumberLabelTextProperty().textProperty().get();
      DataComparer.compareValuesAndAddToChangesIfDifferent(
         changes, this.configDetailsI18n.getTranslation().batteryKeyLockNumber(), oldBatteryLockKey, newBatteryLockKey
      );
      String oldBikeId = this.viewedPayload.getBikeProductionData().getBikeId();
      String newBikeId = this.productionDataTileViewModel.eBikeIdLabelTextProperty().textProperty().get();
      DataComparer.compareValuesAndAddToChangesIfDifferent(
         changes, this.productionDataTileViewModel.textProperties().eBikeIdSelectionHeading(), oldBikeId, newBikeId
      );
      String oldNote = this.viewedPayload.getBikeProductionData().getNote();
      String newNote = this.productionDataTileViewModel.oemNoteLabelTextProperty().textProperty().get();
      DataComparer.compareValuesAndAddToChangesIfDifferent(
         changes, this.productionDataTileViewModel.textProperties().oemNoteSelectionHeading(), oldNote, newNote
      );
      String oldOemBikeModelId = Strings.nullToEmpty(this.viewedPayload.getBikeProductionData().getOemBikeModelId());
      String newOemBikeModelId = Strings.nullToEmpty(this.productionDataTileViewModel.getArticleNumberValueProperty().textProperty().get());
      DataComparer.compareValuesAndAddToChangesIfDifferent(changes, this.sharedSystemDetailsTexts.bikeModelId(), oldOemBikeModelId, newOemBikeModelId);
      return changes;
   }

   private String getBrandId(ConfigurationDetails modifiedModel) {
      Long configSetId = modifiedModel.getParentId();
      if (configSetId == null) {
         return null;
      }

      Long brandId = this.getBus().read(modifiedModel.getParent().getDataPoints().getParentId());
      return brandId == null ? null : this.getBus().read(BrandKt.GetBrand(brandId).getDataPoints().getBrandId());
   }

   public ConfigurationDetails extractConfiguration() {
      return this.tileHolderMixin.extractConfiguration();
   }

   private SubscribableProgress startUpload() {
      return new SubscribableProgressChain(
         SubscribableProgress.completed(), 0.2, () -> SubscribableProgress.fromEitherFuture(this.uploadConfigurationChanges(this.viewedPayload))
      );
   }

   private static Either<ErrorResult, Pair<String, byte[]>> extractContents(Resource typeAndResource) {
      return typeAndResource.getContents(0).mapRight(r -> new Pair<>(typeAndResource.getId(), r));
   }

   private void calculateChecksums() {
      ConfigurationDetailsWrapper wrapper = this.tileHolderMixin.getWrapper();
      ConfigurationUtils.calculateChecksums(wrapper);
      this.tileHolderMixin.save();
   }

   public boolean shouldShowSafetyParameterConfirmationPopup() {
      return this.getWrapper().absBuiltInProperty().get() && this.getWrapper().getModelWrapper().isDirty();
   }

   void showSafetyParameterConfirmationPopup(Consumer<Boolean> onResult) {
      if (!this.shouldShowSafetyParameterConfirmationPopup()) {
         onResult.accept(true);
      } else {
         ConfigurationDetails tempModel = new ConfigurationDetails();
         this.getWrapper().getModelWrapper().copyValuesTo(tempModel);
         BdPopupControl<Boolean> popup = this.popupProvider.getAbsConfirmation(onResult, tempModel);
         popup.show();
      }
   }

   protected CompletableFuture<Either<ErrorResult, Unit>> uploadConfigurationChanges(IbdToOemPayload oldPayload) {
      ConfigurationData config = new ConfigurationData(this.extractConfiguration());
      ProductionDataTileViewModel pdtvm = this.productionDataTileViewModel();
      DateDDMMYYYY manufactureDate = oldPayload.getBikeProductionData().getManufactureDate();
      if (manufactureDate == null) {
         manufactureDate = Bike.getNowAsDateDDMMYYYY();
      }

      BikeProductionData bikeProductionData = new BikeProductionData(
         config,
         manufactureDate,
         pdtvm.getArticleNumberValueProperty().textProperty().get(),
         pdtvm.eBikeIdLabelTextProperty().textProperty().get(),
         pdtvm.oemNoteLabelTextProperty().textProperty().get(),
         pdtvm.batteryKeyLockNumberLabelTextProperty().textProperty().get()
      );
      Long containerId = this.getBus().read(config.getParent().getDataPoints().getProductionContainer());
      if (containerId == null) {
         LOGGER.error("Invalid container selected: id is null");
         return CompletableFuture.completedFuture(Either.left(new ErrorMessage("Invalid container selected: id is null")));
      } else {
         Either<ErrorResult, CompletableFuture<Either<ErrorResult, Unit>>> result = this.collectFilesAndCreateBackup(
               oldPayload, bikeProductionData, containerId
            )
            .mapRight(filesAndBackup -> {
               Pair<List<Resource>, List<Resource>> filesAndCcfs = (Pair<List<Resource>, List<Resource>>)filesAndBackup.getFirst();
               List<Resource> files = filesAndCcfs.getFirst();
               List<Resource> generatedCcfs = filesAndCcfs.getSecond();
               byte[] bduBackup = filesAndBackup.getSecond();
               UUID newBikeId = filesAndBackup.getThird();
               return this.doUploadConfigurationChanges(files, generatedCcfs, bduBackup, newBikeId, bikeProductionData, oldPayload);
            })
            .observeLeft(EitherUtils.log(LOGGER, "Uploading configuration change failed!"));
         return KEitherUtils.flatten(result);
      }
   }

   private CompletableFuture<Either<ErrorResult, Unit>> doUploadConfigurationChanges(
      List<Resource> files, List<Resource> generatedCcfs, byte[] bduBackup, UUID newBikeId, BikeProductionData bikeProductionData, IbdToOemPayload oldPayload
   ) {
      Either<ErrorResult, List<Pair<String, byte[]>>> filesBytesOrError = files.stream()
         .map(TicketDetailsIntegrationViewModel::extractContents)
         .collect(EitherUtils.streamCollectDirect())
         .mapRight(it -> it.collect(Collectors.toList()));
      Either<ErrorResult, List<Pair<String, byte[]>>> generatedCcfsBytesOrError = generatedCcfs.stream()
         .map(TicketDetailsIntegrationViewModel::extractContents)
         .collect(EitherUtils.streamCollectDirect())
         .mapRight(it -> it.collect(Collectors.toList()));
      Either<ErrorResult, CompletableFuture<Either<ErrorResult, Unit>>> result = filesBytesOrError.and(generatedCcfsBytesOrError)
         .mapRight(
            filesAndCcfsBytes -> {
               List<Pair<String, byte[]>> filesBytes = (List<Pair<String, byte[]>>)filesAndCcfsBytes.getFirst();
               List<Pair<String, byte[]>> generatedCcfsBytes = (List<Pair<String, byte[]>>)filesAndCcfsBytes.getSecond();
               OemToIbdPayload data = new OemToIbdPayload(
                  this.settings.get(Setting.RemoteBikeConfigurationSchemaVersion),
                  bikeProductionData,
                  filesBytes,
                  generatedCcfsBytes,
                  oldPayload.getComponentIdentifications().values().stream().toList(),
                  oldPayload.getComponentIdentifications(),
                  bduBackup,
                  oldPayload.getBrcSystemId(),
                  oldPayload.getBduSystemId(),
                  this.getBrandId(this.extractConfiguration()),
                  newBikeId
               );
               File fileToPrintJson = null;
               if (this.settings.get(Setting.DebugSaveJsonToDisk)) {
                  try {
                     fileToPrintJson = Files.createTempFile("crOemToIbd", ".json").toFile();
                  } catch (Exception e) {
                     LOGGER.warn("Error saving configuration change request oem to ibd as json to file", e);
                  }
               }

               OemUploadConfigurationArgs arg = new OemUploadConfigurationArgs(fileToPrintJson, Strings.nullToEmpty(this.changeRequestId.get()), data);
               return this.getBus().rpcAsync(OemUploadConfiguration.INSTANCE, arg);
            }
         );
      return KEitherUtils.flatten(result);
   }

   private Either<ErrorResult, Triple<? extends Pair<List<Resource>, List<Resource>>, ? extends byte[], ? extends UUID>> collectFilesAndCreateBackup(
      IbdToOemPayload oldPayload, BikeProductionData bikeProductionData, Long containerId
   ) {
      List<Pair<Component, IdentificationData>> componentIdentificationMap = oldPayload.getComponentIdentifications()
         .entrySet()
         .stream()
         .map(entry -> new Pair<>(RemoteBikeConfigurationService.componentIdToBikeComponent(entry.getKey()), entry.getValue()))
         .toList();
      if (oldPayload.getComponentIdentifications().containsKey(ComponentId.BBP2) && !oldPayload.isDualBatUpdateSupported()) {
         bikeProductionData.setBlacklistedComponentsFlash(Set.of(Components.INSTANCE.Battery(1)));
      }

      return this.getBus()
         .rpcSync(CollectFilesForTransfer.INSTANCE, new CollectFilesForTransferArgs(bikeProductionData, componentIdentificationMap))
         .and(this.getBus().rpcSync(GetProductionContainerData.INSTANCE, containerId))
         .andThen(
            firmwaresAndProdContainer -> {
               Set<? extends WithResource<? extends HasPath>> firmwares = (Set<? extends WithResource<? extends HasPath>>)firmwaresAndProdContainer.getFirst();
               ProductionContainerData productionContainer = firmwaresAndProdContainer.getSecond();
               UUID bikeId = this.getNewOrExistingBikeId(oldPayload);
               CompleteConfiguration completeConfiguration = new CompleteConfiguration(bikeProductionData, productionContainer, bikeId);
               Either<ErrorResult, Pair<List<Resource>, List<Resource>>> allFileData = this.getAllFileData(oldPayload, firmwares, completeConfiguration);
               Either<ErrorResult, byte[]> backup = this.getDuBackup(oldPayload, completeConfiguration)
                  .andThen(bduBytes -> this.getBasBackup(oldPayload, completeConfiguration).andThen(basBytes -> Either.right(Bytes.concat(bduBytes, basBytes))));
               return allFileData.and(backup, Either.right(bikeId));
            }
         );
   }

   @NotNull
   private UUID getNewOrExistingBikeId(IbdToOemPayload oldPayload) {
      UUID bduBikeId = oldPayload.getBduSystemId();
      if (bduBikeId == null
         || bduBikeId.getMostSignificantBits() == 0L && bduBikeId.getLeastSignificantBits() == 0L
         || !bduBikeId.equals(oldPayload.getBrcSystemId())) {
         bduBikeId = UUID.randomUUID();
      }

      return bduBikeId;
   }

   private Either<ErrorResult, Pair<List<Resource>, List<Resource>>> getAllFileData(
      IbdToOemPayload oldPayload, Set<? extends WithResource<? extends HasPath>> firmwares, CompleteConfiguration completeConfiguration
   ) {
      Either<ErrorResult, List<Resource>> ccfsOrError = oldPayload.getComponentIdentifications()
         .values()
         .stream()
         .filter(it -> this.componentShouldBeConfigured(completeConfiguration, it.getProductCode()))
         .map(it -> this.getBus().rpcSync(BuildConfigurationContainer.INSTANCE, new Pair<>((IdentificationData)it, completeConfiguration)))
         .collect(EitherUtils.listCollectDirect());
      return ccfsOrError.mapRight(ccfs -> new Pair<>(firmwares.stream().map(WithResource::getResource).collect(Collectors.toList()), ccfs));
   }

   private Either<ErrorResult, byte[]> getDuBackup(IbdToOemPayload oldPayload, CompleteConfiguration completeConfiguration) {
      Either<ErrorResult, IdentificationData> bduIdentificationDataOrError = Either.fromOptional(
         oldPayload.getComponentIdentifications().values().stream().filter(it -> it.getProductCode().startsWith("BDU")).findAny(),
         () -> new ErrorMessage("No BDU to configure!")
      );
      return bduIdentificationDataOrError.andThen(
         bduIdentificationData -> this.getBus()
            .rpcSync(BuildConfigurationContainerForBackup.INSTANCE, new Pair<>(bduIdentificationData, completeConfiguration))
      );
   }

   private Either<ErrorResult, byte[]> getBasBackup(IbdToOemPayload oldPayload, CompleteConfiguration completeConfiguration) {
      Optional<IdentificationData> basIdentificationData = oldPayload.getComponentIdentifications()
         .values()
         .stream()
         .filter(it -> it.getProductCode().startsWith("BAS"))
         .findAny();
      return basIdentificationData.isPresent() && Boolean.TRUE.equals(completeConfiguration.getConfiguration().getAbsBuiltIn())
         ? this.getBus().rpcSync(BuildConfigurationContainerForBackup.INSTANCE, new Pair<>(basIdentificationData.get(), completeConfiguration))
         : Either.right(new byte[0]);
   }

   private boolean componentShouldBeConfigured(CompleteConfiguration completeConfiguration, @NotNull String productCode) {
      return productCode.startsWith("BDU")
         || productCode.startsWith("BRC")
         || productCode.startsWith("BAS")
            && Boolean.TRUE.equals(completeConfiguration.getConfiguration().getAbsBuiltIn())
            && !this.settings.get(Setting.AbsSkipCcfTransfer);
   }

   private void initButtonEnableProperties() {
      this.uploadButtonEnabled.bind(this.tileHolderMixin.isValidBinding().and(this.bikeCompatibilityErrors.emptyProperty()));
      this.closeButton.setId("btnClose");
      this.closeButton.setIcon(BdIcon.CLOSE);
      this.closeButton.setType(ButtonType.TERTIARY);
      this.closeButton.setOnAction(e -> this.onCloseButtonClicked());
      this.closeButton.setBackgroundType(BdBackgroundType.SECONDARY);
      this.uploadChangesButton.setId("btnUploadChanges");
      this.uploadChangesButton.setType(ButtonType.TERTIARY);
      this.uploadChangesButton.labelTextProperty().bind(this.getButtonTextProperties().updateChanges());
      this.uploadChangesButton.setIcon(BdIcon.CLOUD_UPLOAD);
      this.uploadChangesButton.disableProperty().bind(this.uploadButtonEnabledProperty().not());
      this.uploadChangesButton.setOnAction(event -> this.onUploadButtonPressed());
      this.chooseConfigButton.setId("btnChooseConfig");
      this.chooseConfigButton.setType(ButtonType.TERTIARY);
      this.chooseConfigButton.labelTextProperty().bind(this.getButtonTextProperties().chooseConfig());
      this.chooseConfigButton.setIcon(BdIcon.FOLDER_OPEN);
      this.chooseConfigButton.setOnAction(event -> this.onChooseConfigPressed());
      this.rejectRequestButton.setId("btnRejectRequest");
      this.rejectRequestButton.setType(ButtonType.TERTIARY);
      this.rejectRequestButton.labelTextProperty().bind(this.getButtonTextProperties().rejectRequest());
      this.rejectRequestButton.setIcon(BdIcon.THUMB_DOWN);
      this.rejectRequestButton.setOnAction(event -> this.onRejectChangePressed());
      this.discardChangesButton.setId("btnDiscardChanges");
      this.discardChangesButton.setType(ButtonType.TERTIARY);
      this.discardChangesButton.labelTextProperty().bind(this.getButtonTextProperties().discardChanges());
      this.discardChangesButton.setIcon(BdIcon.DELETE);
      this.discardChangesButton.setOnAction(event -> this.onCloseButtonClicked());
   }

   public void onChooseConfigPressed() {
      BdPopupControl<ProductionConfiguration> popup = this.popupProvider
         .getConfigurationBrowser(
            this::loadExistingConfiguration,
            new ConfigurationBrowserPopupConfiguration.RemoteConfigChange(
               this.getComponentDataMap(), this.viewedPayload.getBikeProductionData().getConfigurationData()
            )
         );
      popup.show();
   }

   public void onRejectChangePressed() {
      BdPopupControl<String> popup = this.popupProvider.getRejectChangePopup(msg -> {
         if (msg != null) {
            this.getBus().rpcSync(OemRejectRequest.INSTANCE, new OemRejectRequestArgs(this.changeRequestId.get(), msg)).handle(e -> {
               EitherUtils.log(LOGGER, e, "Error rejecting change request");
               this.popupProvider.getModuleError("popupRequestRejectError", this.textProperties().requestRejectErrorMessage()).show();
            }, success -> this.onCloseButtonClicked());
         }
      });
      popup.show();
   }

   public void loadExistingConfiguration(ProductionConfiguration productionConfiguration) {
      if (productionConfiguration != null) {
         this.tileHolderMixin.setProductionContainer(null);
         this.tileHolderMixin.getWrapper().getModelWrapper().set(new ConfigurationDetails());
         this.tileHolderMixin.getWrapper().getModelWrapper().set(productionConfiguration.getDetails());
         this.tileHolderMixin.setProductionContainer(this.getProductionContainerData(productionConfiguration.getDetails()));
         this.productionDataController
            .updateArticleNumberList(productionConfiguration.getDetails().itemNumberProperty().stream().map(ItemNumber::getValue).toList());
      }
   }

   ProductionContainerData getProductionContainerData(ConfigurationData forConfig) {
      ConfigurationSet configSet = forConfig.getParent();
      if (configSet == null) {
         return null;
      }

      Long productionContainerId = this.getBus().read(configSet.getDataPoints().getProductionContainer());
      return productionContainerId == null
         ? null
         : this.getBus()
            .rpcSync(GetProductionContainerData.INSTANCE, productionContainerId)
            .observeLeft(EitherUtils.log(LOGGER, "Error getting production container data"))
            .orElse(null);
   }

   public void onCloseButtonClicked() {
      this.closeCommand.run();
   }

   public void setCloseCommand(Runnable action) {
      this.closeCommand = action;
   }

   public void setModel(IbdToOemPayload payload) {
      this.viewedPayload = payload;
      BikeProductionData data = payload.getBikeProductionData();
      ConfigurationDetails config = ConfigurationDetails.lift(data.getConfigurationData());
      this.tileHolderMixin.getWrapper().getModelWrapper().set(config);
      this.tileHolderMixin.liveProductCodeProperty().set(this.getBduProductCode(payload));
      this.productionDataController.setProductionData(data);
      String brandId = payload.getBrandId();
      this.getBus()
         .rpcSync(GetAllBrands.INSTANCE)
         .handle(
            EitherUtils.log(LOGGER, "Error fetching brands", Level.WARN),
            brands -> brands.filter(brand -> Objects.equals(brandId, this.getBus().read(brand.getDataPoints().getBrandId())))
               .findAny()
               .ifPresent(brand -> this.generalOemController.getModel().getBrandDropDownProperty().valueProperty().set(brand))
         );
   }

   public TicketDetailsIntegrationViewTexts textProperties() {
      return this.textProperties;
   }

   public StringProperty changeRequestIdProperty() {
      return this.changeRequestId;
   }

   public RequestDetailsTileViewModel requestDetailsTileViewModel() {
      return this.requestDetailsTileViewModel;
   }

   public ProductionDataTileViewModel productionDataTileViewModel() {
      return this.productionDataController.getModel();
   }

   public AbsTileViewModel absTileViewModel() {
      return this.absController.getModel();
   }

   public ConfigurationDetailsWrapper getWrapper() {
      return this.tileHolderMixin.getWrapper();
   }

   public GeneralOemTileViewModel generalOemTileViewModel() {
      return this.generalOemController.getModel();
   }

   public DriveUnitTileViewModel driveUnitTileViewModel() {
      return this.duPowerPortsController.getModel();
   }

   public SystemTileViewModel systemTileViewModel() {
      return this.systemTileHolder.getModel();
   }

   public LightTileViewModel lightTileViewModel() {
      return this.lightTileHolder.getModel();
   }

   public DriveUnitSupportModeTileViewModel eBikeSupportModeTileViewModel() {
      return this.driveUnitSupportModesController.getModel();
   }

   public RemoteSupportModeTileViewModel remoteSupportModeTileViewModel() {
      return this.driveUnitSupportModesController.getBrcSupportModeController().getModel();
   }

   public ProductionContainerData getProductionContainer() {
      return this.tileHolderMixin.getProductionContainer();
   }

   public ObjectProperty<ProductionContainerData> productionContainerProperty() {
      return this.tileHolderMixin.productionContainerProperty();
   }

   public void setProductionContainer(ProductionContainerData productionContainer) {
      this.tileHolderMixin.setProductionContainer(productionContainer);
   }

   public void setGeneralOemTileViewModelInController(GeneralOemTileViewModel viewModel) {
      this.generalOemController = this.generalOemTileHolderFactory.get(viewModel);
   }

   public void setProductionDataTileViewModelInController(ProductionDataTileViewModel viewModel) {
      this.productionDataController = this.productionDataControllerFactory.get(viewModel);
   }

   public void setDriveUnitTileViewModel(DriveUnitTileViewModel viewModel) {
      this.duPowerPortsController = this.duPowerPortsControllerFactory.get(viewModel);
      this.duMultiPurposePortsController = this.duMultiPurposePortsControllerFactory.get(viewModel);
      this.duSpeedSourcesController = this.duSpeedSourcesControllerFactory.get(viewModel);
      this.duTransmissionRatioController = this.duTransmissionRatioControllerFactory.get(viewModel);
   }

   public void setLightTileViewModelInHolder(LightTileViewModel viewModel) {
      this.lightTileHolder = this.lightTileHolderFactory.get(viewModel);
   }

   public void setAbsTileViewModelInController(AbsTileViewModel viewModel) {
      this.absController = this.absTileHolderFactory.get(viewModel);
   }

   public void setSystemTileViewModelInHolder(SystemTileViewModel viewModel) {
      this.systemTileHolder = this.systemTileHolderFactory.get(viewModel);
      this.oemSystemController = this.oemSystemControllerFactory.get(viewModel);
   }

   public void setSupportModeTileViewModels(DriveUnitSupportModeTileViewModel eBikeModel, RemoteSupportModeTileViewModel remoteModel) {
      this.driveUnitSupportModesController = this.supportModeTileHolderFactory.get(eBikeModel, remoteModel);
   }

   public DriveUnitSupportModesController supportModeTileHolder() {
      return this.driveUnitSupportModesController;
   }

   public ButtonActionTileTextProperties getButtonTextProperties() {
      return this.buttonTextProperties;
   }

   public boolean isUploadButtonEnabled() {
      return this.uploadButtonEnabled.get();
   }

   public BooleanProperty uploadButtonEnabledProperty() {
      return this.uploadButtonEnabled;
   }

   @Nullable
   private String getCurrentlyConfiguredBrandId() {
      Brand selectedBrand = this.generalOemTileViewModel().getBrandDropDownProperty().valueProperty().get();
      return selectedBrand == null ? null : this.getBus().read(selectedBrand.getDataPoints().getBrandId());
   }

   @Nullable
   private String getCurrentlyConfiguredBrandName() {
      Brand selectedBrand = this.generalOemTileViewModel().getBrandDropDownProperty().valueProperty().get();
      return selectedBrand == null ? null : this.getBus().read(selectedBrand.getDataPoints().getName());
   }

   private void bindCompatibilityIssues() {
      ConfigurationDetailsWrapper wrapper = this.tileHolderMixin.getWrapper();
      BooleanBinding configIsValid = this.tileHolderMixin.isValidBinding();
      InvalidationListener calculateIssues = it -> {
         if (configIsValid.get()) {
            ProductionConfiguration targetConfiguration = new ProductionConfiguration(this.extractConfiguration());
            Map<Component, IdentificationData> componentDatas = this.getComponentDataMap();
            ConfigurationData originalConfiguration = this.viewedPayload.getBikeProductionData().getConfigurationData();
            this.productionConfigurationHelper
               .evaluateContainerCompatibility(originalConfiguration, targetConfiguration, componentDatas != null, false, componentDatas);
            this.bikeCompatibilityErrors
               .setAll(
                  targetConfiguration.getContainerCompatibilityIssues()
                     .stream()
                     .filter(i -> i.getSeverity() == CompatibilityIssue.Severity.ERROR)
                     .map(CompatibilityIssue::contentProperty)
                     .toList()
               );
            this.bikeCompatibilityWarnings
               .setAll(
                  targetConfiguration.getContainerCompatibilityIssues()
                     .stream()
                     .filter(i -> i.getSeverity() != CompatibilityIssue.Severity.ERROR)
                     .map(CompatibilityIssue::contentProperty)
                     .toList()
               );
            String oldBrandId = this.viewedPayload.getBrandId();
            String newBrandId = this.getCurrentlyConfiguredBrandId();
            String oldBrandName = this.viewedPayload.getBrandName();
            String newBrandName = this.getCurrentlyConfiguredBrandName();
            if (!Objects.equals(oldBrandId, newBrandId)) {
               if (!Strings.isNullOrEmpty(oldBrandName) && !Strings.isNullOrEmpty(newBrandName)) {
                  this.bikeCompatibilityWarnings.add(BindingUtils.format(this.textProperties.warningBrandChanged(), oldBrandName, newBrandName));
               } else {
                  this.bikeCompatibilityWarnings.add(BindingUtils.format(this.textProperties.warningBrandChanged(), oldBrandId, newBrandId));
               }
            }
         } else {
            this.bikeCompatibilityErrors.clear();
            this.bikeCompatibilityWarnings.clear();
         }
      };
      List.of(
            wrapper.parentIdProperty(),
            wrapper.productApplicationIdProperty(),
            wrapper.gearshiftTypeIdProperty(),
            wrapper.regioSpeedIdProperty(),
            configIsValid,
            this.supportModeTileHolder().getAvailableOnBikeAssistModes()
         )
         .forEach(o -> o.addListener(calculateIssues));
   }

   @Nullable
   private Map<Component, IdentificationData> getComponentDataMap() {
      return this.viewedPayload == null
         ? null
         : this.viewedPayload
            .getComponentIdentifications()
            .entrySet()
            .stream()
            .map(entry -> new Pair<>(RemoteBikeConfigurationService.componentIdToBikeComponent(entry.getKey()), entry.getValue()))
            .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
   }

   public ObservableList<StringExpression> getBikeCompatibilityErrors() {
      return this.bikeCompatibilityErrors.get();
   }

   public ListProperty<StringExpression> bikeCompatibilityErrorsProperty() {
      return this.bikeCompatibilityErrors;
   }

   public ObservableList<StringExpression> getBikeCompatibilityWarnings() {
      return this.bikeCompatibilityWarnings.get();
   }

   public ListProperty<StringExpression> bikeCompatibilityWarningsProperty() {
      return this.bikeCompatibilityWarnings;
   }

   public BdButtonProperty getCloseButton() {
      return this.closeButton;
   }

   public BdButtonProperty getUploadChangesButton() {
      return this.uploadChangesButton;
   }

   public BdButtonProperty getChooseConfigButton() {
      return this.chooseConfigButton;
   }

   public BdButtonProperty getRejectRequestButton() {
      return this.rejectRequestButton;
   }

   public BdButtonProperty getDiscardChangesButton() {
      return this.discardChangesButton;
   }
}
