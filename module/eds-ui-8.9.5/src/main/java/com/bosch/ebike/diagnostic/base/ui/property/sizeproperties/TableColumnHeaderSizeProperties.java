package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.control.table.TableViewLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.control.Label;
import javafx.scene.control.skin.TableColumnHeader;
import javafx.scene.layout.GridPane;
import org.jetbrains.annotations.NotNull;

public class TableColumnHeaderSizeProperties {
   public static double evaluateSize(
      @NotNull TableColumnHeader columnHeader, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type sizeType
   ) {
      GridPane sortArrowNode = TableViewLayout.getColumnHeaderSortNode(columnHeader);
      double sortArrowSize = 0.0;
      if (sortArrowNode != null) {
         sortArrowSize = dimension == SizeProperties.Dimension.WIDTH ? sortArrowNode.getLayoutBounds().getWidth() : sortArrowNode.getLayoutBounds().getHeight();
      }

      double columnHeaderSize = 0.0;
      Label columnHeaderLabel = TableViewLayout.getColumnHeaderLabel(columnHeader);
      if (columnHeaderLabel != null) {
         double evaluatedLabelSize = LabelSizeProperties.evaluateSize(columnHeaderLabel, dimension, sizeType);
         if (dimension == SizeProperties.Dimension.WIDTH) {
            columnHeaderSize = evaluatedLabelSize + sortArrowSize;
         } else {
            columnHeaderSize = Math.max(evaluatedLabelSize, sortArrowSize);
         }
      }

      columnHeaderSize += SizeProperties.getInset(columnHeader, dimension);
      return Math.ceil(columnHeaderSize);
   }

   public static <T> ReadOnlyDoubleProperty evaluatedSizeProperty(
      final ReadOnlyObjectProperty<TableColumnHeader> columnHeaderProperty, final SizeProperties.Dimension dimension, final SizeProperties.Type sizeType
   ) {
      return new SimpleDoubleProperty() {
         final ReadOnlyObjectProperty<GridPane> sortArrowNodeProperty = TableViewLayout.columnHeaderSortNodeProperty(columnHeaderProperty);
         final ReadOnlyDoubleProperty evaluatedLabelSizeProperty = LabelSizeProperties.evaluatedSizeProperty(
            TableViewLayout.columnHeaderLabelProperty(columnHeaderProperty), dimension, sizeType
         );
         private WeakReference<SimpleDoubleProperty> weakThis = new WeakReference<>(this);
         private final Runnable update = () -> {
            SimpleDoubleProperty thisRef = this.weakThis.get();
            if (thisRef != null) {
               thisRef.setValue(
                  columnHeaderProperty.get() != null ? TableColumnHeaderSizeProperties.evaluateSize(columnHeaderProperty.get(), dimension, sizeType) : null
               );
            }
         };
         @NotNull
         private Consumer<Boolean> onNeedsLayoutChanged = needsLayout -> {
            if (!needsLayout) {
               this.update.run();
            }
         };
         @NotNull
         private Consumer<TableColumnHeader> onColumnHeaderChanged = columnHeader -> {
            if (columnHeader != null) {
               ListenerHandle.createWeakReadableFor(columnHeader.needsLayoutProperty(), this.onNeedsLayoutChanged).subscribeUntilChangeOf(columnHeaderProperty);
            }

            this.update.run();
         };
         @NotNull
         private Consumer<GridPane> onSortArrowChanged = sortArrowNode -> {
            if (sortArrowNode != null) {
               ListenerHandle.createWeakReadableFor(sortArrowNode.layoutBoundsProperty(), this.update).subscribeUntilChangeOf(this.sortArrowNodeProperty);
            }

            this.update.run();
         };

         {
            ListenerHandle.createWeakReadableFor(this.sortArrowNodeProperty, this.onSortArrowChanged).readAndSubscribe();
            ListenerHandle.createWeakReadableFor(this.evaluatedLabelSizeProperty, this.update).subscribe();
            ListenerHandle.createWeakReadableFor(columnHeaderProperty, this.onColumnHeaderChanged).readAndSubscribe();
         }
      };
   }
}
