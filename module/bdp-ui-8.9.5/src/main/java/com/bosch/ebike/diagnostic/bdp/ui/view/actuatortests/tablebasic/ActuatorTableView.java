package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.ButtonCell;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.ButtonCellProperties;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.CheckBoxCell;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.CheckBoxCellProperties;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.IconTextCell;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.IconTextCellProperties;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.RadioButtonCell;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.RadioButtonCellProperties;
import java.util.Objects;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;

public class ActuatorTableView extends BdView<ActuatorTableViewModel> {
   @FXML
   BdTable<ActuatorBasicTableRow> tblTests;
   BdTableColumnPrefWidthManager<ActuatorBasicTableRow> columnPrefWidthManager;
   private TableColumn<ActuatorBasicTableRow, IconTextCellProperties> columnOne;
   private TableColumn<ActuatorBasicTableRow, ButtonCellProperties> columnErrorHint;
   private static final String TEST_COLUMN = "testColumn";
   private static final String STATUS_COLUMN = "statusColumn";
   private static final String ERROR_HINT_COLUMN = "errorHintColumn";
   private static final String FEEDBACK_COLUMN = "feedbackColumn";
   private static final String POSITIVE_FEEDBACK_COLUMN = "positiveFeedbackColumn";
   private static final String NEGATIVE_FEEDBACK_COLUMN = "negativeFeedbackColumn";
   private static final String TEST_COLUMN_HEADER_LABEL = "lblTestColumnHeader";
   private static final String ERROR_HINT_COLUMN_HEADER_LABEL = "lblErrorHintColumnHeader";
   private static final String STATUS_COLUMN_HEADER_LABEL = "lblStatusColumnHeader";
   private static final String FEEDBACK_COLUMN_HEADER_LABEL = "lblFeedbackColumnHeader";
   private static final String POSITIVE_FEEDBACK_COLUMN_HEADER_LABEL = "lblPositiveFeedbackColumnHeader";
   private static final String NEGATIVE_FEEDBACK_COLUMN_HEADER_LABEL = "lblNegativeFeedbackColumnHeader";

