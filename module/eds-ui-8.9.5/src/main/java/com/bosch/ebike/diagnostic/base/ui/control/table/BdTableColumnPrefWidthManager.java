package com.bosch.ebike.diagnostic.base.ui.control.table;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.SizeProperties;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.geometry.Orientation;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.TableColumn;

public class BdTableColumnPrefWidthManager<T> {
   private BdTable<T> table;
   ReadOnlyDoubleProperty consumableColumnsWidth;
   ObservableList<TableColumn<T, ?>> relevantColumns;
   ObservableMap<TableColumn<T, ?>, ReadOnlyDoubleProperty> targetPrefWidthProperties = FXCollections.observableHashMap();

   public static <T> ReadOnlyDoubleProperty consumableColumnsWidth(final BdTable<T> table) {
      return new SimpleDoubleProperty() {
         ObjectProperty<ScrollBar> verticalScrollBarProperty;
         DoubleProperty verticalScrollBarWidth = new SimpleDoubleProperty();

         {
            ListenerHandle.<Boolean>createReadableFor(
                  table.initializedProperty,
                  initialized -> {
                     if (initialized) {
                        this.verticalScrollBarProperty = TableViewLayout.scrollBarProperty(table, Orientation.VERTICAL);
                        ListenerHandle.<ScrollBar>createReadableFor(
                              this.verticalScrollBarProperty,
                              verScrollBar -> ListenerHandle.createReadableFor(verScrollBar.widthProperty(), this::update)
                                 .readAndSubscribeUntilChangeOf(this.verticalScrollBarProperty)
                           )
                           .readAndSubscribe();
                        this.update();
                     }
                  }
               )
               .readAndSubscribe();
            ListenerHandle.createReadableFor(table.widthProperty(), this::update).subscribe();
            ListenerHandle.createReadableFor(table.insetsProperty(), this::update).subscribe();
         }

         void update() {
            double consumableColumnsWidth = table.getWidth() - SizeProperties.getInset(table, SizeProperties.Dimension.WIDTH);
            ScrollBar verticalScrollBar = this.verticalScrollBarProperty != null ? this.verticalScrollBarProperty.get() : null;
            if (verticalScrollBar != null && this.verticalScrollBarWidth.get() < verticalScrollBar.getWidth()) {
               this.verticalScrollBarWidth.set(verticalScrollBar.getWidth());
            }

            consumableColumnsWidth = BdExpandableTable.compensateVerticalScrollBarWidth(consumableColumnsWidth, this.verticalScrollBarWidth.get());
            this.set(Math.floor(consumableColumnsWidth));
         }
      };
   }

   public BdTableColumnPrefWidthManager(BdTable<T> table) {
      this.table = table;
      this.consumableColumnsWidth = consumableColumnsWidth(table);
      this.relevantColumns = TableViewLayout.relevantColumns(table);
      ListenerHandle.createReadableFor(this.consumableColumnsWidth, this::update).subscribe();
      Consumer<TableColumn<T, ?>> onColumnAdded = column -> {
         ListenerHandle.createReadableFor(column.minWidthProperty(), this::update).subscribe();
         ListenerHandle.createReadableFor(column.maxWidthProperty(), this::update).subscribe();
         this.update();
      };
      ListenerHandle.<TableColumn<T, ?>>createReadableFor(this.relevantColumns, onColumnAdded, ignore -> this.update()).readAndSubscribe();
      BiConsumer<TableColumn<T, ?>, ReadOnlyDoubleProperty> handleTargetPrefWidthProperty = (column, widthProperty) -> {
         if (widthProperty != null) {
            ListenerHandle.createReadableFor(widthProperty, this::update).readAndSubscribeUntilObjectRemoved(this.targetPrefWidthProperties, column);
         }
      };
      ListenerHandle.createReadableFor(this.targetPrefWidthProperties, handleTargetPrefWidthProperty, null, null).subscribe();
   }

   public void setTargetPrefWidthProperty(TableColumn<T, ?> column, ReadOnlyDoubleProperty targetPrefWidthProperty) {
      this.targetPrefWidthProperties.put(column, targetPrefWidthProperty);
   }

   public ReadOnlyDoubleProperty getTargetPrefWidthProperty(TableColumn<T, ?> column) {
      return this.targetPrefWidthProperties.get(column);
   }

