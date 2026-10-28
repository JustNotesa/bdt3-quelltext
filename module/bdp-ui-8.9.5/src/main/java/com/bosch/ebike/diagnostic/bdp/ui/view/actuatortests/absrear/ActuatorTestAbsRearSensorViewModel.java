package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.absrear;

import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestBasicViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.TwoColumnsCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.StringBinding;

public class ActuatorTestAbsRearSensorViewModel extends ActuatorTestBasicViewModel<ActuatorAbsRearSensorTable, TwoColumnsCheckboxTableRow> {
   @InjectTexts
   private ActuatorTestAbsRearSensorTexts texts;

   @Inject
   public ActuatorTestAbsRearSensorViewModel(
      TYPE_VARIANT typeVariant, ActuatorAbsRearSensorTable actuatorTableAbsRearSensor, ActuatorTestModel actuatorTestModel
   ) {
      super(TestTileProperty.TestTypeVariant.ABS_REAR_SENSOR, typeVariant, actuatorTableAbsRearSensor, actuatorTestModel);
   }

   @Override
   public StringBinding description() {
      if (Objects.isNull(this.getComponentTypeVariant())) {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      } else {
         return this.getComponentTypeVariant().getType() == TYPE.ANTI_LOCK_BRAKE_SYSTEM
            ? this.texts.descriptionAbsTest()
            : ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
   }

   @Override
   public ActuatorTestBasicViewModelTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return ActuatorTestId.ABS_REAR_SENSOR_TEST;
   }
}
