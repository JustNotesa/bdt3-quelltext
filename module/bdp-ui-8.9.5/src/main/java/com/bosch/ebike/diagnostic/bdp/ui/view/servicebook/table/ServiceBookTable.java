package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table;

import com.bosch.ebike.diagnostic.base.ui.control.BdHBox;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdExpandableTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableCellFactory;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.SortType;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

public class ServiceBookTable extends BdExpandableTable<ServiceBookEntry> {
   private static final String DATE_COLUMN = "dateColumn";
   private static final String SERVICE_TYPE_COLUMN = "serviceTypeColumn";
   private static final String MILEAGE_COLUMN = "mileageColumn";
   public static final String DEALER_COLUMN = "dealerColumn";
   public static final String PDF_COLUMN = "pdfColumn";
   public static final String ACTION_COLUMN = "actionColumn";
   protected ServiceBookTableTextProperties textProperties;
   protected BdTableColumnPrefWidthManager<ServiceBookEntry> columnPrefWidthManager;
   protected final TableColumn<ServiceBookEntry, String> columnDate = new TableColumn<>();
   protected final TableColumn<ServiceBookEntry, String> columnMileage = new TableColumn<>();
   protected final TableColumn<ServiceBookEntry, EntryType> columnServiceType = new TableColumn<>();
   final BdFormatter formatter;
   final KilometerMilesUnitSystemWrapper unitSystem;

