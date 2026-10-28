package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestBasicViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.NotNull;

public class ActuatorTestLcdViewModel extends ActuatorTestBasicViewModel<ActuatorLcdTable, ThreeColumnsRadioRadioTableRow> {
   @InjectTexts
   private ActuatorTestLcdTexts texts;
   private final ActuatorTestModel actuatorTestModel;

   @Inject
   public ActuatorTestLcdViewModel(@NotNull ActuatorLcdTable actuatorTableLcd, @NotNull ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.LCD, actuatorTestModel.getTypeVariant(), actuatorTableLcd, actuatorTestModel);
      this.actuatorTestModel = actuatorTestModel;
   }

   @Override
   public StringBinding description() {
      return this.texts.descriptionRemote();
   }

   @Override
   public ActuatorTestBasicViewModelTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return this.actuatorTestModel.getActuatorTestId();
   }

   @Override
   protected DeviceIdentifier getDeviceId() {
      return this.actuatorTestModel.getDeviceId();
   }
}
