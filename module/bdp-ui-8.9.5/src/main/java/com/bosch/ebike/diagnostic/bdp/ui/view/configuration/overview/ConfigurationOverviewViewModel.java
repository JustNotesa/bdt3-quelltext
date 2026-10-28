package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ConfigurationDetailsWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.container.util.ConfigurationUtils;
import com.google.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationOverviewViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationOverviewViewModel.class);
   private TileOverviewViewModel tileViewModel;
   private final ConfigurationOverviewViewTexts properties;
   private final TxtProperties sharedProperties;
   private Optional<Runnable> closeCommand = Optional.empty();
   private final BdButtonProperty saveButtonProperty = new BdButtonProperty();
   private final BdButtonProperty loadFromBikeButtonProperty = new BdButtonProperty();
   private final BdButtonProperty duplicateButtonProperty = new BdButtonProperty();
   private final BdButtonProperty transferToBikeButtonProperty = new BdButtonProperty();
   private final BdButtonProperty cancelButton = new BdButtonProperty();
   private final ListProperty<StringExpression> bikeCompatibilityIssues = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ListProperty<StringExpression> bikeCompatibilityWarnings = new SimpleListProperty<>(FXCollections.observableArrayList());
   protected final BooleanProperty brcInApplication = new SimpleBooleanProperty(false);
   protected final BooleanProperty bikeConnectedAndReadOut = new SimpleBooleanProperty(false);
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected ProductionConfigurationHelper productionConfigurationHelper;
   @Inject
   protected Bus bus;
   @Inject
   protected BdPopupProvider popupProvider;
   @Inject
   private ConfigurationOverviewModel model;
   @Inject
   private Bes3BusBikeInformationService bikeInformationService;
   private ConfigurationOverviewViewModel.ConfigurationTexts configurationTexts;

   @Inject
   public ConfigurationOverviewViewModel(Bus bus, BdPropertiesFactory propertiesFactory, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.CONFIGURATION_OVERVIEW);
      this.properties = propertiesFactory.createTextProperties(ConfigurationOverviewViewTexts.class);
      this.sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      this.configurationTexts = propertiesFactory.createTextProperties(ConfigurationOverviewViewModel.ConfigurationTexts.class);
   }

   @Override
   public void init() {
      this.saveButtonProperty.labelTextProperty().bind(this.properties.buttonSave());
      this.cancelButton.labelTextProperty().bind(this.sharedProperties.cancel());
      this.cancelButton.setOnAction(e -> this.closeCommand().ifPresent(Runnable::run));
      this.duplicateButtonProperty.labelTextProperty().bind(this.properties.duplicateConfiguration());
      this.loadFromBikeButtonProperty.labelTextProperty().bind(this.properties.buttonLoadFromBike());
      this.loadFromBikeButtonProperty.disableProperty().bind(this.brcInApplication.not());
      this.loadFromBikeButtonProperty
         .setOnAction(
            e -> this.getUIExecutor()
               .execute(
                  () -> {
                     ConfigurationDetails oldDetails = this.extractConfiguration();
                     UiParticipantMixin participant = this.getParticipant();
                     synchronized (participant) {
                        participant.getBus()
                           .rpcSync(Bike.INSTANCE.getMethods().getReadOemConfigurationToExisting(), oldDetails)
                           .handle(EitherUtils.log(LOGGER), this::setConfigFromBike);
                     }
                  }
               )
         );
      this.transferToBikeButtonProperty.labelTextProperty().bind(this.properties.buttonSaveToBike());
   }

   @Override
   public void load() {
      super.load();
      this.model.startSubscriptions();
      this.getParticipant()
         .subscribeToDataPointAndReadFromUi(
            RemoteControl.INSTANCE.getDataPoints().getConnectedState(), s -> this.brcInApplication.set(s == EConnectedState.APPLICATION)
         );
      this.getParticipant().subscribeToDataPointAndReadFromUi(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), value -> {
         this.bikeConnectedAndReadOut.set(Boolean.TRUE.equals(value));
         ConfigurationDetailsWrapper wrapper = this.tileViewModel.getWrapper();
         BooleanBinding configIsValid = this.tileViewModel.getTileHolder().isValidBinding();
         this.updateBikeCompatibilityIssuesAndWarnings(wrapper, configIsValid);
      });
      if (this.tileViewModel != null) {
         this.tileViewModel.load();
      }
   }

   @Override
   public void unload() {
      if (this.tileViewModel != null) {
         this.tileViewModel.unload();
      }

      this.model.stopSubscriptions();
      super.unload();
   }

   private void showLimitedConfigurationPopup() {
      this.popupProvider.getLimitedConfigurationConfirm(limitedMode -> {
         if (Boolean.TRUE.equals(limitedMode)) {
            this.getTileViewModel().setLimitedViewActive(new LimitedViewInfo(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductCode())));
            this.getTileViewModel().setProductionContainer(null);
            this.getTileViewModel().getWrapper().getModelWrapper().reload();
         } else {
            this.getTileViewModel().getWrapper().getModelWrapper().reload();
         }
      }).show();
   }

   public TileOverviewViewModel getTileViewModel() {
      return this.tileViewModel;
   }

   public void setTileViewModel(TileOverviewViewModel tileViewModel) {
      this.tileViewModel = tileViewModel;
      tileViewModel.load();
      this.saveButtonProperty
         .disableProperty()
         .bind(
            tileViewModel.getTileHolder()
               .isValidBinding()
               .not()
               .or(tileViewModel.getWrapper().getModelWrapper().dirtyProperty().not())
               .or(tileViewModel.limitedViewActiveProperty())
         );
      this.duplicateButtonProperty
         .disableProperty()
         .bind(tileViewModel.getTileHolder().isValidBinding().not().or(tileViewModel.getWrapper().getModelWrapper().dirtyProperty()));
      this.transferToBikeButtonProperty.visibleProperty().bind(this.model.getMayTransferConfigurationToBike());
      this.transferToBikeButtonProperty.managedProperty().bind(this.transferToBikeButtonProperty.visibleProperty());
      this.transferToBikeButtonProperty.disableProperty().bind(this.getTransferToBikeShouldBeEnabled(tileViewModel).not());
      ListenerHandle.createReadableFor(this.model.isDongleConnected(), this::updateTransferButtonState).readAndSubscribe();
      Bindings.bindContent(tileViewModel.getBikeCompatibilityIssues(), this.bikeCompatibilityIssues);
      Bindings.bindContent(tileViewModel.getBikeCompatibilityWarnings(), this.bikeCompatibilityWarnings);
      this.bindCompatibilityIssuesAndWarnings(tileViewModel);
   }

   private void updateTransferButtonState(Boolean isDongleConnected) {
      if (Boolean.TRUE.equals(isDongleConnected)) {
         this.transferToBikeButtonProperty.deactivationTextProperty().unbind();
         this.transferToBikeButtonProperty.deactivationTextProperty().set(null);
      } else {
         this.transferToBikeButtonProperty.deactivationTextProperty().bind(this.configurationTexts.hintNoDongleConnected());
      }
   }

   private void bindCompatibilityIssuesAndWarnings(TileOverviewViewModel tileViewModel) {
      ConfigurationDetailsWrapper wrapper = tileViewModel.getWrapper();
      BooleanBinding configIsValid = tileViewModel.getTileHolder().isValidBinding();
      InvalidationListener calculateIssuesAndWarnings = it -> this.updateBikeCompatibilityIssuesAndWarnings(wrapper, configIsValid);
      List.of(
            wrapper.parentIdProperty(),
            wrapper.productApplicationIdProperty(),
            wrapper.gearshiftTypeIdProperty(),
            wrapper.regioSpeedIdProperty(),
            configIsValid,
            tileViewModel.getSupportModeTileHolder().getAvailableOnBikeAssistModes(),
            wrapper.getModelWrapper().dirtyProperty()
         )
         .forEach(o -> o.addListener(calculateIssuesAndWarnings));
   }

   private synchronized void updateBikeCompatibilityIssuesAndWarnings(ConfigurationDetailsWrapper wrapper, BooleanBinding configIsValid) {
      this.bikeCompatibilityIssues.clear();
      this.bikeCompatibilityWarnings.clear();
      if (!this.getTileViewModel().isLimitedViewActive() && configIsValid.get()) {
         ProductionConfiguration config = new ProductionConfiguration(this.extractConfiguration());
         boolean skipChecksumCheck = wrapper.getModelWrapper().isDirty();
         boolean skipBikeCompatibiltyCheck = !this.bikeConnectedAndReadOut.get();
         this.productionConfigurationHelper.evaluateContainerCompatibility(config, skipChecksumCheck, skipBikeCompatibiltyCheck);
         if (config.getContainerCompatibility() != ProductionConfiguration.ContainerCompatibility.BIKE_NOT_CONNECTED) {
            this.bikeCompatibilityIssues
               .addAll(
                  config.getContainerCompatibilityIssues()
                     .stream()
                     .filter(c -> c.getSeverity() == CompatibilityIssue.Severity.ERROR)
                     .map(CompatibilityIssue::contentProperty)
                     .toList()
               );
            this.bikeCompatibilityWarnings
               .addAll(
                  config.getContainerCompatibilityIssues()
                     .stream()
                     .filter(c -> c.getSeverity() != CompatibilityIssue.Severity.ERROR)
                     .map(CompatibilityIssue::contentProperty)
                     .toList()
               );
         }
      }
   }

   protected BooleanBinding getTransferToBikeShouldBeEnabled(TileOverviewViewModel tileViewModel) {
      Set<ProductionConfiguration.ContainerCompatibility> allowedCompatibilities = Set.of(
         ProductionConfiguration.ContainerCompatibility.COMPATIBLE,
         ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_WARNINGS,
         ProductionConfiguration.ContainerCompatibility.COMPATIBLE_WITH_INFOS
      );
      ConfigurationDetailsWrapper wrapper = tileViewModel.getWrapper();
      return this.brcInApplication
         .and(this.bikeConnectedAndReadOut)
         .and(tileViewModel.getTileHolder().isValidBinding())
         .and(
            Bindings.createBooleanBinding(
                  () -> {
                     ProductionConfiguration config = new ProductionConfiguration(this.extractConfiguration());
                     this.productionConfigurationHelper.evaluateContainerCompatibility(config, true);
                     ProductionConfiguration.ContainerCompatibility compatibility = config.getContainerCompatibility();
                     return compatibility != null && allowedCompatibilities.contains(compatibility);
                  },
                  this.brcInApplication,
                  this.bikeConnectedAndReadOut,
                  wrapper.parentIdProperty(),
                  wrapper.productApplicationIdProperty(),
                  wrapper.gearshiftTypeIdProperty(),
                  wrapper.regioSpeedIdProperty(),
                  tileViewModel.getSupportModeTileHolder().getAvailableOnBikeAssistModes()
               )
               .or(tileViewModel.limitedViewActiveProperty())
         );
   }

   public Optional<Runnable> closeCommand() {
      return this.closeCommand;
   }

   public void setSaveCommand(Runnable r) {
      this.saveButtonProperty.setOnAction(event -> {
         if (r != null) {
            r.run();
         }
      });
   }

   public void setCloseCommand(Runnable r) {
      this.closeCommand = Optional.of(r);
   }

   public void setDuplicateCommand(Runnable r) {
      this.duplicateButtonProperty.setOnAction(event -> {
         if (r != null) {
            r.run();
         }
      });
   }

   public void setTransferCommand(Runnable r) {
      this.transferToBikeButtonProperty.setOnAction(event -> {
         if (r != null) {
            r.run();
         }
      });
   }

   public BdButtonProperty getSaveButtonProperty() {
      return this.saveButtonProperty;
   }

   public BdButtonProperty getLoadFromBikeButtonProperty() {
      return this.loadFromBikeButtonProperty;
   }

   public BdButtonProperty getDuplicateButtonProperty() {
      return this.duplicateButtonProperty;
   }

   public BdButtonProperty getTransferToBikeButtonProperty() {
      return this.transferToBikeButtonProperty;
   }

   public boolean shouldShowSafetyParameterConfirmationPopup() {
      return this.tileViewModel.getWrapper().absBuiltInProperty().get() && this.tileViewModel.getWrapper().getModelWrapper().isDirty();
   }

   public void onSave() {
      this.tileViewModel.onSave();
   }

   public void calculateChecksums() {
      ConfigurationDetailsWrapper wrapper = this.tileViewModel.getWrapper();
      ConfigurationUtils.calculateChecksums(wrapper);
      this.onSave();
   }

   public ConfigurationDetails extractConfiguration() {
      return this.tileViewModel.getTileHolder().extractConfiguration();
   }

   public BdButtonProperty getCancelButton() {
      return this.cancelButton;
   }

   protected void setConfigFromBike(ConfigurationData c) {
      ConfigurationDetails details = ConfigurationDetails.lift(c);
      this.getTileViewModel().setConfigurationDetails(details);
      ProductionContainerData productionContainer = this.tileViewModel.getTileHolder().getProductionContainer();
      ProductionConfiguration prodConfig = new ProductionConfiguration(details);
      this.productionConfigurationHelper.evaluateContainerCompatibility(prodConfig, true);
      boolean versionsDontMatch = productionContainer == null
         || !ConfigurationBrowserModel.doVersionsMatch(this.bikeInformationService, this.bus, productionContainer.getDbId());
      boolean noBikeIdConflict = !Boolean.TRUE.equals(this.bus.read(IsIdConflictPresent.INSTANCE));
      UUID bikeIdBdu = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      UUID bikeIdBrc = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      boolean bikeUnconfigured = bikeIdBdu == null
         || bikeIdBrc == null
         || bikeIdBdu.getLeastSignificantBits() == 0L && bikeIdBdu.getMostSignificantBits() == 0L
         || bikeIdBrc.getLeastSignificantBits() == 0L && bikeIdBrc.getMostSignificantBits() == 0L;
      if ((!prodConfig.getContainerCompatibilityIssues().isEmpty() || versionsDontMatch) && noBikeIdConflict && !bikeUnconfigured) {
         this.showLimitedConfigurationPopup();
      } else {
         this.getTileViewModel().getWrapper().getModelWrapper().reload();
         this.getTileViewModel().getWrapper().makeDirty();
      }
   }

   public boolean recheckIsNameUnique() {
      boolean isUnique = this.getTileViewModel().getGeneralOemController().computeIsNameUnique();
      if (!isUnique) {
         GeneralOemTileViewModel vm = this.getTileViewModel().generalOemTileViewModel();
         String name = vm.configNameLabelTextProperty().textProperty().get();
         vm.configNameLabelTextProperty().textProperty().set(null);
         vm.configNameLabelTextProperty().textProperty().set(name);
      }

      return isUnique;
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationBrowserView")
   public interface ConfigurationTexts extends TextProperties {
      StringBinding hintNoDongleConnected();
   }
}