   @Inject
   public ServiceBookTable(BdPropertiesFactory propertiesFactory, BdFormatter formatter, KilometerMilesUnitSystemWrapper unitSystem) {
      this.formatter = formatter;
      this.unitSystem = unitSystem;
      this.getStyleClass().add("service-book-table");
      this.textProperties = propertiesFactory.createTextProperties(ServiceBookTableTextProperties.class);
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this);
      this.configureTable();
      this.configureColumnHeaderAndCells();
      this.configureColumnWidths();
      this.configurePlaceholder();
   }

   void configureTable() {
      this.setDisableSelection(true);
   }

   void configureHeader(TableColumn<ServiceBookEntry, ?> tableColumn, StringBinding textBinding) {
      BdLabel headerLabel = BdTable.getHeaderLabel(tableColumn);
      headerLabel.setPreferNoEllipsis(true);
      headerLabel.setMaxLines(1);
      if (textBinding != null) {
         headerLabel.textProperty().bind(textBinding);
      }
   }

   StringBinding visualizeDate(ZonedDateTime zonedDateTime) {
      StringBinding date;
      if (zonedDateTime != null) {
         boolean isToday = zonedDateTime.toLocalDate().equals(LocalDate.now(zonedDateTime.getZone()));
         date = isToday ? this.textProperties.today() : this.formatter.localizeDate(zonedDateTime, FormatStyle.SHORT);
      } else {
         date = Bindings.createStringBinding(() -> "");
      }

      return date;
   }

   protected static <T extends Comparable<T>> Comparator<ServiceBookEntry> composeComparator(
      @NotNull Function<ServiceBookEntry, T> valueGetter, boolean reverseOrder
   ) {
      return Comparator.comparing(valueGetter, Comparator.nullsLast(reverseOrder ? Comparator.<T>reverseOrder() : Comparator.<T>naturalOrder()));
   }

   protected <T extends Comparable<T>> boolean tryHandleSortingFor(
      @NotNull TableColumn<ServiceBookEntry, ?> sortForColumn,
      @NotNull TableColumn<ServiceBookEntry, ?> column,
      @NotNull Function<ServiceBookEntry, T> valueGetter
   ) {
      ObservableList<ServiceBookEntry> items = this.getItems();
      SortType sortType = column.getSortType();
      if (sortForColumn == column && sortType != null && items != null) {
         items.sort(composeComparator(valueGetter, sortType == SortType.DESCENDING));
         return true;
      } else {
         return false;
      }
   }

   protected boolean handleSortingFor(TableColumn<ServiceBookEntry, ?> sortForColumn) {
      return this.tryHandleSortingFor(sortForColumn, this.columnDate, ServiceBookEntry::getDate)
         || this.tryHandleSortingFor(sortForColumn, this.columnMileage, ServiceBookEntry::getOdometer)
         || this.tryHandleSortingFor(sortForColumn, this.columnServiceType, ServiceBookEntry::getEntryType);
   }

   void configureColumnHeaderAndCells() {
      this.sortPolicyProperty().set(me -> {
         ObservableList<TableColumn<ServiceBookEntry, ?>> sortOrder = me.getSortOrder();
         TableColumn<ServiceBookEntry, ?> sortColumn = 0 < sortOrder.size() ? sortOrder.get(0) : null;
         if (sortColumn != null) {
            this.handleSortingFor(sortColumn);
         }

         return true;
      });
      this.configureHeader(this.columnDate, this.textProperties.date());
      this.columnDate.getStyleClass().add("column-date");
      this.columnDate.setCellValueFactory(cellData -> this.visualizeDate(cellData.getValue().getDate()));
      this.columnDate.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(false);
         label.setMaxLines(1);
      }));
      this.columnDate.setResizable(false);
      this.columnDate.setReorderable(false);
      this.getColumns().add(this.columnDate);
      this.columnDate.setId("dateColumn");
      this.sortFor(this.columnDate, SortType.DESCENDING);
      this.configureHeader(this.columnMileage, this.textProperties.mileage());
      this.columnMileage.getStyleClass().add("column-mileage");
      this.columnMileage
         .setCellValueFactory(cellData -> this.unitSystem.getFormattedLongBinding(new SimpleObjectProperty<>(cellData.getValue().getOdometer()), 1000.0, "-"));
      this.columnMileage.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(false);
         label.setMaxLines(1);
      }));
      this.columnMileage.setResizable(false);
      this.columnMileage.setReorderable(false);
      this.getColumns().add(this.columnMileage);
      this.columnMileage.setId("mileageColumn");
      this.configureHeader(this.columnServiceType, this.textProperties.type());
      this.columnServiceType.getStyleClass().add("column-type");
      this.columnServiceType.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEntryType()));
      this.columnServiceType.setCellFactory(ignore -> new BdTableCellFactory<>(() -> new ServiceBookTable.BdIconLabel(), (cell, iconLabel, entryType) -> {
         BdIconView icon = iconLabel.getIcon();
         BdLabel label = iconLabel.getLabel();
         this.adjustIconAndLabelToEntryType(entryType, icon, label);
         return new Pair<>(null, List.of());
      }));
      this.columnServiceType.setResizable(false);
      this.columnServiceType.setReorderable(false);
      this.getColumns().add(this.columnServiceType);
      this.columnServiceType.setId("serviceTypeColumn");
   }

   private void adjustIconAndLabelToEntryType(EntryType entryType, BdIconView icon, BdLabel label) {
      if (entryType == null) {
         icon.setIcon(null);
         label.textProperty().unbind();
         label.textProperty().set(null);
      } else {
         switch (entryType) {
            case COMPONENT_TEST:
               icon.setIcon(BdIcon.LIGHTBULB);
               label.textProperty().bind(this.textProperties.actuatorTest());
               break;
            case SERVICE_INSPECTION:
               icon.setIcon(BdIcon.CLIPBOARD_LIST);
               label.textProperty().bind(this.textProperties.serviceInspection());
               break;
            case SOFTWARE_UPDATE:
               icon.setIcon(BdIcon.CLOUD_DOWNLOAD);
               label.textProperty().bind(this.textProperties.softwareUpdate());
               break;
            case CUSTOMER_REPORT:
               icon.setIcon(BdIcon.DOCUMENT);
               label.textProperty().bind(this.textProperties.customerReport());
               break;
            case BIKE_ID_CHANGE:
               icon.setIcon(BdIcon.HIERARCHY);
               label.textProperty().bind(this.textProperties.bikeIdChange());
               break;
            default:
               icon.setIcon(BdIcon.QUESTION_FRAME);
               label.textProperty().bind(this.textProperties.unknown());
         }
      }
   }

   private void configurePlaceholder() {
      BdText placeHolder = new BdText();
      placeHolder.textProperty().bind(this.textProperties.noContentPlaceholder());
      this.placeholderProperty().set(placeHolder);
   }

   void configureColumnWidths() {
      this.columnDate.minWidthProperty().bind(this.evaluatedColumnMinWidthProperty(this.columnDate));
      ReadOnlyDoubleProperty columnDatePrefWidthProperty = this.evaluatedColumnPrefWidthProperty(this.columnDate);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnDate, columnDatePrefWidthProperty);
      this.columnDate.maxWidthProperty().bind(columnDatePrefWidthProperty);
      this.columnMileage.minWidthProperty().bind(this.evaluatedColumnMinWidthProperty(this.columnMileage));
      ReadOnlyDoubleProperty columnMileagePrefWidthProperty = this.evaluatedColumnPrefWidthProperty(this.columnMileage);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnMileage, columnMileagePrefWidthProperty);
      this.columnMileage.maxWidthProperty().bind(columnMileagePrefWidthProperty);
      this.columnServiceType.minWidthProperty().bind(this.evaluatedColumnMinWidthProperty(this.columnServiceType));
      ReadOnlyDoubleProperty columnServiceTypePrefWidthProperty = this.evaluatedColumnPrefWidthProperty(this.columnServiceType);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(this.columnServiceType, columnServiceTypePrefWidthProperty);
      this.columnServiceType.maxWidthProperty().bind(columnServiceTypePrefWidthProperty);
   }

   protected class BdIconLabel extends BdHBox {
      private BdIconView icon = new BdIconView();
      private BdLabel label = new BdLabel();

      public BdIconLabel() {
         this.getStyleClass().add("bd-icon-label");
         this.getChildren().add(this.icon);
         this.getChildren().add(this.label);
         this.icon.setId("icoLabel");
      }

      public BdIconView getIcon() {
         return this.icon;
      }

      public BdLabel getLabel() {
         return this.label;
      }
   }
}
