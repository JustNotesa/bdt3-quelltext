package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes3;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableCellFactory;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts;
import com.google.inject.Inject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumnBase;
import javafx.scene.control.TableView;
import javafx.util.Callback;
import kotlin.Pair;

public class Bes3AssistModesTable extends BdTable<AssistMode> {
   protected SupportModeTableTexts supportModeTableTexts;
   protected BdTableColumnPrefWidthManager<AssistMode> columnPrefWidthManager;
   protected final TableColumn<AssistMode, AssistMode> columnAction = new TableColumn<>();
   protected final ObservableList<AssistMode> selectedItems = FXCollections.observableArrayList();
   private final Map<Integer, ReadOnlyDoubleProperty> columnMinWidthProperties;

   public ObservableList<AssistMode> selectedItems() {
      return this.selectedItems;
   }

   @Inject
   public Bes3AssistModesTable(BdPropertiesFactory propertiesFactory) {
      this.getStyleClass().add("assist-modes-table");
      this.supportModeTableTexts = propertiesFactory.createTextProperties(SupportModeTableTexts.class);
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this);
      this.columnMinWidthProperties = new HashMap<>();
      this.configureTable();
      this.configureColumnHeaderAndCells();
      this.configureSelectedItems();
   }

   public Map<Integer, ReadOnlyDoubleProperty> getColumnMinWidthProperties() {
      return this.columnMinWidthProperties;
   }

   private void configureTable() {
      this.setAutoRowHeight(true);
      this.setDisableSelection(true);
   }

   private void configureSelectedItems() {
      Consumer<ObservableList<AssistMode>> unselectRemovedItems = assistModes -> ListenerHandle.<AssistMode>createReadableFor(
            assistModes, addedItem -> {}, removed -> this.selectedItems.remove(removed)
         )
         .subscribeUntilChangeOf(this.itemsProperty());
      unselectRemovedItems.accept(this.itemsProperty().get());
      ListenerHandle.<ObservableList<AssistMode>>createFor(this.itemsProperty(), (obs, oldItemsList, newItemsList) -> {
         if (oldItemsList != null) {
            oldItemsList.forEach(this.selectedItems::remove);
         }

         if (newItemsList != null) {
            unselectRemovedItems.accept(newItemsList);
         }
      }).subscribe();
   }

   private void configureHeader(TableColumn<AssistMode, ?> tableColumn, StringBinding textBinding) {
      BdLabel headerLabel = BdTable.getHeaderLabel(tableColumn);
      headerLabel.setPreferNoEllipsis(true);
      headerLabel.setMaxLines(1);
      headerLabel.textProperty().bind(textBinding);
   }

   public ObservableList<AssistMode> getSelectedItems() {
      return this.selectedItems;
   }

   public void setColumnActionCheckBoxTxt(StringBinding columnActionCheckBoxTxt) {
      this.columnAction.setCellFactory(this.createCheckboxCellFactory(columnActionCheckBoxTxt));
   }

   private void configureColumnHeaderAndCells() {
      this.addTextColumn(this.supportModeTableTexts.displayName(), false, AssistMode::getName);
      this.addTextColumn(this.supportModeTableTexts.description(), true, AssistMode::getDescription);
      this.configureHeader(this.columnAction, this.supportModeTableTexts.action());
      this.columnAction.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue()));
      this.columnAction.setResizable(false);
      this.columnAction.setSortable(false);
      this.configureColumnWidthAndAddColumn(this.columnAction, false);
   }

   private void configureColumnWidthAndAddColumn(TableColumn<AssistMode, ?> column, boolean fillWidth) {
      ReadOnlyDoubleProperty columnMinWidthProperty = this.evaluatedColumnMinWidthProperty(column);
      column.minWidthProperty().bind(columnMinWidthProperty);
      ReadOnlyDoubleProperty columnPrefWidthProperty = this.evaluatedColumnPrefWidthProperty(column);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(column, columnPrefWidthProperty);
      if (!fillWidth) {
         this.columnMinWidthProperties.put(this.getColumns().size(), columnMinWidthProperty);
         column.maxWidthProperty().bind(columnPrefWidthProperty);
      }

      this.getColumns().add(column);
   }

   public void alignColumns(Bes3AssistModesTable that) {
      int[] columnIndexes = new int[]{0, 2};
      IntStream.of(columnIndexes)
         .forEach(
            idx -> {
               ReadOnlyDoubleProperty thisColumnMinWidthProperty = this.getColumnMinWidthProperties().get(idx);
               ReadOnlyDoubleProperty thatColumnMinWidthProperty = that.getColumnMinWidthProperties().get(idx);
               NumberBinding jointColumnMinWidthProperty = Bindings.max(thisColumnMinWidthProperty, thatColumnMinWidthProperty);
               Stream.of(this, that)
                  .map(TableView::getColumns)
                  .map(columns -> (TableColumn)columns.get(idx))
                  .map(TableColumnBase::minWidthProperty)
                  .forEach(minWidthProperty -> minWidthProperty.bind(jointColumnMinWidthProperty));
            }
         );
   }

   private Callback<TableColumn<AssistMode, String>, TableCell<AssistMode, String>> getLabelCell() {
      return BdTable.createLabelCellFactory(label -> label.setPreferNoEllipsis(true));
   }

   private void addTextColumn(StringBinding columnHeader, boolean fillWidth, Function<AssistMode, String> valueFn) {
      TableColumn<AssistMode, String> tableColumn = new TableColumn<>();
      BdLabel label = BdTable.getHeaderLabel(tableColumn);
      label.setPreferNoEllipsis(true);
      label.setMaxLines(1);
      label.textProperty().bind(columnHeader);
      tableColumn.setCellFactory(this.getLabelCell());
      tableColumn.setCellValueFactory(cellData -> new SimpleStringProperty(valueFn.apply(cellData.getValue())));
      tableColumn.setReorderable(false);
      tableColumn.setSortable(false);
      this.configureColumnWidthAndAddColumn(tableColumn, fillWidth);
   }

   private Callback<TableColumn<AssistMode, AssistMode>, TableCell<AssistMode, AssistMode>> createCheckboxCellFactory(StringBinding columnActionTxt) {
      return ignore -> new BdTableCellFactory<>(
         () -> {
            BdCheckbox checkbox = new BdCheckbox();
            checkbox.labelTextProperty().bind(columnActionTxt);
            return checkbox;
         },
         (cell, checkbox, value) -> {
            Runnable cleanupAction = null;
            if (value != null) {
               boolean selectedItem = this.selectedItems.contains(value);
               checkbox.selectedProperty().set(selectedItem);
               ReadableChangeListenerHandle<Boolean> updateSelectedItemsHandle = ListenerHandle.<Boolean>createReadableFor(
                     checkbox.selectedProperty(), selected -> {
                        if (Boolean.TRUE.equals(selected)) {
                           this.selectedItems.add(value);
                        } else {
                           this.selectedItems.remove(value);
                        }
                     }
                  )
                  .subscribe();
               cleanupAction = () -> {
                  updateSelectedItemsHandle.unsubscribe();
                  checkbox.selectedProperty().unbind();
                  checkbox.selectedProperty().set(false);
               };
            }

            return new Pair<>(cleanupAction, List.of());
         }
      );
   }
}
