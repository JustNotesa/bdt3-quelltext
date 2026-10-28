package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.ui.control.BdIssueIconView;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdIssueIconView.Severity;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdExpandableTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableCellFactory;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.Comparator;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.layout.StackPane;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProblemView extends BdView<AbstractProblemViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProblemView.class);
   public static final String PROBLEM_DIAGNOSTIC_VIEW = "problemDiagnosticView";
   public static final String TXT_HEADING_PROBLEM_DIAGNOSTIC = "txtHeadingProblemDiagnostic";
   public static final String TABLE_VIEW = "tableView";
   public static final String BTN_DELETE = "btnDelete";
   @FXML
   private BdText txtHeadingProblemDiagnostic;
   @FXML
   private BdExpandableTable<Issue<?>> tableView;
   @FXML
   private BdButton btnDelete;
   @Inject
   private DeleteProblemPopupProvider popupProvider;
   @Inject
   private UIExecutor uiExecutor;
   private BdTableColumnPrefWidthManager<Issue<?>> columnPrefWidthManager;

   @Override
   protected final void doInitialize() {
      this.initializeTable();
      this.setupDeleteAllErrorsButton();
   }

   private void initializeTable() {
      ListenerHandle.<Issue<?>>createReadableFor(
            this.viewModel.problemDetailsProperty().errorList(), () -> this.tableView.getItems().setAll(this.viewModel.problemDetailsProperty().errorList())
         )
         .readAndSubscribe();
      if (this.viewModel.problemDetailsProperty().tableIdProperty().get() != null) {
         this.tableView.setId("tbl" + this.viewModel.problemDetailsProperty().tableIdProperty().get() + "Problem");
      }

      this.tableView.compensateVerticalScrollBarWidth().set(true);
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this.tableView);
      this.initializeColumns();
      this.initEBikeComponentTexts();
      this.setupDetailsViewSuppliers();
   }

   private void setupDeleteAllErrorsButton() {
      this.btnDelete.visibleProperty().bind(this.viewModel.deleteIssuesButtonVisibilityBinding());
      this.btnDelete.managedProperty().bind(this.btnDelete.visibleProperty());
      this.btnDelete.setOnAction(e -> this.showConfirmPopup());
      this.btnDelete.disableProperty().bind(this.viewModel.deletableIssueExistsProperty().not());
   }

   private void showConfirmPopup() {
      this.popupProvider.getDeleteIssuesOnBike(result -> {
         if (Boolean.TRUE.equals(result)) {
            this.deleteAllIssues();
         }
      }).show();
   }

   private void deleteAllIssues() {
      LOGGER.info("Delete issues: delete pressed.");
      Runnable onSuccess = () -> this.uiExecutor.execute(() -> {
         LOGGER.info("Delete issues: success.");
         BdPopupControl<Void> okayPopup = this.createOkayPopup();
         okayPopup.show();
      });
      Runnable onError = () -> this.uiExecutor.execute(() -> {
         LOGGER.error("Delete issues: failure.");
         BdPopupControl<Void> errorOccurredPopup = this.createDeleteAllIssuesErrorOccurredPopup();
         errorOccurredPopup.show();
      });
      this.viewModel.deleteAllIssuesHandler(onSuccess, onError);
   }

   @NotNull
   private BdPopupControl<Void> createDeleteAllIssuesErrorOccurredPopup() {
      return this.popupProvider.getDeleteAllIssuesErrorOccurredPopup(this::deleteAllIssues);
   }

   @NotNull
   private BdPopupControl<Void> createOkayPopup() {
      return this.popupProvider.getDeleteIssuesOnBikeConfirmation();
   }

   private void initializeColumns() {
      TableColumn<Issue<?>, Severity> columnType = new TableColumn<>();
      columnType.setGraphic(new BdIconView(BdIcon.CIRCLE_FRAME));
      columnType.setCellFactory(ignore -> new BdTableCellFactory<>(BdIssueIconView::new, (cell, icon, severity) -> {
         icon.setSeverity(severity);
         return new Pair<>(null, List.of());
      }));
      columnType.setCellValueFactory(cellData -> {
         ObjectProperty<Severity> iconSeverity = new SimpleObjectProperty<>();
         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity componentSeverity = cellData.getValue().getSeverity();
         if (componentSeverity != null) {
            iconSeverity.set(Severity.valueOf(componentSeverity.toString()));
         }

         return iconSeverity;
      });
      columnType.setReorderable(false);
      columnType.setResizable(true);
      columnType.setSortable(false);
      TableColumn<Issue<?>, String> columnDTC = new TableColumn<>();
      BdLabel columnDTCLabel = BdTable.getHeaderLabel(columnDTC);
      columnDTCLabel.textProperty().bind(this.viewModel.textProperties().code());
      columnDTCLabel.setPreferNoEllipsis(true);
      columnDTCLabel.setMaxLines(2);
      columnDTC.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(true);
         label.setMaxLines(1);
      }));
      columnDTC.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getIssueId()));
      columnDTC.setReorderable(false);
      columnDTC.setResizable(true);
      columnDTC.setSortable(false);
      TableColumn<Issue<?>, String> columnTitle = new TableColumn<>();
      BdLabel columnTitleLabel = BdTable.getHeaderLabel(columnTitle);
      columnTitleLabel.textProperty().bind(this.viewModel.textProperties().title());
      columnTitleLabel.setPreferNoEllipsis(true);
      columnTitleLabel.setMaxLines(2);
      columnTitle.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(true);
         label.setMaxLines(1);
      }));
      columnTitle.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
      columnTitle.setReorderable(false);
      columnTitle.setSortable(false);
      StackPane.setAlignment(this.btnDelete, Pos.CENTER_RIGHT);
      this.tableView.getColumns().add(columnType);
      this.tableView.getColumns().add(columnDTC);
      this.tableView.getColumns().add(columnTitle);
      columnType.minWidthProperty().bind(this.tableView.evaluatedColumnMinWidthProperty(columnType));
      ReadOnlyDoubleProperty columnTypePrefWidthProperty = this.tableView.evaluatedColumnPrefWidthProperty(columnType);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnType, columnTypePrefWidthProperty);
      columnType.maxWidthProperty().bind(columnTypePrefWidthProperty);
      columnType.visibleProperty().set(this.viewModel.isIssueTypeVisible());
      columnDTC.minWidthProperty().bind(this.tableView.evaluatedColumnMinWidthProperty(columnDTC));
      ReadOnlyDoubleProperty columnDTCPrefWidthProperty = this.tableView.evaluatedColumnPrefWidthProperty(columnDTC);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnDTC, columnDTCPrefWidthProperty);
      columnDTC.maxWidthProperty().bind(columnDTCPrefWidthProperty);
      columnTitle.minWidthProperty().bind(this.tableView.evaluatedColumnMinWidthProperty(columnTitle));
      this.columnPrefWidthManager.setTargetPrefWidthProperty(columnTitle, this.tableView.evaluatedColumnPrefWidthProperty(columnTitle));
      this.tableView.setSortPolicy(me -> {
         if (me != null) {
            ObservableList<Issue<?>> items = me.getItems();
            items.sort(Comparator.comparing(Issue::getSeverity, Comparator.nullsLast(Comparator.naturalOrder())));
         }

         return true;
      });
      this.tableView.placeholderProperty().set(new BdText(this.viewModel.textProperties().noContentPlaceholder()));
   }

   private void initEBikeComponentTexts() {
      this.txtHeadingProblemDiagnostic.textProperty().bind(this.viewModel.headerOfIssuesTable());
      this.btnDelete.labelTextProperty().bind(this.viewModel.textProperties().deleteAllEntries());
      this.btnDelete.setIcon(BdIcon.DELETE);
   }

   private Parent createDetailsView(Issue<?> issue) {
      ViewTuple<ProblemDiagnosticDetailView, ProblemDiagnosticDetailViewModel> viewTuple = FluentViewLoader.<ProblemDiagnosticDetailView, ProblemDiagnosticDetailViewModel>fxmlView(
            ProblemDiagnosticDetailView.class
         )
         .load();
      viewTuple.getViewModel().setIssue(issue);
      viewTuple.getViewModel().lastOccurrenceVisibleProperty().bind(this.viewModel.lastOccurrenceVisibleProperty());
      viewTuple.getViewModel().detailsVisibleProperty().set(this.viewModel.isIssueTypeVisible());
      return viewTuple.getView();
   }

   private void setupDetailsViewSuppliers() {
      ObservableList<Issue<?>> items = this.tableView.itemsProperty().get();
      if (items != null) {
         items.forEach(issue -> this.tableView.setExpansionNodeSupplier((Issue<?>)issue, () -> this.createDetailsView((Issue<?>)issue)));
      }

      ChangeListener<ObservableList<Issue<?>>> changeListener = (observable, oldItems, newItems) -> {
         if (oldItems != null) {
            oldItems.forEach(issue -> this.tableView.setExpansionNodeSupplier((Issue<?>)issue, null));
         }

         if (newItems != null) {
            ListenerHandle.<Issue<?>>createReadableFor(
                  newItems,
                  addedIssue -> this.tableView.setExpansionNodeSupplier(addedIssue, () -> this.createDetailsView(addedIssue)),
                  removedIssue -> this.tableView.setExpansionNodeSupplier(removedIssue, null)
               )
               .readAndSubscribeUntilChangeOf(this.tableView.itemsProperty());
         }
      };
      ListenerHandle.createFor(this.tableView.itemsProperty(), changeListener).subscribe();
      changeListener.changed(this.tableView.itemsProperty(), null, this.tableView.itemsProperty().get());
   }
}
