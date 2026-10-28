package com.bosch.ebike.diagnostic.bdp.ui.view.production;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.dropdownpopup.BdDropdownPopup;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.ConfigurationDropdownTextField;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.abs.AbsStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.abs.AbsStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.articlenumber.ArticleNumberStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.articlenumber.ArticleNumberStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.batterylocknumber.BatteryLockStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.batterylocknumber.BatteryLockStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.bikeid.BikeIdStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.bikeid.BikeIdStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.blepairing.BleStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.blepairing.BleStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.configuration.ConfigurationStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.configuration.ConfigurationStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.notes.NotesStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.notes.NotesStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.transfer.TransferStepView;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.transfer.TransferStepViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionArticleNumberToConfigurationMapping;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ProductionView extends BdModuleView<ProductionViewModel> {
   public static final String PRODUCTION_VIEW = "pnProductionView";
   public static final String CO_LICENSE_WARNING = "coLicenseWarning";
   public static final String CO_PC_TIME_ERROR = "coPcTimeError";
   public static final String CO_ERROR = "coError";
   public static final String CO_WARNING = "coWarning";
   public static final String CO_CSV_ERROR = "coCsvError";
   public static final String MAIN_BOX = "mainBox";
   public static final String INITIAL_FOCUS_CATCHER = "initialFocusCatcher";
   public static final String CONFIGURATION_BROWSER_POPUP = "configurationBrowserPopup";
   public static final String CONFIGURATION_DETAILS_VIEW = "configurationDetailsView";
   public static final String BOX_CONFIGURATION_STEP = "boxConfigurationStep";
   public static final String TXT_CONFIGURATION_STEP_INSTRUCTION = "txtConfigurationStepInstruction";
   public static final String BOX_CONFIGURATION_DETAILS = "boxConfigurationDetails";
   public static final String TXT_CONFIGURATION_DETAILS_NAME = "txtConfigurationDetailsName";
   public static final String BOX_BATTERY_LOCK_KEY_STEP = "boxBatteryLockKeyStep";
   public static final String TXT_BATTERY_LOCK_KEY_STEP_INSTRUCTION = "txtBatteryLockKeyStepInstruction";
   public static final String TXT_BATTERY_LOCK_KEY = "txtBatteryLockKey";
   public static final String BOX_ARTICLE_NUMBER_STEP = "boxArticleNumberStep";
   public static final String DRP_ARTICLE_NUMBER = "drpArticleNumber";
   public static final String TXT_ARTICLE_NUMBER_STEP_INSTRUCTION = "txtArticleNumberStepInstruction";
   public static final String BOX_BIKE_ID_STEP = "boxBikeIdStep";
   public static final String DRP_CONFIGURATION = "drpConfiguration";
   public static final String TXT_BIKE_ID_STEP_INSTRUCTION = "txtBikeIdStepInstruction";
   public static final String TXT_BIKE_ID = "txtBikeId";
   public static final String BOX_NOTES_STEP = "boxNotesStep";
   public static final String TXT_NOTES_STEP_INSTRUCTION = "txtNotesStepInstruction";
   public static final String TXT_NOTES = "txtNotes";
   public static final String BOX_BLE_STEP = "boxBleStep";
   public static final String BOX_ABS_STEP = "boxAbsStep";
   public static final String TXT_ABS_STEP_INSTRUCTION = "txtAbsStepInstruction";
   public static final String BOX_TRANSFER_STEP = "boxTransferStep";
   public static final String TXT_TRANSFER_STEP_INSTRUCTION = "txtTransferStepInstruction";
   public static final String BTN_TRANSFER = "btnTransfer";
   @FXML
   private BdScrollPane pnProductionView;
   @FXML
   private VBox mainBox;
   @FXML
   private BdCallout coLicenseWarning;
   @FXML
   private BdCallout coPcTimeWarning;
   @FXML
   private BdCallout coError;
   @FXML
   private BdCallout coWarning;
   @FXML
   private BdCallout coCsvError;
   @FXML
   private HBox initialFocusCatcher;
   @FXML
   private BdDropdownPopup configDropDownPopup;
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private BdFluentViewLoader fxmlViewLoader;
   private BiConsumer<ProductionStepProperty.ProductionStep, ProductionStepProperty.ProductionStep> focusConsumer;
   private Node boxConfigurationStep;
   private ConfigurationStepView configurationStepView;
   private Node boxArticleNumberStep;
   private ArticleNumberStepView articleNumberStepView;
   private Node boxBikeIdStep;
   private BikeIdStepView bikeIdStepView;
   private Node boxBatteryLockStep;
   private BatteryLockStepView batteryLockStepView;
   private Node boxNotesStep;
   private NotesStepView notesStepView;
   private Node boxBleStep;
   private BleStepView bleStepView;
   private Node boxAbsStep;
   private AbsStepView absStepView;
   private Node boxTransferStep;
   private TransferStepView transferStepView;
   private StringExpression lastCalloutText;

   @Override
   protected void doInitialize() {
      this.initCallouts();
      this.initializeConfigurationStep();
      this.initArticleNumberStep();
      this.initBikeIdStep();
      this.initBatteryLockKeyStep();
      this.initNoteStep();
      this.initBleStep();
      this.initAbsStep();
      this.initTransferStep();
      this.initEventHandling();
      this.getViewModel().statusAreaVisibleProperty().set(true);
      this.pnProductionView.pseudoClassStateChanged(PseudoClass.getPseudoClass("MIN_RES"), this.viewModel.isProductionViewInSmallResolution());
      this.initialFocusCatcher.focusTraversableProperty().set(true);
      this.initialFocusCatcher.focusedProperty().addListener(this::initialFocusCatcher);
      this.initializeConfigDropDownPopup();
      this.viewModel.stepPropertyListProperty().addListener((ListChangeListener<ProductionStepProperty>)change -> this.onStepOrderChanged());
      this.onStepOrderChanged();
      this.mainBox.sceneProperty().addListener((o, ov, nv) -> {
         if (ov == null && nv != null) {
            this.focusConsumer.accept(null, this.getViewModel().focusedProductionStepProperty().get());
         }
      });
   }

   private void initializeConfigurationStep() {
      ViewTuple<ConfigurationStepView, ConfigurationStepViewModel> configurationStepViewTuple = this.fxmlViewLoader
         .load(ConfigurationStepView.class, this.viewModel.getConfigurationStepViewModel());
      this.boxConfigurationStep = configurationStepViewTuple.getView();
      this.configurationStepView = configurationStepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxConfigurationStep);
   }

   private void initializeConfigDropDownPopup() {
      ConfigurationDropdownTextField drpConfiguration = this.configurationStepView.getDrpConfiguration();
      this.configDropDownPopup.setTextFieldToOrientAgainst(drpConfiguration);
      this.configDropDownPopup.visibleProperty().bind(drpConfiguration.dropdownVisibleProperty());
      this.configDropDownPopup.getChildren().add(drpConfiguration.getDropdownActualView());
   }

   private void onStepOrderChanged() {
      this.uiExecutor.execute(this::updateProductionStepOrder);
   }

   private void evaluateArticleNumberConfigMappingStatus(ProductionArticleNumberToConfigurationMapping.ArticleNumberToConfigurationMappingStatus newValue) {
      if (this.viewModel.getProductionArticleNumberToConfigurationMapping().isConfigSourceCsvAndSearchByArticleNumberEnabledInSettings()) {
         switch (newValue) {
            case FILE_NOT_READABLE:
               this.changeCsvCalloutTextFileNotFound();
               break;
            case FILE_STRUCTURE_INVALID:
               this.changeCsvCalloutTextFileInvalid();
         }
      }
   }

   private void changeCsvCalloutTextFileInvalid() {
      StringExpression text = this.lastCalloutText = Bindings.concat(
         this.viewModel.getCsvNotValidStringBinding(),
         "\n",
         this.viewModel.getCsvLastValidEntryStringBinding(),
         "\n",
         this.viewModel.getCheckSubsequentEntriesStringBinding()
      );
      this.coCsvError.labelTextProperty().bind(text);
   }

   private void changeCsvCalloutTextFileNotFound() {
      StringExpression text = this.lastCalloutText = Bindings.concat(
         this.viewModel.getCsvFileNotFoundStringBinding(), "\n", this.viewModel.getCsvLocationStringBinding()
      );
      this.coCsvError.labelTextProperty().bind(text);
   }

   private void initCallouts() {
      this.coCsvError.managedProperty().bind(this.coCsvError.visibleProperty());
      this.viewModel.getCsvErrorCallout().assign(this.coCsvError);
      this.viewModel
         .getProductionArticleNumberToConfigurationMapping()
         .getArticleNumberToConfigurationMappingStatusProperty()
         .addListener((observable, oldValue, newValue) -> this.evaluateArticleNumberConfigMappingStatus(newValue));
      this.evaluateArticleNumberConfigMappingStatus(
         this.viewModel.getProductionArticleNumberToConfigurationMapping().getArticleNumberToConfigurationMappingStatusProperty().get()
      );
      this.viewModel.licenceReminderCalloutProperty().assign(this.coLicenseWarning);
      this.viewModel.pcTimeCalloutProperty().assign(this.coPcTimeWarning);
      this.initCallout(this.getViewModel().transferRefusalReasonTextProperty(), this.coError);
      this.initCallout(this.getViewModel().transferWarningReasonTextProperty(), this.coWarning);
   }

   private void initCallout(ReadOnlyStringProperty calloutStringProperty, BdCallout bdCallout) {
      Consumer<String> calloutTextConsumer = str -> {
         boolean showCallout = null != str && !str.isEmpty();
         bdCallout.managedProperty().set(showCallout);
         bdCallout.visibleProperty().set(showCallout);
         if (showCallout) {
            bdCallout.labelTextProperty().set(str);
         } else {
            bdCallout.labelTextProperty().set("");
         }
      };
      calloutTextConsumer.accept(calloutStringProperty.get());
      calloutStringProperty.addListener((obs, prev, curr) -> calloutTextConsumer.accept(curr));
   }

   private void initArticleNumberStep() {
      ViewTuple<ArticleNumberStepView, ArticleNumberStepViewModel> articleNumberStepViewTuple = this.fxmlViewLoader
         .load(ArticleNumberStepView.class, this.viewModel.getArticleNumberStepViewModel());
      this.boxArticleNumberStep = articleNumberStepViewTuple.getView();
      this.articleNumberStepView = articleNumberStepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxArticleNumberStep);
   }

   private void initBikeIdStep() {
      ViewTuple<BikeIdStepView, BikeIdStepViewModel> bikeIdStepViewTuple = this.fxmlViewLoader
         .load(BikeIdStepView.class, this.viewModel.getBikeIdStepViewModel());
      this.boxBikeIdStep = bikeIdStepViewTuple.getView();
      this.bikeIdStepView = bikeIdStepViewTuple.getCodeBehind();
      ListenerHandle.<Number>createReadableFor(this.bikeIdStepView.getBikeIdStepState().heightProperty(), height -> {
         Insets padding = this.configurationStepView.getConfigurationStepState().getPadding();
         double verPadding = (this.bikeIdStepView.getBikeIdStepState().getHeight() - this.bikeIdStepView.getBikeIdStepState().minHeight(-1.0)) * 0.5;
         this.configurationStepView.getConfigurationStepState().setPadding(new Insets(verPadding, padding.getRight(), verPadding, padding.getLeft()));
      }).subscribe();
      this.mainBox.getChildren().add(this.boxBikeIdStep);
   }

   private void initBatteryLockKeyStep() {
      ViewTuple<BatteryLockStepView, BatteryLockStepViewModel> batteryLockStepViewTuple = this.fxmlViewLoader
         .load(BatteryLockStepView.class, this.viewModel.getBatteryLockStepViewModel());
      this.boxBatteryLockStep = batteryLockStepViewTuple.getView();
      this.batteryLockStepView = batteryLockStepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxBatteryLockStep);
   }

   private void initNoteStep() {
      ViewTuple<NotesStepView, NotesStepViewModel> noteStepViewTuple = this.fxmlViewLoader.load(NotesStepView.class, this.viewModel.getNotesStepViewModel());
      this.boxNotesStep = noteStepViewTuple.getView();
      this.notesStepView = noteStepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxNotesStep);
   }

   private void initBleStep() {
      ViewTuple<BleStepView, BleStepViewModel> stepViewTuple = this.fxmlViewLoader.load(BleStepView.class, this.viewModel.getBleStepViewModel());
      this.boxBleStep = stepViewTuple.getView();
      this.bleStepView = stepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxBleStep);
   }

   private void initAbsStep() {
      ViewTuple<AbsStepView, AbsStepViewModel> absStepViewTuple = this.fxmlViewLoader.load(AbsStepView.class, this.viewModel.getAbsStepViewModel());
      this.boxAbsStep = absStepViewTuple.getView();
      this.absStepView = absStepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxAbsStep);
   }

   private void initTransferStep() {
      ViewTuple<TransferStepView, TransferStepViewModel> transferStepViewTuple = this.fxmlViewLoader
         .load(TransferStepView.class, this.viewModel.getTransferStepViewModel());
      this.boxTransferStep = transferStepViewTuple.getView();
      this.transferStepView = transferStepViewTuple.getCodeBehind();
      this.mainBox.getChildren().add(this.boxTransferStep);
      this.mainBox.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
         if (KeyCode.F3.equals(event.getCode())) {
            this.transferStepView.transferTrigger();
         }
      });
   }

   private void updateProductionStepOrder() {
      this.mainBox.getChildren().remove(this.boxConfigurationStep);
      this.mainBox.getChildren().remove(this.boxArticleNumberStep);
      this.mainBox.getChildren().remove(this.boxBikeIdStep);
      this.mainBox.getChildren().remove(this.boxBatteryLockStep);
      this.mainBox.getChildren().remove(this.boxNotesStep);
      this.mainBox.getChildren().remove(this.boxBleStep);
      this.mainBox.getChildren().remove(this.boxAbsStep);
      this.mainBox.getChildren().remove(this.boxTransferStep);

      for (ProductionStepProperty stepProperty : this.viewModel.stepPropertyListProperty()) {
         switch (stepProperty.getStep()) {
            case CONFIGURATION:
               this.mainBox.getChildren().add(this.boxConfigurationStep);
               break;
            case ARTICLE_NUMBER:
               this.mainBox.getChildren().add(this.boxArticleNumberStep);
               break;
            case BIKE_ID:
               this.mainBox.getChildren().add(this.boxBikeIdStep);
               break;
            case BATTERY_LOCK_KEY:
               this.mainBox.getChildren().add(this.boxBatteryLockStep);
               break;
            case NOTES:
               this.mainBox.getChildren().add(this.boxNotesStep);
               break;
            case BLE:
               this.mainBox.getChildren().add(this.boxBleStep);
               break;
            case ABS:
               this.mainBox.getChildren().add(this.boxAbsStep);
               break;
            case TRANSFER:
               this.mainBox.getChildren().add(this.boxTransferStep);
         }
      }
   }

   private void initEventHandling() {
      this.focusConsumer = (oldStep, newStep) -> {
         if (null != newStep) {
            int oldStepIndex = oldStep != null ? this.viewModel.getStepProperty(oldStep).getIndex() : -1;
            int newStepIndex = this.viewModel.getStepProperty(newStep).getIndex();
            switch (newStep) {
               case CONFIGURATION:
                  this.configurationStepView.onFocussed();
                  break;
               case ARTICLE_NUMBER:
                  this.articleNumberStepView.onFocussed();
                  break;
               case BIKE_ID:
                  this.bikeIdStepView.onFocussed();
                  break;
               case BATTERY_LOCK_KEY:
                  this.batteryLockStepView.onFocussed();
                  break;
               case NOTES:
                  this.notesStepView.onFocussed();
                  break;
               case BLE:
                  this.onBleOrAbsFocused(this.bleStepView, oldStepIndex, newStepIndex);
                  break;
               case ABS:
                  this.onBleOrAbsFocused(this.absStepView, oldStepIndex, newStepIndex);
                  break;
               case TRANSFER:
                  this.transferStepView.onFocussed();
            }
         }
      };
      this.focusConsumer.accept(null, this.getViewModel().focusedProductionStepProperty().get());
      this.getViewModel().focusedProductionStepProperty().addListener((obs, prev, curr) -> this.focusConsumer.accept(prev, curr));
   }

   private void onBleOrAbsFocused(ProductionStepView<?> view, int oldStepIndex, int newStepIndex) {
      if (oldStepIndex < newStepIndex) {
         view.onFocussed();
      } else if (oldStepIndex > newStepIndex) {
         this.viewModel.selectPreviousVisibleStep(newStepIndex);
      }
   }

   public BdText getTxtConfigurationStepInstruction() {
      return this.configurationStepView.getTxtConfigurationStepInstruction();
   }

   private void initialFocusCatcher(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
      if (Boolean.TRUE.equals(newValue)) {
         this.focusConsumer.accept(null, this.getViewModel().focusedProductionStepProperty().get());
      }
   }
}
