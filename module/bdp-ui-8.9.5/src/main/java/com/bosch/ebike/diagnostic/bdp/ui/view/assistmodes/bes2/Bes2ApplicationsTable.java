package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2;

import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.RadioButtonCell;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.RadioButtonCellProperties;
import java.util.HashMap;
import java.util.Map;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;

public class Bes2ApplicationsTable extends BdTable<Bes2DuApplication> {
   private Bes2ApplicationsTableTexts texts;
   private final BdTableColumnPrefWidthManager<Bes2DuApplication> columnPrefWidthManager;
   private final Map<Integer, ReadOnlyDoubleProperty> columnMinWidthProperties = new HashMap<>();
   private final ObjectProperty<Bes2DuApplication> selectedApplication = new SimpleObjectProperty<>();

   public Bes2ApplicationsTable() {
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this);
   }

   public void configure(Bes2ApplicationsTable.Type type, ObservableList<Bes2DuApplication> items, Bes2ApplicationsTableTexts texts) {
      super.setItems(items);
      this.texts = texts;
      switch (type) {
         case INSTALLED:
            this.setInstalledType();
            break;
         case AVAILABLE:
            this.setAvailableType();
      }

      this.setAutoRowHeight(true);
      this.setDisableSelection(true);
   }

   private void setInstalledType() {
      this.setPlaceholder(this.createPLaceHolder(this.texts.placeholderInstalled()));
      this.getColumns().add(this.createNameColumn());
      this.getColumns().add(this.createModelColumn());
      this.getColumns().add(this.createDescriptionColumn());
   }

   private void setAvailableType() {
      this.setPlaceholder(this.createPLaceHolder(this.texts.placeholderAvailable()));
      this.getColumns().add(this.createNameColumn());
      this.getColumns().add(this.createModelColumn());
      this.getColumns().add(this.createDescriptionColumn());
      this.getColumns().add(this.createSelectColumn());
      // Bytecode: ObservableList.addListener(ListChangeListener)
      this.getItems().addListener((ListChangeListener<Bes2DuApplication>) c -> this.selectedApplication.set(null));
   }

   private Node createPLaceHolder(StringBinding textProperty) {
      BdIconView icon = new BdIconView(BdIcon.INFO_I_FRAME, "placeholder-icon");
      BdText text = new BdText(textProperty);
      text.getStyleClass().add("placeholder-text");
      HBox box = new HBox(icon, text);
      box.getStyleClass().add("placeholder");
      box.setAlignment(Pos.CENTER);
      return box;
   }

   private TableColumn<Bes2DuApplication, String> createNameColumn() {
      TableColumn<Bes2DuApplication, String> column = this.createTextColumn(this.texts.headingId());
      column.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
      this.configureColumnWidth(column, false);
      return column;
   }

   private TableColumn<Bes2DuApplication, String> createModelColumn() {
      TableColumn<Bes2DuApplication, String> column = this.createTextColumn(this.texts.headingName());
      column.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getBikeModel()));
      this.configureColumnWidth(column, false);
      return column;
   }

   private TableColumn<Bes2DuApplication, String> createDescriptionColumn() {
      TableColumn<Bes2DuApplication, String> column = this.createTextColumn(this.texts.headingDescription());
      column.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLocalizedReleaseNotes()));
      this.configureColumnWidth(column, true);
      return column;
   }

   private TableColumn<Bes2DuApplication, String> createTextColumn(StringBinding heading) {
      TableColumn<Bes2DuApplication, String> column = new TableColumn<>();
      this.configureHeader(column, heading);
      column.setReorderable(false);
      column.setSortable(false);
      column.setResizable(false);
      column.setCellFactory(BdTable.createLabelCellFactory(label -> label.setPreferNoEllipsis(true)));
      return column;
   }

   private TableColumn<Bes2DuApplication, RadioButtonCellProperties> createSelectColumn() {
      TableColumn<Bes2DuApplication, RadioButtonCellProperties> column = new TableColumn<>();
      this.configureHeader(column, this.texts.headingSelection());
      column.setReorderable(false);
      column.setSortable(false);
      column.setResizable(false);
      ToggleGroup toggleGroup = new ToggleGroup();
      column.setCellFactory(col -> new RadioButtonCell<>());
      column.setCellValueFactory(cellData -> {
         RadioButtonCellProperties radioButtonCellProperties = new RadioButtonCellProperties();
         radioButtonCellProperties.radioButton().toggleGroupProperty().set(toggleGroup);
         radioButtonCellProperties.radioButton().selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
               this.selectedApplication.set((Bes2DuApplication)cellData.getValue());
            }
         });
         return new SimpleObjectProperty<>(radioButtonCellProperties);
      });
      this.configureColumnWidth(column, false);
      return column;
   }

   private void configureHeader(TableColumn<?, ?> column, StringBinding heading) {
      BdLabel label = BdTable.getHeaderLabel(column);
      label.setPreferNoEllipsis(true);
      label.setMaxLines(1);
      label.textProperty().bind(heading);
   }

   private void configureColumnWidth(TableColumn<Bes2DuApplication, ?> column, boolean fillWidth) {
      ReadOnlyDoubleProperty columnMinWidthProperty = this.evaluatedColumnMinWidthProperty(column);
      column.minWidthProperty().bind(columnMinWidthProperty);
      ReadOnlyDoubleProperty columnPrefWidthProperty = this.evaluatedColumnPrefWidthProperty(column);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(column, columnPrefWidthProperty);
      if (!fillWidth) {
         this.columnMinWidthProperties.put(this.getColumns().size(), columnMinWidthProperty);
         column.maxWidthProperty().bind(columnPrefWidthProperty);
      }
   }

   public ObjectProperty<Bes2DuApplication> selectedApplicationProperty() {
      return this.selectedApplication;
   }

   public enum Type {
      INSTALLED,
      AVAILABLE;
   }
}
