package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Documents;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.Methods.SetWorkerModeForNextSessionOnly;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SubSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.sequence.ProductionSettingsSequenceViewModel;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import javafx.application.HostServices;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.Property;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.ToggleGroup;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionSettingsViewModel extends SubSettingsViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionSettingsViewModel.class);
   private static final Pattern productionLineBadCharactersPattern = Pattern.compile("[\u0001-\u001f<>:\"/\\\\|?*\n\r]");
   @Inject
   private HostServices hostServices;
   @Inject
   private Settings settings;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private ProductionSettingsSequenceViewModel sequenceViewModel;
   @Inject
   private LanguageWrapper language;
   @Inject
   private ProductionArticleNumberToConfigurationMapping productionArticleNumberToConfigurationMapping;
   @Inject
   private ProductionSettingsModel productionSettingsModel;
   @InjectTexts
   private ProductionSettingsTextProperties properties;
   private Command openLogLocation;
   private final BdLabelTextProperty productionLineLabelProperty = new BdLabelTextProperty();
   private final BdSwitchProperty productionAlwaysOnStartSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty shortenedFlashingSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty productionModeStartCenterDiagnosticSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty searchByArticleNumberSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty serialProductionSwitchProperty = new BdSwitchProperty(true);
   private final BdLabelTextProperty saveConfigurationLocationLabelProperty = new BdLabelTextProperty();
   private final BdRadioButtonProperty searchInDatabaseProperty = new BdRadioButtonProperty();
   private final BdRadioButtonProperty searchInExcelFileProperty = new BdRadioButtonProperty();
   private final BdSwitchProperty saveToCloudSwitchProperty = new BdSwitchProperty(false);
   private final BdLabelTextProperty saveLogLocationLabelProperty = new BdLabelTextProperty();
   private final StringProperty latestLogTimeStampProperty = new SimpleStringProperty();
   private final BooleanProperty loggingStateCompleteProperty = new SimpleBooleanProperty(false);
   private final Property<ToggleGroup> configurationsSourceToggleGroupProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<ProductionLineValidity> productionLineHadErrorProperty = new SimpleObjectProperty<>(ProductionLineValidity.TOO_LONG);
   private BooleanBinding csvInvalidAndSearchInExcelSelectedAndSearchByArticleNumberSelected;
   private final BooleanProperty saveLogLocationLabelPropertyIsValid = new SimpleBooleanProperty(false);
   private ProductionOemBikeModelIdToConfigurationMappingErrorTexts articleNrToConfigMappingTexts;
   final BooleanProperty absWssTestInProductionSettingsVisible = new SimpleBooleanProperty(false);
   final StringProperty absWssTestTitle = new SimpleStringProperty();
   final BdLabelProperty absWssTestInProduction = new BdLabelProperty();
   final BdSwitchProperty absWssTestInProductionForFrontWheel = new BdSwitchProperty();
   final BdSwitchProperty absWssTestInProductionForRearWheel = new BdSwitchProperty();
   final BdSwitchProperty absWssTestInProductionAllowProgrammingIfFailed = new BdSwitchProperty();
   private Consumer<Long> logTimeStampListener = this::setLogTimeStamp;

   @Override
   public void init() {
      this.productionSettingsModel.startSubscriptions();
      this.csvInvalidAndSearchInExcelSelectedAndSearchByArticleNumberSelected = Bindings.createBooleanBinding(
         () -> this.searchInExcelFileProperty.selectedProperty().get()
            && !this.productionArticleNumberToConfigurationMapping.isCsvValid()
            && this.searchByArticleNumberSwitchProperty.selectedProperty().get(),
         this.productionArticleNumberToConfigurationMapping.getArticleNumberToConfigurationMappingStatusProperty(),
         this.searchInExcelFileProperty.selectedProperty(),
         this.searchByArticleNumberSwitchProperty.selectedProperty()
      );
      this.articleNrToConfigMappingTexts = this.propertiesFactory.createTextProperties(ProductionOemBikeModelIdToConfigurationMappingErrorTexts.class);
      this.initBindings();
      this.retrieveValuesFromSettings();
      this.sequenceViewModel.hasInvalidValuesProperty().addListener((obs, old, hasError) -> this.recomputeHasInvalidValues());
      this.productionLineLabelProperty.textProperty().addListener((obs, oldVal, newVal) -> this.recomputeHasInvalidValues());
      this.saveLogLocationLabelProperty.textProperty().addListener((obs, oldVal, newVal) -> this.recomputeHasInvalidValues());
      this.csvInvalidAndSearchInExcelSelectedAndSearchByArticleNumberSelected.addListener((observable, oldValue, newValue) -> this.recomputeHasInvalidValues());
      this.visibleProperty().addListener((observable, oldValue, newValue) -> this.recomputeHasInvalidValues());
      this.saveLogLocationLabelPropertyIsValid.addListener((observable, oldValue, newValue) -> this.handleSaveLogLocationLabelPropertyisValidChanged(newValue));
      this.handleSaveLogLocationLabelPropertyisValidChanged(this.saveLogLocationLabelPropertyIsValid());
      this.openLogLocation = new DelegateCommand(() -> new Action() {
         @Override
         protected void action() {
            if (ProductionSettingsViewModel.this.saveLogLocationLabelProperty.textProperty().get() != null) {
               ProductionSettingsViewModel.this.hostServices.showDocument(ProductionSettingsViewModel.this.saveLogLocationLabelProperty.textProperty().get());
            }
         }
      });
      this.shortenedFlashingSwitchProperty.labelTextProperty().bind(this.properties.shortenedFlashingUsage());
   }

   @Override
   public void load() {
      this.settings.subscribe(Setting.LatestLogStorageTimestamp, this.logTimeStampListener);
   }

   @Override
   public void unload() {
      this.getParticipant().unsubscribeAllFromDataPoint(CurrentRole.INSTANCE);
      this.settings.unsubscribe(Setting.LatestLogStorageTimestamp, this.logTimeStampListener);
   }

   public StringBinding lastValidEntry() {
      return Bindings.createStringBinding(
         () -> MessageFormat.format(
            this.articleNrToConfigMappingTexts.txtLastValidOemBikeModelId().get(),
            this.productionArticleNumberToConfigurationMapping.lastValidOEMArticleNoProperty().get()
         ),
         this.productionArticleNumberToConfigurationMapping.lastValidOEMArticleNoProperty(),
         this.language.selectedLanguageProperty()
      );
   }

   private void handleSaveLogLocationLabelPropertyisValidChanged(boolean isValid) {
      if (isValid) {
         this.saveLogLocationLabelProperty.errorTextProperty().unbind();
         this.saveLogLocationLabelProperty.errorTextProperty().set(null);
      } else {
         this.saveLogLocationLabelProperty.errorTextProperty().bind(this.properties.loggingInvalidPath());
      }
   }

   protected void recomputeHasInvalidValues() {
      boolean isEverythingValid = this.productionSettingsAreValid() && this.productionSequenceSettingsAreValid() && this.saveLogLocationLabelPropertyIsValid();
      this.hasInvalidValuesProperty()
         .setValue((!isEverythingValid || this.csvInvalidAndSearchInExcelSelectedAndSearchByArticleNumberSelected.get()) && this.isVisible());
   }

   private boolean saveLogLocationLabelPropertyIsValid() {
      this.saveLogLocationLabelPropertyIsValid
         .set(this.saveLogLocationLabelProperty.textProperty().get() != null && !this.saveLogLocationLabelProperty.textProperty().get().isBlank());
      return this.saveLogLocationLabelPropertyIsValid.get();
   }

   protected boolean productionSequenceSettingsAreValid() {
      return Boolean.FALSE.equals(this.sequenceViewModel.hasInvalidValuesProperty().getValue());
   }

   boolean productionSettingsAreValid() {
      String productionLine = this.productionLineLabelProperty.textProperty().getValue();
      if (productionLine == null) {
         this.productionLineHadErrorProperty().setValue(ProductionLineValidity.VALID);
         return true;
      } else if (productionLineBadCharactersPattern.matcher(productionLine).find()) {
         this.productionLineHadErrorProperty().setValue(ProductionLineValidity.INVALID_CHARACTERS);
         return false;
      } else {
         boolean productionLineLengthOk = this.getParticipant()
            .getBus()
            .getConstraints(DriveUnit.INSTANCE.getDataPoints().getOemManufacturingLine())
            .validate(productionLine);
         if (!productionLineLengthOk) {
            this.productionLineHadErrorProperty().setValue(ProductionLineValidity.TOO_LONG);
            return false;
         } else {
            this.productionLineHadErrorProperty().setValue(ProductionLineValidity.VALID);
            return productionLineLengthOk;
         }
      }
   }

   private void setLogTimeStamp(long epochMillis) {
      LocalDateTime epoch = Instant.ofEpochMilli(epochMillis).atZone(TimeZone.getTimeZone("CET").toZoneId()).toLocalDateTime();
      DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
      this.latestLogTimeStampProperty.setValue(dateTimeFormatter.format(epoch));
      this.loggingStateCompleteProperty.setValue(true);
   }

   ProductionSettingsTextProperties getProperties() {
      return this.properties;
   }

   private void initBindings() {
      this.productionLineLabelProperty.labelTextProperty().bind(this.properties.generalSubpanelProductionLineLabel());
      this.saveConfigurationLocationLabelProperty.labelTextProperty().bind(this.properties.configurationSubpanelCsvLocationLabel());
      this.saveLogLocationLabelProperty.labelTextProperty().bind(this.properties.configurationSubpanelCsvLocationLabel());
      this.saveConfigurationLocationLabelProperty.disableProperty().bind(this.searchInExcelFileProperty.selectedProperty().not());
      this.searchInDatabaseProperty.labelTextProperty().bind(this.properties.configurationSubpanelDatabase());
      this.searchInExcelFileProperty.labelTextProperty().bind(this.properties.configurationSubpanelExcel());
      this.searchInDatabaseProperty.toggleGroupProperty().bind(this.configurationsSourceToggleGroupProperty);
      this.searchInExcelFileProperty.toggleGroupProperty().bind(this.configurationsSourceToggleGroupProperty);
      this.searchByArticleNumberSwitchProperty.selectedProperty().addListener((observable, oldValue, newValue) -> {
         if (this.searchInExcelFileProperty.selectedProperty().get()) {
            this.parseCsv(this.saveConfigurationLocationLabelProperty.textProperty().get());
         }
      });
      this.searchInExcelFileProperty.selectedProperty().addListener((observable, oldValue, newValue) -> {
         if (Boolean.TRUE.equals(newValue)) {
            this.parseCsv(this.saveConfigurationLocationLabelProperty.textProperty().get());
         }
      });
      this.initAbsWssTestSubpanel();
   }

   private void initAbsWssTestSubpanel() {
      this.absWssTestTitle.bind(this.properties.absWssTestTitle());
      this.absWssTestInProductionSettingsVisible.bind(this.maySeeProductionSettingsProperty());
      this.absWssTestInProduction.textProperty().bind(this.properties.absWssTestInProduction());
      this.absWssTestInProductionForFrontWheel.labelTextProperty().bind(this.properties.absWssTestInProductionForFrontWheel());
      this.absWssTestInProductionForRearWheel.labelTextProperty().bind(this.properties.absWssTestInProductionForRearWheel());
      this.absWssTestInProductionAllowProgrammingIfFailed.labelTextProperty().bind(this.properties.absWssTestInProductionAllowProgrammingIfFailed());
   }

   public void parseCsv(String path) {
      this.productionArticleNumberToConfigurationMapping.parseFileFromPath(path);
   }

   private void validateCsvIfConditionsAreMet(String csvPath) {
      if (this.productionSettingsModel.getMaySeeProductionSettings().get()
         && this.productionArticleNumberToConfigurationMapping.isConfigSourceCsvAndSearchByArticleNumberEnabledInSettings()) {
         this.parseCsv(csvPath);
      }
   }

   public BdLabelTextProperty productionLineLabelProperty() {
      return this.productionLineLabelProperty;
   }

   public BdSwitchProperty productionAlwaysOnStartSwitchProperty() {
      return this.productionAlwaysOnStartSwitchProperty;
   }

   public BdSwitchProperty shortenedFlashingSwitchProperty() {
      return this.shortenedFlashingSwitchProperty;
   }

   public BdSwitchProperty productionModeStartCenterDiagnosticSwitchProperty() {
      return this.productionModeStartCenterDiagnosticSwitchProperty;
   }

   public BdSwitchProperty searchByArticleNumberSwitchProperty() {
      return this.searchByArticleNumberSwitchProperty;
   }

   public BdSwitchProperty serialProductionSwitchProperty() {
      return this.serialProductionSwitchProperty;
   }

   public BdLabelTextProperty saveConfigurationLocationLabelProperty() {
      return this.saveConfigurationLocationLabelProperty;
   }

   public BdSwitchProperty saveToCloudSwitchProperty() {
      return this.saveToCloudSwitchProperty;
   }

   public BdLabelTextProperty saveLogLocationLabelProperty() {
      return this.saveLogLocationLabelProperty;
   }

   public BdRadioButtonProperty searchInDatabaseProperty() {
      return this.searchInDatabaseProperty;
   }

   public BdRadioButtonProperty searchInExcelFileProperty() {
      return this.searchInExcelFileProperty;
   }

   public Property<ToggleGroup> configurationsSourceToggleGroupProperty() {
      return this.configurationsSourceToggleGroupProperty;
   }

   public Command openLogLocation() {
      return this.openLogLocation;
   }

   public ProductionSettingsSequenceViewModel getSequenceViewModel() {
      return this.sequenceViewModel;
   }

   public StringBinding panelTitle() {
      return this.properties.panelTitle();
   }

   public StringBinding generalSubpanelAlwaysProductionStart() {
      return this.properties.generalSubpanelAlwaysProductionStart();
   }

   public StringBinding generalSubpanelEnableProductionModeStartCenter() {
      return this.properties.generalSubpanelEnableProductionModeStartCenter();
   }

   public StringBinding generalSubpanelInfo() {
      return this.properties.generalSubpanelInfo();
   }

   public StringBinding generalSubpanelTitle() {
      return this.properties.generalSubpanelTitle();
   }

   public StringBinding shortenedFlashingInfo() {
      return this.properties.shortenedFlashingInfo();
   }

   public StringBinding shortenedFlashingTitle() {
      return this.properties.shortenedFlashingTitle();
   }

   public StringBinding shortenedFlashingUsage() {
      return this.properties.shortenedFlashingUsage();
   }

   public StringBinding configurationSubpanelTitle() {
      return this.properties.configurationSubpanelTitle();
   }

   public StringBinding configurationSubpanelArticleMapping() {
      return this.properties.configurationSubpanelOemBikeModelIdMapping();
   }

   public StringBinding configurationSubpanelKeepConfig() {
      return this.properties.configurationSubpanelKeepConfig();
   }

   public StringBinding loggingSubpanelTitle() {
      return this.properties.loggingSubpanelTitle();
   }

   public StringBinding loggingSubpanelOpenLocation() {
      return this.properties.loggingSubpanelOpenLocation();
   }

   public StringBinding loggingSubpanelSaveCloud() {
      return this.properties.loggingSubpanelSaveCloud();
   }

   @Override
   public void onSave() {
      this.getParticipant()
         .getBus()
         .rpcSync(SetWorkerModeForNextSessionOnly.INSTANCE, this.productionAlwaysOnStartSwitchProperty().selectedProperty().get())
         .handleLeft(EitherUtils.log(LOGGER, "Error saving worker mode setting"));
      this.settings.put(Setting.DiagnosticTileEnabledForWorker, this.productionModeStartCenterDiagnosticSwitchProperty().selectedProperty().get());
      this.settings.put(Setting.ProductionLocation, this.productionLineLabelProperty.textProperty().getValue());
      this.settings.put(Setting.ShortenedFlashingEnabled, this.shortenedFlashingSwitchProperty().selectedProperty().get());
      this.sequenceViewModel.onSave();
      this.settings.put(Setting.ExpandConfigurationSearchByArticleNumber, this.searchByArticleNumberSwitchProperty().selectedProperty().getValue());
      boolean useCsv = this.searchInExcelFileProperty().selectedProperty().get();
      this.settings.put(Setting.ConfigureSource, useCsv ? ConfigureSource.CSV : ConfigureSource.DATABASE);
      this.settings.put(Setting.ConfigurationDbExcelFile, this.saveConfigurationLocationLabelProperty().textProperty().get());
      this.settings.put(Setting.KeepConfigurationSelectionAfterTransfer, this.serialProductionSwitchProperty().selectedProperty().getValue());
      String path = this.saveLogLocationLabelProperty().textProperty().getValue();
      if (path == null) {
         this.settings.put(Setting.LogSaveLocation, null);
      } else {
         try {
            this.settings.put(Setting.LogSaveLocation, Path.of(path));
         } catch (InvalidPathException e) {
            LOGGER.error("Error parsing log save location path, skipping!", e);
         }
      }

      this.settings.put(Setting.AutoSaveProtocolsInCloud, this.saveToCloudSwitchProperty().selectedProperty().getValue());
      this.settings.put(Setting.AbsWssTestInProductionFront, this.absWssTestInProductionForFrontWheel.selectedProperty().get());
      this.settings.put(Setting.AbsWssTestInProductionRear, this.absWssTestInProductionForRearWheel.selectedProperty().get());
      this.settings.put(Setting.AbsWssTestInProductionAllowIfNegative, this.absWssTestInProductionAllowProgrammingIfFailed.selectedProperty().get());
   }

   @Override
   public void onCancel() {
      this.retrieveValuesFromSettings();
      this.sequenceViewModel.onCancel();
   }

   protected void retrieveValuesFromSettings() {
      this.productionAlwaysOnStartSwitchProperty().selectedProperty().set(this.settings.get(Setting.WorkerDesk));
      this.productionModeStartCenterDiagnosticSwitchProperty().selectedProperty().set(this.settings.get(Setting.DiagnosticTileEnabledForWorker));
      this.productionLineLabelProperty.textProperty().setValue(this.settings.get(Setting.ProductionLocation));
      this.shortenedFlashingSwitchProperty().selectedProperty().set(this.settings.get(Setting.ShortenedFlashingEnabled));
      this.searchByArticleNumberSwitchProperty().selectedProperty().set(this.settings.get(Setting.ExpandConfigurationSearchByArticleNumber));
      ConfigureSource configureSource = this.settings.get(Setting.ConfigureSource);
      this.saveConfigurationLocationLabelProperty().textProperty().setValue(this.settings.get(Setting.ConfigurationDbExcelFile));
      if (configureSource == ConfigureSource.CSV) {
         this.searchInExcelFileProperty().selectedProperty().set(true);
      } else {
         this.searchInDatabaseProperty().selectedProperty().set(true);
      }

      this.serialProductionSwitchProperty().selectedProperty().set(this.settings.get(Setting.KeepConfigurationSelectionAfterTransfer));
      Path path = this.settings.get(Setting.LogSaveLocation);
      this.saveLogLocationLabelProperty.textProperty().setValue(Objects.toString(path, null));
      this.saveToCloudSwitchProperty().selectedProperty().set(this.settings.get(Setting.AutoSaveProtocolsInCloud));
      this.setLogTimeStamp(this.settings.get(Setting.LatestLogStorageTimestamp));
      this.validateCsvIfConditionsAreMet(this.saveConfigurationLocationLabelProperty.textProperty().get());
      this.absWssTestInProductionForFrontWheel.selectedProperty().set(this.settings.get(Setting.AbsWssTestInProductionFront));
      this.absWssTestInProductionForRearWheel.selectedProperty().set(this.settings.get(Setting.AbsWssTestInProductionRear));
      this.absWssTestInProductionAllowProgrammingIfFailed.selectedProperty().set(this.settings.get(Setting.AbsWssTestInProductionAllowIfNegative));
      this.recomputeHasInvalidValues();
   }

   Path getDocumentsPath() {
      return this.getParticipant().getBus().rpcSync(Documents.INSTANCE).observeLeft(EitherUtils.log(LOGGER)).getRight();
   }

   public BooleanProperty loggingStateCompleteProperty() {
      return this.loggingStateCompleteProperty;
   }

   public ObjectProperty<ProductionLineValidity> productionLineHadErrorProperty() {
      return this.productionLineHadErrorProperty;
   }

   public StringProperty latestLogTimeStampProperty() {
      return this.latestLogTimeStampProperty;
   }

   public ProductionArticleNumberToConfigurationMapping getProductionArticleNumberToConfigurationMapping() {
      return this.productionArticleNumberToConfigurationMapping;
   }

   public ProductionOemBikeModelIdToConfigurationMappingErrorTexts getArticleNrToConfigMappingTexts() {
      return this.articleNrToConfigMappingTexts;
   }

   public BdSwitchProperty getSearchByArticleNumberSwitchProperty() {
      return this.searchByArticleNumberSwitchProperty;
   }

   public BdRadioButtonProperty getSearchInExcelFileProperty() {
      return this.searchInExcelFileProperty;
   }

   public BooleanBinding getCsvInvalidAndSearchInExcelSelectedAndSearchByArticleNumberSelected() {
      return this.csvInvalidAndSearchInExcelSelectedAndSearchByArticleNumberSelected;
   }

   public BooleanProperty maySeeProductionSettingsProperty() {
      return this.productionSettingsModel.getMaySeeProductionSettings();
   }

   public boolean isAbsWssTestInProductionSettingsVisible() {
      return this.absWssTestInProductionSettingsVisible.get();
   }

   public BooleanProperty absWssTestInProductionSettingsVisibleProperty() {
      return this.absWssTestInProductionSettingsVisible;
   }

   public String getAbsWssTestTitle() {
      return this.absWssTestTitle.get();
   }

   public StringProperty absWssTestTitleProperty() {
      return this.absWssTestTitle;
   }

   public BdLabelProperty absWssTestInProductionProperty() {
      return this.absWssTestInProduction;
   }

   public BdSwitchProperty absWssTestInProductionForFrontWheelProperty() {
      return this.absWssTestInProductionForFrontWheel;
   }

   public BdSwitchProperty absWssTestInProductionForRearWheelProperty() {
      return this.absWssTestInProductionForRearWheel;
   }

   public BdSwitchProperty absWssTestInProductionAllowProgrammingIfFailedProperty() {
      return this.absWssTestInProductionAllowProgrammingIfFailed;
   }
}
