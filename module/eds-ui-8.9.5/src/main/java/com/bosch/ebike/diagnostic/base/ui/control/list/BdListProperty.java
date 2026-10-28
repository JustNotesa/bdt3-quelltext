package com.bosch.ebike.diagnostic.base.ui.control.list;

import com.bosch.ebike.diagnostic.base.ui.property.BdPropertyBase;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

public class BdListProperty extends BdPropertyBase {
   private ObjectProperty<BdList.Type> typeProperty;
   private ObjectProperty<BdList.Size> textSizeProperty;
   private ObjectProperty<ObservableList<String>> itemsProperty;

   public BdListProperty() {
      this.typeProperty = new SimpleObjectProperty<>();
      this.textSizeProperty = new SimpleObjectProperty<>();
      this.itemsProperty = new SimpleObjectProperty<>();
   }

   public BdListProperty(BdList.Type type, BdList.Size textSize, ObservableList<String> itemsList) {
      this.typeProperty = new SimpleObjectProperty<>(type);
      this.textSizeProperty = new SimpleObjectProperty<>(textSize);
      this.itemsProperty = new SimpleObjectProperty<>(itemsList);
   }

   public ObjectProperty<BdList.Type> typeProperty() {
      return this.typeProperty;
   }

   public ObjectProperty<BdList.Size> textSizeProperty() {
      return this.textSizeProperty;
   }

   public ObjectProperty<ObservableList<String>> itemsProperty() {
      return this.itemsProperty;
   }
}
