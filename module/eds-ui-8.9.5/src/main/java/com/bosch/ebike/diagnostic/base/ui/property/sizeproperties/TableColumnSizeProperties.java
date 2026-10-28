package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.control.table.TableViewLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;

public class TableColumnSizeProperties {
   public static <T> ReadOnlyDoubleProperty evaluatedCellsWidthProperty(TableColumn<T, ?> column, SizeProperties.Type widthType) throws TableViewLayout.LayoutException {
      return evaluatedCellsWidthProperty(column, widthType, true);
   }

   public static <T> ReadOnlyDoubleProperty evaluatedCellsWidthProperty(
      final TableColumn<T, ?> column, final SizeProperties.Type widthType, final boolean bufferValueDuringAllEmpty
   ) throws TableViewLayout.LayoutException {
      return new SimpleDoubleProperty() {
         final ObservableList<TableRow<T>> relevantRows = TableViewLayout.relevantRows(column.getTableView());
         final List<ReadOnlyDoubleProperty> evaluatedCellWidthProperties = new ArrayList<>();
         final Consumer<TableRow<T>> onRowAdded;
         final Map<TableRow<T>, Runnable> rowCleanup = new WeakHashMap<>();
         final Runnable update;
         boolean doUpdate = false;

         {
            this.update = () -> {
               if (this.doUpdate && (0 < this.relevantRows.size() || !bufferValueDuringAllEmpty)) {
                  double maxEvaluatedColumnCellWidth = 0.0;

                  for (ReadOnlyDoubleProperty evaluatedCellWidthProperty : this.evaluatedCellWidthProperties) {
                     maxEvaluatedColumnCellWidth = Math.max(maxEvaluatedColumnCellWidth, evaluatedCellWidthProperty.get());
                  }

                  this.set(Math.ceil(maxEvaluatedColumnCellWidth));
               }
            };
            this.onRowAdded = row -> {
               ReadOnlyDoubleProperty evaluatedCellWidthProperty = TableCellSizeProperties.evaluatedSizeProperty(
                  row, column, SizeProperties.Dimension.WIDTH, widthType
               );
               ReadableChangeListenerHandle<Number> listenerHandle = ListenerHandle.createWeakReadableFor(evaluatedCellWidthProperty, this.update).subscribe();
               this.evaluatedCellWidthProperties.add(evaluatedCellWidthProperty);
               this.rowCleanup.put(row, () -> {
                  listenerHandle.unsubscribe();
                  this.evaluatedCellWidthProperties.remove(evaluatedCellWidthProperty);
                  this.update.run();
               });
               WeakReference<<unrepresentable>> weakThis = new WeakReference<>(this);
               BdListenerUtils.onceObjectRemoved(this.relevantRows, row, removedRow -> {
                  var thisRef = (<unrepresentable>)weakThis.get();
                  if (thisRef != null) {
                     Runnable cleanupAction = thisRef.rowCleanup.remove(removedRow);
                     if (cleanupAction != null) {
                        cleanupAction.run();
                     }
                  }
               });
               this.update.run();
            };
            ListenerHandle.createWeakReadableFor(this.relevantRows, this.onRowAdded, null).readAndSubscribe();
            this.doUpdate = true;
            this.update.run();
         }
      };
   }
}
