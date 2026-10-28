package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss;

import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestBasicViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.binding.StringBinding;

public class ActuatorTestWssSensorViewModel extends ActuatorTestBasicViewModel<ActuatorWssSensorTable, ActuatorWssSensorTableRow> {
   @InjectTexts
   private ActuatorTestWssSensorTexts texts;

   @Inject
   public ActuatorTestWssSensorViewModel(TYPE_VARIANT typeVariant, ActuatorWssSensorTable actuatorTableWssSensor, ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.ABS_WSS, typeVariant, actuatorTableWssSensor, actuatorTestModel);
   }

   @Override
   public StringBinding description() {
      if (Objects.isNull(this.getComponentTypeVariant())) {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      } else {
         return this.getComponentTypeVariant().getType() == TYPE.ANTI_LOCK_BRAKE_SYSTEM ? this.texts.description() : ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
   }

   @Override
   public ActuatorTestBasicViewModelTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return ActuatorTestId.ABS_WSS_TEST;
   }
}
