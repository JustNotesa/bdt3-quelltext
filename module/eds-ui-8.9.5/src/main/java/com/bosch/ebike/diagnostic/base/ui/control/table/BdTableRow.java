package com.bosch.ebike.diagnostic.base.ui.control.table;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerConsumer;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.TableRowSizeProperties;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.css.PseudoClass;
import javafx.scene.control.TableRow;

public class BdTableRow<T> extends TableRow<T> {
   protected static PseudoClass PSEUDO_CLASS_CUT = PseudoClass.getPseudoClass("cut");
   private final Consumer<Boolean> onCutChanged = cut -> this.pseudoClassStateChanged(PSEUDO_CLASS_CUT, cut);
   private BooleanProperty autoHeightProperty = new SimpleBooleanProperty(false);
   ReadOnlyDoubleProperty _evaluatedHeightProperty = null;

   public BdTableRow() {
      ListenerHandle.<T>createReadableFor(
            this.itemProperty(),
            item -> {
               if (item instanceof BdTableRow.Cuttable) {
                  ListenerHandle.createReadableFor(((BdTableRow.Cuttable)item).isCutProperty(), new WeakReadableListenerConsumer<>(this.onCutChanged))
                     .readAndSubscribeUntilChangeOf(this.itemProperty());
               } else {
                  this.pseudoClassStateChanged(PSEUDO_CLASS_CUT, false);
               }
            }
         )
         .subscribe();
   }

   public BooleanProperty autoHeightProperty() {
      return this.autoHeightProperty;
   }

   ReadOnlyDoubleProperty evaluatedHeightProperty() {
      if (this._evaluatedHeightProperty == null && this.autoHeightProperty.get()) {
         this._evaluatedHeightProperty = TableRowSizeProperties.evaluatedHeightProperty(this);
         ReadableChangeListenerHandle<Number> listenerHandle = ListenerHandle.createReadableFor(
            this._evaluatedHeightProperty, () -> ((BdTable)this.getTableView()).requestLayoutRefresh()
         );
         ListenerHandle.<Boolean>createReadableFor(this.autoHeightProperty(), autoHeight -> {
            if (autoHeight) {
               listenerHandle.readAndSubscribe();
            } else {
               listenerHandle.unsubscribe();
            }
         }).readAndSubscribe();
      }

      return this._evaluatedHeightProperty;
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      ReadOnlyDoubleProperty evaluatedHeightProperty = this.evaluatedHeightProperty();
      return evaluatedHeightProperty != null ? Math.ceil(evaluatedHeightProperty.get()) : super.computeMinHeight(forWidth);
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      return this.computeMinHeight(forWidth);
   }

   @Override
   protected double computeMaxHeight(double forWidth) {
      return this.computeMinHeight(forWidth);
   }

   public interface Cuttable {
      BooleanProperty isCutProperty();
   }
}
