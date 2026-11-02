package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.collections.ListChangeListener.Change;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.input.MouseEvent;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0002J,\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0012\u0010\u0004\u001a\u00020\u00058\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00148\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00168\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryView;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdView;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransferSummaryViewModel;",
         "()V",
         "btnCancel",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButton;",
         "btnStartTransfer",
         "calInfo",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCallout;",
         "columnOne",
         "Ljavafx/scene/control/TableColumn;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/popup/assistmode/bes2/Bes2AssistModeTransfer;",
         "",
         "columnPrefWidthManager",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/table/BdTableColumnPrefWidthManager;",
         "columnThree",
         "columnTwo",
         "icoClose",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIconView;",
         "tblModes",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/table/BdTable;",
         "txtTitle",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/BdText;",
         "doInitialize",
         "",
         "initTable",
         "initializeLabelColumn",
         "column",
         "columnHeaderStringExpression",
         "Ljavafx/beans/binding/StringExpression;",
         "maxLines",
         "",
         "bdp-ui"
   }
)
public final class Bes2AssistModeTransferSummaryView extends BdView<Bes2AssistModeTransferSummaryViewModel> {
   @FXML
   private BdText txtTitle;
   @FXML
   private BdIconView icoClose;
   @FXML
   private BdTable<Bes2AssistModeTransfer> tblModes;
   @FXML
   private BdCallout calInfo;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnStartTransfer;
   @NotNull
   private final TableColumn<Bes2AssistModeTransfer, String> columnOne = new TableColumn<>();
   @NotNull
   private final TableColumn<Bes2AssistModeTransfer, String> columnTwo = new TableColumn<>();
   @NotNull
   private final TableColumn<Bes2AssistModeTransfer, String> columnThree = new TableColumn<>();
   @Nullable
   private BdTableColumnPrefWidthManager<Bes2AssistModeTransfer> columnPrefWidthManager;

   @Override
   protected void doInitialize() {
      BdTableColumnPrefWidthManager prefWidthManager;
      BdTable modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      prefWidthManager = new BdTableColumnPrefWidthManager(modesTable);
      this.columnPrefWidthManager = prefWidthManager;
      BdButtonProperty buttonProperty = this.viewModel.getBtnCancelProperty();
      BdButton cancelButton = this.btnCancel;
      if (this.btnCancel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("btnCancel");
         cancelButton = null;
      }

      buttonProperty.assign(cancelButton);
      buttonProperty = this.viewModel.getBtnStartTransferProperty();
      BdButton startTransferButton = this.btnStartTransfer;
      if (this.btnStartTransfer == null) {
         Intrinsics.throwUninitializedPropertyAccessException("btnStartTransfer");
         startTransferButton = null;
      }

      buttonProperty.assign(startTransferButton);
      BdIconView closeIcon = this.icoClose;
      if (this.icoClose == null) {
         Intrinsics.throwUninitializedPropertyAccessException("icoClose");
         closeIcon = null;
      }

      closeIcon.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> Bes2AssistModeTransferSummaryView.doInitialize$lambda$0(this, event));
      BdText titleText = this.txtTitle;
      if (this.txtTitle == null) {
         Intrinsics.throwUninitializedPropertyAccessException("txtTitle");
         titleText = null;
      }

      titleText.textProperty().bind(this.viewModel.titleTextBinding());
      BdCalloutProperty calInfoProperty = this.viewModel.getCalInfoProperty();
      BdCallout calInfoCallout = this.calInfo;
      if (this.calInfo == null) {
         Intrinsics.throwUninitializedPropertyAccessException("calInfo");
         calInfoCallout = null;
      }

      calInfoProperty.assign(calInfoCallout);
      BdCallout labelCallout = this.calInfo;
      if (this.calInfo == null) {
         Intrinsics.throwUninitializedPropertyAccessException("calInfo");
         labelCallout = null;
      }

