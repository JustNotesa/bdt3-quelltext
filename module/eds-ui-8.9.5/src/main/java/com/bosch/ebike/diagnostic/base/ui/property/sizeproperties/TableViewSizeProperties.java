package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.control.table.TableViewLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.value.ObservableDoubleValue;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;

public class TableViewSizeProperties {
   public static <T> ReadOnlyDoubleProperty relevantRowsHeightProperty(final TableView<T> tableView) throws TableViewLayout.LayoutException {
      return new SimpleDoubleProperty() {
         final Map<TableRow<T>, ReadOnlyDoubleProperty> relevantRowHeightProperties = new HashMap<>();
         final ObservableList<TableRow<T>> relevantRows = TableViewLayout.relevantRows(tableView);
         final Consumer<TableRow<T>> onRowAdded;
         final Consumer<TableRow<T>> onRowRemoved;
         boolean doUpdate = false;

         {
            this.onRowAdded = addedRow -> {
               ReadOnlyDoubleProperty heightProperty = addedRow.heightProperty();
               this.relevantRowHeightProperties.put(addedRow, heightProperty);
               ListenerHandle.createReadableFor(heightProperty, this::update).readAndSubscribeUntilObjectRemoved(this.relevantRows, addedRow);
            };
            this.onRowRemoved = removedRow -> {
               this.relevantRowHeightProperties.remove(removedRow);
               this.update();
            };
            ListenerHandle.createWeakReadableFor(this.relevantRows, this.onRowAdded, this.onRowRemoved).readAndSubscribe();
            this.doUpdate = true;
            this.update();
         }

         void update() {
            if (this.doUpdate) {
               double relevantRowsHeight = this.relevantRowHeightProperties.values().stream().mapToDouble(ObservableDoubleValue::get).sum();
               this.set(relevantRowsHeight);
            }
         }
      };
   }

   public static <T> ReadOnlyDoubleProperty evaluatedHeightProperty(final TableView<T> tableView, final ReadOnlyDoubleProperty minSheetHeightProperty) throws TableViewLayout.LayoutException {
      return new SimpleDoubleProperty() {
         final ReadOnlyDoubleProperty headerRowHeightProperty = TableViewLayout.getTableHeaderRow(tableView).heightProperty();
         final ReadOnlyDoubleProperty relevantRowsHeightProperty = TableViewSizeProperties.relevantRowsHeightProperty(tableView);
         final ScrollBar horScrollBar = TableViewLayout.getScrollBar(tableView, Orientation.HORIZONTAL);
         final Runnable update = () -> {
            double tableHeight = SizeProperties.getVerInset(tableView)
               + Math.ceil(this.headerRowHeightProperty.get())
               + Math.max(Math.ceil(this.relevantRowsHeightProperty.get()), minSheetHeightProperty.get())
               + (this.horScrollBar.isVisible() ? Math.ceil(this.horScrollBar.getHeight()) : 0.0);
            this.set(++tableHeight);
         };

         {
            ListenerHandle.createWeakReadableFor(this.relevantRowsHeightProperty, this.update).subscribe();
            ListenerHandle.createWeakReadableFor(this.horScrollBar.visibleProperty(), this.update).subscribe();
            ListenerHandle.createWeakReadableFor(this.horScrollBar.heightProperty(), this.update).subscribe();
            ListenerHandle.createWeakReadableFor(tableView.insetsProperty(), this.update).subscribe();
            ListenerHandle.createWeakReadableFor(this.headerRowHeightProperty, this.update).subscribe();
            this.update.run();
         }
      };
   }
}
