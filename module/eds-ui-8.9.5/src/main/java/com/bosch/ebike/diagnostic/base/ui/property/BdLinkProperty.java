package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public final class BdLinkProperty extends BdPropertyBase {
   private final ObjectProperty<BdLink.Type> typeProperty = new SimpleObjectProperty<>(BdLink.Type.PRIMARY);
   private final ObjectProperty<BdLink.Size> sizeProperty = new SimpleObjectProperty<>(BdLink.Size.SMALL);
   private final StringProperty textProperty = new SimpleStringProperty();

   public ObjectProperty<BdLink.Type> typeProperty() {
      return this.typeProperty;
   }

   public ObjectProperty<BdLink.Size> sizeProperty() {
      return this.sizeProperty;
   }

   public StringProperty textProperty() {
      return this.textProperty;
   }
}
