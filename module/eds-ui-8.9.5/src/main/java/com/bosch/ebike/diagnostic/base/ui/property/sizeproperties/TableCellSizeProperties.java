package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.control.table.TableViewLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.layout.Region;
import org.jetbrains.annotations.NotNull;

public class TableCellSizeProperties {
   public static <T> double evaluateSize(
      @NotNull TableRow<T> row, @NotNull TableColumn<T, ?> column, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type
   ) {
      TableCell<T, ?> cell = TableViewLayout.getTableCell(row, column);
      if (cell != null) {
         double maxEvaluatedCellChildSize = 0.0;

         for (Node cellChildNode : cell.getChildrenUnmodifiable()) {
            double inverseSize = dimension == SizeProperties.Dimension.WIDTH ? -1.0 : ((Region)cellChildNode).getWidth();
            double cellChildSize = SizeProperties.getSizeEvaluationMethod((Region)cellChildNode, dimension, type).apply(inverseSize);
            maxEvaluatedCellChildSize = Math.max(maxEvaluatedCellChildSize, cellChildSize);
         }

         return Math.ceil(SizeProperties.getInset(cell, dimension) + maxEvaluatedCellChildSize);
      } else {
         return 0.0;
      }
   }

   public static <T> ReadOnlyDoubleProperty evaluatedSizeProperty(
      @NotNull final TableRow<T> row,
      final TableColumn<T, ?> column,
      @NotNull final SizeProperties.Dimension dimension,
      @NotNull final SizeProperties.Type type
   ) {
      return new SimpleDoubleProperty() {
         ObjectProperty<TableCell<?, ?>> cellProperty;
         final Runnable update;
         boolean doUpdate = false;
         ObservableList<Node> cellChildNodes;
         final Consumer<Node> onCellChildAdded;
         final Consumer<Node> onCellChildRemoved;
         final Consumer<TableCell<?, ?>> onCellChanged;
         final Map<Node, ReadOnlyDoubleProperty> evaluatedSizeProperties = new WeakHashMap<>();

         {
            this.cellProperty = TableViewLayout.tableCellProperty(row, column);
            this.update = () -> {
               if (this.doUpdate) {
                  double cellSize = 0.0;
                  TableCell<?, ?> cell = this.cellProperty.get();
                  if (cell != null) {
                     cellSize = SizeProperties.getInset(cell, dimension)
                        + this.evaluatedSizeProperties.values().stream().mapToDouble(property -> Math.ceil(property.get())).max().orElse(0.0);
                  }

                  this.set(cellSize);
               }
            };
            this.onCellChildAdded = addedCellChild -> {
               if (addedCellChild instanceof Region) {
                  ReadOnlyDoubleProperty evaluatedSizeProperty = SizeProperties.evaluatedSizeProperty((Region)addedCellChild, dimension, type);
                  ListenerHandle.createWeakReadableFor(evaluatedSizeProperty, this.update).subscribeUntilObjectRemoved(this.cellChildNodes, addedCellChild);
                  this.evaluatedSizeProperties.put(addedCellChild, evaluatedSizeProperty);
                  this.update.run();
               } else {
                  throw new SizeProperties.EvaluationException("unsupported child instance");
               }
            };
            this.onCellChildRemoved = removedCellChild -> {
               this.evaluatedSizeProperties.remove(removedCellChild);
               this.update.run();
            };
            this.onCellChanged = cell -> {
               this.doUpdate = false;
               this.evaluatedSizeProperties.clear();
               if (cell != null) {
                  this.cellChildNodes = cell.getChildrenUnmodifiable();
                  ListenerHandle.createWeakReadableFor(cell.insetsProperty(), this.update).subscribeUntilChangeOf(this.cellProperty);
                  ListenerHandle.createWeakReadableFor(this.cellChildNodes, this.onCellChildAdded, this.onCellChildRemoved)
                     .readAndSubscribeUntilChangeOf(this.cellProperty);
               }

               this.doUpdate = true;
               this.update.run();
            };
            ListenerHandle.createWeakReadableFor(this.cellProperty, this.onCellChanged).readAndSubscribe();
         }
      };
   }
}
