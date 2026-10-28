package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableCellFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.util.Callback;
import kotlin.Pair;

public class UnsavedServicesTable extends ServiceBookTable {
   final TableColumn<ServiceBookEntry, ServiceBookEntry> columnPdf = new TableColumn<>();
   final ObjectProperty<Function<ServiceBookEntry, Runnable>> showPdfActionSupplierProperty = new SimpleObjectProperty<>();
   final TableColumn<ServiceBookEntry, ServiceBookEntry> columnAction = new TableColumn<>();
   final ObservableList<ServiceBookEntry> selectedItems = FXCollections.observableArrayList();

   public ObservableList<ServiceBookEntry> selectedItems() {
      return this.selectedItems;
   }

   @Inject
   public UnsavedServicesTable(BdPropertiesFactory propertiesFactory, BdFormatter formatter, KilometerMilesUnitSystemWrapper unitSystem) {
      super(propertiesFactory, formatter, unitSystem);
      this.getStyleClass().add("unsaved-services-table");
      this.configureSelectedItems();
      this.configureAdditionalColumnsHeaderAndCells();
      this.configureAdditionalColumnWidths();
   }

   public void setShowPdfActionSupplier(Function<ServiceBookEntry, Runnable> showPdfActionSupplier) {
      this.showPdfActionSupplierProperty.set(showPdfActionSupplier);
   }

   void configureSelectedItems() {
      Consumer<ObservableList<ServiceBookEntry>> unselectRemovedItems = unsavedServices -> ListenerHandle.<ServiceBookEntry>createReadableFor(
            unsavedServices, addedItem -> {}, removed -> this.selectedItems.remove(removed)
         )
         .subscribeUntilChangeOf(this.itemsProperty());
      unselectRemovedItems.accept(this.itemsProperty().get());
      ListenerHandle.<ObservableList<ServiceBookEntry>>createFor(this.itemsProperty(), (obs, oldItemsList, newItemsList) -> {
         if (oldItemsList != null) {
            oldItemsList.forEach(this.selectedItems::remove);
         }

         if (newItemsList != null) {
            unselectRemovedItems.accept(newItemsList);
         }
      }).subscribe();
   }

   public Callback<TableColumn<ServiceBookEntry, ServiceBookEntry>, TableCell<ServiceBookEntry, ServiceBookEntry>> createPDFButtonCellFactory() {
      return ignore -> new BdTableCellFactory<>(() -> {
         BdButton button = new BdButton();
         button.setIcon(BdIcon.DOCUMENT_PDF);
         button.setType(ButtonType.TERTIARY);
         button.setBackgroundType(BdBackgroundType.SECONDARY);
         return button;
      }, (cell, button, value) -> {
         if (value != null) {
            cell.setAlignment(Pos.CENTER);
            Function<ServiceBookEntry, Runnable> showPdfActionSupplier = this.showPdfActionSupplierProperty.get();
            Runnable showPdfAction = showPdfActionSupplier != null ? showPdfActionSupplier.apply(value) : null;
            if (showPdfAction != null) {
               button.deactivationTextProperty().unbind();
               button.deactivationTextProperty().set(null);
               button.setOnAction(event -> showPdfAction.run());
            } else {
               button.deactivationTextProperty().bind(this.textProperties.pdfViewNotAvailable());
               button.setOnAction(event -> {});
            }
         }

         return new Pair<>(null, List.of());
      });
   }

   public Callback<TableColumn<ServiceBookEntry, ServiceBookEntry>, TableCell<ServiceBookEntry, ServiceBookEntry>> createCheckboxCellFactory() {
      return ignore -> new BdTableCellFactory<>(
         BdCheckbox::new,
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

   void configureAdditionalColumnsHeaderAndCells() {
      this.columnDate.setSortable(false);
      this.columnDate.setReorderable(false);
      this.configureHeader(this.columnPdf, this.textProperties.pdf());
      this.columnPdf.getStyleClass().add("column-pdf");
      this.columnPdf.visibleProperty().bind(this.showPdfActionSupplierProperty.isNotNull());
      this.columnPdf.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue()));
      this.columnPdf.setCellFactory(this.createPDFButtonCellFactory());
      this.columnPdf.setResizable(false);
      this.columnPdf.setSortable(false);
      this.columnPdf.setReorderable(false);
      this.columnPdf.setId("pdfColumn");
      this.getColumns().add(this.columnPdf);
      this.configureHeader(this.columnAction, this.textProperties.action());
      this.columnAction.getStyleClass().add("column-action");
      this.columnAction.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue()));
      this.columnAction.setCellFactory(this.createCheckboxCellFactory());
      this.columnAction.setResizable(false);
      this.columnAction.setSortable(false);
      this.columnAction.setReorderable(false);
      this.columnAction.setId("actionColumn");
      this.getColumns().add(this.columnAction);
   }

   void configureAdditionalColumnWidths() {
      this.columnServiceType.maxWidthProperty().unbind();
      this.columnServiceType.maxWidthProperty().set(Double.MAX_VALUE);
      ReadOnlyDoubleProperty columnPdfMinWidthProperty = this.evaluatedColumnMinWidthProperty(this.columnPdf);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnPdf, columnPdfMinWidthProperty);
      this.columnPdf.minWidthProperty().bind(columnPdfMinWidthProperty);
      this.columnPdf.maxWidthProperty().bind(columnPdfMinWidthProperty);
      ReadOnlyDoubleProperty columnActionMinWidthProperty = this.evaluatedColumnMinWidthProperty(this.columnAction);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnAction, columnActionMinWidthProperty);
      this.columnAction.minWidthProperty().bind(columnActionMinWidthProperty);
      this.columnAction.maxWidthProperty().bind(columnActionMinWidthProperty);
   }

   @Override
   StringBinding visualizeDate(ZonedDateTime zonedDateTime) {
      return this.textProperties.today();
   }
}
