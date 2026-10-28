package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp;

import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestAbstractDriveUnitSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;

public class ActuatorTestLppSensorViewModel
   extends ActuatorTestAbstractDriveUnitSensorViewModel<ActuatorLppSensorTable, ThreeColumnsRadioRadioTableRow, ActuatorTestLppSensorTexts> {
   @InjectTexts
   private ActuatorTestLppSensorTexts texts;

   @Inject
   public ActuatorTestLppSensorViewModel(TYPE_VARIANT typeVariant, ActuatorLppSensorTable actuatorTableLpp, ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.LIGHT_POWER_PORT, typeVariant, actuatorTableLpp, actuatorTestModel);
   }

   public ActuatorTestLppSensorTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return ActuatorTestId.LIGHT_POWER_PORT_TEST;
   }
}
