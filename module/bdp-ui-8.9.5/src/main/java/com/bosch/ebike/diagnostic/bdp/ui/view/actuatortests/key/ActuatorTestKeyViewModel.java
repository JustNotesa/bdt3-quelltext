package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestBasicViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.Nullable;

public class ActuatorTestKeyViewModel extends ActuatorTestBasicViewModel<ActuatorKeyTable, ThreeColumnsIconTextCheckboxTableRow> {
   @InjectTexts
   private ActuatorTestKeyTexts texts;
   private final ActuatorTestModel actuatorTestModel;

   @Inject
   public ActuatorTestKeyViewModel(ActuatorKeyTable actuatorTableKey, ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.KEYS, actuatorTestModel.getTypeVariant(), actuatorTableKey, actuatorTestModel);
      this.actuatorTestModel = actuatorTestModel;
   }

   @Override
   public StringBinding description() {
      if (Objects.isNull(this.getComponentTypeVariant())) {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }

      switch (this.getComponentTypeVariant().getType()) {
         case BATTERY:
            return this.texts.descriptionBat();
         case REMOTE_CONTROL:
            return this.texts.descriptionRemote();
         case BOSCH_BLE_DEVICE:
            if (List.of(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300, TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310).contains(this.getComponentTypeVariant())) {
               return this.texts.descriptionBleDeviceBRC3300();
            }

            return null;
         default:
            return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
   }

   @Override
   public ActuatorTestBasicViewModelTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   public ActuatorTestModel.ComponentTestState calculateComponentTestState() {
      if (this.isTestActive().get()) {
         return ActuatorTestModel.ComponentTestState.TEST_RUNNING;
      } else if (this.getTableData().tableRows().isEmpty()) {
         return ActuatorTestModel.ComponentTestState.NOT_YET_TESTED;
      } else {
         AtomicBoolean oneSuccessfull = new AtomicBoolean(false);
         AtomicBoolean oneFailed = new AtomicBoolean();
         this.getTableData().tableRows().forEach(row -> {
            ActuatorBasicTableRow.TestResult testResult = row.testResultProperty().get();
            if (testResult.equals(ActuatorBasicTableRow.TestResult.ERROR)) {
               oneFailed.set(true);
            } else if (testResult.equals(ActuatorBasicTableRow.TestResult.OK)) {
               oneSuccessfull.set(true);
            }
         });
         if (oneFailed.get()) {
            return ActuatorTestModel.ComponentTestState.TEST_FAILED;
         } else {
            return oneSuccessfull.get() ? ActuatorTestModel.ComponentTestState.TEST_SUCCESSFUL : ActuatorTestModel.ComponentTestState.NOT_YET_TESTED;
         }
      }
   }

   @Nullable
   @Override
   protected DeviceIdentifier getDeviceId() {
      return this.actuatorTestModel.getDeviceId();
   }

   @Override
   public ActuatorTestId getActuatorTestId() {
      return this.actuatorTestModel.getActuatorTestId();
   }
}
