package com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.speedindicator;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class SpeedIndicatorViewModel implements BdViewModel {
   @Inject
   private Bus bus;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   private KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   private SpeedIndicatorTextProperties textProperties;
   private BooleanProperty isSuccessful = new SimpleBooleanProperty(false);
   private StringProperty speedText = new SimpleStringProperty();
   private BdButtonProperty closeButton = new BdButtonProperty();

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(SpeedIndicatorTextProperties.class);
   }

   public BooleanProperty testSuccessful() {
      return this.isSuccessful;
   }

   public StringProperty speedText() {
      return this.speedText;
   }

   public StringBinding speedUnitText() {
      return this.kmhMphUnitSystemWrapper.getUnitBinding();
   }

   public SpeedIndicatorTextProperties textProperties() {
      return this.textProperties;
   }

   public BdButtonProperty getCloseButtonProperty() {
      return this.closeButton;
   }
}
