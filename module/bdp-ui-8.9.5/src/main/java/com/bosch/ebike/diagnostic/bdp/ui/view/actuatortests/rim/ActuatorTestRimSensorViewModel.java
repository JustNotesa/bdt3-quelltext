package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.rim;

import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestAbstractDriveUnitSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.TwoColumnsCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;

public class ActuatorTestRimSensorViewModel
   extends ActuatorTestAbstractDriveUnitSensorViewModel<ActuatorRimSensorTable, TwoColumnsCheckboxTableRow, ActuatorTestRimSensorTexts> {
   @InjectTexts
   private ActuatorTestRimSensorTexts texts;

   @Inject
   public ActuatorTestRimSensorViewModel(TYPE_VARIANT typeVariant, ActuatorRimSensorTable actuatorTableRimSensor, ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.RIM_SENSOR, typeVariant, actuatorTableRimSensor, actuatorTestModel);
   }

   public ActuatorTestRimSensorTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return ActuatorTestId.RIM_SPEED_SENSOR_TEST;
   }
}
