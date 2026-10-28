package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.control.table.TableViewLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;

public class TableRowSizeProperties {
   public static <T> Double evaluateHeight(TableRow<T> row) throws TableViewLayout.LayoutException {
      double maxMinCellHeight = 0.0;

      for (TableColumn<T, ?> column : TableViewLayout.getRelevantColumns(row.getTableView())) {
         double minCellHeight = TableCellSizeProperties.evaluateSize(row, column, SizeProperties.Dimension.HEIGHT, SizeProperties.Type.MIN);
         maxMinCellHeight = Math.max(maxMinCellHeight, minCellHeight);
      }

      return SizeProperties.getInset(row, SizeProperties.Dimension.HEIGHT) + Math.ceil(maxMinCellHeight);
   }

   public static <T> ReadOnlyDoubleProperty evaluatedHeightProperty(TableRow<T> row) throws TableViewLayout.LayoutException {
      return evaluatedHeightProperty(row, true);
   }

   public static <T> ReadOnlyDoubleProperty evaluatedHeightProperty(final TableRow<T> row, final boolean bufferValueDuringAllEmpty) throws TableViewLayout.LayoutException {
      return new SimpleDoubleProperty() {
         ObservableList<TableColumn<T, ?>> relevantColumns = FXCollections.observableArrayList();
         final Runnable update;
         boolean doUpdate = false;
         final Consumer<TableColumn<T, ?>> onColumnAdded;
         final Consumer<TableColumn<T, ?>> onColumnRemoved;
         final Map<TableColumn<T, ?>, ReadOnlyDoubleProperty> evaluatedCellHeightProperties = new WeakHashMap<>();

         {
            this.relevantColumns = TableViewLayout.relevantColumns(row.getTableView());
            this.update = () -> {
               if (this.doUpdate && (0 < this.relevantColumns.size() || !bufferValueDuringAllEmpty)) {
                  double maxEvaluatedColumnCellHeight = 0.0;

                  for (ReadOnlyDoubleProperty evaluatedCellHeightProperty : this.evaluatedCellHeightProperties.values()) {
                     maxEvaluatedColumnCellHeight = Math.max(maxEvaluatedColumnCellHeight, evaluatedCellHeightProperty.get());
                  }

                  this.set(Math.ceil(maxEvaluatedColumnCellHeight));
               }
            };
            this.onColumnAdded = addedColumn -> {
               ReadOnlyDoubleProperty evaluatedCellHeightProperty = TableCellSizeProperties.evaluatedSizeProperty(
                  row, addedColumn, SizeProperties.Dimension.HEIGHT, SizeProperties.Type.MIN
               );
               ListenerHandle.createWeakReadableFor(evaluatedCellHeightProperty, this.update).subscribeUntilObjectRemoved(this.relevantColumns, addedColumn);
               this.evaluatedCellHeightProperties.put(addedColumn, evaluatedCellHeightProperty);
               this.update.run();
            };
            this.onColumnRemoved = this.evaluatedCellHeightProperties::remove;
            ListenerHandle.createWeakReadableFor(this.relevantColumns, this.onColumnAdded, this.onColumnRemoved).readAndSubscribe();
            this.doUpdate = true;
            this.update.run();
         }
      };
   }
}