      labelCallout.labelTextProperty().bind(this.viewModel.infoText());
      this.initTable();
   }

   private final void initTable() {
      this.initializeLabelColumn(this.columnOne, this.viewModel.firstColumTitle(), 1);
      this.initializeLabelColumn(this.columnTwo, this.viewModel.secondColumnTitle(), 1);
      this.initializeLabelColumn(this.columnThree, this.viewModel.thirdColumnTitle(), 3);
      this.columnOne.setCellValueFactory(cellData -> Bes2AssistModeTransferSummaryView.initTable$lambda$1(this, cellData));
      this.columnTwo.setCellValueFactory(Bes2AssistModeTransferSummaryView::initTable$lambda$2);
      this.columnThree.setCellValueFactory(Bes2AssistModeTransferSummaryView::initTable$lambda$3);
      TableColumn[] $this$forEach$iv = new TableColumn[]{this.columnOne, this.columnTwo, this.columnThree};
      Iterable columns = CollectionsKt.listOf($this$forEach$iv);

      for (Object element$iv : columns) {
         TableColumn it = (TableColumn)element$iv;
         BdTable columnsTable = this.tblModes;
         if (this.tblModes == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tblModes");
            columnsTable = null;
         }

         columnsTable.getColumns().add(it);
         it.setResizable(false);
      }

      BdTable modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      modesTable.setItems(this.viewModel.getAssistModeTransferList());
      this.viewModel.getAssistModeTransferList().addListener((ListChangeListener<Bes2AssistModeTransfer>) change -> Bes2AssistModeTransferSummaryView.initTable$lambda$5(this, change));
      modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      modesTable.setDisableSelection(true);
      modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      modesTable.setAutoRowHeight(true);
      modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      modesTable.setMaxHeight(320.0);
      modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      modesTable.setMinHeight(320.0);
   }

   private final void initializeLabelColumn(TableColumn<Bes2AssistModeTransfer, String> column, StringExpression columnHeaderStringExpression, int maxLines) {
      BdTable.getHeaderLabel(column).textProperty().bind(columnHeaderStringExpression);
      column.setCellFactory(BdTable.createLabelCellFactory(label -> Bes2AssistModeTransferSummaryView.initializeLabelColumn$lambda$6(maxLines, label)));
      column.setReorderable(false);
      column.setSortable(false);
      DoubleProperty minWidth = column.minWidthProperty();
      BdTable modesTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      minWidth.bind(modesTable.evaluatedColumnMinWidthProperty(column));
      BdTable prefWidthTable = this.tblModes;
      if (this.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         prefWidthTable = null;
      }

      ReadOnlyDoubleProperty columnPrefWidthProperty = prefWidthTable.evaluatedColumnPrefWidthProperty(column);
      BdTableColumnPrefWidthManager prefWidthManager = this.columnPrefWidthManager;
      Intrinsics.checkNotNull(this.columnPrefWidthManager);
      prefWidthManager.setTargetPrefWidthProperty(column, columnPrefWidthProperty);
      column.maxWidthProperty().bind(columnPrefWidthProperty);
   }

   private static final void doInitialize$lambda$0(Bes2AssistModeTransferSummaryView this$0, MouseEvent it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.viewModel.getBtnCancelProperty().getOnAction().handle(null);
   }

   private static final ObservableValue initTable$lambda$1(Bes2AssistModeTransferSummaryView this$0, CellDataFeatures cellData) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(cellData, "cellData");
      return AssistModeAction.INSTALL == ((Bes2AssistModeTransfer)cellData.getValue()).getMode()
         ? this$0.viewModel.actionInstallText()
         : this$0.viewModel.actionDeinstallText();
   }

   private static final ObservableValue initTable$lambda$2(CellDataFeatures cellData) {
      Intrinsics.checkNotNullParameter(cellData, "cellData");
      return ((Bes2AssistModeTransfer)cellData.getValue()).getApplicationName();
   }

   private static final ObservableValue initTable$lambda$3(CellDataFeatures cellData) {
      Intrinsics.checkNotNullParameter(cellData, "cellData");
      return ((Bes2AssistModeTransfer)cellData.getValue()).getDescription();
   }

   private static final void initTable$lambda$5(Bes2AssistModeTransferSummaryView this$0, Change it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      BdTable modesTable = this$0.tblModes;
      if (this$0.tblModes == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tblModes");
         modesTable = null;
      }

      modesTable.refreshLater();
   }

   private static final void initializeLabelColumn$lambda$6(int $maxLines, BdLabel label) {
      Intrinsics.checkNotNullParameter(label, "label");
      label.setPreferNoEllipsis(true);
      label.setPreferNoWordSplit(false);
      label.setMaxLines($maxLines);
   }
}
