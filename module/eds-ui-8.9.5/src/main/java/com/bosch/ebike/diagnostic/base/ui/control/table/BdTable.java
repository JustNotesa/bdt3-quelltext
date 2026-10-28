package com.bosch.ebike.diagnostic.base.ui.control.table;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLayoutBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckboxProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.SizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.TableColumnHeaderSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.TableColumnSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.TableHeaderRowSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.TableViewSizeProperties;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.control.skin.TableHeaderRow;
import javafx.util.Callback;
import kotlin.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdTable<T> extends TableView<T> implements BdTableBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdTable.class);
   protected static PseudoClass PSEUDO_CLASS_SELECTION_ENABLED = PseudoClass.getPseudoClass("selectionEnabled");
   protected static PseudoClass PSEUDO_CLASS_HEADLESS_MODE = PseudoClass.getPseudoClass("headlessMode");
   protected static PseudoClass PSEUDO_CLASS_RESIZABLE = PseudoClass.getPseudoClass("resizable");
   protected static PseudoClass PSEUDO_CLASS_NO_BORDER = PseudoClass.getPseudoClass("noBorder");
   protected final BooleanProperty autoRowHeightProperty = new SimpleBooleanProperty(false);
   protected final ObjectProperty<ContextMenu> rowContextMenuProperty = new SimpleObjectProperty<>();
   protected final ObjectProperty<ContextMenu> emptyRowContextMenuProperty = new SimpleObjectProperty<>();
   protected BooleanProperty initializedProperty = new SimpleBooleanProperty(false);
   protected final BooleanProperty disableSelectionProperty = new SimpleBooleanProperty(false);
   protected final BooleanProperty headlessModeProperty = new SimpleBooleanProperty(false);
   protected final ObservableList<TableRow<T>> relevantRows = TableViewLayout.relevantRows(this);
   protected final BooleanProperty noBorderAtLastRowProperty = new SimpleBooleanProperty(false);
   private final ControlLayoutBehavior layoutData;
   private final BooleanProperty layoutRefreshProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty refreshRequestedProperty = new SimpleBooleanProperty(false);
   int rowCount = 0;
   private ReadOnlyDoubleProperty _headerRowMinHeightProperty = null;
   Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedColumnHeaderMinWidthProperties = new HashMap<>();
   Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedColumnHeaderPrefWidthProperties = new HashMap<>();
   Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedColumnCellsMinWidthProperties = new HashMap<>();
   Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedColumnCellsPrefWidthProperties = new HashMap<>();
   Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedColumnMinWidthProperties = new HashMap<>();
   Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedColumnPrefWidthProperties = new HashMap<>();
   public static final double MIN_SHEET_HEIGHT = 40.0;
   private final DoubleProperty minSheetHeightProperty = new SimpleDoubleProperty(40.0);
   ReadOnlyDoubleProperty _evaluatedTableHeightProperty = null;

   public BooleanProperty autoRowHeightProperty() {
      return this.autoRowHeightProperty;
   }

   public void setAutoRowHeight(boolean autoRowHeight) {
      this.autoRowHeightProperty.set(autoRowHeight);
   }

   public boolean getAutoRowHeight() {
      return this.autoRowHeightProperty.get();
   }

   public ObjectProperty<ContextMenu> rowContextMenuProperty() {
      return this.rowContextMenuProperty;
   }

   public void setRowContextMenu(ContextMenu contextMenu) {
      this.rowContextMenuProperty().set(contextMenu);
   }

   public ContextMenu getRowContextMenu() {
      return this.rowContextMenuProperty().get();
   }

   public ObjectProperty<ContextMenu> emptyRowContextMenuProperty() {
      return this.emptyRowContextMenuProperty;
   }

   public void setEmptyRowContextMenu(ContextMenu contextMenu) {
      this.emptyRowContextMenuProperty().set(contextMenu);
   }

   public ContextMenu getEmptyRowContextMenu() {
      return this.emptyRowContextMenuProperty().get();
   }

   public ReadOnlyBooleanProperty initializedProperty() {
      return this.initializedProperty;
   }

   public boolean isInitialized() {
      return this.initializedProperty().get();
   }

   public BooleanProperty disableSelectionProperty() {
      return this.disableSelectionProperty;
   }

   public void setDisableSelection(boolean disable) {
      this.disableSelectionProperty.set(disable);
   }

   public boolean getDisableSelection() {
      return this.disableSelectionProperty.get();
   }

   public BooleanProperty getHeadlessModeProperty() {
      return this.headlessModeProperty;
   }

   public void setHeadlessMode(boolean enabled) {
      this.headlessModeProperty.set(enabled);
   }

   public boolean getHeadlessMode() {
      return this.headlessModeProperty.get();
   }

   public ObservableList<TableRow<T>> getRelevantRows() {
      return this.relevantRows;
   }

   public BooleanProperty noBorderAtLastRowProperty() {
      return this.noBorderAtLastRowProperty;
   }

   public void setNoBorderAtLastRowProperty(boolean enabled) {
      this.noBorderAtLastRowProperty.set(enabled);
   }

   public boolean getNoBorderAtLastRowProperty() {
      return this.noBorderAtLastRowProperty.get();
   }

   public void sortFor(TableColumn<T, ?> column) {
      this.getSortOrder().clear();
      this.getSortOrder().add(column);
   }

   public void sortFor(TableColumn<T, ?> column, SortType sortType) {
      column.setSortType(sortType);
      this.sortFor(column);
   }

   public void clearSortSettings() {
      this.getSortOrder().clear();
   }

   @Override
   public ControlLayout getLayoutImpl() {
      return this.layoutData;
   }

   public BdTable() {
      super(FXCollections.observableArrayList());
      this.layoutData = new ControlLayoutBehavior(this);
      this.getStyleClass().add("bd-table-view");
      this.addSingleLayoutRefreshBehavior();
      this.addSingleRefreshRequestBehavior();
      this.addSortBehavior();
      this.addRowBehavior();
      this.addSelectionBehavior();
      this.addResizableBehavior();
      this.addHeadlessModeSupport();
      this.addLayoutMonitoring();
      this.addHeaderAutoHeightBehavior();
      this.addNoBorderAtLastRowBehavior();
      this.addPostLayoutAction(() -> {
         this.initializedProperty.set(true);
         Platform.runLater(() -> this.setVisible(true));
      }, ControlLayout.Frequency.ONCE);
      ListenerHandle.createReadableFor(this.autoRowHeightProperty, this::requestLayoutRefresh).subscribe();
      this.setVisible(false);
      ListenerHandle.<ObservableList<T>>createReadableFor(
            this.itemsProperty(), () -> LOGGER.warn("CAUTION: do not replace the initial items list instance but rather keep and reuse it!")
         )
         .subscribe();
   }

   public void requestLayoutRefresh() {
      this.layoutRefreshProperty.set(true);
   }

   void addSingleLayoutRefreshBehavior() {
      ListenerHandle.<Boolean>createReadableFor(this.layoutRefreshProperty, layoutRequested -> {
         if (Boolean.TRUE.equals(layoutRequested)) {
            this.addPostLayoutAction(() -> {
               TableViewLayout.refreshLayout(this);
               this.layoutRefreshProperty.set(false);
            }, ControlLayout.Frequency.ONCE);
         }
      }).readAndSubscribe();
   }

   public void refreshLater() {
      this.refreshRequestedProperty.set(true);
   }

   void addSingleRefreshRequestBehavior() {
      ListenerHandle.<Boolean>createReadableFor(this.refreshRequestedProperty, refreshRequested -> {
         if (Boolean.TRUE.equals(refreshRequested)) {
            this.addPostLayoutAction(() -> {
               this.refresh();
               this.refreshRequestedProperty.set(false);
            }, ControlLayout.Frequency.ONCE);
         }
      }).readAndSubscribe();
   }

   void addSortBehavior() {
      ListenerHandle.<ObservableList<T>>createReadableFor(
            this.itemsProperty(),
            () -> {
               ObservableList<T> items = this.getItems();
               if (items != null) {
                  ListenerHandle.<T>createReadableFor(items, () -> this.addPostLayoutAction(this::sort, ControlLayout.Frequency.ONCE), true)
                     .readAndSubscribeUntilChangeOf(this.itemsProperty());
               }
            }
         )
         .readAndSubscribe();
   }

   protected BdTableRow<T> createTableRow() {
      return new BdTableRow<>();
   }

   void addRowBehavior() {
      this.setRowFactory(ignore -> {
         BdTableRow<T> row = this.createTableRow();
         row.setId("bdTableRow" + this.rowCount++);
         WeakReference<BdTableRow<T>> weakRow = new WeakReference<>(row);
         row.autoHeightProperty().bind(this.autoRowHeightProperty);
         ListenerHandle.<Boolean>createReadableFor(row.emptyProperty(), empty -> {
            BdTableRow<T> rowRef = weakRow.get();
            if (rowRef != null) {
               rowRef.contextMenuProperty().unbind();
               if (Boolean.FALSE.equals(empty)) {
                  rowRef.contextMenuProperty().bind(this.rowContextMenuProperty());
               } else {
                  rowRef.contextMenuProperty().bind(this.emptyRowContextMenuProperty());
               }
            }
         }).readAndSubscribe();
         return row;
      });
   }

   void addSelectionBehavior() {
      ListenerHandle.<Boolean>createReadableFor(
            this.disableSelectionProperty, disabled -> this.pseudoClassStateChanged(PSEUDO_CLASS_SELECTION_ENABLED, !disabled)
         )
         .readAndSubscribe();
   }

   void addResizableBehavior() {
      Consumer<TableColumn<T, ?>> addResizableBehavior = column -> this.addPostLayoutAction(
         () -> {
            Runnable evaluateResizePseudoClass = () -> {
               if (this.isVisible() && column.isVisible()) {
                  try {
                     TableViewLayout.getColumnResizeNode(column).pseudoClassStateChanged(PSEUDO_CLASS_RESIZABLE, column.isResizable());
                  } catch (TableViewLayout.LayoutException e) {
                     LOGGER.error("Error accessing column header.", e);
                  }
               }
            };
            ListenerHandle.createReadableFor(column.resizableProperty(), evaluateResizePseudoClass)
               .readAndSubscribeUntilObjectRemoved(this.getColumns(), column);
            ListenerHandle.<Boolean>createReadableFor(
                  column.visibleProperty(), () -> this.addPostLayoutAction(evaluateResizePseudoClass, ControlLayout.Frequency.ONCE)
               )
               .readAndSubscribeUntilObjectRemoved(this.getColumns(), column);
         },
         ControlLayout.Frequency.ONCE
      );
      ListenerHandle.createReadableFor(this.getColumns(), addResizableBehavior, null).subscribe();
   }

   void addHeadlessModeSupport() {
      ListenerHandle.<Boolean>createReadableFor(this.headlessModeProperty, headless -> this.pseudoClassStateChanged(PSEUDO_CLASS_HEADLESS_MODE, headless))
         .readAndSubscribe();
   }

   void addLayoutMonitoring() {
      Consumer<TableColumn<T, ?>> monitorHeader = column -> ListenerHandle.<String>createReadableFor(column.textProperty(), text -> {
         if (text != null && !text.isEmpty()) {
            LOGGER.error("there should be no text assigned directly to the column (use headerTextProperty instead of textProperty");
         }
      }).readAndSubscribeUntilObjectRemoved(this.getColumns(), column);
      this.getColumns().forEach(monitorHeader);
      ListenerHandle.createReadableFor(this.getColumns(), monitorHeader, null).subscribe();
   }

   void addHeaderAutoHeightBehavior() {
      BdListenerUtils.onceWhen(this.initializedProperty, () -> Platform.runLater(() -> {
         this._headerRowMinHeightProperty = TableHeaderRowSizeProperties.evaluatedHeightProperty(this, SizeProperties.Type.MIN);

         try {
            TableHeaderRow headerRow = TableViewLayout.getTableHeaderRow(this);
            headerRow.prefHeightProperty().bind(this._headerRowMinHeightProperty);
            headerRow.setMinHeight(Double.NEGATIVE_INFINITY);
         } catch (TableViewLayout.LayoutException e) {
            LOGGER.error("Error accessing header row.", e);
         }

         ListenerHandle.createReadableFor(this._headerRowMinHeightProperty, this::requestLayoutRefresh).subscribe();
      }));
   }

   void addNoBorderAtLastRowBehavior() {
      Runnable updateRowBorders = () -> this.relevantRows
         .forEach(
            row -> row.pseudoClassStateChanged(
               PSEUDO_CLASS_NO_BORDER, this.noBorderAtLastRowProperty.get() && (this.relevantRows.isEmpty() || row.getIndex() == this.relevantRows.size() - 1)
            )
         );
      ListenerHandle.createReadableFor(this.noBorderAtLastRowProperty, updateRowBorders).subscribe();
      ListenerHandle.createReadableFor(this.relevantRows, updateRowBorders).subscribe();
      updateRowBorders.run();
   }

   public ReadOnlyDoubleProperty evaluatedColumnHeaderMinWidthProperty(TableColumn<T, ?> column) {
      return this.evaluatedColumnHeaderMinWidthProperties
         .computeIfAbsent(column, col -> this.evaluatedColumnHeaderWidthProperty((TableColumn<T, ?>)col, SizeProperties.Type.MIN));
   }

   public ReadOnlyDoubleProperty evaluatedColumnHeaderPrefWidthProperty(TableColumn<T, ?> column) {
      return this.evaluatedColumnHeaderPrefWidthProperties
         .computeIfAbsent(column, col -> this.evaluatedColumnHeaderWidthProperty((TableColumn<T, ?>)col, SizeProperties.Type.PREF));
   }

   ReadOnlyDoubleProperty evaluatedColumnHeaderWidthProperty(final TableColumn<T, ?> column, final SizeProperties.Type withType) {
      return new SimpleDoubleProperty() {
         ReadOnlyDoubleProperty evaluatedColumnHeaderWidthProperty = null;

         {
            BdListenerUtils.onceWhen(
               BdTable.this.initializedProperty,
               () -> {
                  try {
                     this.evaluatedColumnHeaderWidthProperty = TableColumnHeaderSizeProperties.evaluatedSizeProperty(
                        TableViewLayout.columnHeaderProperty(column), SizeProperties.Dimension.WIDTH, withType
                     );
                     this.bind(this.evaluatedColumnHeaderWidthProperty);
                  } catch (TableViewLayout.LayoutException e) {
                     BdTable.LOGGER.error("Error accessing column header.", e);
                  }
               }
            );
         }
      };
   }

   public ReadOnlyDoubleProperty evaluatedColumnCellsMinWidthProperty(TableColumn<T, ?> column) {
      return this.evaluatedColumnCellsMinWidthProperties
         .computeIfAbsent(column, col -> this.evaluatedColumnCellsWidthProperty((TableColumn<T, ?>)col, SizeProperties.Type.MIN));
   }

   public ReadOnlyDoubleProperty evaluatedColumnCellsPrefWidthProperty(TableColumn<T, ?> column) {
      return this.evaluatedColumnCellsPrefWidthProperties
         .computeIfAbsent(column, col -> this.evaluatedColumnCellsWidthProperty((TableColumn<T, ?>)col, SizeProperties.Type.PREF));
   }

   ReadOnlyDoubleProperty evaluatedColumnCellsWidthProperty(final TableColumn<T, ?> column, final SizeProperties.Type withType) {
      return new SimpleDoubleProperty() {
         ReadOnlyDoubleProperty columnCellsWidthProperty = null;

         {
            BdListenerUtils.onceWhen(BdTable.this.initializedProperty, () -> {
               this.columnCellsWidthProperty = TableColumnSizeProperties.evaluatedCellsWidthProperty(column, withType);
               this.bind(this.columnCellsWidthProperty);
            });
         }
      };
   }

   public ReadOnlyDoubleProperty evaluatedColumnMinWidthProperty(TableColumn<T, ?> column) {
      return this.evaluatedColumnMinWidthProperties
         .computeIfAbsent(column, col -> this.evaluatedColumnWidthProperty((TableColumn<T, ?>)col, SizeProperties.Type.MIN));
   }

   public ReadOnlyDoubleProperty evaluatedColumnPrefWidthProperty(TableColumn<T, ?> column) {
      return this.evaluatedColumnPrefWidthProperties
         .computeIfAbsent(column, col -> this.evaluatedColumnWidthProperty((TableColumn<T, ?>)col, SizeProperties.Type.PREF));
   }

   ReadOnlyDoubleProperty evaluatedColumnWidthProperty(final TableColumn<T, ?> column, final SizeProperties.Type withType) {
      return new SimpleDoubleProperty() {
         ReadOnlyDoubleProperty evaluatedColumHeaderWidthProperty = null;
         ReadOnlyDoubleProperty evaluatedColumCellsWidthProperty = null;

         {
            BdListenerUtils.onceWhen(BdTable.this.initializedProperty, () -> {
               this.evaluatedColumHeaderWidthProperty = BdTable.this.evaluatedColumnHeaderWidthProperty(column, withType);
               this.evaluatedColumCellsWidthProperty = BdTable.this.evaluatedColumnCellsWidthProperty(column, withType);
               ListenerHandle.createReadableFor(this.evaluatedColumHeaderWidthProperty, this::update).subscribe();
               ListenerHandle.createReadableFor(this.evaluatedColumCellsWidthProperty, this::update).subscribe();
               this.update();
            });
         }

         void update() {
            double columnWidth = Math.max(this.evaluatedColumHeaderWidthProperty.get(), this.evaluatedColumCellsWidthProperty.get());
            this.set(columnWidth);
            BdTable.this.requestLayoutRefresh();
         }
      };
   }

   public DoubleProperty minSheetHeightProperty() {
      return this.minSheetHeightProperty;
   }

   ReadOnlyDoubleProperty evaluatedTableHeightProperty() {
      final BdTable<T> me = this;
      if (this._evaluatedTableHeightProperty == null) {
         this._evaluatedTableHeightProperty = new SimpleDoubleProperty() {
            ReadOnlyDoubleProperty evaluatedTableHeightProperty = null;

            {
               BdListenerUtils.onceWhen(BdTable.this.initializedProperty, () -> {
                  this.evaluatedTableHeightProperty = TableViewSizeProperties.evaluatedHeightProperty(me, BdTable.this.minSheetHeightProperty);
                  ListenerHandle.<Number>createReadableFor(this.evaluatedTableHeightProperty, () -> {
                     if (BdTable.this.minHeightProperty().get() == -1.0 || BdTable.this.prefHeightProperty().get() == -1.0) {
                        Platform.runLater(() -> {
                           BdTable.this.requestLayout();
                           BdTable.this.requestParentLayout();
                        });
                     }
                  }).readAndSubscribe();
                  this.bind(this.evaluatedTableHeightProperty);
               });
            }
         };
      }

      return this._evaluatedTableHeightProperty;
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      double evaluatedTableHeight = this.evaluatedTableHeightProperty().get();
      return 0.0 < evaluatedTableHeight ? evaluatedTableHeight : super.computeMinHeight(forWidth);
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      double evaluatedTableHeight = this.evaluatedTableHeightProperty().get();
      return 0.0 < evaluatedTableHeight ? evaluatedTableHeight : super.computeMinHeight(forWidth);
   }

   public static <T> BdLabel getHeaderLabel(TableColumn<T, ?> column) throws TableViewLayout.LayoutException {
      if (column.getGraphic() != null) {
         if (column.getGraphic() instanceof BdLabel) {
            return (BdLabel)column.getGraphic();
         } else {
            throw new TableViewLayout.LayoutException("unable to extract header label");
         }
      } else {
         BdLabel headerLabel = new BdLabel();
         headerLabel.getStyleClass().add("bd-font-weight--bold");
         headerLabel.setPreferNoWordSplit(true);
         headerLabel.setPreferNoEllipsis(false);
         headerLabel.setMaxLines(1);
         column.setGraphic(headerLabel);
         return headerLabel;
      }
   }

   public static <T, S> Callback<TableColumn<T, S>, TableCell<T, S>> createIconCellFactory(
      Consumer<BdIconView> configureIcon, BdTableCellFactory.OnItemUpdate<BdIconView, S> updateIcon
   ) {
      return ignore -> new BdTableCellFactory<>(() -> {
         BdIconView iconView = new BdIconView();
         if (null != configureIcon) {
            configureIcon.accept(iconView);
         }

         return iconView;
      }, updateIcon);
   }

   public static <T, S> Callback<TableColumn<T, S>, TableCell<T, S>> createCheckboxCellFactory(
      Consumer<BdCheckboxProperty> configureCheckbox, BdTableCellFactory.OnItemUpdate<BdCheckbox, S> updateCheckbox
   ) {
      return ignore -> new BdTableCellFactory<>(() -> {
         BdCheckbox checkbox = new BdCheckbox();
         BdCheckboxProperty checkboxProperty = new BdCheckboxProperty();
         if (null != configureCheckbox) {
            configureCheckbox.accept(checkboxProperty);
         }

         checkboxProperty.assign(checkbox);
         return checkbox;
      }, updateCheckbox);
   }

   public static <T> Callback<TableColumn<T, BooleanProperty>, TableCell<T, BooleanProperty>> createCheckboxCellFactory(
      Consumer<BdCheckboxProperty> configureCheckbox
   ) {
      return createCheckboxCellFactory(configureCheckbox, (cell, checkbox, selectedProperty) -> {
         Runnable cleanupAction = null;
         if (selectedProperty != null) {
            checkbox.selectedProperty().bindBidirectional(selectedProperty);
            cleanupAction = () -> {
               checkbox.selectedProperty().unbindBidirectional(selectedProperty);
               checkbox.selectedProperty().set(false);
            };
         }

         return new Pair<>(cleanupAction, List.of());
      });
   }

   public static <T> Callback<TableColumn<T, String>, TableCell<T, String>> createLabelCellFactory(
      Consumer<BdLabel> configureLabel, BdTableCellFactory.OnItemUpdate<BdLabel, String> updateLabel
   ) {
      return ignore -> new BdTableCellFactory<>(() -> {
         BdLabel label = new BdLabel();
         if (null != configureLabel) {
            configureLabel.accept(label);
         }

         return label;
      }, updateLabel);
   }

   public static <T> Callback<TableColumn<T, String>, TableCell<T, String>> createLabelCellFactory(Consumer<BdLabel> configureLabel) {
      return createLabelCellFactory(configureLabel, (cell, label, text) -> {
         label.textProperty().setValue(text);
         return new Pair<>(null, List.of());
      });
   }

   @Override
   protected void layoutChildren() {
      super.layoutChildren();
      this.layoutData.performPostLayoutChildren();
   }
}
