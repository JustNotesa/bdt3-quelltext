package com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.simpleicondialog;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class SimpleIconDialogViewModel implements BdViewModel {
   private ObjectProperty<BdIcon> icon = new SimpleObjectProperty<>();

   public ObjectProperty<BdIcon> iconProperty() {
      return this.icon;
   }
}
