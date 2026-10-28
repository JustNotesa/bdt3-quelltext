package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.control.table.TableViewLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableDoubleValue;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.skin.NestedTableColumnHeader;
import javafx.scene.control.skin.TableColumnHeader;
import javafx.scene.control.skin.TableHeaderRow;

public class TableHeaderRowSizeProperties {
   private TableHeaderRowSizeProperties() {
   }

   public static <T> ReadOnlyDoubleProperty evaluatedHeightProperty(final TableView<T> tableView, final SizeProperties.Type heightType) {
      return new SimpleDoubleProperty() {
         final TableHeaderRow tableHeaderRow;
         final NestedTableColumnHeader nestedTableColumnHeader;
         final Consumer<TableColumnHeader> onColumnHeaderAdded;
         final Consumer<TableColumnHeader> onColumnHeaderRemoved;
         final ObservableList<TableColumnHeader> relevantColumnHeaders;
         final Map<TableColumnHeader, ReadOnlyDoubleProperty> columnHeader2property = new WeakHashMap<>();
         final Runnable update;
         boolean doUpdate = false;

         {
            this.tableHeaderRow = TableViewLayout.getTableHeaderRow(tableView);
            this.nestedTableColumnHeader = TableViewLayout.getNestedTableColumnHeader(tableView);
            this.relevantColumnHeaders = TableViewLayout.relevantColumnHeaders(tableView);
            this.update = () -> {
               if (this.doUpdate) {
                  double maxEvaluatedColumnHeaderHeight = this.columnHeader2property
                     .values()
                     .stream()
                     .mapToDouble(ObservableDoubleValue::get)
                     .max()
                     .orElse(0.0);
                  double nestedTableColumnHeaderHeight = SizeProperties.getVerInset(this.nestedTableColumnHeader) + maxEvaluatedColumnHeaderHeight;
                  double headerRowHeight = SizeProperties.getVerInset(this.tableHeaderRow) + nestedTableColumnHeaderHeight;
                  this.set(Math.ceil(headerRowHeight));
               }
            };
            this.onColumnHeaderAdded = addedColumnHeader -> {
               SimpleObjectProperty<TableColumnHeader> addedColumnHeaderProperty = new SimpleObjectProperty<>(addedColumnHeader);
               ReadOnlyDoubleProperty evaluatedColumnHeaderHeightProperty = TableColumnHeaderSizeProperties.evaluatedSizeProperty(
                  addedColumnHeaderProperty, SizeProperties.Dimension.HEIGHT, heightType
               );
               ReadableChangeListenerHandle<Number> listenerHandle = ListenerHandle.createWeakReadableFor(evaluatedColumnHeaderHeightProperty, this.update)
                  .subscribe();
               this.columnHeader2property.put(addedColumnHeader, evaluatedColumnHeaderHeightProperty);
               this.update.run();
            };
            this.onColumnHeaderRemoved = removedColumHeader -> {
               this.relevantColumnHeaders.remove(this.columnHeader2property.get(removedColumHeader));
               this.columnHeader2property.remove(removedColumHeader);
               this.update.run();
            };
            ListenerHandle.createWeakReadableFor(this.tableHeaderRow.insetsProperty(), this.update).subscribe();
            ListenerHandle.createWeakReadableFor(this.nestedTableColumnHeader.insetsProperty(), this.update).subscribe();
            ListenerHandle.createWeakReadableFor(this.relevantColumnHeaders, this.onColumnHeaderAdded, this.onColumnHeaderRemoved).readAndSubscribe();
            this.doUpdate = true;
            this.update.run();
         }
      };
   }
}
