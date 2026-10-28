package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.led;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestBasicViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsRadioRadioTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ActuatorTestLedViewModel extends ActuatorTestBasicViewModel<ActuatorLedTable, ThreeColumnsRadioRadioTableRow> {
   @InjectTexts
   private ActuatorTestLedTexts texts;
   private final ActuatorTestModel actuatorTestModel;

   @Inject
   public ActuatorTestLedViewModel(@NotNull ActuatorLedTable actuatorTableLed, @NotNull ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.LED, actuatorTestModel.getTypeVariant(), actuatorTableLed, actuatorTestModel);
      this.actuatorTestModel = actuatorTestModel;
   }

   @Override
   public StringBinding description() {
      if (this.getComponentTypeVariant() == null) {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
      switch (this.getComponentTypeVariant().getType()) {
         case BATTERY:
            return this.texts.descriptionBat();
         case REMOTE_CONTROL:
            return this.texts.descriptionRemote();
         default:
            return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
   }

   @Override
   public ActuatorTestBasicViewModelTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return this.actuatorTestModel.getActuatorTestId();
   }

   @Nullable
   @Override
   protected DeviceIdentifier getDeviceId() {
      return this.actuatorTestModel.getDeviceId();
   }
}
