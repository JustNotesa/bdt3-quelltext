package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ActuatorTestAlsSensorAdditionalContentViewModel implements BdViewModel {
   private final StringProperty brightnes = new SimpleStringProperty("");

   public StringProperty brightnesProperty() {
      return this.brightnes;
   }
}
