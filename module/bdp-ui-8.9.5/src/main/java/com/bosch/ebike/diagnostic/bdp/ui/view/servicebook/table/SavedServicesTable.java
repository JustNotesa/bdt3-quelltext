package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DealerInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;

public class SavedServicesTable extends ServiceBookTable {
   @Inject
   BdFluentViewLoader fxmlViewLoader;
   protected final TableColumn<ServiceBookEntry, String> columnDealer = new TableColumn<>();

   @Inject
   public SavedServicesTable(BdPropertiesFactory propertiesFactory, BdFormatter formatter, KilometerMilesUnitSystemWrapper unitSystem) {
      super(propertiesFactory, formatter, unitSystem);
      this.configureDealerColumnHeaderAndCells();
      this.configureDealerColumnWidths();
      this.configureDetailsNodeSuppliers();
   }

   String getDealerName(ServiceBookEntry serviceBookEntry) {
      String dealerName = "";
      if (serviceBookEntry != null) {
         DealerInformation dealerInformation = serviceBookEntry.getDealerInformation();
         dealerName = dealerInformation.getName();
      }

      return dealerName;
   }

   void configureDealerColumnHeaderAndCells() {
      this.configureHeader(this.columnDealer, this.textProperties.dealer());
      this.columnDealer.setCellValueFactory(cellData -> new SimpleStringProperty(this.getDealerName(cellData.getValue())));
      this.columnDealer.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(false);
         label.setMaxLines(1);
      }));
      this.columnDealer.setResizable(false);
      this.columnDealer.setSortable(true);
      this.columnDealer.setReorderable(false);
      this.getColumns().add(this.columnDealer);
      this.columnDealer.setId("dealerColumn");
   }

   void configureDealerColumnWidths() {
      this.columnServiceType.maxWidthProperty().bind(this.columnPrefWidthManager.getTargetPrefWidthProperty(this.columnServiceType));
      this.columnDealer.minWidthProperty().bind(this.evaluatedColumnMinWidthProperty(this.columnDealer));
      ReadOnlyDoubleProperty columnDealerPrefWidthProperty = this.evaluatedColumnPrefWidthProperty(this.columnDealer);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnDealer, columnDealerPrefWidthProperty);
   }

   void configureDetailsNodeSuppliers() {
      ChangeListener<ObservableList<ServiceBookEntry>> savedServicesChangeListener = (obs, oldServices, newServices) -> {
         if (oldServices != null) {
            oldServices.forEach(service -> this.setExpansionNodeSupplier(service, null));
         }

         if (newServices != null) {
            ListenerHandle.<ServiceBookEntry>createReadableFor(newServices, addedService -> this.setExpansionNodeSupplier(addedService, () -> {
               ViewTuple<SavedServicesDetailView, SavedServicesDetailViewModel> viewTuple = this.fxmlViewLoader.load(SavedServicesDetailView.class);
               SavedServicesDetailViewModel viewModel = viewTuple.getViewModel();
               viewModel.setEntry(addedService);
               viewModel.load();
               return viewTuple.getView();
            }), removedService -> this.setExpansionNodeSupplier(removedService, null)).readAndSubscribeUntilChangeOf(this.itemsProperty());
         }
      };
      savedServicesChangeListener.changed(this.itemsProperty(), null, this.itemsProperty().get());
      ListenerHandle.createFor(this.itemsProperty(), savedServicesChangeListener).subscribe();
   }

   @Override
   protected boolean handleSortingFor(TableColumn<ServiceBookEntry, ?> sortForColumn) {
      return super.handleSortingFor(sortForColumn) || this.tryHandleSortingFor(sortForColumn, this.columnDealer, this::getDealerName);
   }
}
