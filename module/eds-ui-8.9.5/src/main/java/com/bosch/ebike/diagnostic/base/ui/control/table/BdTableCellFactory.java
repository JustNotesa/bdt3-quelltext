package com.bosch.ebike.diagnostic.base.ui.control.table;

import java.util.List;
import java.util.function.Supplier;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.IndexedCell;
import javafx.scene.control.TableCell;
import kotlin.Pair;

public class BdTableCellFactory<Control extends Node, S, T> extends TableCell<S, T> {
   private final Control control;
   private final BdTableCellFactory.OnItemUpdate<Control, T> onItemUpdate;
   private Runnable cleanupAction = null;
   private List<Object> ownedObjects = null;

   public BdTableCellFactory(Supplier<Control> controlSupplier, BdTableCellFactory.OnItemUpdate<Control, T> onItemUpdate) {
      this.control = controlSupplier.get();
      this.control.setVisible(false);
      this.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
      this.onItemUpdate = onItemUpdate;
      this.setGraphic(this.control);
   }

   @Override
   protected void updateItem(T value, boolean empty) {
      super.updateItem(value, empty);
      if (empty) {
         this.control.setVisible(false);
      }

      if (this.cleanupAction != null) {
         this.cleanupAction.run();
         this.cleanupAction = null;
      }

      Pair<Runnable, List<Object>> actionAndObjects = this.onItemUpdate.accept(this, this.control, value);
      this.cleanupAction = actionAndObjects.getFirst();
      this.ownedObjects = actionAndObjects.getSecond();
      if (!empty) {
         this.control.setVisible(true);
      }
   }

   public interface OnItemUpdate<Control extends Node, T> {
      Pair<Runnable, List<Object>> accept(IndexedCell<T> cell, Control control, T value);
   }
}
