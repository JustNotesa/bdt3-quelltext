package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public abstract class ActuatorTestAbstractDriveUnitSensorViewModel<TABLE extends ActuatorBasicTable<ROW>, ROW extends ActuatorBasicTableRow, TEXTS extends ActuatorTestAbstractDriveUnitSensorTexts>
   extends ActuatorTestBasicViewModel<TABLE, ROW> {
   @Inject
   public ActuatorTestAbstractDriveUnitSensorViewModel(
      TestTileProperty.TestTypeVariant testTypeVariant, TYPE_VARIANT componentVariant, TABLE tableData, ActuatorTestModel actuatorTestModel
   ) {
      super(testTypeVariant, componentVariant, tableData, actuatorTestModel);
   }

   @Override
   public StringBinding description() {
      TYPE_VARIANT typeVariant = this.getComponentTypeVariant();
      if (typeVariant == null) {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }

      switch (typeVariant.getType()) {
         case DRIVE_UNIT:
            return this.getBasicTexts().descriptionDriveUnit();
         default:
            return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
   }

   public abstract TEXTS getBasicTexts();
}
