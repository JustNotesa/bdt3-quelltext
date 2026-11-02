package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.regex.Pattern;

public class DriveUnitTransmissionRatioController extends ConfigurationDetailsController {
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   private LanguageWrapper language;
   protected final DriveUnitTileViewModel model;
   protected static final Pattern sPedelecPattern = Pattern.compile("BDU3.8.");

   @Inject
   protected DriveUnitTransmissionRatioController(@Assisted DriveUnitTileViewModel model) {
      this.model = model;
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindMaximumTransmissionRatio();
      this.bindIsValid();
   }

   @Override
   protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   public DriveUnitTileViewModel getModel() {
      return this.model;
   }

   private void bindMaximumTransmissionRatio() {
      ListenerHandle.createReadableFor(this.model.maximumGearRatioProperty().valueProperty(), this.getWrapper()::setMaxGearTransmissionRatio).subscribe();
      ListenerHandle.<Double>createReadableFor(this.getWrapper().maxGearTransmissionRatioProperty(), value -> {
         BdSpinnerValueFactory<Double> valueFactory = (BdSpinnerValueFactory<Double>)this.model.maximumGearRatioProperty().spinnerValueFactoryProperty().get();
         if (value != null && valueFactory != null && (value < valueFactory.getMin() || valueFactory.getMax() < value)) {
            value = null;
         }

         this.model.maximumGearRatioProperty().valueProperty().setValue(value);
      }).readAndSubscribe();
   }

   private void bindIsValid() {
      this.selfIsValid.bind(this.getModel().maximumGearRatioProperty().validValueProperty());
   }

   public interface Factory {
      DriveUnitTransmissionRatioController get(DriveUnitTileViewModel model);
   }
}
