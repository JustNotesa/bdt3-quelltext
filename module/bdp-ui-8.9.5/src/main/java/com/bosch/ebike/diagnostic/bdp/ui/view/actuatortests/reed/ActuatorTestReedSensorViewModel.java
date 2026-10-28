package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.reed;

import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestAbstractDriveUnitSensorViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.TwoColumnsCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;

public class ActuatorTestReedSensorViewModel
   extends ActuatorTestAbstractDriveUnitSensorViewModel<ActuatorReedSensorTable, TwoColumnsCheckboxTableRow, ActuatorTestReedSensorTexts> {
   @InjectTexts
   private ActuatorTestReedSensorTexts texts;

   @Inject
   public ActuatorTestReedSensorViewModel(TYPE_VARIANT typeVariant, ActuatorReedSensorTable actuatorTableReedSensor, ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.REED_SENSOR, typeVariant, actuatorTableReedSensor, actuatorTestModel);
   }

   public ActuatorTestReedSensorTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return ActuatorTestId.REED_SPEED_SENSOR_TEST;
   }
}
