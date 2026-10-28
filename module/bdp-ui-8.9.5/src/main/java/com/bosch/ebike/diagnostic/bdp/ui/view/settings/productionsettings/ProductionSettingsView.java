package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdTilesPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.sequence.ProductionSettingsSequenceView;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.sequence.ProductionSettingsSequenceViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.io.File;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionSettingsView extends BdView<ProductionSettingsViewModel> {
   public static final String TXT_TOO_LONG_TOOLTIP = "txtTooLongTooltip";
   public static final String TXT_HAS_INVALID_CHARACTERS_TOOLTIP = "textHasInvalidCharactersTooltip";
   public static final String LST_PRODUCTION_SETTINGS_VIEW = "lstProductionSettingsView";
   public static final String TXT_PANEL_TITLE = "txtPanelTitle";
   public static final String SUB_PANE_GRID = "subpaneGrid";
   public static final String LST_GENERAL_SETTINGS = "lstGeneralSettings";
   public static final String TXT_GENERAL_SETTINGS_TITLE = "txtGeneralSettingsTitle";
   public static final String TXT_GENERAL_SETTINGS_PRODUCTION_LINE_LABEL = "txtGeneralSettingsProductionLineLabel";
   public static final String TXT_GENERAL_SETTINGS_INFO = "txtGeneralSettingsInfo";
   public static final String SW_GENERAL_SETTINGS_PRODURCTION_ON_START = "swGeneralSettingsProductionOnStart";
   public static final String SW_GENERAL_SETTINGS_PRODUCTION_START_CENTER = "swGeneralSettingsProductionStartCenter";
   public static final String LST_CONFIGURATION_SETTINGS = "lstConfigurationSettings";
   public static final String TXT_CONFIGURATION_SETTINGS_TITLE = "txtConfigurationSettingsTitle";
   public static final String SW_CONFIGURATION_SETTINGS_SEARCH_BY_ARTICLE_NUMBER = "swConfigurationSettingsSearchByArticleNumber";
   public static final String RBTN_CONFIGURATION_SETTINGS_SEARCH_IN_DATABASE = "rbtnConfigurationSettingsSearchInDatabase";
   public static final String RBTN_CONFIGURATION_SETTINGS_SEARCH_IN_EXCEL = "rbtnConfigurationSettingsSearchInExcel";
   public static final String TXT_CONFIGURATION_SETTINGS_LOCATION_LABEL = "txtConfigurationSettingsLocationLabel";
   public static final String SW_CONFIGURATION_SETTINGS_SERIAL = "swConfigurationSettingsSerial";
   public static final String LST_LOG_SETTINGS = "lstLogSettings";
   public static final String TXT_LOG_SETTINGS_TITLE = "txtLogSettingsTitle";
   public static final String TXT_LOG_SETTINGS_LOCATION_LABEL = "txtLogSettingsLocationLabel";
   public static final String BTN_SETTINGS_OPEN_LOCATION_CONTAINER = "btnSettingsOpenLocationContainer";
   public static final String LST_SAVE_LOG_IN_CLOUD_OPTION = "lstSaveLogInCloudOption";
   public static final String SW_LOG_SETTINGS_SAVE_LOG_CLOUD = "swLogSettingsSaveLogCloud";
   public static final String PAN_LAST_LOG_IN_CLOUD_SECTION = "panLastLogInCloudSection";
   public static final String TXT_LATEST_TIME_STAMP = "txtLatestTimeStamp";
   public static final String TXT_LATEST_LOG_TIME_STAMP = "txtLatestLogTimeStamp";
   public static final String TXT_SUCCESSFUL_LOG = "txtSuccessfulLog";
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionSettingsView.class);
   private final BdLabel textTooLongTooltip = new BdLabel("");
   private final BdLabel textHasInvalidCharactersTooltip = new BdLabel("");
   private final BdText csvNotReadable = new BdText();
   private final VBox csvFileCorruptTooltipVBox = new VBox();
   private final BdText csvFileInvalid = new BdText();
   private final BdText csvLastValidEntry = new BdText();
   private final BdText csvCheckSubsequentEntries = new BdText();
   private final ToggleGroup searchSourceSelection = new ToggleGroup();
   @Inject
   private Settings settings;
   @FXML
   protected Node lstProductionSettingsView;
   @FXML
   private BdText txtPanelTitle;
   @FXML
   private BdTilesPane subpaneGrid;
   @FXML
   private BdText txtGeneralSettingsTitle;
   @FXML
   private BdLabelText txtGeneralSettingsProductionLineLabel;
   @FXML
   private BdText txtGeneralSettingsInfo;
   @FXML
   private BdSwitch swGeneralSettingsProductionOnStart;
   @FXML
   private BdSwitch swGeneralSettingsProductionStartCenter;
   @FXML
   private BdText txtShortenedFlashingTitle;
   @FXML
   private BdLabel txtShortenedFlashingInfo;
   @FXML
   private BdSwitch swShortenedFlashing;
   @FXML
   private BdText txtConfigurationSettingsTitle;
   @FXML
   private BdSwitch swConfigurationSettingsSearchByArticleNumber;
   @FXML
   private VBox configurationSettingsSearchByArticleNumberOptionsBox;
   @FXML
   private BdRadioButton rbtnConfigurationSettingsSearchInDatabase;
   @FXML
   private BdRadioButton rbtnConfigurationSettingsSearchInExcel;
   @FXML
   private BdLabelText txtConfigurationSettingsLocationLabel;
   @FXML
   private BdSwitch swConfigurationSettingsSerial;
   @FXML
   private BdText txtLogSettingsTitle;
   @FXML
   private BdLabelText txtLogSettingsLocationLabel;
   @FXML
   private BdButton btnSettingsOpenLocationContainer;
   @FXML
   private BdText txtLatestTimeStamp;
   @FXML
   private BdText txtSuccessfulLog;
   @FXML
   private BdText txtLatestLogTimeStamp;
   @FXML
   private BdSwitch swLogSettingsSaveLogCloud;
   @FXML
   private VBox lstGeneralSettings;
   @FXML
   private VBox lstShortenedFlashing;
   @FXML
   private VBox lstConfigurationSettings;
   @FXML
   private VBox lstSaveLogInCloudOption;
   @FXML
   private HBox panLastLogInCloudSection;
   @FXML
   VBox lstAbsWssTestSettings;
   @FXML
   BdText txtAbsWssTestSettingsTitle;
   @FXML
   BdLabel txtAbsWssTestInProduction;
   @FXML
   BdSwitch swAbsWssTestInProductionForFrontWheel;
   @FXML
   BdSwitch swAbsWssTestInProductionForRearWheel;
   @FXML
   BdSwitch swAbsWssTestInProductionAllowProgrammingIfFailed;
   private FileChooserFactory fileChooserFactory;
   @Inject
   private DirectoryChooser directoryChooser;

   @Override
   public void doInitialize() {
      this.txtPanelTitle.textProperty().bind(this.viewModel.panelTitle());
      this.fileChooserFactory = FileChooserFactory.createFactory(false);
      this.fileChooserFactory.setExtensionFilters(List.of(new ExtensionFilter("CSV file (*.csv)", "*.csv")));
      this.initializeGeneralSettingsSubpanel();
      this.initializeShortenedFlashingSettingsSubpanel();
      this.initializeProductionSettingsSubpanel();
      this.initializeLoggingSettingsSubpanel();
      this.initializeSequenceOrderSubpanel();
      this.initializeAbsWssTestSubpanel();
      this.bindErrorTooltip();
      this.txtLatestTimeStamp.textProperty().bind(this.viewModel.getProperties().latestTimeStampText());
      this.txtSuccessfulLog.textProperty().bind(this.viewModel.getProperties().loggingStateComplete());
      this.txtSuccessfulLog.visibleProperty().bind(this.getViewModel().loggingStateCompleteProperty());
      this.txtSuccessfulLog.managedProperty().bind(this.getViewModel().loggingStateCompleteProperty());
      this.txtLatestLogTimeStamp.textProperty().bind(this.viewModel.latestLogTimeStampProperty());
      this.btnSettingsOpenLocationContainer.setOnAction(e -> this.viewModel.openLogLocation().execute());
      this.lstProductionSettingsView.visibleProperty().bind(this.viewModel.visibleProperty());
      this.lstProductionSettingsView.managedProperty().bind(this.viewModel.visibleProperty());
   }

   private void initializeRadioButtons() {
      this.viewModel.configurationsSourceToggleGroupProperty().setValue(this.searchSourceSelection);
      this.viewModel.searchInDatabaseProperty().assign(this.rbtnConfigurationSettingsSearchInDatabase);
      this.viewModel.searchInExcelFileProperty().assign(this.rbtnConfigurationSettingsSearchInExcel);
   }

   private void bindErrorTooltip() {
      this.textTooLongTooltip.setId("txtTooLongTooltip");
      this.textTooLongTooltip.textProperty().bind(this.viewModel.getProperties().productionLineNameTooLongText());
      this.textHasInvalidCharactersTooltip.setId("textHasInvalidCharactersTooltip");
      this.textHasInvalidCharactersTooltip.textProperty().bind(this.viewModel.getProperties().productionLineInvalidCharacters());
      ListenerHandle.<ProductionLineValidity>createReadableFor(this.viewModel.productionLineHadErrorProperty(), newVal -> {
         if (newVal == ProductionLineValidity.TOO_LONG) {
            this.viewModel.productionLineLabelProperty().setErrorContent(null);
            this.viewModel.productionLineLabelProperty().setErrorContent(this.textTooLongTooltip);
         } else if (newVal == ProductionLineValidity.INVALID_CHARACTERS) {
            this.viewModel.productionLineLabelProperty().setErrorContent(null);
            this.viewModel.productionLineLabelProperty().setErrorContent(this.textHasInvalidCharactersTooltip);
         } else {
            this.viewModel.productionLineLabelProperty().setErrorContent(null);
         }
      }).readAndSubscribe();
   }

   private void initializeGeneralSettingsSubpanel() {
      this.lstGeneralSettings.visibleProperty().bind(this.viewModel.maySeeProductionSettingsProperty());
      this.lstGeneralSettings.managedProperty().bind(this.lstGeneralSettings.visibleProperty());
      this.txtGeneralSettingsTitle.textProperty().bind(this.viewModel.generalSubpanelTitle());
      this.txtGeneralSettingsInfo.textProperty().bind(this.viewModel.generalSubpanelInfo());
      this.viewModel.productionAlwaysOnStartSwitchProperty().labelTextProperty().bind(this.viewModel.generalSubpanelAlwaysProductionStart());
      this.viewModel
         .productionModeStartCenterDiagnosticSwitchProperty()
         .labelTextProperty()
         .bind(this.viewModel.generalSubpanelEnableProductionModeStartCenter());
      this.viewModel.productionLineLabelProperty().assign(this.txtGeneralSettingsProductionLineLabel);
      this.viewModel.productionAlwaysOnStartSwitchProperty().assign(this.swGeneralSettingsProductionOnStart);
      this.viewModel.productionModeStartCenterDiagnosticSwitchProperty().assign(this.swGeneralSettingsProductionStartCenter);
   }

   private void initializeShortenedFlashingSettingsSubpanel() {
      this.lstShortenedFlashing.visibleProperty().bind(this.viewModel.maySeeProductionSettingsProperty());
      this.lstShortenedFlashing.managedProperty().bind(this.lstShortenedFlashing.visibleProperty());
      this.txtShortenedFlashingTitle.textProperty().bind(this.viewModel.shortenedFlashingTitle());
      this.txtShortenedFlashingInfo.textProperty().bind(this.viewModel.shortenedFlashingInfo());
      this.viewModel.shortenedFlashingSwitchProperty().assign(this.swShortenedFlashing);
   }

   private void initializeProductionSettingsSubpanel() {
      this.lstConfigurationSettings.visibleProperty().bind(this.viewModel.maySeeProductionSettingsProperty());
      this.lstConfigurationSettings.managedProperty().bind(this.lstConfigurationSettings.visibleProperty());
      this.txtConfigurationSettingsTitle.textProperty().bind(this.viewModel.configurationSubpanelTitle());
      this.swConfigurationSettingsSearchByArticleNumber.labelTextProperty().bind(this.viewModel.configurationSubpanelArticleMapping());
      this.viewModel.serialProductionSwitchProperty().labelTextProperty().bind(this.viewModel.configurationSubpanelKeepConfig());
      this.configurationSettingsSearchByArticleNumberOptionsBox
         .disableProperty()
         .bind(this.viewModel.searchByArticleNumberSwitchProperty().selectedProperty().not());
      this.txtConfigurationSettingsLocationLabel.disableProperty().set(true);
      this.txtConfigurationSettingsLocationLabel.getTextField().disableProperty().set(true);
      this.viewModel.searchByArticleNumberSwitchProperty().assign(this.swConfigurationSettingsSearchByArticleNumber);
      this.viewModel.saveConfigurationLocationLabelProperty().assign(this.txtConfigurationSettingsLocationLabel);
      this.viewModel.serialProductionSwitchProperty().assign(this.swConfigurationSettingsSerial);
      this.viewModel
         .saveConfigurationLocationLabelProperty()
         .setButton(
            BdIcon.FOLDER_OPEN,
            () -> {
               File logFileDirectory = this.fileChooserFactory
                  .getFileChooserInstance()
                  .showOpenDialog(this.txtConfigurationSettingsLocationLabel.getScene().getWindow());
               if (logFileDirectory != null) {
                  this.viewModel.saveConfigurationLocationLabelProperty().textProperty().set(logFileDirectory.getAbsolutePath());
                  this.viewModel.parseCsv(logFileDirectory.getAbsolutePath());
               }
            }
         );
      this.csvNotReadable.textProperty().bind(this.viewModel.getArticleNrToConfigMappingTexts().txtCsvFileNotFound());
      this.csvFileCorruptTooltipVBox.getChildren().addAll(this.csvFileInvalid, this.csvLastValidEntry, this.csvCheckSubsequentEntries);
      this.csvFileInvalid.textProperty().bind(this.viewModel.getArticleNrToConfigMappingTexts().txtCsvFileInvalid());
      this.csvLastValidEntry.textProperty().bind(this.viewModel.lastValidEntry());
      this.csvCheckSubsequentEntries.textProperty().bind(this.viewModel.getArticleNrToConfigMappingTexts().txtCheckSubsequentEntries());
      this.viewModel
         .getProductionArticleNumberToConfigurationMapping()
         .getArticleNumberToConfigurationMappingStatusProperty()
         .addListener((observable, oldValue, newValue) -> this.evaluateArticleNumberConfigMappingStatus(newValue));
      this.evaluateArticleNumberConfigMappingStatus(
         this.viewModel.getProductionArticleNumberToConfigurationMapping().getArticleNumberToConfigurationMappingStatusProperty().get()
      );
      this.initializeRadioButtons();
      this.txtConfigurationSettingsLocationLabel.disabledProperty().addListener((observable, oldValue, newValue) -> {
         if (Boolean.TRUE.equals(newValue)) {
            this.txtConfigurationSettingsLocationLabel.errorContentProperty().set(null);
         }
      });
   }

   private void evaluateArticleNumberConfigMappingStatus(ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus newValue) {
      if (!this.txtConfigurationSettingsLocationLabel.disabledProperty().get()) {
         switch (newValue) {
            case FILE_NOT_READABLE:
               this.txtConfigurationSettingsLocationLabel.errorContentProperty().set(this.csvNotReadable);
               break;
            case FILE_STRUCTURE_INVALID:
               this.txtConfigurationSettingsLocationLabel.errorContentProperty().set(this.csvFileCorruptTooltipVBox);
               break;
            case VALID:
               this.txtConfigurationSettingsLocationLabel.errorContentProperty().set(null);
         }
      }
   }

   private void initializeLoggingSettingsSubpanel() {
      this.txtLogSettingsTitle.textProperty().bind(this.viewModel.loggingSubpanelTitle());
      this.swLogSettingsSaveLogCloud.labelTextProperty().bind(this.viewModel.loggingSubpanelSaveCloud());
      this.btnSettingsOpenLocationContainer.labelTextProperty().bind(this.viewModel.loggingSubpanelOpenLocation());
      this.viewModel.saveLogLocationLabelProperty().assign(this.txtLogSettingsLocationLabel);
      this.viewModel.saveToCloudSwitchProperty().assign(this.swLogSettingsSaveLogCloud);
      this.txtLogSettingsLocationLabel.setButton(BdIcon.FOLDER_OPEN, () -> {
         this.setInitialDirectoryPath(this.txtLogSettingsLocationLabel.textProperty().get());
         File logFileDirectory = this.directoryChooser.showDialog(this.txtLogSettingsLocationLabel.getScene().getWindow());
         if (logFileDirectory != null) {
            this.viewModel.saveLogLocationLabelProperty().textProperty().set(logFileDirectory.getAbsolutePath());
         } else {
            LOGGER.info("Log file directory is null.");
         }
      });
      this.txtLogSettingsLocationLabel.getTextField().disableProperty().set(true);
      BooleanProperty showProductionDataUploadFeature = new SimpleBooleanProperty(this.settings.get(Setting.ShowProductionDataUploadFeature));
      this.lstSaveLogInCloudOption.visibleProperty().bind(this.viewModel.maySeeProductionSettingsProperty().and(showProductionDataUploadFeature));
      this.lstSaveLogInCloudOption.managedProperty().bind(this.lstSaveLogInCloudOption.visibleProperty());
      this.panLastLogInCloudSection.visibleProperty().bind(this.viewModel.maySeeProductionSettingsProperty().and(showProductionDataUploadFeature));
      this.panLastLogInCloudSection.managedProperty().bind(this.panLastLogInCloudSection.visibleProperty());
   }

   private void setInitialDirectoryPath(String path) {
      if (FileTools.validateDirectoryPath(path)) {
         this.directoryChooser.setInitialDirectory(new File(path));
      } else {
         LOGGER.error("Initial log path was not valid, correcting to documents...");
         this.setInitialDirectoryPath(this.viewModel.getDocumentsPath().toAbsolutePath().toString());
      }
   }

   private void initializeSequenceOrderSubpanel() {
      ViewTuple<ProductionSettingsSequenceView, ProductionSettingsSequenceViewModel> tuple = FluentViewLoader.<ProductionSettingsSequenceView, ProductionSettingsSequenceViewModel>fxmlView(
            ProductionSettingsSequenceView.class
         )
         .viewModel(this.viewModel.getSequenceViewModel())
         .load();
      Node view = tuple.getView();
      view.visibleProperty().bind(this.viewModel.maySeeProductionSettingsProperty());
      view.managedProperty().bind(view.visibleProperty());
      view.getStyleClass().add("bd-bg--gray-95");
      this.subpaneGrid.add(view, 1);
   }

   private void initializeAbsWssTestSubpanel() {
      this.lstAbsWssTestSettings.visibleProperty().bind(this.viewModel.absWssTestInProductionSettingsVisibleProperty());
      this.lstAbsWssTestSettings.managedProperty().bind(this.viewModel.absWssTestInProductionSettingsVisibleProperty());
      this.txtAbsWssTestSettingsTitle.textProperty().bind(this.viewModel.absWssTestTitleProperty());
      this.viewModel.absWssTestInProductionProperty().assign(this.txtAbsWssTestInProduction);
      this.viewModel.absWssTestInProductionForFrontWheelProperty().assign(this.swAbsWssTestInProductionForFrontWheel);
      this.viewModel.absWssTestInProductionForRearWheelProperty().assign(this.swAbsWssTestInProductionForRearWheel);
      this.viewModel.absWssTestInProductionAllowProgrammingIfFailedProperty().assign(this.swAbsWssTestInProductionAllowProgrammingIfFailed);
   }
}
