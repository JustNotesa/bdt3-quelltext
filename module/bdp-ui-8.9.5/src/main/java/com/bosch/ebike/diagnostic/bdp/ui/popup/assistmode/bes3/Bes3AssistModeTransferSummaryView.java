package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes3;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.input.MouseEvent;

public class Bes3AssistModeTransferSummaryView extends BdView<Bes3AssistModeTransferSummaryViewModel> {
   @FXML
   private BdText txtTitle;
   @FXML
   private BdIconView icoClose;
   @FXML
   private BdTable<Bes3AssistModeTransfer> tblModes;
   @FXML
   private BdCallout calInfo;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnStartTransfer;
   private final TableColumn<Bes3AssistModeTransfer, String> columnOne = new TableColumn<>();
   private final TableColumn<Bes3AssistModeTransfer, String> columnTwo = new TableColumn<>();
   private final TableColumn<Bes3AssistModeTransfer, String> columnThree = new TableColumn<>();
   private BdTableColumnPrefWidthManager<Bes3AssistModeTransfer> columnPrefWidthManager;

   @Override
   protected void doInitialize() {
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this.tblModes);
      this.viewModel.getBtnCancelProperty().assign(this.btnCancel);
      this.viewModel.getBtnStartTransferProperty().assign(this.btnStartTransfer);
      this.icoClose.addEventHandler(MouseEvent.MOUSE_CLICKED, actionEvent -> this.viewModel.getBtnCancelProperty().getOnAction().handle(null));
      this.txtTitle.textProperty().bind(this.viewModel.titleTextBinding());
      this.viewModel.getCalInfoProperty().assign(this.calInfo);
      this.calInfo.labelTextProperty().bind(this.viewModel.infoText());
      this.initTable();
   }

   private void initTable() {
      this.initializeLabelColumn(this.columnOne, this.viewModel.firstColumTitle(), 1);
      this.initializeLabelColumn(this.columnTwo, this.viewModel.secondColumnTitle(), 1);
      this.initializeLabelColumn(this.columnThree, this.viewModel.thirdColumnTitle(), 3);
      this.columnOne
         .setCellValueFactory(
            cellData -> AssistModeAction.INSTALL.equals(cellData.getValue().getMode())
               ? this.viewModel.actionInstallText()
               : this.viewModel.actionDeinstallText()
         );
      this.columnTwo.setCellValueFactory(cellData -> cellData.getValue().getName());
      this.columnThree.setCellValueFactory(cellData -> cellData.getValue().getDescription());
      this.tblModes.getColumns().add(this.columnOne);
      this.tblModes.getColumns().add(this.columnTwo);
      this.tblModes.getColumns().add(this.columnThree);
      Bindings.bindContent(this.tblModes.getItems(), this.viewModel.getAssistModeList());
      // Bytecode: ObservableList.addListener(ListChangeListener)
      this.viewModel.getAssistModeList().addListener((ListChangeListener<Bes3AssistModeTransfer>) change -> this.tblModes.refreshLater());
      this.tblModes.setDisableSelection(true);
      this.tblModes.setAutoRowHeight(true);
      this.tblModes.setMaxHeight(320.0);
      this.tblModes.setMinHeight(320.0);
   }

   private void initializeLabelColumn(TableColumn<Bes3AssistModeTransfer, String> column, StringExpression columnHeaderStringExpression, int maxLines) {
      BdTable.getHeaderLabel(column).textProperty().bind(columnHeaderStringExpression);
      column.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(true);
         label.setPreferNoWordSplit(false);
         label.setMaxLines(maxLines);
      }));
      column.setReorderable(false);
      column.setSortable(false);
      column.minWidthProperty().bind(this.tblModes.evaluatedColumnMinWidthProperty(column));
      ReadOnlyDoubleProperty columnPrefWidthProperty = this.tblModes.evaluatedColumnPrefWidthProperty(column);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(column, columnPrefWidthProperty);
      column.maxWidthProperty().bind(columnPrefWidthProperty);
   }

   public BdText getTxtTitle() {
      return this.txtTitle;
   }

   public BdIconView getIcoClose() {
      return this.icoClose;
   }

   public BdTable<Bes3AssistModeTransfer> getTblModes() {
      return this.tblModes;
   }

   public BdCallout getCalInfo() {
      return this.calInfo;
   }

   public BdButton getBtnCancel() {
      return this.btnCancel;
   }

   public BdButton getBtnStartTransfer() {
      return this.btnStartTransfer;
   }
}
