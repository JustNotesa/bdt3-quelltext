package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.BdIssueIconView;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.BdIssueIconView.Severity;
import com.bosch.ebike.diagnostic.base.ui.control.contextmenu.BdContextMenu;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdExpandableTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableCellFactory.OnItemUpdate;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerRunnable;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.ConfigurationDetailsView;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.control.TableView.TableViewSelectionModel;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import kotlin.Pair;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationTableView extends Region {
   public static final String COLUMN_EXPAND = "columnExpand";
   public static final String COLUMN_VALIDATION_STATE = "columnValidationState";
   public static final String COLUMN_CONFIGURATION_VISIBILITY = "columnConfigurationVisibility";
   public static final String COLUMN_PATH = "columnPath";
   public static final String COLUMN_CONFIGURATION_NAME = "columnConfigurationName";
   public static final String COLUMN_LINE = "columnLine";
   public static final String COLUMN_TYPE = "columnType";
   public static final String COLUMN_GEAR = "columnGear";
   public static final String COLUMN_SPEED = "columnSpeed";
   public static final String ICON_COLUMN_VALIDATION_STATE = "icoColumnValidationState";
   public static final String ICON_COLUMN_CONFIGURATION_VISIBILITY = "icoColumnConfigurationVisibility";
   public static final String ICON_COMPATIBILITY = "icoCompatibility";
   public static final String ICON_CONFIG_VISIBILITY = "icoConfigVisibility";
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationTableView.class);
   public static final boolean DRAG_DROP_CONFIGURATIONS_ENABLED = false;
   public static final String BD_FILL_RED = "bd-fill--red";
   public static final String BD_FILL_WARNING = "bd-fill--warning";
   private final SimpleBooleanProperty editableMode = new SimpleBooleanProperty(true);
   private final BdExpandableTable<ProductionConfiguration> bdExpandableTable = new BdExpandableTable<>();
   private final TableColumn<ProductionConfiguration, ?> columnExpand = this.bdExpandableTable.getColumns().get(0);
   private final TableColumn<ProductionConfiguration, BdIssueIconView> columnValidationState = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, BdIconView> columnConfigurationVisibility = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, String> columnPath = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, String> columnConfigurationName = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, String> columnLine = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, String> columnType = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, String> columnGear = new TableColumn<>();
   private final TableColumn<ProductionConfiguration, String> columnSpeed = new TableColumn<>();
   private final Map<ProductionConfiguration, Supplier<Node>> expansionNodeSupplierMap = new HashMap<>();
   private final ObjectProperty<Runnable> onCutAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onCopyAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onCopyPathAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onPasteAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onEditAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onDeleteAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onExportAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onReleaseForProductionAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> onRetractFromProductionAction = new SimpleObjectProperty<>();
   private final BooleanProperty pasteTargetInvalid = new SimpleBooleanProperty(false);
   final SimpleBooleanProperty areConfigsWithDifferentPathsSelected = new SimpleBooleanProperty(false);
   protected final BdTooltip invalidTooltip = new BdTooltip();
   protected final BdTooltip incompatibleTooltip = new BdTooltip();
   protected final BdTooltip warningTooltip = new BdTooltip();
   protected final BdTooltip duplicateItemNumberTooltip = new BdTooltip();
   private Bus bus;
   private LanguageWrapper language;
   private BdPropertiesFactory propertiesFactory;
   private ConfigurationTableViewTexts textProperties;
   private ConfigurationTableContextMenu contextMenu;
   private ConfigurationDetailsI18n configurationDetailsI18n;
   private MilliMeterInchUnitSystemWrapper unitEnum;
   private UIExecutor uiExecutor;
   private BdFormatter formatter;
   private DoubleBinding prefColumnWidth = null;
   private final EventHandler<MouseEvent> onDragHandler;
   private final EventHandler<MouseEvent> onMouseExitHandler;
   private ConfigurationTreeItem selectedConfigurationTreeItem;
   Consumer<TableRow<ProductionConfiguration>> addDragDropEventFilterConsumer = this::addDragDropEventFilter;
   Consumer<TableRow<ProductionConfiguration>> removeDragDropEventFilterConsumer = this::removeDragDropEventFilter;
   Consumer<ProductionConfiguration> assignDetailViewSupplierConsumer = this::assignDetailViewSupplier;
   Consumer<ProductionConfiguration> removeDetailViewSupplierConsumer = this.expansionNodeSupplierMap::remove;

   public ConfigurationTableView() {
      URL stylesheetURL = ConfigurationTableView.class
         .getResource("/" + ConfigurationTableView.class.getPackageName().replace('.', '/') + "/" + ConfigurationTableView.class.getSimpleName() + ".css");
      String stylesheet = stylesheetURL.toExternalForm();
      this.getStylesheets().add(stylesheet);
      this.bdExpandableTable.setDoubleClickAction(() -> {
         if (this.editableMode.get() && this.onEditAction.get() != null) {
            this.onEditAction.get().run();
         }
      });
      this.onDragHandler = event -> {
         if (this.editableMode.get()) {
            ObservableList<ProductionConfiguration> selectedItems = this.getSelectionModel().getSelectedItems();
            if (!selectedItems.isEmpty()) {
               Dragboard dragboard = this.startDragAndDrop(TransferMode.ANY);
               ClipboardContent content = new ClipboardContent();

               for (ProductionConfiguration item : selectedItems) {
                  content.putString(item.getDetails().getName());
               }

               dragboard.setDragView(this.getDragImage(), 37.5, 70.0);
               dragboard.setContent(content);
               ConfigurationDragboard.getConfigurationDragboard().setItems("ExpandableItems", selectedItems);
               ConfigurationDragboard.getConfigurationDragboard().onDroppedEvent().addListener((observable, oldValue, newValue) -> {});
            }
         }
      };
      this.onMouseExitHandler = event -> ((Node)event.getSource()).pseudoClassStateChanged(PseudoClass.getPseudoClass("pressed"), false);
      this.bdExpandableTable.setPlaceholder(new StackPane());
   }

   public void initInPlaceOfDI(
      LanguageWrapper language,
      Bus bus,
      ConfigurationDetailsI18n configurationDetailsI18n,
      BdPropertiesFactory propertiesFactory,
      UIExecutor uiExecutor,
      MilliMeterInchUnitSystemWrapper unitEnum,
      BdFormatter formatter
   ) {
      this.bus = bus;
      this.language = language;
      this.propertiesFactory = propertiesFactory;
      this.textProperties = propertiesFactory.createTextProperties(ConfigurationTableViewTexts.class);
      this.contextMenu = new ConfigurationTableContextMenu(propertiesFactory);
      this.configurationDetailsI18n = configurationDetailsI18n;
      this.uiExecutor = uiExecutor;
      this.unitEnum = unitEnum;
      this.formatter = formatter;
      this.initializeColumns();
      this.initializeContextMenu();
      this.bindWithAndHeightOfTable();
      this.addExpansionNodeSupplierHandling();
      this.addDeleteEventFilter();
      this.getChildren().add(this.bdExpandableTable);
      this.invalidTooltip.textProperty().bind(this.textProperties.errorConfigurationInvalid());
      this.incompatibleTooltip.textProperty().bind(this.textProperties.errorConfigurationIncompatible());
      this.warningTooltip.textProperty().bind(this.textProperties.warningConfigurationIncompatible());
      this.duplicateItemNumberTooltip.textProperty().bind(this.textProperties.warningDuplicateOemBikeModelId());
   }

   private void addDragDropEventFilter() {
      ListenerHandle.createWeakReadableFor(
            this.bdExpandableTable.getRelevantRows(), this.addDragDropEventFilterConsumer, this.removeDragDropEventFilterConsumer
         )
         .readAndSubscribe();
   }

   private void addDragDropEventFilter(Node node) {
      node.addEventFilter(MouseEvent.DRAG_DETECTED, this.onDragHandler);
      node.addEventFilter(MouseEvent.MOUSE_EXITED, this.onMouseExitHandler);
   }

   private void removeDragDropEventFilter(Node node) {
      node.removeEventFilter(MouseEvent.DRAG_DETECTED, this.onDragHandler);
      node.removeEventFilter(MouseEvent.MOUSE_EXITED, this.onMouseExitHandler);
   }

   private void addDeleteEventFilter() {
      this.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (KeyCode.DELETE == keyEvent.getCode()) {
            this.onDeleteAction.get().run();
         }
      });
   }

   private Image getDragImage() {
      int selectedItems = this.getSelectionModel().getSelectedItems().size();
      StackPane textContent = new StackPane();
      textContent.getStyleClass().setAll("bd-bg--transparent");
      Scene imageScene = new Scene(textContent);
      imageScene.getStylesheets().add(this.getClass().getResource("/css/main.css").toExternalForm());
      WritableImage img = new WritableImage(75, 75);
      if (selectedItems > 1) {
         BdLabel quantityText = new BdLabel(String.valueOf(selectedItems));
         quantityText.getStyleClass().addAll("bd-font-size--10", "bd-fill--white", "bd-font-weight--bold");
         int textSize = 10 + String.valueOf(selectedItems).length();
         Circle textContainer = new Circle(textSize);
         textContainer.getStyleClass().setAll("bd-fill--red");
         textContent.getChildren().setAll(new BdIconView(BdIcon.DOCUMENT_COPY, "bd-font-size--72"), textContainer, quantityText);
      } else {
         textContent.getChildren().setAll(new BdIconView(BdIcon.DOCUMENT, "bd-font-size--72"));
      }

      imageScene.snapshot(img);
      return img;
   }

   private void bindWithAndHeightOfTable() {
      this.bdExpandableTable.minHeightProperty().bind(this.heightProperty());
      this.bdExpandableTable.maxHeightProperty().bind(this.heightProperty());
      this.bdExpandableTable.prefHeightProperty().bind(this.heightProperty());
      this.bdExpandableTable.minWidthProperty().bind(this.widthProperty());
      this.bdExpandableTable.maxWidthProperty().bind(this.widthProperty());
      this.bdExpandableTable.prefWidthProperty().bind(this.widthProperty());
   }

   private void addExpansionNodeSupplierHandling() {
      ListenerHandle.<ObservableList<ProductionConfiguration>>createReadableFor(
            this.itemsProperty(),
            currItems -> {
               this.expansionNodeSupplierMap.clear();
               if (currItems != null) {
                  ListenerHandle.createWeakReadableFor(currItems, this.assignDetailViewSupplierConsumer, this.removeDetailViewSupplierConsumer)
                     .readAndSubscribeUntilChangeOf(this.itemsProperty());
               }
            }
         )
         .readAndSubscribe();
   }

   private void initializeContextMenu() {
      this.bindContextMenuToTable();
      BooleanBinding singleItemSelected = Bindings.equal(Bindings.size(this.bdExpandableTable.getSelectionModel().getSelectedItems()), 1);
      BooleanBinding multipleItemsSelected = Bindings.greaterThan(Bindings.size(this.bdExpandableTable.getSelectionModel().getSelectedItems()), 1);
      this.contextMenu.editVisibleProperty().bind(singleItemSelected);
      this.contextMenu.pathCopyVisibleProperty().bind(singleItemSelected);
      this.contextMenu.exportVisibleProperty().bind(this.areConfigsWithDifferentPathsSelected.not());
      this.contextMenu.releaseForProductionVisibleProperty().bind(singleItemSelected);
      this.contextMenu.retractFromProductionVisibleProperty().bind(singleItemSelected);
      this.contextMenu.releaseMultipleForProductionVisibleProperty().bind(multipleItemsSelected);
      this.contextMenu.retractMultipleFromProductionVisibleProperty().bind(multipleItemsSelected);
      this.contextMenu.pasteVisibleProperty().bind(this.onPasteAction.isNotNull());
      this.contextMenu.pasteTargetInvalidVisibleProperty().bind(this.pasteTargetInvalid);
   }

   private void bindContextMenuToTable() {
      this.bdExpandableTable
         .rowContextMenuProperty()
         .bind(Bindings.when(this.editableMode).then(this.contextMenu.getContextMenu(this::actionSelected)).otherwise((BdContextMenu)null));
      BdContextMenu pasteOnlyContextMenu = this.contextMenu.getPasteOnlyContextMenu(this::actionSelected);
      this.bdExpandableTable
         .emptyRowContextMenuProperty()
         .bind(Bindings.when(this.editableMode.and(pasteOnlyContextMenu.emptyProperty().not())).then(pasteOnlyContextMenu).otherwise((BdContextMenu)null));
      this.bdExpandableTable
         .contextMenuProperty()
         .bind(Bindings.when(this.editableMode.and(pasteOnlyContextMenu.emptyProperty().not())).then(pasteOnlyContextMenu).otherwise((BdContextMenu)null));
      this.bdExpandableTable
         .getSelectionModel()
         .getSelectedItems()
         .addListener(
            c -> {
               ObservableList<ProductionConfiguration> selectedItems = this.bdExpandableTable.getSelectionModel().getSelectedItems();
               if (selectedItems.size() == 1) {
                  this.areConfigsWithDifferentPathsSelected.set(false);
               } else if (selectedItems.size() > 1) {
                  Set<Long> releaseSetIds = selectedItems.stream()
                     .map(ProductionConfiguration::getDetails)
                     .map(ConfigurationData::getParentId)
                     .collect(Collectors.toSet());
                  this.areConfigsWithDifferentPathsSelected.set(releaseSetIds.size() > 1);
               }
            }
         );
   }

   private void assignDetailViewSupplier(ProductionConfiguration configurationTableItem) {
      Supplier<Node> expansionNodeSupplier = this.expansionNodeSupplierMap.computeIfAbsent(configurationTableItem, ignore -> () -> {
         ConfigurationDetailsView configurationDetailsView = new ConfigurationDetailsView();
         configurationDetailsView.initInPlaceOfDI(new ConfigurationDetailsI18n(this.language, this.propertiesFactory, this.unitEnum, this.formatter));
         configurationDetailsView.setConfigurationDetails(configurationTableItem.getDetails());
         ProductionContainerData container = this.getProductionContainerData(configurationTableItem);
         configurationDetailsView.setProductionContainerData(container);
         configurationDetailsView.setVariant(ConfigurationDetailsView.Variant.CONFIGURATION_BROWSER);
         configurationDetailsView.getStyleClass().add("bd-details-view");
         VBox pane = new VBox(configurationDetailsView);
         pane.getStyleClass().add("details_pane");
         return pane;
      });
      this.bdExpandableTable.setExpansionNodeSupplier(configurationTableItem, expansionNodeSupplier);
   }

   @Nullable
   ProductionContainerData getProductionContainerData(ProductionConfiguration configurationTableItem) {
      Long configSetId = configurationTableItem.getDetails().getParentId();
      if (configSetId == null) {
         return null;
      }

      Long productionContainerId = this.bus.read(ConfigurationSetKt.GetConfigurationSet(configSetId).getDataPoints().getProductionContainer());
      return productionContainerId == null
         ? null
         : this.bus
            .rpcSync(GetProductionContainerData.INSTANCE, productionContainerId)
            .observeLeft(EitherUtils.log(LOGGER, "Error getting container data"))
            .orElse(null);
   }

   private void initializeValidationStateColumn() {
      BdIconView icon = new BdIconView(BdIcon.CIRCLE_FRAME);
      icon.setId("icoColumnValidationState");
      this.columnValidationState.setGraphic(icon);
      this.columnValidationState.setReorderable(false);
      this.columnValidationState.setResizable(false);
      this.columnValidationState.setComparator(ConfigurationTableView::compareCriticality);
   }

   static int compareCriticality(BdIconView ref, BdIconView cmp) {
      boolean refHasError = BdIcon.ALERT_ERROR_FILLED.equals(ref.getIcon());
      boolean refHasIncompatible = BdIcon.ALERT_FLASH_FILLED.equals(ref.getIcon());
      boolean refHasWarning = BdIcon.ALERT_WARNING_FILLED.equals(ref.getIcon());
      boolean cmpHasError = BdIcon.ALERT_ERROR_FILLED.equals(cmp.getIcon());
      boolean cmpHasIncompatible = BdIcon.ALERT_FLASH_FILLED.equals(cmp.getIcon());
      boolean cmpHasWarning = BdIcon.ALERT_WARNING_FILLED.equals(cmp.getIcon());
      int refWeight = (refHasError ? 4 : 0) + (refHasIncompatible ? 2 : 0) + (refHasWarning ? 1 : 0);
      int cmpWeight = (cmpHasError ? 4 : 0) + (cmpHasIncompatible ? 2 : 0) + (cmpHasWarning ? 1 : 0);
      return Integer.compare(refWeight, cmpWeight);
   }

   private void initializeConfigVisibilityColumn() {
      BdIconView icon = new BdIconView(BdIcon.INDUSTRY);
      icon.setId("icoColumnConfigurationVisibility");
      this.columnConfigurationVisibility.setGraphic(icon);
      this.columnConfigurationVisibility.setReorderable(false);
      this.columnConfigurationVisibility.setResizable(false);
      this.columnConfigurationVisibility.setComparator(ConfigurationTableView::compareVisiblity);
   }

   static int compareVisiblity(BdIconView ref, BdIconView cmp) {
      boolean refIsExcludedFromProduction = BdIcon.WATCH_OFF_DISABLED_LIGHT.equals(ref.getIcon());
      boolean cmpIsExcludedFromProduction = BdIcon.WATCH_OFF_DISABLED_LIGHT.equals(cmp.getIcon());
      int refWeight = refIsExcludedFromProduction ? 1 : 0;
      int cmpWeight = cmpIsExcludedFromProduction ? 1 : 0;
      return Integer.compare(refWeight, cmpWeight);
   }

   private void setColumnWidthBinding(TableColumn<ProductionConfiguration, ?> column) {
      if (this.prefColumnWidth == null) {
         ReadOnlyDoubleProperty consumableColumnsWidthProperty = BdTableColumnPrefWidthManager.consumableColumnsWidth(this.bdExpandableTable);
         this.prefColumnWidth = Bindings.createDoubleBinding(() -> {
            double availableWidth = consumableColumnsWidthProperty.get();
            ObservableList<TableColumn<ProductionConfiguration, ?>> columns = this.bdExpandableTable.getVisibleLeafColumns();
            availableWidth -= this.columnExpand.getWidth();
            availableWidth -= this.columnValidationState.getWidth();
            availableWidth -= this.columnConfigurationVisibility.getWidth();
            return Math.floor(availableWidth / (columns.size() - 2));
         }, this.bdExpandableTable.getVisibleLeafColumns(), consumableColumnsWidthProperty);
      }

      column.prefWidthProperty().bind(this.prefColumnWidth);
      column.setMinWidth(40.0);
   }

   private void initializeValidationStateCellValueFactory() {
      this.columnValidationState.setCellValueFactory(this::createCellValue);
      this.columnValidationState.setCellFactory(ignore -> new TableCell<ProductionConfiguration, BdIssueIconView>() {
         protected void updateItem(BdIssueIconView icon, boolean empty) {
            super.updateItem(icon, empty);
            if (icon != null && !empty) {
               this.setGraphic(icon);
            } else {
               this.setGraphic(null);
            }

            this.setId("columnValidationState");
         }
      });
   }

   private void initializeConfigVisibilityCellValueFactory() {
      this.columnConfigurationVisibility.setCellValueFactory(this::createVisibilityCellValue);
      this.columnConfigurationVisibility.setCellFactory(ignore -> new TableCell<ProductionConfiguration, BdIconView>() {
         protected void updateItem(BdIconView icon, boolean empty) {
            super.updateItem(icon, empty);
            if (icon != null && !empty) {
               this.setGraphic(icon);
            } else {
               this.setGraphic(null);
            }

            this.setId("columnConfigurationVisibility");
         }
      });
   }

   private ObservableValue<BdIconView> createVisibilityCellValue(CellDataFeatures<ProductionConfiguration, BdIconView> cellData) {
      BdIconView configVisibilityIcon = new BdIconView();
      configVisibilityIcon.setId("icoConfigVisibility");
      configVisibilityIcon.getStyleClass().add("bd-font-size--22");
      Runnable compatibilityVisualizer = () -> this.visualizeVisibility(cellData, configVisibilityIcon);
      compatibilityVisualizer.run();
      final UiThreadDispatcherArgumentless compatibilityVisualizerDispatcher = new UiThreadDispatcherArgumentless(this.uiExecutor, compatibilityVisualizer);
      ProductionConfiguration productionConfiguration = cellData.getValue();
      var result = new SimpleObjectProperty<BdIconView>(configVisibilityIcon) {
         final Runnable callback = compatibilityVisualizerDispatcher::callOnThread;
      };
      ListenerHandle.createFor(productionConfiguration.excludedFromProduction(), new WeakReadableListenerRunnable<>(result.callback)).subscribe();
      return result;
   }

   private void visualizeVisibility(CellDataFeatures<ProductionConfiguration, BdIconView> cellData, BdIconView configVisibilityIcon) {
      Boolean currConfigurationVisibility = cellData.getValue().excludedFromProduction().get();
      if (Boolean.TRUE.equals(currConfigurationVisibility)) {
         configVisibilityIcon.setIcon(BdIcon.WATCH_OFF_DISABLED_LIGHT);
      } else {
         configVisibilityIcon.setIcon(null);
      }
   }

   private ObservableValue<BdIssueIconView> createCellValue(CellDataFeatures<ProductionConfiguration, BdIssueIconView> cellData) {
      BdIssueIconView compatibilityIcon = new BdIssueIconView();
      compatibilityIcon.setId("icoCompatibility");
      compatibilityIcon.getStyleClass().add("bd-font-size--22");
      Runnable compatibilityVisualizer = () -> this.visualizeCompatibility(cellData, compatibilityIcon);
      compatibilityVisualizer.run();
      final UiThreadDispatcherArgumentless compatibilityVisualizerDispatcher = new UiThreadDispatcherArgumentless(this.uiExecutor, compatibilityVisualizer);
      ProductionConfiguration productionConfiguration = cellData.getValue();
      var result = new SimpleObjectProperty<BdIssueIconView>(compatibilityIcon) {
         final Runnable callback = compatibilityVisualizerDispatcher::callOnThread;
      };
      ListenerHandle.createFor(productionConfiguration.getDetails().validityProperty(), new WeakReadableListenerRunnable<>(result.callback)).subscribe();
      ListenerHandle.createFor(productionConfiguration.containerCompatibilityProperty(), new WeakReadableListenerRunnable<>(result.callback)).subscribe();
      ListenerHandle.createFor(productionConfiguration.hasDuplicateItemNumberProperty(), new WeakReadableListenerRunnable<>(result.callback)).subscribe();
      return result;
   }

   protected void visualizeCompatibility(CellDataFeatures<ProductionConfiguration, BdIssueIconView> cellData, BdIssueIconView compatibilityIcon) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility; with value 5
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:258)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual javafx/scene/control/TableColumn$CellDataFeatures.getValue ()Ljava/lang/Object;
      // 004: checkcast com/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration
      // 007: astore 3
      // 008: aload 3
      // 009: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration.getDetails ()Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ConfigurationDetails;
      // 00c: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/configuration/ConfigurationDetails.validityProperty ()Ljavafx/beans/property/ReadOnlyObjectProperty;
      // 00f: invokevirtual javafx/beans/property/ReadOnlyObjectProperty.get ()Ljava/lang/Object;
      // 012: checkcast java/lang/Boolean
      // 015: astore 4
      // 017: aload 0
      // 018: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.invalidTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 01b: aload 2
      // 01c: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.uninstall (Ljavafx/scene/Node;)V
      // 01f: aload 0
      // 020: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.incompatibleTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 023: aload 2
      // 024: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.uninstall (Ljavafx/scene/Node;)V
      // 027: aload 0
      // 028: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.warningTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 02b: aload 2
      // 02c: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.uninstall (Ljavafx/scene/Node;)V
      // 02f: aload 0
      // 030: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.duplicateItemNumberTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 033: aload 2
      // 034: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.uninstall (Ljavafx/scene/Node;)V
      // 037: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 03a: aload 4
      // 03c: invokevirtual java/lang/Boolean.equals (Ljava/lang/Object;)Z
      // 03f: ifeq 054
      // 042: aload 2
      // 043: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.ERROR Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;
      // 046: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 049: aload 0
      // 04a: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.invalidTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 04d: aload 2
      // 04e: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.install (Ljavafx/scene/Node;)V
      // 051: goto 10d
      // 054: aload 3
      // 055: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration.getContainerCompatibility ()Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility;
      // 058: astore 5
      // 05a: aload 5
      // 05c: ifnull 06b
      // 05f: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView$5.$SwitchMap$com$bosch$ebike$diagnostic$bdp$ui$data$configuration$ProductionConfiguration$ContainerCompatibility [I
      // 062: aload 5
      // 064: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility.ordinal ()I
      // 067: iaload
      // 068: goto 06c
      // 06b: bipush -1
      // 06c: tableswitch 161 -1 6 156 161 48 66 84 102 120 120
      // 09c: aload 2
      // 09d: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.ERROR Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;
      // 0a0: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 0a3: aload 0
      // 0a4: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.invalidTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 0a7: aload 2
      // 0a8: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.install (Ljavafx/scene/Node;)V
      // 0ab: goto 10d
      // 0ae: aload 2
      // 0af: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.ERROR Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;
      // 0b2: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 0b5: aload 0
      // 0b6: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.incompatibleTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 0b9: aload 2
      // 0ba: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.install (Ljavafx/scene/Node;)V
      // 0bd: goto 10d
      // 0c0: aload 2
      // 0c1: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.FLASH_WARNING Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;
      // 0c4: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 0c7: aload 0
      // 0c8: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.warningTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 0cb: aload 2
      // 0cc: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.install (Ljavafx/scene/Node;)V
      // 0cf: goto 10d
      // 0d2: aload 2
      // 0d3: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.WARNING Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;
      // 0d6: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 0d9: aload 0
      // 0da: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.warningTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 0dd: aload 2
      // 0de: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.install (Ljavafx/scene/Node;)V
      // 0e1: goto 10d
      // 0e4: aload 3
      // 0e5: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration.hasDuplicateItemNumberProperty ()Ljavafx/beans/property/BooleanProperty;
      // 0e8: invokevirtual javafx/beans/property/BooleanProperty.get ()Z
      // 0eb: ifeq 100
      // 0ee: aload 2
      // 0ef: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.WARNING Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;
      // 0f2: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 0f5: aload 0
      // 0f6: getfield com/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationTableView.duplicateItemNumberTooltip Lcom/bosch/ebike/diagnostic/base/ui/control/BdTooltip;
      // 0f9: aload 2
      // 0fa: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdTooltip.install (Ljavafx/scene/Node;)V
      // 0fd: goto 10d
      // 100: aload 2
      // 101: aconst_null
      // 102: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 105: goto 10d
      // 108: aload 2
      // 109: aconst_null
      // 10a: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setSeverity (Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity;)V
      // 10d: return
   }

   private void initializeLabelColumn(
      TableColumn<ProductionConfiguration, String> column, StringExpression columnHeaderStringExpression, OnItemUpdate<BdLabel, String> onItemUpdate
   ) {
      BdTable.getHeaderLabel(column).textProperty().bind(columnHeaderStringExpression);
      column.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(false);
         label.setPreferNoWordSplit(false);
         label.setMaxLines(1);
      }, onItemUpdate));
      column.setReorderable(false);
   }

   private void initializeColumns() {
      this.initializeValidationStateColumn();
      this.initializeConfigVisibilityColumn();
      this.initializeLabelColumn(this.columnPath, this.textProperties.columnHeaderPath(), (cell, label, text) -> {
         cell.setId("columnPath");
         label.textProperty().setValue(text);
         return new Pair<>(null, List.of());
      });
      this.initializeLabelColumn(this.columnConfigurationName, this.textProperties.columnHeaderConfiguration(), (cell, label, text) -> {
         cell.setId("columnConfigurationName");
         label.textProperty().setValue(text);
         label.setId(text != null ? text.replace(" ", "_") : null);
         return new Pair<>(null, List.of());
      });
      this.initializeLabelColumn(this.columnLine, this.textProperties.columnHeaderLine(), (cell, label, text) -> {
         cell.setId("columnLine");
         label.textProperty().setValue(text);
         return new Pair<>(null, List.of());
      });
      this.initializeLabelColumn(this.columnType, this.textProperties.columnHeaderType(), (cell, label, text) -> {
         cell.setId("columnType");
         label.textProperty().setValue(text);
         return new Pair<>(null, List.of());
      });
      this.initializeLabelColumn(this.columnGear, this.textProperties.columnHeaderGear(), (cell, label, text) -> {
         cell.setId("columnGear");
         label.textProperty().setValue(text);
         return new Pair<>(null, List.of());
      });
      this.initializeLabelColumn(this.columnSpeed, this.textProperties.columnHeaderSpeed(), (cell, label, text) -> {
         cell.setId("columnSpeed");
         label.textProperty().setValue(text);
         return new Pair<>(null, List.of());
      });
      this.initializeValidationStateCellValueFactory();
      this.initializeConfigVisibilityCellValueFactory();
      this.columnPath
         .setCellValueFactory(
            cellData -> cellData.getValue().getParent() != null && this.selectedConfigurationTreeItem != null
               ? new SimpleStringProperty(cellData.getValue().getParent().getDisplayPathRelativeToAncestor(this.selectedConfigurationTreeItem))
               : new SimpleStringProperty(cellData.getValue().getPath())
         );
      this.columnConfigurationName.setCellValueFactory(cellData -> this.configurationDetailsI18n.translate(cellData.getValue().getDetails().getName()));
      this.columnLine
         .setCellValueFactory(
            cellData -> {
               ConfigurationDetails details = cellData.getValue().getDetails();
               return Bindings.createStringBinding(
                  () -> ProductionConfiguration.getProductionContainer(this.bus, details)
                     .observeLeft(EitherUtils.log(LOGGER))
                     .rightToOptional()
                     .flatMap(details::getProductLine)
                     .orElse(details.getProductApplicationId()),
                  details.parentIdProperty(),
                  details.productApplicationIdProperty()
               );
            }
         );
      this.columnType.setCellValueFactory(cellData -> this.configurationDetailsI18n.translate(cellData.getValue().getDetails().getBikeCategory()));
      this.columnGear
         .setCellValueFactory(
            cellData -> {
               ConfigurationDetails details = cellData.getValue().getDetails();
               return Bindings.createStringBinding(
                  () -> ProductionConfiguration.getProductionContainer(this.bus, details)
                     .observeLeft(EitherUtils.log(LOGGER))
                     .rightToOptional()
                     .flatMap(details::getGearshiftType)
                     .orElse(details.getGearshiftTypeId()),
                  details.parentIdProperty(),
                  details.gearshiftTypeIdProperty()
               );
            }
         );
      this.columnSpeed
         .setCellValueFactory(
            cellData -> {
               ConfigurationDetails details = cellData.getValue().getDetails();
               return Bindings.createStringBinding(
                  () -> ProductionConfiguration.getProductionContainer(this.bus, details)
                     .observeLeft(EitherUtils.log(LOGGER))
                     .rightToOptional()
                     .flatMap(details::getSpeedRegionName)
                     .orElse(details.getRegioSpeedId()),
                  details.parentIdProperty(),
                  details.maxSpeedIdProperty()
               );
            }
         );
      this.columnValidationState.setMaxWidth(60.0);
      this.columnValidationState.setMinWidth(60.0);
      this.columnConfigurationVisibility.setMaxWidth(60.0);
      this.columnConfigurationVisibility.setMinWidth(60.0);
      this.setColumnWidthBinding(this.columnPath);
      this.setColumnWidthBinding(this.columnConfigurationName);
      this.setColumnWidthBinding(this.columnLine);
      this.setColumnWidthBinding(this.columnType);
      this.setColumnWidthBinding(this.columnGear);
      this.setColumnWidthBinding(this.columnSpeed);
      this.bdExpandableTable.getColumns().add(this.columnValidationState);
      this.bdExpandableTable.getColumns().add(this.columnConfigurationVisibility);
      this.bdExpandableTable.getColumns().add(this.columnPath);
      this.bdExpandableTable.getColumns().add(this.columnConfigurationName);
      this.bdExpandableTable.getColumns().add(this.columnLine);
      this.bdExpandableTable.getColumns().add(this.columnType);
      this.bdExpandableTable.getColumns().add(this.columnGear);
      this.bdExpandableTable.getColumns().add(this.columnSpeed);
      this.bdExpandableTable.sortFor(this.columnConfigurationName, SortType.ASCENDING);
      this.bdExpandableTable
         .getSelectionModel()
         .selectionModeProperty()
         .bind(Bindings.when(this.editableMode).then(SelectionMode.MULTIPLE).otherwise(SelectionMode.SINGLE));
   }

   public TableViewSelectionModel<ProductionConfiguration> getSelectionModel() {
      return this.bdExpandableTable.getSelectionModel();
   }

   public ObjectProperty<ObservableList<ProductionConfiguration>> itemsProperty() {
      return this.bdExpandableTable.itemsProperty();
   }

   public BooleanProperty columnPathVisibleProperty() {
      return this.columnPath.visibleProperty();
   }

   public BooleanProperty columnConfigVisibilityVisibleProperty() {
      return this.columnConfigurationVisibility.visibleProperty();
   }

   public SimpleBooleanProperty editableModeProperty() {
      return this.editableMode;
   }

   public void actionSelected(ConfigurationTableContextMenuListener.Action action) {
      Runnable actionHandler = null;
      switch (action) {
         case CUT:
            actionHandler = this.onCutAction.get();
            break;
         case COPY:
            actionHandler = this.onCopyAction.get();
            break;
         case PATH_COPY:
            actionHandler = this.onCopyPathAction.get();
            break;
         case PASTE:
            actionHandler = this.onPasteAction.get();
            break;
         case EDIT:
            actionHandler = this.onEditAction.get();
            break;
         case DELETE:
            actionHandler = this.onDeleteAction.get();
            break;
         case EXPORT:
            actionHandler = this.onExportAction.get();
            break;
         case RELEASE_FOR_PRODUCTION:
            actionHandler = this.onReleaseForProductionAction.get();
            break;
         case RETRACT_FROM_PRODUCTION:
            actionHandler = this.onRetractFromProductionAction.get();
      }

      if (actionHandler != null) {
         actionHandler.run();
      }
   }

   public ObjectProperty<Runnable> onCutAction() {
      return this.onCutAction;
   }

   public ObjectProperty<Runnable> onCopyAction() {
      return this.onCopyAction;
   }

   public ObjectProperty<Runnable> onCopyPathAction() {
      return this.onCopyPathAction;
   }

   public void setOnPasteAction(Runnable onPasteAction, boolean invalidPasteTaget) {
      this.pasteTargetInvalid.set(invalidPasteTaget);
      this.onPasteAction.set(onPasteAction);
   }

   public ObjectProperty<Runnable> onEditAction() {
      return this.onEditAction;
   }

   public ObjectProperty<Runnable> onDeleteAction() {
      return this.onDeleteAction;
   }

   public ObjectProperty<Runnable> onExportAction() {
      return this.onExportAction;
   }

   public ObjectProperty<Runnable> onReleaseForProductionAction() {
      return this.onReleaseForProductionAction;
   }

   public ObjectProperty<Runnable> onRetractFromProductionAction() {
      return this.onRetractFromProductionAction;
   }

   public void setSelectedConfigurationTreeItem(ConfigurationTreeItem selectedConfigurationTreeItem) {
      this.selectedConfigurationTreeItem = selectedConfigurationTreeItem;
   }
}
