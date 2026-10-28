package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import java.util.function.Consumer;

public class BdLabelSearchTextProperty extends BdLabelTextProperty {
   private final BdLabelTextButtonProperty cancelButtonProperty = this.addButton(BdIcon.CLOSE, () -> this.textProperty().set(null));
   private final BdLabelTextButtonProperty searchButtonProperty = this.addButton(BdIcon.SEARCH, null);

   public BdLabelSearchTextProperty() {
      this.onEscapePressedProperty().set(() -> this.textProperty().set(null));
   }

   public BdLabelSearchTextProperty(Consumer<String> searchAction, boolean showCancelOption) {
      this();
      this.cancelButtonProperty.showProperty().set(showCancelOption);
      Runnable doSearch = searchAction != null ? () -> searchAction.accept(this.textProperty().get()) : null;
      this.searchButtonProperty.actionProperty().set(doSearch);
      this.onEnterPressedProperty().set(doSearch);
   }

   public BdLabelTextButtonProperty cancelButtonProperty() {
      return this.cancelButtonProperty;
   }

   public BdLabelTextButtonProperty searchButtonProperty() {
      return this.searchButtonProperty;
   }
}