   public void update() {
      if (this.table.isInitialized()) {
         double consumableWidth = Math.floor(this.consumableColumnsWidth.get() - 2.0);
         List<TableColumn<T, ?>> autoModeColumns = new ArrayList<>();
         Map<TableColumn<T, ?>, Double> newPrefWidths = new HashMap<>();
         Map<TableColumn<T, ?>, Double> targetPrefWidths = new HashMap<>();
         Map<TableColumn<T, ?>, Double> maxWidths = new HashMap<>();

         for (TableColumn<T, ?> column : FXCollections.observableArrayList(this.relevantColumns)) {
            ReadOnlyDoubleProperty targetPrefWidthProperty = this.targetPrefWidthProperties.get(column);
            boolean autoMode = !column.prefWidthProperty().isBound() && null != targetPrefWidthProperty && 0.0 < targetPrefWidthProperty.get();
            double newPrefWidth = column.getPrefWidth();
            if (autoMode) {
               autoModeColumns.add(column);
               double minWidth = column.getMinWidth();
               if (minWidth == Double.NEGATIVE_INFINITY) {
                  minWidth = targetPrefWidthProperty.get();
               } else if (minWidth == -1.0) {
                  minWidth = 0.0;
               }

               double maxWidth = column.getMaxWidth();
               if (maxWidth == Double.NEGATIVE_INFINITY) {
                  maxWidth = targetPrefWidthProperty.get();
               } else if (maxWidth == -1.0) {
                  maxWidth = Double.MAX_VALUE;
               }

               if (maxWidth < minWidth) {
                  maxWidth = minWidth;
               }

               double targetPrefWidth = Math.max(minWidth, Math.min(targetPrefWidthProperty.get(), maxWidth));
               newPrefWidth = minWidth;
               newPrefWidths.put(column, newPrefWidth);
               targetPrefWidths.put(column, targetPrefWidth);
               maxWidths.put(column, maxWidth);
            }

            consumableWidth -= newPrefWidth;
         }

         while (0.0 < consumableWidth) {
            if (consumableWidth < 1.0) {
               consumableWidth = 0.0;
               break;
            }

            Double minPrefWidthGap = null;
            Map<TableColumn<T, ?>, Double> remainingPrefWidthsGaps = new HashMap<>();

            for (TableColumn<T, ?> column : autoModeColumns) {
               double prefWidthGap = Math.max(0.0, targetPrefWidths.get(column) - newPrefWidths.get(column));
               if (0.0 < prefWidthGap) {
                  remainingPrefWidthsGaps.put(column, prefWidthGap);
                  minPrefWidthGap = null == minPrefWidthGap ? prefWidthGap : Math.min(prefWidthGap, minPrefWidthGap);
               }
            }

            if (minPrefWidthGap != null) {
               double maxGapReductionPerColumn = Math.floor(consumableWidth / remainingPrefWidthsGaps.size());
               if (maxGapReductionPerColumn == 0.0) {
                  break;
               }

               double gapReductionPerColumn = Math.min(minPrefWidthGap, maxGapReductionPerColumn);

               for (TableColumn<T, ?> column : remainingPrefWidthsGaps.keySet()) {
                  newPrefWidths.put(column, newPrefWidths.get(column) + gapReductionPerColumn);
                  consumableWidth -= gapReductionPerColumn;
               }
            } else {
               Double minMaxWidthGap = null;
               Map<TableColumn<T, ?>, Double> remainingMaxWidthsGaps = new HashMap<>();

               for (TableColumn<T, ?> column : autoModeColumns) {
                  double maxWidthGap = Math.max(0.0, maxWidths.get(column) - newPrefWidths.get(column));
                  if (0.0 < maxWidthGap) {
                     remainingMaxWidthsGaps.put(column, maxWidthGap);
                     minMaxWidthGap = null == minMaxWidthGap ? maxWidthGap : Math.min(maxWidthGap, minMaxWidthGap);
                  }
               }

               if (minMaxWidthGap == null) {
                  double additionalWidthPerColumn = Math.floor(consumableWidth / autoModeColumns.size());

                  for (TableColumn<T, ?> column : autoModeColumns) {
                     newPrefWidths.put(column, newPrefWidths.get(column) + additionalWidthPerColumn);
                  }

                  consumableWidth = 0.0;
                  break;
               }

               double maxGapReductionPerColumn = Math.floor(consumableWidth / remainingMaxWidthsGaps.size());
               if (maxGapReductionPerColumn == 0.0) {
                  break;
               }

               double gapReductionPerColumn = Math.min(minMaxWidthGap, maxGapReductionPerColumn);

               for (TableColumn<T, ?> column : remainingMaxWidthsGaps.keySet()) {
                  newPrefWidths.put(column, newPrefWidths.get(column) + gapReductionPerColumn);
                  consumableWidth -= gapReductionPerColumn;
               }
            }
         }

         for (TableColumn<T, ?> column : autoModeColumns) {
            column.setPrefWidth(newPrefWidths.get(column));
         }
      }
   }
}