   @Override
   protected void doInitialize() {
      this.tblTests.setAutoRowHeight(true);
      this.columnOne = new TableColumn<>();
      this.columnOne.setId("testColumn");
      this.columnErrorHint = new TableColumn<>();
      this.columnErrorHint.setId("errorHintColumn");
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this.tblTests);
      BdLabel columnOneHeaderLabel = BdTable.getHeaderLabel(this.columnOne);
      columnOneHeaderLabel.setPreferNoEllipsis(true);
      columnOneHeaderLabel.textProperty().set("");
      columnOneHeaderLabel.setMaxLines(2);
      columnOneHeaderLabel.setId("lblTestColumnHeader");
      BdLabel columnErrorHintLabel = BdTable.getHeaderLabel(this.columnErrorHint);
      columnErrorHintLabel.setPreferNoEllipsis(true);
      columnErrorHintLabel.textProperty().set("");
      columnErrorHintLabel.setId("lblErrorHintColumnHeader");
      this.columnOne.setCellFactory(column -> new IconTextCell<>());
      this.columnOne.setCellValueFactory(param -> new SimpleObjectProperty<>(param.getValue().firstColumnProperties()));
      this.columnErrorHint.setCellFactory(column -> new ButtonCell<>());
      this.columnErrorHint.setCellValueFactory(param -> new SimpleObjectProperty<>(param.getValue().errorHintCellProperties()));
      ChangeListener<ActuatorBasicTable<? extends ActuatorBasicTableRow>> changeListener = (observable, oldValue, newValue) -> this.initTable(newValue);
      this.viewModel.tableProperty().addListener(changeListener);
      changeListener.changed(null, null, (ActuatorBasicTable<? extends ActuatorBasicTableRow>)this.viewModel.tableProperty().get());
   }

   private void initTable(ActuatorBasicTable<? extends ActuatorBasicTableRow> newValue) {
      this.removeOldTableBindingsListeners();
      if (Objects.nonNull(newValue)) {
         this.createNewTableBindingsListeners(newValue);
      }
   }

   private void createNewTableBindingsListeners(ActuatorBasicTable<? extends ActuatorBasicTableRow> table) {
      BdTable.getHeaderLabel(this.columnOne).textProperty().bind(table.firstColumnTitleTextProperty());
      this.tblTests.getColumns().add(this.columnOne);
      if (table instanceof ThreeColumnsIconTextCheckboxTableBase<?> threeColumnsIconTextCheckboxTableBase) {
         this.initThreeColumnsIconsTextsCheckboxTable(threeColumnsIconTextCheckboxTableBase);
      } else if (table instanceof ThreeColumnsRadioRadioTable<?> threeColumnsRadioRadioTable) {
         this.initThreeColumnsOptionOptionTable(threeColumnsRadioRadioTable);
      } else if (table instanceof TwoColumnsCheckboxTable twoColumnsCheckboxTable) {
         this.initTwoColumnsCheckboxTable(twoColumnsCheckboxTable);
      }

      this.tblTests.getColumns().add(this.columnErrorHint);
      this.columnOne.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(this.columnOne));
      ReadOnlyDoubleProperty columnOnePrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(this.columnOne);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnOne, columnOnePrefWidthProperty);
      this.columnOne.maxWidthProperty().bind(columnOnePrefWidthProperty);
      this.columnErrorHint.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(this.columnErrorHint));
      ReadOnlyDoubleProperty columnErrorHintPrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(this.columnErrorHint);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnErrorHint, columnErrorHintPrefWidthProperty);
      this.columnErrorHint.maxWidthProperty().bind(columnErrorHintPrefWidthProperty);
      // table ist ActuatorBasicTable<? extends ActuatorBasicTableRow> -> ObservableList<CAP#1>; die Liste selbst ist dieselbe
      ObservableList<ActuatorBasicTableRow> rows = (ObservableList<ActuatorBasicTableRow>)(ObservableList<?>)table.tableRows();
      this.tblTests.setItems(rows);
      this.setupColumns();
      this.tblTests.setDisableSelection(true);
   }

   private void setupColumns() {
      this.tblTests.getColumns().forEach(column -> {
         column.reorderableProperty().set(false);
         column.sortableProperty().set(false);
         column.editableProperty().set(false);
      });
   }

   private void removeOldTableBindingsListeners() {
      this.tblTests.getColumns().forEach(column -> {
         BdTable.getHeaderLabel((TableColumn<ActuatorBasicTableRow, ?>)column).textProperty().unbind();
         column.minWidthProperty().unbind();
      });
      this.tblTests.getColumns().clear();
      this.tblTests.setItems(null);
   }

   private void initThreeColumnsIconsTextsCheckboxTable(ThreeColumnsIconTextCheckboxTableBase<?> table) {
      TableColumn<ActuatorBasicTableRow, IconTextCellProperties> columnTwo = new TableColumn<>();
      columnTwo.setId("statusColumn");
      TableColumn<ActuatorBasicTableRow, CheckBoxCellProperties> columnThree = new TableColumn<>();
      columnThree.setId("feedbackColumn");
      BdLabel columnTwoLabel = BdTable.getHeaderLabel(columnTwo);
      columnTwoLabel.textProperty().bind(table.secondColumnTitleTextProperty());
      columnTwoLabel.setPreferNoEllipsis(true);
      columnTwoLabel.setMaxLines(2);
      columnTwoLabel.setId("lblStatusColumnHeader");
      BdLabel columnThreeLabel = BdTable.getHeaderLabel(columnThree);
      columnThreeLabel.textProperty().bind(table.thirdColumnTitleTextProperty());
      columnThreeLabel.setPreferNoEllipsis(true);
      columnThreeLabel.setMaxLines(2);
      columnThreeLabel.setId("lblFeedbackColumnHeader");
      columnTwo.setCellFactory(column -> new IconTextCell<>());
      columnTwo.setCellValueFactory(
         column -> new SimpleObjectProperty<>(((ThreeColumnsIconTextCheckboxTableRowBase)column.getValue()).secondColumnProperties())
      );
      columnThree.setCellFactory(column -> new CheckBoxCell<>());
      columnThree.setCellValueFactory(
         column -> new SimpleObjectProperty<>(((ThreeColumnsIconTextCheckboxTableRowBase)column.getValue()).thirdColumnProperties())
      );
      this.tblTests.getColumns().add(columnTwo);
      this.tblTests.getColumns().add(columnThree);
      columnTwo.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(columnTwo));
      ReadOnlyDoubleProperty columnTwoPrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(columnTwo);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnTwo, columnTwoPrefWidthProperty);
      columnTwo.maxWidthProperty().bind(columnTwoPrefWidthProperty);
      columnThree.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(columnThree));
      ReadOnlyDoubleProperty columnThreePrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(columnThree);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnThree, columnThreePrefWidthProperty);
      columnThree.maxWidthProperty().bind(columnThreePrefWidthProperty);
   }

   private void initThreeColumnsOptionOptionTable(ThreeColumnsRadioRadioTable<?> table) {
      TableColumn<ActuatorBasicTableRow, RadioButtonCellProperties> columnTwo = new TableColumn<>();
      TableColumn<ActuatorBasicTableRow, RadioButtonCellProperties> columnThree = new TableColumn<>();
      columnTwo.setId("positiveFeedbackColumn");
      columnThree.setId("negativeFeedbackColumn");
      BdLabel columnTwoLabel = BdTable.getHeaderLabel(columnTwo);
      columnTwoLabel.textProperty().bind(table.secondColumnTitleTextProperty());
      columnTwoLabel.setPreferNoEllipsis(true);
      columnTwoLabel.setMaxLines(2);
      columnTwoLabel.setId("lblPositiveFeedbackColumnHeader");
      BdLabel columnThreeLabel = BdTable.getHeaderLabel(columnThree);
      columnThreeLabel.textProperty().bind(table.thirdColumnTitleTextProperty());
      columnThreeLabel.setPreferNoEllipsis(true);
      columnThreeLabel.setMaxLines(2);
      columnThreeLabel.setId("lblNegativeFeedbackColumnHeader");
      columnTwo.setCellFactory(column -> new RadioButtonCell<>());
      columnTwo.setCellValueFactory(column -> new SimpleObjectProperty<>(((ThreeColumnsRadioRadioTableRow)column.getValue()).secondColumnProperties()));
      columnThree.setCellFactory(column -> new RadioButtonCell<>());
      columnThree.setCellValueFactory(column -> new SimpleObjectProperty<>(((ThreeColumnsRadioRadioTableRow)column.getValue()).thirdColumnProperties()));
      this.tblTests.getColumns().add(columnTwo);
      this.tblTests.getColumns().add(columnThree);
      columnTwo.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(columnTwo));
      ReadOnlyDoubleProperty columnTwoPrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(columnTwo);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnTwo, columnTwoPrefWidthProperty);
      columnTwo.maxWidthProperty().bind(columnTwoPrefWidthProperty);
      columnThree.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(columnThree));
      ReadOnlyDoubleProperty columnThreePrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(columnThree);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnThree, columnThreePrefWidthProperty);
      columnThree.maxWidthProperty().bind(columnThreePrefWidthProperty);
   }

   private void initTwoColumnsCheckboxTable(TwoColumnsCheckboxTable table) {
      TableColumn<ActuatorBasicTableRow, CheckBoxCellProperties> columnTwo = new TableColumn<>();
      columnTwo.setId("feedbackColumn");
      BdLabel columnTwoLabel = BdTable.getHeaderLabel(columnTwo);
      columnTwoLabel.textProperty().bind(table.secondColumnTitleTextProperty());
      columnTwoLabel.setPreferNoEllipsis(true);
      columnTwoLabel.setMaxLines(2);
      columnTwoLabel.setId("lblFeedbackColumnHeader");
      columnTwo.setCellFactory(column -> new CheckBoxCell<>());
      columnTwo.setCellValueFactory(column -> new SimpleObjectProperty<>(((TwoColumnsCheckboxTableRow)column.getValue()).secondColumnProperties()));
      this.tblTests.getColumns().add(columnTwo);
      columnTwo.minWidthProperty().bind(this.tblTests.evaluatedColumnMinWidthProperty(columnTwo));
      ReadOnlyDoubleProperty columnTwoPrefWidthProperty = this.tblTests.evaluatedColumnPrefWidthProperty(columnTwo);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnTwo, columnTwoPrefWidthProperty);
      columnTwo.maxWidthProperty().bind(columnTwoPrefWidthProperty);
   }
}
