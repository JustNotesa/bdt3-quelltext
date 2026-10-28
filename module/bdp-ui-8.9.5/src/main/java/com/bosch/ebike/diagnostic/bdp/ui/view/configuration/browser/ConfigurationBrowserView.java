package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdResizeNode;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerRunnable;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner.ProgressSpinnerSingleIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationEditInitialAction;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeCellActions;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FilterItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected.BikeConnectedView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.bikeconnected.BikeConnectedViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.export.ConfigurationImporterExporter;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.TableSelectionModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Orientation;
import javafx.scene.Parent;
import javafx.scene.control.MultipleSelectionModel;
import javafx.scene.control.TreeItem;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser.ExtensionFilter;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationBrowserView extends BdView<ConfigurationBrowserViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationBrowserView.class);
   private static final String UNFOCUSED = "unfocused";
   private static final String BD_BUTTON_TERTIARY = "bd-button--tertiary";
   public static final String CONFIGURATION_BROWSER_VIEW = "panConfigurationBrowser";
   public static final String TBL_CONFIGURATION = "tblConfiguration";
   public static final String TRV_CONFIGURATION = "trvConfiguration";
   public static final String CO_LICENSE_WARNING = "coLicenseWarning";
   public static final String CO_PC_TIME_ERROR = "coPcTimeError";
   public static final String BTN_SYNCHRONIZE_DATABASE = "btnSynchronizeDatabase";
   public static final String BTN_ACCEPT = "btnAccept";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_OK = "btnOk";
   public static final String BTN_NEW_CONTAINER = "btnNewContainer";
   public static final String BTN_NEW_CONFIGURATION = "btnNewConfiguration";
   public static final String BTN_IMPORT = "btnImport";
   public static final String BTN_READ_FROM_BIKE = "btnReadFromBike";
   public static final String BTN_WRITE_TO_BIKE = "btnWriteToBike";
   public static final String NAME_FILTER = "nameFilter";
   @Inject
   protected BdPopupProvider popupProvider;
   @Inject
   protected LanguageWrapper language;
   @Inject
   protected Bus bus;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   protected MilliMeterInchUnitSystemWrapper unitEnum;
   @Inject
   protected BdFormatter formatter;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   ConfigurationClipboard configurationClipboard;
   @FXML
   private StackPane panConfigurationBrowser;
   @FXML
   private BdText txtTitle;
   @FXML
   private ProgressSpinnerSingleIcon progressSpinnerSingleIcon;
   @FXML
   private BdLabelText nameFilter;
   @FXML
   private BdSwitch swCompatible;
   @FXML
   private BdText txtCompatible;
   @FXML
   private BdCallout coLicenseWarning;
   @FXML
   private BdCallout coPcTimeWarning;
   @FXML
   private BdResizeNode resizeNode;
   @FXML
   private StackPane panSeparatorVertical;
   @FXML
   protected ConfigurationTreeView trvConfiguration;
   @FXML
   private BdButton btnNewConfiguration;
   @FXML
   protected ConfigurationTableView tblConfiguration;
   @FXML
   protected BdText txtConfigsAmount;
   @FXML
   protected BdText txtSelectedConfigsAmount;
   @FXML
   private VBox mainBox;
   @Inject
   private ConfigurationImporterExporter configurationImporterExporter;
   private final BdButton btnAccept = new BdButton();
   private final BdButton btnCancel = new BdButton();
   private final BdButton btnNewContainer = new BdButton();
   private final BdButton btnImport = new BdButton();
   private final BdButton btnReadFromBike = new BdButton();
   private final BdButton btnWriteToBike = new BdButton();
   private final BdButton btnSynchronizeDatabase = new BdButton();
   private final BdTooltip progressSpinnerTooltip = new BdTooltip();
   final ObjectProperty<Object> focusOwnerProperty = new SimpleObjectProperty<>();
   private final Runnable evaluatePasteOption = () -> {
      Runnable pasteAction = null;
      boolean invalidPasteTarget = false;
      if (!this.trvConfiguration.getClipboard().isEmpty()) {
         invalidPasteTarget = true;
         if (1 == this.trvConfiguration.getSelectionModel().getSelectedItems().size()) {
            TreeItem<ConfigurationTreeItem> selectedTreeItem = this.trvConfiguration.getSelectionModel().getSelectedItems().get(0);
            if (selectedTreeItem.getValue() instanceof FolderItem) {
               invalidPasteTarget = false;
               pasteAction = () -> this.trvConfiguration.pasteClipboardContentAsyncAndShowPopup(selectedTreeItem);
            }
         }
      }

      this.tblConfiguration.setOnPasteAction(pasteAction, invalidPasteTarget);
   };

   @Override
   protected void doInitialize() {
      this.initializeCallouts();
      this.initializeFocusHandling();
      this.initResizeNode();
      this.getViewModel().nameFilterProperty().assign(this.nameFilter);
      this.initializeConfigurationTree();
      this.initializeSearchArea();
      this.initializeActionArea();
      this.initializeNewConfigurationButton();
      this.initializeTableView();
      this.initializeTableItemsAmountTextsBindings();
      this.initializeBikeConnectedBox();
      this.initializeKeyEvents();
      this.initProgressSpinner();
   }

   private void initResizeNode() {
      this.resizeNode.setResizableNode(Orientation.VERTICAL, this.panSeparatorVertical);
      this.resizeNode.maxWidthProperty().bind(this.panConfigurationBrowser.widthProperty().multiply(0.5));
      this.resizeNode.setInitialWidth(300.0);
   }

   private void initProgressSpinner() {
      this.viewModel.getProgressSpinnerProperty().assign(this.progressSpinnerSingleIcon);
      this.progressSpinnerSingleIcon.visibleProperty().bind(this.progressSpinnerSingleIcon.isSpinningProperty());
      this.progressSpinnerTooltip.textProperty().bind(this.viewModel.getTranslation().progressSpinnerTooltip());
      this.progressSpinnerTooltip.install(this.progressSpinnerSingleIcon);
   }

   private void initializeKeyEvents() {
      this.panConfigurationBrowser.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
         this.onEscapeReleased(keyEvent);
         if (this.viewModel.getBrowserMode() == ConfigurationBrowserMode.CONFIG_MANAGEMENT) {
            TreeItem<ConfigurationTreeItem> selectedItem = this.trvConfiguration.getSelectionModel().selectedItemProperty().get();
            if (selectedItem != null) {
               ConfigurationTreeCellActions cellActions = selectedItem.getValue().getCellActions();
               if (cellActions != null && cellActions.renameModeProperty().get()) {
                  return;
               }
            }

            ObservableList<ProductionConfiguration> selectedItems = this.getViewModel().selectedConfigurationsProperty().get();
            this.onControlAndCReleased(keyEvent, selectedItem, selectedItems);
            this.onControlAndXReleased(keyEvent, selectedItem, selectedItems);
            this.onControlAndVReleased(keyEvent, selectedItem);
         }
      });
   }

   private void onEscapeReleased(KeyEvent keyEvent) {
      if (KeyCode.ESCAPE == keyEvent.getCode()) {
         this.configurationClipboard.clear();
         this.trvConfiguration.refresh();
      }
   }

   private void onControlAndVReleased(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> currentTreeItem) {
      if (keyEvent.isControlDown() && KeyCode.V == keyEvent.getCode()) {
         this.pasteClipboardContentAsync(currentTreeItem);
         keyEvent.consume();
      }
   }

   private void pasteClipboardContentAsync(TreeItem<ConfigurationTreeItem> currentTreeItem) {
      this.trvConfiguration.pasteClipboardContentAsyncAndShowPopup(currentTreeItem);
   }

   private void onControlAndXReleased(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> currentTreeItem, List<ProductionConfiguration> selectedItems) {
      if (keyEvent.isControlDown() && KeyCode.X == keyEvent.getCode()) {
         if (this.focusOwnerProperty.get() == this.trvConfiguration) {
            this.cutToClipboard(currentTreeItem);
         } else {
            this.cutToClipboard(selectedItems);
         }

         keyEvent.consume();
      }
   }

   private void cutToClipboard(TreeItem<ConfigurationTreeItem> selectedItem) {
      ConfigurationTreeItem folder = selectedItem != null ? selectedItem.getValue() : null;
      if (folder instanceof FolderItem && !(folder instanceof ReleaseSetItem)) {
         this.configurationClipboard.setItem(selectedItem, true);
      }
   }

   private void cutToClipboard(List<ProductionConfiguration> selectedItems) {
      this.configurationClipboard.setConfigurations(selectedItems, true);
   }

   private void onControlAndCReleased(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> currentTreeItem, List<ProductionConfiguration> selectedItems) {
      if (keyEvent.isControlDown() && KeyCode.C == keyEvent.getCode()) {
         if (this.focusOwnerProperty.get() == this.trvConfiguration) {
            this.copyToClipboard(currentTreeItem);
         } else {
            this.copyToClipboard(selectedItems);
         }

         keyEvent.consume();
      }
   }

   private void copyToClipboard(TreeItem<ConfigurationTreeItem> selectedItem) {
      ConfigurationTreeItem folder = selectedItem != null ? selectedItem.getValue() : null;
      if (folder instanceof FolderItem && !(folder instanceof ReleaseSetItem)) {
         this.configurationClipboard.setItem(selectedItem, false);
      }
   }

   private void copyToClipboard(List<ProductionConfiguration> selectedItems) {
      this.configurationClipboard.setConfigurations(selectedItems, false);
   }

   private void initializeBikeConnectedBox() {
      ViewTuple<BikeConnectedView, BikeConnectedViewModel> bikeConnectedTuple = FluentViewLoader.<BikeConnectedView, BikeConnectedViewModel>fxmlView(
            BikeConnectedView.class
         )
         .load();
      Parent bikeConnectedView = bikeConnectedTuple.getView();
      this.mainBox.getChildren().add(0, bikeConnectedView);
      this.getViewModel().getOnLoadActions().add(bikeConnectedTuple.getViewModel()::load);
      this.getViewModel().getOnUnloadActions().add(bikeConnectedTuple.getViewModel()::unload);
      bikeConnectedView.visibleProperty().bind(this.getViewModel().bikeConnectedBoxVisible());
   }

   private void initializeCallouts() {
      this.viewModel.licenseReminderCalloutProperty().assign(this.coLicenseWarning);
      this.viewModel.pcTimeCalloutProperty().assign(this.coPcTimeWarning);
   }

   private void initializeFocusHandling() {
      this.focusOwnerProperty.addListener((obj, prev, curr) -> {
         if (curr == this.tblConfiguration) {
            this.tblConfiguration.getStyleClass().removeIf(styleClass -> styleClass.equals("unfocused"));
         } else {
            this.tblConfiguration.getStyleClass().add("unfocused");
         }

         if (curr == this.trvConfiguration) {
            this.trvConfiguration.getStyleClass().removeIf(styleClass -> styleClass.equals("unfocused"));
         } else {
            this.trvConfiguration.getStyleClass().add("unfocused");
         }
      });
      this.trvConfiguration.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> this.focusOwnerProperty.set(this.trvConfiguration));
      this.trvConfiguration.addEventFilter(KeyEvent.KEY_RELEASED, event -> this.focusOwnerProperty.set(this.trvConfiguration));
      this.tblConfiguration.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> this.focusOwnerProperty.set(this.tblConfiguration));
      this.tblConfiguration.addEventFilter(KeyEvent.KEY_RELEASED, event -> this.focusOwnerProperty.set(this.tblConfiguration));
   }

   private void initializeConfigurationTree() {
      this.trvConfiguration.setTableSelectionModel(new TableSelectionModel() {
         @Override
         public void clearSelection() {
            ConfigurationBrowserView.this.tblConfiguration.getSelectionModel().clearSelection();
         }

         @Override
         public void selectConfigurationsById(List<Long> configDbIds) {
            ConfigurationBrowserView.this.selectConfigsById(configDbIds);
         }
      });
      this.trvConfiguration.setInjections(this.viewModel.getConfigurationTreeInjections());
      this.getViewModel().availableConfigurationsProperty().bind(this.trvConfiguration.selectedConfigurations());
      Consumer<TreeItem<ConfigurationTreeItem>> selectedItemConsumer = value -> this.getViewModel()
         .selectedConfigurationTreeItemProperty()
         .set(value != null ? value.getValue() : null);
      ListenerHandle.createReadableFor(this.trvConfiguration.getSelectionModel().selectedItemProperty(), selectedItemConsumer).subscribe();
      this.trvConfiguration.adaptableProperty().bind(this.getViewModel().browserModeProperty().isEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT));
      this.trvConfiguration.modelProperty().set(this.getViewModel().getConfigurationTreeViewModel());
      this.trvConfiguration.deleteActionProperty().set(item -> this.getViewModel().deleteTreeItem(item));
      this.trvConfiguration.showProductionContainerDetailsAction().set(this.getViewModel()::showProductionContainerDetails);
      this.trvConfiguration.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
         if (newValue != null) {
            this.tblConfiguration.setSelectedConfigurationTreeItem(newValue.getValue());
         } else {
            this.tblConfiguration.setSelectedConfigurationTreeItem(null);
         }
      });
      this.trvConfiguration
         .exportActionProperty()
         .set(
            () -> {
               TreeItem<ConfigurationTreeItem> item = this.trvConfiguration.getSelectionModel().getSelectedItem();
               this.configurationImporterExporter.fileActionProperty().set(file -> this.getViewModel().exportTreeItem(item.getValue(), file));
               this.configurationImporterExporter.setOwnerWindow(this.panConfigurationBrowser.getScene().getWindow());
               this.configurationImporterExporter
                  .setExtensionFilters(List.of(new ExtensionFilter(this.viewModel.getTranslation().bikeProductionContainer().get(), "*.bpc")));
               this.configurationImporterExporter.setInitialExportFilenameAndDirectory(item.getValue());
               this.configurationImporterExporter.export();
            }
         );
      this.trvConfiguration.releaseForProductionActionProperty().set(item -> this.viewModel.releaseSelectedForProduction(item.getAllConfigurations()));
      this.trvConfiguration.retractFromProductionActionProperty().set(item -> this.viewModel.retractSelectedForProduction(item.getAllConfigurations()));
   }

   private void initializeTableView() {
      this.tblConfiguration
         .initInPlaceOfDI(this.language, this.bus, this.configurationDetailsI18n, this.propertiesFactory, this.uiExecutor, this.unitEnum, this.formatter);
      this.getViewModel().setTableSelectionModel(this.tblConfiguration.getSelectionModel());
      ListenerHandle.<ProductionConfiguration>createReadableFor(this.viewModel.filteredConfigurationsProperty(), () -> {
         List<Long> selectedConfigIds = this.getSelectedConfigIds();
         this.tblConfiguration.itemsProperty().get().setAll(this.viewModel.filteredConfigurationsProperty());
         this.selectConfigsById(selectedConfigIds);
      }).readAndSubscribe();
      // Bytecode: ObservableList.addListener(ListChangeListener)
      this.tblConfiguration.getSelectionModel().getSelectedItems().addListener((ListChangeListener<ProductionConfiguration>) c -> {
         ObservableList<ProductionConfiguration> selectedItems = this.tblConfiguration.getSelectionModel().getSelectedItems();
         this.getViewModel().selectedConfigurationsProperty().set(selectedItems);
      });
      this.tblConfiguration.columnPathVisibleProperty().bind(Bindings.isNotEmpty(this.nameFilter.textProperty()).or(Bindings.createBooleanBinding(() -> {
         TreeItem<ConfigurationTreeItem> selectedItem = this.trvConfiguration.selectionModelProperty().get().selectedItemProperty().get();
         return selectedItem != null && !(selectedItem.getValue() instanceof FilterItem) ? !selectedItem.getChildren().isEmpty() : true;
      }, this.trvConfiguration.selectionModelProperty().get().selectedItemProperty())));
      this.tblConfiguration.editableModeProperty().bind(this.getViewModel().browserModeProperty().isEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT));
      this.tblConfiguration
         .columnConfigVisibilityVisibleProperty()
         .bind(this.getViewModel().browserModeProperty().isEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT));
      ListenerHandle.createReadableFor(this.trvConfiguration.getClipboard().emptyProperty(), new WeakReadableListenerRunnable<>(this.evaluatePasteOption))
         .subscribe();
      ListenerHandle.createFor(this.trvConfiguration.getSelectionModel().getSelectedItems(), new WeakReadableListenerRunnable<>(this.evaluatePasteOption))
         .subscribe();
      this.tblConfiguration.onDeleteAction().set(() -> {
         if (this.viewModel.getBrowserMode() == ConfigurationBrowserMode.CONFIG_MANAGEMENT) {
            ObservableList<ProductionConfiguration> configs = this.tblConfiguration.getSelectionModel().getSelectedItems();
            this.configurationClipboard.getConfigurations().removeAll(configs);
            this.getViewModel().deleteConfigurations(configs);
         }
      });
      this.tblConfiguration.onEditAction().set(this::onEdit);
      this.tblConfiguration
         .onExportAction()
         .set(
            () -> {
               ObservableList<ProductionConfiguration> configs = this.tblConfiguration.getSelectionModel().getSelectedItems();
               if (configs != null) {
                  ConfigurationSet configurationSet = configs.get(0).getDetails().getParent();
                  if (configurationSet != null) {
                     this.configurationImporterExporter
                        .fileActionProperty()
                        .set(file -> this.getViewModel().exportConfigurations(configurationSet, configs, file));
                     this.configurationImporterExporter.setOwnerWindow(this.panConfigurationBrowser.getScene().getWindow());
                     this.configurationImporterExporter
                        .setExtensionFilters(List.of(new ExtensionFilter(this.viewModel.getTranslation().bikeProductionContainer().get(), "*.bpc")));
                     this.configurationImporterExporter.setInitialExportFilenameAndDirectory(configs.get(0).getParent());
                     this.configurationImporterExporter.export();
                  }
               }
            }
         );
      this.tblConfiguration
         .onCopyAction()
         .set(() -> this.trvConfiguration.getClipboard().setConfigurations(this.tblConfiguration.getSelectionModel().getSelectedItems(), false));
      this.tblConfiguration
         .onCutAction()
         .set(() -> this.trvConfiguration.getClipboard().setConfigurations(this.tblConfiguration.getSelectionModel().getSelectedItems(), true));
      this.tblConfiguration.onCopyPathAction().set(this::copyConfigPathToClipboard);
      this.tblConfiguration
         .onReleaseForProductionAction()
         .set(() -> this.viewModel.releaseSelectedForProduction(this.tblConfiguration.getSelectionModel().getSelectedItems().stream()));
      this.tblConfiguration
         .onRetractFromProductionAction()
         .set(() -> this.viewModel.retractSelectedForProduction(this.tblConfiguration.getSelectionModel().getSelectedItems().stream()));
   }

   private void initializeTableItemsAmountTextsBindings() {
      StringBinding configsAmountTextStringBinding = Bindings.createStringBinding(
         () -> {
            int configsAmount = this.viewModel.filteredConfigurationsProperty().size();
            return configsAmount
               + " "
               + (
                  configsAmount == 1
                     ? this.viewModel.getTranslation().singleConfigsAmount().get()
                     : this.viewModel.getTranslation().multipleConfigsAmount().get()
               );
         },
         this.viewModel.filteredConfigurationsProperty(),
         this.language.selectedLanguageProperty()
      );
      StringBinding selectedConfigsAmountTextStringBinding = Bindings.createStringBinding(
         () -> {
            int selectedConfigsAmount = this.tblConfiguration.getSelectionModel().getSelectedItems().size();
            return selectedConfigsAmount
               + " "
               + (
                  selectedConfigsAmount == 1
                     ? this.viewModel.getTranslation().singleSelectedConfigsAmount().get()
                     : this.viewModel.getTranslation().multipleSelectedConfigsAmount().get()
               );
         },
         this.viewModel.selectedConfigurationsProperty(),
         this.language.selectedLanguageProperty()
      );
      this.txtConfigsAmount.textProperty().bind(configsAmountTextStringBinding);
      this.txtSelectedConfigsAmount.textProperty().bind(selectedConfigsAmountTextStringBinding);
   }

   private List<Long> getSelectedConfigIds() {
      return this.getViewModel()
         .getTableSelectionModel()
         .getSelectedItems()
         .stream()
         .map(ProductionConfiguration::getDetails)
         .map(DatabaseObject::getDbId)
         .toList();
   }

   private void selectConfigsById(List<Long> configIds) {
      MultipleSelectionModel<ProductionConfiguration> tableSelectionModel = this.getViewModel().getTableSelectionModel();
      tableSelectionModel.clearSelection();
      configIds.stream().flatMap(this::idToTableSelectionIndexOrEmpty).forEach(tableSelectionModel::select);
   }

   private Stream<Integer> idToTableSelectionIndexOrEmpty(Long configId) {
      ObservableList<ProductionConfiguration> filteredConfigurations = this.viewModel.filteredConfigurationsProperty();

      for (int i = 0; i < filteredConfigurations.size(); i++) {
         if (Objects.equals(filteredConfigurations.get(i).getDetails().getDbId(), configId)) {
            return Stream.of(i);
         }
      }

      return Stream.of();
   }

   private void copyConfigPathToClipboard() {
      ProductionConfiguration productionConfiguration = this.getViewModel().selectedConfigurationExpression().get();
      if (productionConfiguration != null) {
         ClipboardContent content = new ClipboardContent();
         content.putString(
            productionConfiguration.getParent().getRoot(1).getName()
               + "\\"
               + productionConfiguration.getParent().getRoot(2).getName()
               + "\\"
               + productionConfiguration.getDetails().nameProperty().get()
         );
         Clipboard.getSystemClipboard().setContent(content);
      }
   }

   private void onNewConfiguration() {
      this.getViewModel()
         .newConfiguration()
         .handle(
            EitherUtils.log(LOGGER), newConfig -> this.getViewModel().createEditConfigPopupAndShow(newConfig, ConfigurationEditInitialAction.NEW_CONFIG, false)
         );
   }

   private void onEdit() {
      ConfigurationDetails existingConfig = this.getViewModel().getConfigToEdit();
      this.getViewModel().createEditConfigPopupAndShow(existingConfig, ConfigurationEditInitialAction.EDIT_EXISTING_CONFIG, false);
   }

   private void initializeSearchArea() {
      this.txtTitle.textProperty().bind(this.getViewModel().titleTextProperty());
      this.viewModel.compatibleOnlyProperty().assign(this.swCompatible);
      this.txtCompatible.textProperty().bind(this.viewModel.getTranslation().compatibleOnlyLabel());
   }

   private void initializeNewConfigurationButton() {
      this.btnNewConfiguration.labelTextProperty().bind(this.viewModel.getTranslation().lblNewConfiguration());
      BooleanBinding isConfigMgmt = this.getViewModel().browserModeProperty().isEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT);
      this.btnNewConfiguration.visibleProperty().bind(isConfigMgmt);
      this.btnNewConfiguration.managedProperty().bind(isConfigMgmt);
      this.btnNewConfiguration.disableProperty().bind(this.getViewModel().disableNewConfigurationProperty());
      this.btnNewConfiguration.setOnAction(event -> this.onNewConfiguration());
   }

   private void initializeSynchronizeDatabaseButton() {
      this.btnSynchronizeDatabase.setId("btnSynchronizeDatabase");
      this.btnSynchronizeDatabase.setIcon(BdIcon.REFRESH);
      this.btnSynchronizeDatabase.getStyleClass().add("bd-button--tertiary");
      this.btnSynchronizeDatabase.labelTextProperty().bind(this.viewModel.getTranslation().lblSynchronize());
      BooleanBinding visible = this.getViewModel()
         .browserModeProperty()
         .isEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT)
         .and(this.getViewModel().useRemoteDatabaseProperty());
      this.btnSynchronizeDatabase.visibleProperty().bind(visible);
      this.btnSynchronizeDatabase.managedProperty().bind(visible);
      this.btnSynchronizeDatabase.setOnAction(e -> this.viewModel.synchronizeDatabaseAndShowPopup());
   }

   private void initializeActionArea() {
      this.btnAccept.setId("btnAccept");
      this.btnAccept.labelTextProperty().bind(this.viewModel.getTranslation().lblOk());
      BooleanBinding isPopup = this.getViewModel().browserModeProperty().isNotEqualTo(ConfigurationBrowserMode.CONFIG_MANAGEMENT);
      this.btnAccept.visibleProperty().bind(isPopup);
      this.btnAccept.managedProperty().bind(isPopup);
      this.btnAccept.disableProperty().bind(this.getViewModel().selectedConfigurationExpression().isNull());
      this.btnAccept.setIcon(BdIcon.ARROW_UP_FRAME);
      this.btnAccept.getStyleClass().add("bd-button--tertiary");
      this.btnCancel.setId("btnCancel");
      this.btnCancel.labelTextProperty().bind(this.viewModel.getTranslation().lblCancel());
      this.btnCancel.visibleProperty().bind(isPopup);
      this.btnCancel.managedProperty().bind(isPopup);
      this.btnCancel.setIcon(BdIcon.ABORT_FRAME);
      this.btnCancel.getStyleClass().add("bd-button--tertiary");
      this.btnNewContainer.setId("btnNewContainer");
      this.btnNewContainer.labelTextProperty().bind(this.viewModel.getTranslation().lblNewContainer());
      this.btnNewContainer.visibleProperty().bind(this.getViewModel().isConfigManagementMode());
      this.btnNewContainer.managedProperty().bind(this.getViewModel().isConfigManagementMode());
      this.btnNewContainer.setIcon(BdIcon.TOOLBOX_ADD);
      this.btnNewContainer.getStyleClass().add("bd-button--tertiary");
      this.setNewContainerAction(event -> this.createAndShowDownloadContainerPopup());
      this.btnImport.setId("btnImport");
      this.btnImport.labelTextProperty().bind(this.viewModel.getTranslation().lblImport());
      this.btnImport.visibleProperty().bind(this.getViewModel().isConfigManagementMode());
      this.btnImport.managedProperty().bind(this.getViewModel().isConfigManagementMode());
      this.btnImport.setIcon(BdIcon.IMPORT);
      this.btnImport.getStyleClass().add("bd-button--tertiary");
      this.setImportAction(
         e -> {
            this.configurationImporterExporter.fileActionProperty().set(this.viewModel::importBpc);
            this.configurationImporterExporter.setOwnerWindow(this.panConfigurationBrowser.getScene().getWindow());
            this.configurationImporterExporter
               .setExtensionFilters(List.of(new ExtensionFilter(this.viewModel.getTranslation().bikeProductionContainer().get(), "*.bpc")));
            this.configurationImporterExporter.doImport();
         }
      );
      this.btnReadFromBike.setId("btnReadFromBike");
      this.btnReadFromBike.labelTextProperty().bind(this.viewModel.getTranslation().lblReadFromBike());
      this.btnReadFromBike.visibleProperty().bind(this.getViewModel().isConfigManagementMode());
      this.btnReadFromBike.managedProperty().bind(this.getViewModel().isConfigManagementMode());
      this.btnReadFromBike.disableProperty().bind(this.getViewModel().bikeConnectedProperty().not());
      this.btnReadFromBike.setIcon(BdIcon.BICYCLE_E_ARROWS_AWAY);
      this.btnReadFromBike.getStyleClass().add("bd-button--tertiary");
      this.setBtnReadFromBikeAction(e -> this.viewModel.onLoadFromBike());
      this.btnWriteToBike.setId("btnWriteToBike");
      this.btnWriteToBike.labelTextProperty().bind(this.viewModel.getTranslation().lblWriteToBike());
      this.btnWriteToBike.setIcon(BdIcon.BICYCLE_E_ARROWS_TOWARDS);
      this.btnWriteToBike.getStyleClass().add("bd-button--tertiary");
      this.setBtnWriteToBikeAction(
         e -> this.viewModel
            .onConfigurationOverviewPopupDoneTransfer(
               null, new ConfigurationDetails(this.getViewModel().selectedConfigurationExpression().get().getDetails()), false
            )
      );
      this.viewModel.getTransferToBikeButtonProperty().assign(this.btnWriteToBike);
      this.initializeSynchronizeDatabaseButton();
      this.viewModel
         .getActionBarControl()
         .addAllCollapsibleChildren(
            this.btnAccept, this.btnCancel, this.btnNewContainer, this.btnImport, this.btnReadFromBike, this.btnWriteToBike, this.btnSynchronizeDatabase
         );
   }

   public void setOnAcceptAction(EventHandler<ActionEvent> acceptActionEvent) {
      this.btnAccept.setOnAction(acceptActionEvent);
      this.tblConfiguration.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
         if (event.getCode() == KeyCode.ENTER && !this.btnAccept.isDisabled() && this.btnAccept.isVisible()) {
            this.btnAccept.getOnAction().handle(new ActionEvent());
         }
      });
      this.tblConfiguration.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
         if (MouseButton.PRIMARY == event.getButton() && event.getClickCount() == 2 && !this.btnAccept.isDisabled() && this.btnAccept.isVisible()) {
            this.btnAccept.getOnAction().handle(new ActionEvent());
         }
      });
   }

   public void setOnCancelAction(EventHandler<ActionEvent> cancelActionEvent) {
      this.btnCancel.setOnAction(cancelActionEvent);
   }

   void setNewContainerAction(EventHandler<ActionEvent> newContainerActionEvent) {
      this.btnNewContainer.setOnAction(newContainerActionEvent);
   }

   void setNewConfigurationAction(EventHandler<ActionEvent> event) {
      this.btnNewConfiguration.setOnAction(event);
   }

   void setImportAction(EventHandler<ActionEvent> importActionEvent) {
      this.btnImport.setOnAction(importActionEvent);
   }

   void setBtnReadFromBikeAction(EventHandler<ActionEvent> readFromBikeActionEvent) {
      this.btnReadFromBike.setOnAction(readFromBikeActionEvent);
   }

   void setBtnWriteToBikeAction(EventHandler<ActionEvent> writeToBikeActionEvent) {
      this.btnWriteToBike.setOnAction(writeToBikeActionEvent);
   }

   public void reset() {
      this.nameFilter.requestFocus();
      this.trvConfiguration.getSelectionModel().selectFirst();
      this.tblConfiguration.getSelectionModel().clearSelection();
   }

   private void createAndShowDownloadContainerPopup() {
      LOGGER.debug("download container OEM: showing popup");
      this.popupProvider.getContainerImport().show();
   }
}
